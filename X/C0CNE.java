package X;

import android.view.View;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNE extends C05F4 {
    public final boolean LIZIZ;

    @Override // X.C05F4
    public final int LIZJ() {
        C0CNT.LJJJJLL.getClass();
        C0CNT c0cntLIZ = C0CNG.LIZ();
        if (c0cntLIZ != null && !c0cntLIZ.LIZ()) {
            return R.drawable.__res_0x7f086ce4;
        }
        if (this.LIZIZ) {
            return R.drawable.__res_0x7f086ce3;
        }
        return R.drawable.__res_0x7f086ce5;
    }

    @Override // X.C05F4
    public final String LIZLLL() {
        if (!LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue() && !this.LIZIZ) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119bea);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        C0CNT.LJJJJLL.getClass();
        C0CNT c0cntLIZ = C0CNG.LIZ();
        if (c0cntLIZ != null && !c0cntLIZ.LIZ()) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119b0b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return strLJJIII2;
        }
        if (this.LIZIZ) {
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119b1a);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            return strLJJIII3;
        }
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119bea);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        return strLJJIII4;
    }

    @Override // X.C05F4
    public final void LJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C0CNT.LJJJJLL.getClass();
        C0CNT c0cntLIZ = C0CNG.LIZ();
        if (c0cntLIZ != null && !c0cntLIZ.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119aa3);
            return;
        }
        InterfaceC316800CNf interfaceC316800CNf = this.LIZ;
        if (interfaceC316800CNf != null) {
            interfaceC316800CNf.switchCamera(!this.LIZIZ, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CNE(InterfaceC316800CNf action, boolean z) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ = z;
    }
}
