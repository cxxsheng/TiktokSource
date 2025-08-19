package X;

import Y.ACListenerS19S0200000_6;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303190Bnm extends C18495076c {
    public static final /* synthetic */ int o = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C303190Bnm(InterfaceC1950507dk ability) {
        String strLJJIII;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJIIIZ = C303200Bnn.LIZ.getValue().LJIIIZ();
        strLJIIIZ = strLJIIIZ == null ? C1621630sBy.LJJIII(R.string.__res_0x7f11a393) : strLJIIIZ;
        Intrinsics.checkNotNull(strLJIIIZ);
        Boolean boolLIZ = LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT.LIZ();
        Boolean boolLIZ2 = LivePluginProperties.LIVE_SETTING_FANS_CLUB_OPEN.LIZ();
        Boolean boolLIZ3 = LivePluginProperties.LIVE_SETTING_VIP_OPEN.LIZ();
        Boolean boolLIZ4 = LivePluginProperties.LIVE_SETTING_REDPACKET_OPEN.LIZ();
        boolean z3 = !boolLIZ.booleanValue();
        if (!C303180Bnl.LIZ()) {
            if (boolLIZ.booleanValue() && boolLIZ2.booleanValue() && boolLIZ4.booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolLIZ = Boolean.valueOf(z2);
            if (z3 && !boolLIZ2.booleanValue() && !boolLIZ4.booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZ.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && value.b1) {
            if (boolLIZ.booleanValue() && boolLIZ3.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            boolLIZ = Boolean.valueOf(z);
            if (z3 && !boolLIZ3.booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (boolLIZ.booleanValue()) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a395);
            Intrinsics.checkNotNull(strLJJIII);
        } else if (z3) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a394);
            Intrinsics.checkNotNull(strLJJIII);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a396);
            Intrinsics.checkNotNull(strLJJIII);
        }
        super(strLJIIIZ, strLJJIII, C1442105dw.LIZ.getValue().booleanValue() && !LivePluginProperties.LIVE_PREVIEW_DIALOG_PAID_DOT.LIZ().booleanValue() && C303180Bnl.LIZ(), 4);
        this.n = new ACListenerS19S0200000_6(ability, this, 13);
    }
}
