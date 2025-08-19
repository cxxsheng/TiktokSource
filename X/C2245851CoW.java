package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.1CoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245851CoW {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static String LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 55) {
                switch (iHashCode) {
                    case 49:
                        if (!str.equals(ProfileManager.VERSION)) {
                            return "";
                        }
                        return "回关了你,快去打个招呼吧👋";
                    case 50:
                        if (!str.equals("2")) {
                            return "";
                        }
                        return "评论了你";
                    case 51:
                        if (!str.equals("3")) {
                            return "";
                        }
                        return "点赞了你";
                    case 52:
                        if (!str.equals("4")) {
                            return "";
                        }
                        return "提到了你";
                    default:
                        return "";
                }
            }
            if (!str.equals("7")) {
                return "";
            }
            return "关注了你";
        }
        return "";
    }
}
