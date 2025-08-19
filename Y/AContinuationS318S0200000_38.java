package Y;

import X.C0AXQ;
import X.C16ZD;
import X.C192367107m;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.profile.api.EnterpriseVerifyInfoApi;
import com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;

/* loaded from: classes33.dex */
public class AContinuationS318S0200000_38 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS318S0200000_38 aContinuationS318S0200000_38, Task task) {
        EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo reviewInfo;
        String forbidUpdateReason;
        if (task != null && !task.isCancelled() && !task.isFaulted() && task.getResult() != null) {
            C192367107m c192367107m = (C192367107m) aContinuationS318S0200000_38.l0;
            EnterpriseVerifyInfoApi.EnterpriseVerifyInfo enterpriseVerifyInfo = (EnterpriseVerifyInfoApi.EnterpriseVerifyInfo) task.getResult();
            if (enterpriseVerifyInfo != null) {
                reviewInfo = enterpriseVerifyInfo.getReviewInfo();
            } else {
                reviewInfo = null;
            }
            c192367107m.f = reviewInfo;
            EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo enterpriseVerifyReviewInfo = ((C192367107m) aContinuationS318S0200000_38.l0).f;
            boolean z = false;
            if (enterpriseVerifyReviewInfo != null && enterpriseVerifyReviewInfo.getReviewStatus() == 2) {
                z = true;
            }
            String str = "";
            if (z) {
                EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo enterpriseVerifyReviewInfo2 = ((C192367107m) aContinuationS318S0200000_38.l0).f;
                if (enterpriseVerifyReviewInfo2 != null && (forbidUpdateReason = enterpriseVerifyReviewInfo2.getForbidUpdateReason()) != null) {
                    str = forbidUpdateReason;
                }
                ((C192367107m) aContinuationS318S0200000_38.l0).LIZJ().setRightText(str);
            } else {
                String enterpriseVerifyReason = ((User) aContinuationS318S0200000_38.l1).getEnterpriseVerifyReason();
                ProfileEditItemView profileEditItemViewLIZJ = ((C192367107m) aContinuationS318S0200000_38.l0).LIZJ();
                if (enterpriseVerifyReason != null) {
                    str = enterpriseVerifyReason;
                }
                profileEditItemViewLIZJ.setRightText(str);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS318S0200000_38 r10, bolts.Task r11) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "the2"
            java.lang.String r6 = "c.s.a.u.aw.en.mar9.pu.v.EnterpriseMarketingToolPublishCardView$fetchInfo$1"
            java.lang.Object r0 = r11.getResult()
            r3 = 0
            r9 = 0
            if (r0 != 0) goto L25
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo r0 = r0.getEnterpriseUserInfo()
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.getERoleKey()
        L22:
            X.AnonymousClass1153.LIZLLL(r3, r9, r9, r9, r0)
        L25:
            java.lang.Object r2 = r11.getResult()
            X.0876 r2 = (X.AnonymousClass0876) r2
            if (r2 == 0) goto Lc1
            java.util.List r4 = r2.LIZLLL()
            X.0zzg r0 = new X.0zzg
            r0.<init>()
            java.lang.reflect.Type r5 = r0.getType()
            goto L3d
        L3b:
            r0 = r9
            goto L22
        L3d:
            com.google.gson.Gson r1 = X.C09E0.LIZ()     // Catch: com.google.gson.JsonParseException -> L4f com.google.gson.JsonSyntaxException -> L59
            java.lang.String r0 = r2.LIZJ()     // Catch: com.google.gson.JsonParseException -> L4f com.google.gson.JsonSyntaxException -> L59
            java.lang.Object r11 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r0, r5)     // Catch: com.google.gson.JsonParseException -> L4f com.google.gson.JsonSyntaxException -> L59
            boolean r0 = r11 instanceof java.util.HashMap     // Catch: com.google.gson.JsonParseException -> L4f com.google.gson.JsonSyntaxException -> L59
            if (r0 != 0) goto L63
            r11 = r9
            goto L63
        L4f:
            r1 = move-exception
            java.lang.String r0 = "com/google/gson/JsonParseException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L62
        L59:
            r1 = move-exception
            java.lang.String r0 = "com/google/gson/JsonSyntaxException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L62:
            r11 = r9
        L63:
            if (r4 == 0) goto Lc4
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lc4
            java.lang.Object r0 = r10.l0
            X.16ZD r0 = (X.C16ZD) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.LIZ
            r0.setVisibility(r3)
            java.lang.Object r0 = r10.l0
            X.16ZD r0 = (X.C16ZD) r0
            java.util.ArrayList<X.16ZF> r0 = r0.LIZIZ
            r0.addAll(r4)
        L7d:
            java.lang.Object r6 = r10.l1
            kotlin.jvm.functions.Function5 r6 = (kotlin.jvm.functions.Function5) r6
            if (r6 == 0) goto Lc1
            java.lang.Integer r0 = r2.LJ()
            if (r0 == 0) goto L9c
            int r0 = r0.intValue()
            if (r0 != 0) goto L9c
            java.lang.Boolean r1 = r2.LIZIZ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9c
            r3 = 1
        L9c:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            java.lang.String r8 = r2.LIZ()
            if (r8 != 0) goto La8
            java.lang.String r8 = ""
        La8:
            java.util.List r0 = r2.LIZLLL()
            if (r0 == 0) goto Lb6
            int r0 = r0.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        Lb6:
            java.util.List r0 = r2.LIZLLL()
            java.lang.String r10 = X.C931360aEd.LJI(r0)
            r6.invoke(r7, r8, r9, r10, r11)
        Lc1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc4:
            java.lang.Object r0 = r10.l0
            X.16ZD r0 = (X.C16ZD) r0
            androidx.recyclerview.widget.RecyclerView r1 = r0.LIZ
            r0 = 8
            r1.setVisibility(r0)
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS318S0200000_38.then$0(Y.AContinuationS318S0200000_38, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS318S0200000_38(Object obj, C16ZD c16zd, Function5<? super Boolean, ? super String, ? super Integer, ? super String, ? super HashMap<String, C0AXQ>, Unit> function5) {
        this.$t = function5;
        this.l0 = obj;
        this.l1 = c16zd;
    }
}
