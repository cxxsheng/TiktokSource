package X;

import com.ss.android.ugc.aweme.longvideoplus.ad.common.InterstitialAdFreeScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UML, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UML {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final InterstitialAdFreeScene LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -1691465649:
                if (str.equals("listen_aweme")) {
                    return InterstitialAdFreeScene.LISTEN_AWEME;
                }
                break;
            case -1618365309:
                if (str.equals("video_cast")) {
                    return InterstitialAdFreeScene.VIDEO_CAST;
                }
                break;
            case 581593598:
                if (str.equals("feed_share")) {
                    return InterstitialAdFreeScene.FEED_SHARE;
                }
                break;
            case 1012588072:
                if (str.equals("small_window")) {
                    return InterstitialAdFreeScene.SMALL_WINDOW;
                }
                break;
        }
        return InterstitialAdFreeScene.NONE;
    }
}
