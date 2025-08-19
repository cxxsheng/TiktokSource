package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.property.ToolsAlbumFirstFrameOptPreloadLayout;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676070QXa {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        if (ToolsAlbumFirstFrameOptPreloadLayout.LIZ() && Nita.INSTANCE.hasNitaView("AlbumMvImageChooseAdapterHeaderItem") && Nita.LJIIJJI(i, null, "AlbumMvImageChooseAdapterHeaderItem")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final View LIZ(int i, Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("AlbumMvImageChooseAdapterHeaderItem"), i, context, false, 4, null);
    }
}
