package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687690QrU {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ() {
        return Nita.INSTANCE.hasNitaView("RecordNitaViewTag");
    }

    public static C687700QrV LIZ() {
        boolean z;
        if (LIZJ() && Nita.INSTANCE.hasNitaView("ToolbarItemNitaViewTag")) {
            z = true;
        } else {
            z = false;
        }
        if (ToolsPreloadConfig.LIZIZ(false, true) && z) {
            return new C687700QrV();
        }
        return null;
    }

    @JvmStatic
    public static final View LIZIZ(int i, Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("RecordNitaViewTag"), i, context, false, 4, null);
    }
}
