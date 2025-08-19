package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998550bz0 {
    public static final void LIZIZ(Bundle bundle, NearbyPageType pageType) {
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        String string;
        String bubbleId;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Activity mainActivity = ActivityStack.getMainActivity();
        NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(pageType);
        if (nearbyTabDotInfoLJIIIZ != null) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            if (nearbyGeneralBubble2 != null) {
                bubbleId = nearbyGeneralBubble2.getBubbleId();
            } else {
                bubbleId = null;
            }
            NearbyGeneralBubbleManager.LIZIZ(bubbleId);
            NearbyGeneralBubbleManager.LIZ(pageType, "under_take");
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        if (nearbyTabDotInfoLJIIIZ != null) {
            nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
        } else {
            nearbyGeneralBubble = null;
        }
        C1021840caZ.LIZJ(pageType, nearbyGeneralBubble, false, NearbyDotRemoveEvent.UNKNOWN.getValue());
        C1003980c7l.LJIILJJIL(pageType);
        if (mainActivity instanceof FragmentActivity) {
            C2401111IsM.LIZIZ.LJIILL((FragmentActivity) mainActivity).h.postValue(null);
        }
        if (bundle != null && (string = bundle.getString("restart_store_param")) != null) {
            C975690bO8.LIZ.getClass();
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C975690bO8.LIZIZ.put(next, jSONObject.get(next));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.man.nea81", "uapplevp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            if (newNearbyUndertakeManagerLIZ.isUndertakeState()) {
                newNearbyUndertakeManagerLIZ.leaveState();
            }
            newNearbyUndertakeManagerLIZ.setUndertakeParams(bundle);
            newNearbyUndertakeManagerLIZ.inState();
        }
    }

    public static final void LIZ(String key, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!jSONObject.has(key) && C1009520cGh.LIZ(str)) {
                jSONObject.put(key, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.int2.nea84", "seifnot1exi1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
