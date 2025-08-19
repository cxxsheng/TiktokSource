package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;

/* renamed from: X.1Cfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240531Cfw implements InterfaceC2240471Cfq {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ C2240491Cfs LIZIZ;
    public final /* synthetic */ InterfaceC194722110b LIZJ;

    @Override // X.InterfaceC2240471Cfq
    public final void LIZ(Throwable th) {
        C819600Vyl.LIZ(this.LIZ, th);
    }

    @Override // X.InterfaceC2240471Cfq
    public final void success(boolean z) {
        if (this.LIZIZ.LJI) {
            if (this.LIZJ.getData() != null && !z) {
                Context context = this.LIZ;
                DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f110af6)).show();
            } else {
                CrashlyticsWrapper.log(4, "NotificationAdapter", "enableTypeNoticeAnyMore: the success disable is error");
                Context context2 = this.LIZ;
                DmtToast.makeNegativeToast(context2, context2.getResources().getString(R.string.__res_0x7f110af3)).show();
                return;
            }
        } else if (this.LIZJ.getData() == null || !z) {
            CrashlyticsWrapper.log(4, "NotificationAdapter", "muteTypeNoticeAnyMore: the success disable is error");
            Context context3 = this.LIZ;
            DmtToast.makeNegativeToast(context3, context3.getResources().getString(R.string.__res_0x7f110af3)).show();
            return;
        }
        BaseNotice baseNotice = this.LIZIZ.LIZLLL;
        boolean z2 = true;
        if (baseNotice != null && baseNotice.getType() == 523) {
            ISettingService iSettingServiceLIZ = SettingServiceImpl.LIZ();
            if (z) {
                z2 = false;
            }
            iSettingServiceLIZ.mobPushEvent("urge_update_push", z2, "message");
        }
        C2240491Cfs c2240491Cfs = this.LIZIZ;
        c2240491Cfs.LIZIZ(c2240491Cfs.LIZLLL, null, z);
    }

    public C2240531Cfw(Context context, C2240491Cfs c2240491Cfs, C2241321ChD c2241321ChD) {
        this.LIZ = context;
        this.LIZIZ = c2240491Cfs;
        this.LIZJ = c2241321ChD;
    }
}
