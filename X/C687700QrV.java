package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687700QrV implements InterfaceC1395170mIi {
    @Override // X.InterfaceC1395170mIi
    public final View LIZ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("RecordNitaViewTag"), R.layout.__res_0x7f0d034d, context, false, 4, null);
    }

    @Override // X.InterfaceC1395170mIi
    public final View LIZIZ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ToolbarItemNitaViewTagV3"), R.layout.__res_0x7f0d02b8, context, false, 4, null);
    }

    public final View LIZJ(int i, Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ToolbarItemNitaViewTag"), i, context, false, 4, null);
    }
}
