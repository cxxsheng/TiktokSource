package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.11cI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19579911cI {
    public static int LIZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static InterfaceC19531511Mw LIZ(String str) {
        switch (str.hashCode()) {
            case -1555538761:
                if (str.equals("startsWith")) {
                    return new C19580111cK();
                }
                break;
            case -1295482945:
                if (str.equals("equals")) {
                    return new C19580211cL();
                }
                break;
            case 3433509:
                if (str.equals(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
                    return new InterfaceC19531511Mw() { // from class: X.022L
                        @Override // X.InterfaceC19531511Mw
                        public final boolean LIZ(String str2, String str3) {
                            if (str2 != null && str3 != null) {
                                try {
                                    if (TextUtils.equals(Uri.parse(str2).getPath(), Uri.parse(str3).getPath())) {
                                        return true;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.com6.pat12", "mat2", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            return false;
                        }
                    };
                }
                break;
            case 108392519:
                if (str.equals("regex")) {
                    return new C19531611Mx();
                }
                break;
        }
        return new C19580311cM();
    }
}
