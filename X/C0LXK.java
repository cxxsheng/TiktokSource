package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.poi.ui.PoiPageService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXK extends FrameLayout implements InterfaceC2223508gg {
    public final FeedParam a;
    public Map<Integer, View> b;

    private final int getFeedLynxCardPosition() {
        if (this.a.getSceneType() == 13 || C14HE.LJIJ > 0) {
            return 1;
        }
        return 3;
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.b).get(Integer.valueOf(R.id.t6d));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t6d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(R.id.t6d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiLynxCardFeedWidget", "com_ss_android_ugc_aweme_poi_ui_feed_PoiLynxCardFeedWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2223508gg
    public void setupContent(Aweme aweme) {
        PoiBizStruct poiBizStruct;
        PoiLynxStruct poiLynxStruct;
        setVisibility(8);
        if (aweme != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiLynxStruct = poiBizStruct.getPoiLynxStruct()) != null && poiLynxStruct.getLynxUrl() != null) {
            setVisibility(0);
            LIZ(R.id.t6d).setVisibility(0);
            this.a.getPoiFeedParam().setFeedLynxCardPosition(getFeedLynxCardPosition());
            PoiPageService poiPageService = PoiPageService.LIZ;
            FeedParam feedParam = this.a;
            BulletContainerView bulletContainerView = (BulletContainerView) LIZ(R.id.t6d);
            poiPageService.getClass();
            PoiPageService.LJFF(aweme, feedParam, bulletContainerView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LXK(Context context, FeedParam feedParam) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.a = feedParam;
        this.b = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28ac, this);
    }
}
