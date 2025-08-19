package X;

import android.database.ContentObserver;
import android.net.Uri;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H54, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0H54 extends ContentObserver {
    public String LIZ;
    public AsyncContext _async_context;

    public abstract void LIZ(Uri uri);

    public C0H54() {
        super(null);
        this.LIZ = "";
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            super.onChange(z, uri);
            if (uri != null) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!Intrinsics.areEqual(this.LIZ, string)) {
                    this.LIZ = string;
                    LIZ(uri);
                }
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
