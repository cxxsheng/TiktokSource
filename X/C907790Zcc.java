package X;

import com.bytedance.android.livesdkapi.player.resolution.PlayerResolution;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907790Zcc {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static C905690ZYe LIZ(String sdkKey) {
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        switch (sdkKey.hashCode()) {
            case -1008619738:
                if (sdkKey.equals("origin")) {
                    return PlayerResolution.LJFF;
                }
                break;
            case 3324:
                if (sdkKey.equals("hd")) {
                    return PlayerResolution.LIZJ;
                }
                break;
            case 3448:
                if (sdkKey.equals("ld")) {
                    return PlayerResolution.LIZ;
                }
                break;
            case 3665:
                if (sdkKey.equals("sd")) {
                    return PlayerResolution.LIZIZ;
                }
                break;
            case 115761:
                if (sdkKey.equals("uhd")) {
                    return PlayerResolution.LIZLLL;
                }
                break;
            case 3005871:
                if (sdkKey.equals("auto")) {
                    return PlayerResolution.LJI;
                }
                break;
            case 3690681:
                if (sdkKey.equals("xuhd")) {
                    return PlayerResolution.LJ;
                }
                break;
        }
        return PlayerResolution.LJII;
    }
}
