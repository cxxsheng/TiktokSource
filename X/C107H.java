package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.api.EnterpriseModuleDetailApi;
import java.util.Map;

/* renamed from: X.107H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C107H<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ C107J a;

    public C107H(C107J c107j) {
        this.a = c107j;
    }

    @Override // bolts.Continuation
    public final Object then(Task<EnterpriseModuleDetailApi.EnterpriseModuleDetailInfo> task) {
        int auditStatus;
        Map<String, EnterpriseModuleDetailApi.ModuleDetailInfo> moduleMap;
        EnterpriseModuleDetailApi.ModuleDetailInfo moduleDetailInfo;
        if (task != null && !task.isCancelled() && !task.isFaulted() && task.getResult() != null) {
            EnterpriseModuleDetailApi.EnterpriseModuleDetailInfo result = task.getResult();
            EnterpriseModuleDetailApi.RealApi realApi = EnterpriseModuleDetailApi.LIZ;
            if (result != null && (moduleMap = result.getModuleMap()) != null && (moduleDetailInfo = moduleMap.get(String.valueOf(6))) != null) {
                auditStatus = moduleDetailInfo.getAuditStatus();
            } else {
                auditStatus = 0;
            }
            if (auditStatus != 1) {
                if (auditStatus != 3) {
                    if (auditStatus != 4) {
                        SpannableString spannableString = new SpannableString(this.a.LJ(R.string.__res_0x7f113641));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZJ().getContext(), R.color.__res_0x7f06028c)), 0, spannableString.length(), 17);
                        this.a.LIZJ().setRightText("");
                    } else {
                        SpannableString spannableString2 = new SpannableString("审核失败");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE3824")), 0, spannableString2.length(), 17);
                        this.a.LIZJ().setRightText(spannableString2);
                        return null;
                    }
                } else {
                    SpannableString spannableString3 = new SpannableString("审核中");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZJ().getContext(), R.color.TextPrimary)), 0, spannableString3.length(), 17);
                    this.a.LIZJ().setRightText(spannableString3);
                    return null;
                }
            } else {
                this.a.LIZJ().setRightText("");
                this.a.LIZJ().setHintText(this.a.LJ(R.string.__res_0x7f116e73));
                return null;
            }
        }
        return null;
    }
}
