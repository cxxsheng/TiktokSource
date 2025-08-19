package X;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.cut_imageloader_fresco_dmt.Request;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class BinderC1671640tUd extends AbstractBinderC1377830lqk {
    public final Map<AnonymousClass0200<ImageView>, Request> b;

    public BinderC1671640tUd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
    }

    @Override // X.InterfaceC1377780lqf
    public final boolean LIZ(Context context, Uri uri, ImageView view, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(context, null, null);
        }
        view.setImageBitmap(null);
        Iterator it = ((LinkedHashMap) this.b).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object obj = ((AnonymousClass0200) entry.getKey()).LIZ.get();
            if (obj == null || Intrinsics.areEqual(obj, view)) {
                Request request = (Request) entry.getValue();
                CloseableReference<CloseableImage> closeableReference = request.LJ;
                if (closeableReference != null) {
                    CloseableReference.closeSafely(closeableReference);
                }
                request.LJ = null;
                request.LIZIZ.clear();
                request.LIZJ.close();
                it.remove();
            }
        }
        Request request2 = new Request(uri, view);
        this.b.put(new AnonymousClass0200<>(view), request2);
        request2.LIZJ.subscribe(request2.LIZLLL, CallerThreadExecutor.getInstance());
        return true;
    }
}
