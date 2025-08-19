package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989900bl3 {
    public static final String LIZ(NearbyPageType nearbyPageType) {
        String bubbleGuideParam;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ == null || (bubbleGuideParam = newNearbyUndertakeManagerLIZ.getBubbleGuideParam()) == null) {
            return "";
        }
        return bubbleGuideParam;
    }

    public static ArrayList LIZIZ(NearbyPageType nearbyPageType) {
        ArrayList<C993850brQ> bubbleOrDotInfo;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ == null || (bubbleOrDotInfo = newNearbyUndertakeManagerLIZ.getBubbleOrDotInfo(null)) == null) {
            return new ArrayList();
        }
        return bubbleOrDotInfo;
    }

    public static final ArrayList<C993850brQ> LIZJ(NearbyPageType nearbyPageType) {
        ArrayList<C993850brQ> diamondMobInfo;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ == null || (diamondMobInfo = newNearbyUndertakeManagerLIZ.getDiamondMobInfo()) == null) {
            return new ArrayList<>();
        }
        return diamondMobInfo;
    }

    public static final String LIZLLL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getDiamondUpdateInfo();
        }
        return null;
    }

    public static final HashMap<String, String> LJ(NearbyPageType nearbyPageType) {
        HashMap<String, String> drainageParamsToMap;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ == null || (drainageParamsToMap = newNearbyUndertakeManagerLIZ.getDrainageParamsToMap()) == null) {
            return new HashMap<>();
        }
        return drainageParamsToMap;
    }

    public static final String LJFF(NearbyPageType nearbyPageType) {
        String drainageParamsToString;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ == null || (drainageParamsToString = newNearbyUndertakeManagerLIZ.getDrainageParamsToString()) == null) {
            return "";
        }
        return drainageParamsToString;
    }

    public static final C979800bUl LJI(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getFeedConfig();
        }
        return null;
    }

    public static final NearbyFloatBackContextStruct LJIIIIZZ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getFloatBackInfo();
        }
        return null;
    }

    public static final NearbyBottomDialogStruct LJIIIZ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getGuideContext();
        }
        return null;
    }

    public static final NearbyOpenSubPageHandler LJIIJ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getSubPage();
        }
        return null;
    }

    public static final C979700bUb LJIIJJI(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getUndertakeCityHandler();
        }
        return null;
    }

    public static final C993790brK LJIIL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getUndertakeParams();
        }
        return null;
    }

    public static final boolean LJIILIIL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ == null) {
            return false;
        }
        return newNearbyUndertakeManagerLIZ.isFirstInState();
    }

    public static final boolean LJIILJJIL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null && newNearbyUndertakeManagerLIZ.isUndertakeState()) {
            return true;
        }
        return false;
    }

    public static final void LJIILL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.leaveState();
        }
    }

    public static final int LJII(NearbyPageType nearbyPageType, RefreshType refreshType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            return newNearbyUndertakeManagerLIZ.getFirstPullScene(refreshType);
        }
        return 0;
    }
}
