package X;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.behavior.LynxContext;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001140c3B {
    public static C1001150c3C LIZ(Context context, Uri uri, boolean z) {
        C1001160c3D c1001160c3D;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        int iHashCode = uri.toString().hashCode() + context.hashCode();
        SparseArray<C1001160c3D> sparseArray = C1001130c3A.j;
        if (sparseArray.indexOfKey(iHashCode) >= 0) {
            c1001160c3D = sparseArray.get(iHashCode);
        } else {
            c1001160c3D = new C1001160c3D(LynxViewBuilderParams.Companion.parseUri(uri), uri);
            sparseArray.put(iHashCode, c1001160c3D);
        }
        LynxViewBuilderParams lynxViewBuilderParams = c1001160c3D.LIZ;
        Uri uri2 = c1001160c3D.LIZIZ;
        String queryParameter = uri2.getQueryParameter("bid");
        if (queryParameter == null) {
            queryParameter = "default_bid";
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder(queryParameter, MapsKt__MapsKt.emptyMap(), lynxViewBuilderParams, false);
        if (z) {
            C1565560qjX.LIZIZ();
            z2 = true;
        } else {
            z2 = false;
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri2, z2, null, null, false, "Life_Mall_Diamond");
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild);
        LynxContext lynxContext = annieXLynxViewCreateLynxView.getLynxContext();
        if (lynxContext != null) {
            lynxContext.setPrefetchImageOnCreate(true);
            lynxContext.setEnableAsyncImageCallback(true);
        }
        return new C1001150c3C(annieXLynxViewCreateLynxView, annieXLynxModelBuild, c1001160c3D.LIZIZ);
    }
}
