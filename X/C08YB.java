package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08YB, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C08YB extends FrameLayout {
    public LiveGoodsShelvesResponse a;
    public C08YD b;

    public final C08YD getLiveLifeTopbarShowInfo() {
        return this.b;
    }

    public final void LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.a;
        if (liveGoodsShelvesResponse != null) {
            linkedHashMap.put("position_info_type", C2343111Gh0.LJIILJJIL(liveGoodsShelvesResponse));
            linkedHashMap.put("is_top_list_show", "0");
        }
        C2340411Gce.LIZ("live_life_bar_hotspot_click", linkedHashMap, true);
    }

    public final void setLiveLifeTopbarShowInfo(C08YD c08yd) {
        this.b = c08yd;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.top2.v.BaseLiveLocalLifeSingleStoreShelfTopBar", "com_bytedance_locallife_live_goodsshelves_topbar_view_BaseLiveLocalLifeSingleStoreShelfTopBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08YB(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = liveGoodsShelvesResponse;
    }
}
