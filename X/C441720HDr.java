package X;

import android.content.Context;
import android.database.ContentObserver;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441720HDr extends ContentObserver {
    public WeakReference<Context> LIZ;
    public int LIZIZ;
    public long LIZJ;
    public AsyncContext _async_context;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C441720HDr() {
        super(null);
    }

    public final void LIZ(boolean z) {
        Context context;
        super.onChange(z);
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference != null && (context = weakReference.get()) != null) {
            List<BdMediaItem> images = BdMediaFileSystem.getImages(context, null, null, "date_added desc ", -1, -1);
            int size = images.size();
            int i = this.LIZIZ;
            if (i == 0) {
                this.LIZIZ = size;
            } else if (i >= size) {
                return;
            }
            this.LIZIZ = size;
            BdMediaItem bdMediaItem = images.get(0);
            long j = this.LIZJ;
            if (j == 0) {
                this.LIZJ = bdMediaItem.getDateAdded();
            } else if (j >= bdMediaItem.getDateAdded()) {
                return;
            }
            this.LIZJ = bdMediaItem.getDateAdded();
            if (System.currentTimeMillis() - (bdMediaItem.getDateAdded() * 1000) < 7000) {
                String relativePath = bdMediaItem.getRelativePath();
                Intrinsics.checkNotNullExpressionValue(relativePath, "getRelativePath(...)");
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = relativePath.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                for (String str : C441710HDq.LIZJ) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null)) {
                        InterfaceC441730HDs interfaceC441730HDs = C441710HDq.LIZIZ;
                        if (interfaceC441730HDs != null) {
                            String relativePath2 = bdMediaItem.getRelativePath();
                            Intrinsics.checkNotNullExpressionValue(relativePath2, "getRelativePath(...)");
                            interfaceC441730HDs.onChange(relativePath2);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
