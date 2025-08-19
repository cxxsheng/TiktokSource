package X;

import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146620fpp implements InterfaceC1653600t1X {
    public static boolean a;
    public static long b;
    public static long c;
    public static boolean d;

    @Override // X.InterfaceC1653600t1X
    public final void unBind() {
    }

    public static void LJIIJ() {
        long jCurrentTimeMillis = 0;
        if (c != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - c;
        }
        String strLIZ = FeedTaskGuideCardManager.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1146630fpq.LJ(jCurrentTimeMillis, strLIZ);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZLLL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a = true;
        c = System.currentTimeMillis();
        String str = FeedTaskGuideCardManager.LIZ;
        if (FeedTaskGuideCardManager.LJIILL) {
            FeedTaskGuideCardManager.LJIIL = true;
        }
        d = true;
        ALog.i("FeedTaskGuideCardBulletHolderCallback", "on ViewHolderSelected is called");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZIZ(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("FeedTaskGuideCardBulletHolderCallback", "onViewHolderUnSelected is called, send disappear event");
        a = false;
        d = false;
        FeedTaskGuideCardManager.LJIIL = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("card_key", FeedTaskGuideCardManager.LIZ());
        EventCenter.enqueueEvent(new Event("lite_luckycat_new_task_card_disappear", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        LJIIJ();
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZJ(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("FeedTaskGuideCardBulletHolderCallback", "onPause is called, send disappear event");
        FeedTaskGuideCardManager.LJIIL = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("card_key", FeedTaskGuideCardManager.LIZ());
        EventCenter.enqueueEvent(new Event("lite_luckycat_new_task_card_disappear", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        LJIIJ();
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJFF(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
        if (iGoldBoosterService == null || !iGoldBoosterService.isTaskTabPageVisible()) {
            ALog.i("FeedTaskGuideCardBulletHolderCallback", "onResume is called, send appear event");
            if (FeedTaskGuideCardManager.LJIILL) {
                FeedTaskGuideCardManager.LJIIL = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_key", FeedTaskGuideCardManager.LIZ());
            EventCenter.enqueueEvent(new Event("lite_luckycat_new_task_card_appear", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        }
    }

    @Override // X.InterfaceC1653600t1X
    public void onJsBroadCastEvent(String str, JSONObject jSONObject) {
        C1146800fq7.onJsBroadCastEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        ALog.i("FeedTaskGuideCardBulletHolderCallback", "onBindParamsFinish is called");
        b = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(context, "context");
        FeedTaskGuideCardManager.LJII = false;
        FeedTaskGuideCardManager.LJIIIIZZ = false;
        C1146630fpq c1146630fpq = C1146630fpq.LIZ;
        String strLIZ = FeedTaskGuideCardManager.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        c1146630fpq.onFeedTaskCardShowStatusEvent(strLIZ, "notShow", "loadFail", 0, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail is called. errMsg = ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALog.e("FeedTaskGuideCardBulletHolderCallback", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) throws JSONException {
        IGoldBoosterService iGoldBoosterService;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        FeedTaskGuideCardManager.LJIIIIZZ = true;
        C1146630fpq.LIZIZ = System.currentTimeMillis() - b;
        if (a && FeedTaskGuideCardManager.LJIIJ != null && ((iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class)) == null || !iGoldBoosterService.isTaskTabPageVisible())) {
            FeedTaskGuideCardManager.LJII = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_key", FeedTaskGuideCardManager.LIZ());
            EventCenter.enqueueEvent(new Event("lite_luckycat_new_task_card_appear", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            ALog.i("FeedTaskGuideCardBulletHolderCallback", "onLoadSuccess is called, send appear event");
            String strLIZ = FeedTaskGuideCardManager.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            if (FeedTaskGuideCardManager.LJIILL) {
                i = 0;
            } else {
                i = FeedTaskGuideCardManager.LJIILJJIL;
            }
            C1146630fpq.LIZ.onFeedTaskCardShowStatusEvent(strLIZ, "showed", null, i, false);
        }
        ALog.i("FeedTaskGuideCardBulletHolderCallback", "onLoadSuccess is called.");
    }
}
