package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;

/* renamed from: X.0VHK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHK {
    public static String LIZ;
    public static String LIZIZ;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r4) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L9
            java.lang.String r0 = ""
            return r0
        L9:
            r4.getClass()
            int r0 = r4.hashCode()
            java.lang.String r3 = "weixin"
            java.lang.String r2 = "toutiao"
            java.lang.String r1 = "google"
            switch(r0) {
                case -1530308138: goto L33;
                case -1240244679: goto L2c;
                case -1134307907: goto L47;
                case -791575966: goto L25;
                case -471473230: goto L1a;
                case 635922494: goto L3e;
                default: goto L19;
            }
        L19:
            return r4
        L1a:
            java.lang.String r0 = "sina_weibo"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            java.lang.String r0 = "weibo"
            return r0
        L25:
            boolean r0 = r4.equals(r3)
            if (r0 == 0) goto L19
            return r3
        L2c:
            boolean r0 = r4.equals(r1)
            if (r0 == 0) goto L19
            return r1
        L33:
            java.lang.String r0 = "qzone_sns"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            java.lang.String r0 = "qq"
            return r0
        L3e:
            java.lang.String r0 = "toutiao_v2"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4e
            return r4
        L47:
            boolean r0 = r4.equals(r2)
            if (r0 != 0) goto L4e
            return r4
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VHK.LIZ(java.lang.String):java.lang.String");
    }

    public static String LIZIZ(BaseLoginMethod baseLoginMethod) {
        if (baseLoginMethod == null) {
            return "";
        }
        if (baseLoginMethod.getLoginMethodName() == LoginMethodName.THIRD_PARTY && (baseLoginMethod instanceof TPLoginMethod)) {
            return LIZJ(((TPLoginMethod) baseLoginMethod).getPlatform());
        }
        if (baseLoginMethod.getLoginMethodName() == LoginMethodName.PHONE_ONE_KEY) {
            return "carrier_one_click";
        }
        if (baseLoginMethod instanceof PhoneLoginMethod) {
            if (baseLoginMethod.getLoginMethodName() == LoginMethodName.PHONE_NUMBER_PASS) {
                return "phone";
            }
            if (baseLoginMethod.getLoginMethodName() == LoginMethodName.PHONE_SMS) {
                return "sms_verification";
            }
        }
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static String LIZJ(String str) {
        if (str == null) {
            return "";
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        switch (str.hashCode()) {
            case -1530308138:
                if (str.equals("qzone_sns")) {
                }
                break;
            case -1240244679:
                if (str.equals("google")) {
                }
                break;
            case -1134307907:
                if (!str.equals("toutiao")) {
                }
                break;
            case -791575966:
                if (str.equals("weixin")) {
                }
                break;
            case -471473230:
                if (str.equals("sina_weibo")) {
                }
                break;
            case 635922494:
                if (!str.equals("toutiao_v2")) {
                }
                break;
        }
        return str;
    }
}
