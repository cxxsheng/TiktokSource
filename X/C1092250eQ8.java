package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092250eQ8 extends FrameLayout implements InterfaceC1092660eQn {
    public final TextView a;
    public final CircleImageView b;
    public final View c;
    public OptionAction d;
    public boolean e;

    @Override // X.InterfaceC1092660eQn
    public void setBackgroundRes(int i) {
    }

    @Override // X.InterfaceC1092660eQn
    public void setCellOnPressBackgroundRes(int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("share_to_story_type", "live_room");
        linkedHashMap.put("enter_method", "live_room_outer_long_press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_to_diary", linkedHashMap, "com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.ShareLiveToDailyLayout", "com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.ShareLiveToDailyLayout", "onAttachedToWindow", "()V", "0");
    }

    @Override // X.InterfaceC1092660eQn
    public final void LIZ(AbstractC1083370eBo item) {
        Intrinsics.checkNotNullParameter(item, "item");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.ShareLiveToDailyLayout", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_ShareLiveToDailyLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092250eQ8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d08ad, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(this, 329));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.a = textView;
        if (textView != null) {
            textView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f118114));
        }
        this.b = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.button);
    }

    public final void LIZIZ(C1092500eQX item, Aweme aweme) {
        C1795006tl c1795006tl;
        CircleImageView circleImageView;
        TextView textView;
        Room roomLIZ;
        Room roomLIZ2;
        User owner;
        Intrinsics.checkNotNullParameter(item, "item");
        this.d = item.a;
        boolean z = true;
        if (aweme == null || (((roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || (owner = roomLIZ.getOwner()) == null || owner.getSecret() != 1) && ((roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) == null || roomLIZ2.visibilityRange == 0))) {
            z = false;
        }
        this.e = z;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (c1795006tl = (C1795006tl) liveService.getLiveSettingValue("live_long_press_item_config", new C1795006tl())) != null) {
            String strLJI = c1795006tl.LJI();
            if (strLJI != null && (textView = this.a) != null) {
                textView.setText(strLJI);
            }
            String strLJFF = c1795006tl.LJFF();
            if (strLJFF != null && (circleImageView = this.b) != null) {
                FrescoHelper.bindImage((RemoteImageView) circleImageView, strLJFF);
            }
        }
        if (this.e) {
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setAlpha(0.5f);
            }
            CircleImageView circleImageView2 = this.b;
            if (circleImageView2 != null) {
                circleImageView2.setAlpha(0.5f);
            }
            View view = this.c;
            if (view != null) {
                view.setAlpha(0.5f);
            }
        }
    }
}
