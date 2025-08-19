package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2223108gc extends LinearLayout implements InterfaceC2223508gg {
    public final PoiStruct a;
    public final FeedParam b;
    public Map<Integer, View> c;
    public Aweme d;

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiFlippedRestaurantWidget", "com_ss_android_ugc_aweme_poi_ui_feed_PoiFlippedRestaurantWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2223508gg
    public void setupContent(Aweme aweme) throws Resources.NotFoundException {
        PoiStruct poiStruct;
        String subType;
        PoiItemExtStruct poiItemExtStruct;
        setVisibility(8);
        if ((aweme == null || (poiStruct = aweme.getPoiStruct()) == null) && (poiStruct = this.a) == null) {
            return;
        }
        this.d = aweme;
        setVisibility(0);
        FrescoHelper.LJIIJJI(poiStruct.coverItem, (RemoteImageView) LIZ(R.id.t26));
        ((TextView) LIZ(R.id.t63)).setText(poiStruct.poiName);
        LIZ(R.id.xkj).setVisibility(8);
        PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
        if (poiExtJsonStruct != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null) {
            subType = poiItemExtStruct.getSubType();
        } else {
            subType = null;
        }
        if (subType != null && subType.length() > 0) {
            LIZ(R.id.xkj).setVisibility(0);
            ((TextView) LIZ(R.id.xkj)).setText(subType);
        }
        LIZ(R.id.xkm).setVisibility(8);
        int poiCost = (int) poiStruct.getPoiCost();
        if (poiCost <= 0) {
            LIZ(R.id.xkm).setVisibility(8);
        } else {
            String string = getContext().getResources().getString(R.string.__res_0x7f1168f4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(poiCost)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ((TextView) LIZ(R.id.xkm)).setText(str);
            LIZ(R.id.xkm).setVisibility(0);
        }
        ((TextView) LIZ(R.id.tsb)).setText(poiStruct.getAddressStr());
        if (LIZ(R.id.pii).getVisibility() == 0) {
            ((PoiFlippedRestaurantBottomWidget) LIZ(R.id.pii)).setupContent(aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2223108gc(Context context, PoiStruct poiStruct, FeedParam feedParam) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.a = poiStruct;
        this.b = feedParam;
        this.c = new LinkedHashMap();
        boolean zIsWarmUpStyle = feedParam.getPoiFeedParam().isWarmUpStyle();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28f0, this);
        if (zIsWarmUpStyle) {
            ((ImageView) LIZ(R.id.t9v)).setImageResource(R.drawable.__res_0x7f081568);
            LIZ(R.id.t9v).getLayoutParams().width = (int) UIUtils.dip2Px(getContext(), 104.0f);
        } else {
            ((ImageView) LIZ(R.id.t9v)).setImageResource(R.drawable.__res_0x7f081567);
            LIZ(R.id.t9v).getLayoutParams().width = (int) UIUtils.dip2Px(getContext(), 64.0f);
        }
        requestLayout();
        View viewLIZ = LIZ(R.id.t3t);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS4S0300000_2(viewLIZ, context, this, 140));
        if (C14HE.LJIJ > 0) {
            LIZ(R.id.pii).setVisibility(8);
        } else {
            LIZ(R.id.pii).setVisibility(0);
            ((PoiFlippedRestaurantBottomWidget) LIZ(R.id.pii)).setFeedParam(feedParam);
        }
    }
}
