package X;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyByteSyncGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004730c8y {
    public static final boolean LIZIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        if (nearbyGeneralBubbleStruct == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Long validTime = nearbyGeneralBubbleStruct.getValidTime();
        if (validTime != null) {
            long jLongValue = validTime.longValue();
            if (jLongValue != 0 && jLongValue <= jCurrentTimeMillis) {
                return false;
            }
        }
        return true;
    }

    public static final NearbyGeneralBubbleStruct LJ(String str) {
        try {
            return (NearbyGeneralBubbleStruct) C09E0.LIZ().fromJson(str, NearbyGeneralBubbleStruct.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.reg1.nea99", "trggenbub", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyBubbleHelper", O.C("tryGetGeneralBubble error. ", th.getMessage()));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r19) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004730c8y.LIZ(com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct):boolean");
    }

    public static final void LIZJ(int i, String reason, Integer num, int i2, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
        if (num != null && num.intValue() == value) {
            NearbyGeneralDotManager.a.getClass();
            NearbyGeneralDotManager.LJ(i, false, reason, false, i2, nearbyGeneralBubbleStruct);
            return;
        }
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = i;
        c1004930c9I.LIZIZ = false;
        c1004930c9I.LIZJ = reason;
        c1004930c9I.LJFF = Integer.valueOf(i2);
        c1004930c9I.LJIIIZ = nearbyGeneralBubbleStruct;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    public static final void LIZLLL(Context appContext, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyBubbleStruct nearbyBubbleStruct, int i, boolean z, boolean z2, NearbyPageType pageType) {
        C1004610c8m c1004610c8m;
        List<NearbyGeneralBubbleFrequencyBean> freqKeyArray;
        int exposeUploadType;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003980c7l.LJIILLIIL(i, pageType);
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        if (nearbyGeneralBubbleStruct == null || C979750bUg.LJIIIIZZ(nearbyGeneralBubbleStruct.getPageType())) {
            c1004610c8m = NearbyGeneralBubbleManager.LJ;
        } else {
            c1004610c8m = NearbyGeneralBubbleManager.LIZLLL;
        }
        c1004610c8m.LIZIZ(nearbyGeneralBubbleStruct);
        C1003980c7l.LJIILL(nearbyBubbleStruct);
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.setUndertakeParams(nearbyBubbleStruct);
        }
        Object obj = C983070ba2.LIZ;
        if (nearbyGeneralBubbleStruct != null) {
            freqKeyArray = nearbyGeneralBubbleStruct.getFreqKeyArray();
        } else {
            freqKeyArray = null;
        }
        C983070ba2.LIZ(freqKeyArray);
        if (nearbyGeneralBubbleStruct != null) {
            exposeUploadType = nearbyGeneralBubbleStruct.getExposeUploadType();
        } else {
            exposeUploadType = 0;
        }
        NearbyGeneralBubbleManager.LJJI(appContext, nearbyGeneralBubbleStruct, exposeUploadType);
        NearbyByteSyncGeneralBubbleManager.LIZIZ(nearbyGeneralBubbleStruct);
        if (z && nearbyGeneralBubbleStruct != null) {
            C1002590c5W.LIZJ(pageType, "nearby_festival_bubble").storeLong("festival_bubble_last_show_time", System.currentTimeMillis() / 1000);
        }
        if (z2 && nearbyGeneralBubbleStruct != null) {
            C1002590c5W.LIZJ(pageType, "nearby_festival_bubble").storeLong("weekend_bubble_last_show_time", System.currentTimeMillis() / 1000);
        }
    }
}
