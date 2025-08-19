package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677260tdh extends BulletHolderContainerView {
    public final C895803Vh A;
    public HybridCard x;
    public boolean y;
    public final C1677270tdi z;

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIILL() {
        super.LJIILL();
        this.x = null;
        if (getMAnnieCardContainer().getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getMAnnieCardContainer());
        }
        EventCenter.unregisterJsEventSubscriber("loadDataFail", this.A);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIIL() throws JSONException {
        if (this.x == null) {
            return;
        }
        for (JSONObject jSONObject : getEventList()) {
            HybridCard hybridCard = this.x;
            if (hybridCard != null && jSONObject != null) {
                jSONObject.put("containerID", hybridCard.containerId());
                hybridCard.sendJsEvent("notification", jSONObject);
            }
        }
        getEventList().clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tdi] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.03Vh] */
    public C1677260tdh(Context context) {
        super(context, null, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = new CommonLifecycle() { // from class: X.0tdi
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
                this.LIZ.getMAnnieCardContainer().addView(this.LIZ.x);
                C1677260tdh c1677260tdh = this.LIZ;
                c1677260tdh.y = true;
                c1677260tdh.LJIIL();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                String aid;
                super.onLoadFail(view, str, str2);
                C1677260tdh c1677260tdh = this.LIZ;
                Aweme mAweme = c1677260tdh.getMAweme();
                if (mAweme != null) {
                    aid = mAweme.getAid();
                } else {
                    aid = null;
                }
                c1677260tdh.LJIIJ(1, aid, str2);
            }
        };
        this.A = new JsEventSubscriber() { // from class: X.03Vh
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    EventBusWrapper.post(new C895903Vi("", new JSONObject(map)));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIILIIL(JSONObject jSONObject) throws JSONException {
        if (!this.y) {
            getEventList().add(jSONObject);
            return;
        }
        HybridCard hybridCard = this.x;
        if (hybridCard == null) {
            return;
        }
        jSONObject.put("containerID", hybridCard.containerId());
        hybridCard.sendJsEvent("notification", jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.anniecard.AnnieCardHolderContainerView", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_anniecard_AnnieCardHolderContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZJ(String str) {
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return;
        }
        C14O7 c14o7LLF = LiveOuterService.LLLLLLIL().LLF();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HybridCard hybridCardLIZIZ = c14o7LLF.LIZIZ(context, uri, this.z);
        this.x = hybridCardLIZIZ;
        if (hybridCardLIZIZ != null) {
            hybridCardLIZIZ.load(null, getInitData());
        }
        if (getMAnnieCardContainer().getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getMAnnieCardContainer());
        }
        EventCenter.registerJsEventSubscriber("loadDataFail", this.A);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZ(InterfaceC1659530tB6 feedContext, Aweme aweme, InterfaceC1653600t1X interfaceC1653600t1X, IBulletHolderProviderFactory iBulletHolderProviderFactory, VideoItemParams params, View view) {
        String aid;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZ(feedContext, aweme, interfaceC1653600t1X, iBulletHolderProviderFactory, params, null);
        this.y = false;
        if (!LiveOuterService.LLLLLLIL().LLF().LIZLLL()) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            LJIIJ(20, aid, "直播容器未初始化");
        }
    }
}
