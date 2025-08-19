package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0tmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682840tmh extends RelativeLayout {
    public Map<Integer, View> a;
    public Aweme b;
    public Function0<Unit> c;
    public PoiFeedParam d;

    public final Function0<Unit> getClickFuc() {
        return this.c;
    }

    public final Aweme getMCurAweme() {
        return this.b;
    }

    public final PoiFeedParam getPoiFeedParam() {
        return this.d;
    }

    public final void LIZIZ() {
        String mTradeDouBottomBarTitle;
        UrlModel mTradeDouBottomBarIcon;
        C1002310c54.LIZJ("inner_store_bar_show", getMobDouDiscountParams());
        TextView textView = (TextView) LIZ(R.id._04b_res_0x7f0ab03f);
        PoiFeedParam poiFeedParam = this.d;
        String mTradeDouBottomBarText = null;
        if (poiFeedParam != null) {
            mTradeDouBottomBarTitle = poiFeedParam.getMTradeDouBottomBarTitle();
        } else {
            mTradeDouBottomBarTitle = null;
        }
        textView.setText(mTradeDouBottomBarTitle);
        TextView textView2 = (TextView) LIZ(R.id._03__res_0x7f0ab03d);
        PoiFeedParam poiFeedParam2 = this.d;
        if (poiFeedParam2 != null) {
            mTradeDouBottomBarText = poiFeedParam2.getMTradeDouBottomBarText();
        }
        textView2.setText(mTradeDouBottomBarText);
        PoiFeedParam poiFeedParam3 = this.d;
        if (poiFeedParam3 != null && (mTradeDouBottomBarIcon = poiFeedParam3.getMTradeDouBottomBarIcon()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(mTradeDouBottomBarIcon));
            lightenImageRequestBuilderLoad.callerId("BottomPoiTradeGoodsDouWidget");
            lightenImageRequestBuilderLoad.into((ISmartImageView) LIZ(R.id._04i_res_0x7f0ab046));
            lightenImageRequestBuilderLoad.display();
        }
    }

    private final Map<String, String> getMobDouDiscountParams() {
        String aid;
        String authorUid;
        Integer mTradeIsNameL3;
        String str;
        String code;
        Integer mTradeRelatedFoodTextId;
        String city;
        String str2;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "dou_discount_video_page");
        Aweme aweme = this.b;
        String awemeId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", authorUid);
        PoiFeedParam poiFeedParam = this.d;
        if (poiFeedParam != null) {
            mTradeIsNameL3 = poiFeedParam.getMTradeIsNameL3();
        } else {
            mTradeIsNameL3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_name_l3", mTradeIsNameL3);
        Aweme aweme3 = this.b;
        if (aweme3 != null && (poiStruct3 = aweme3.getPoiStruct()) != null) {
            str = poiStruct3.poiId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        Aweme aweme4 = this.b;
        if (aweme4 == null || (poiStruct2 = aweme4.getPoiStruct()) == null || (poiBackendType = poiStruct2.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", code);
        PoiFeedParam poiFeedParam2 = this.d;
        if (poiFeedParam2 != null) {
            mTradeRelatedFoodTextId = poiFeedParam2.getMTradeRelatedFoodTextId();
        } else {
            mTradeRelatedFoodTextId = null;
        }
        eventMapBuilderNewBuilder.appendParam("text_id", mTradeRelatedFoodTextId);
        Aweme aweme5 = this.b;
        if (aweme5 != null && (poiStruct = aweme5.getPoiStruct()) != null) {
            city = poiStruct.getCity();
        } else {
            city = null;
        }
        if (StringsKt__StringsJVMKt.equals(city, C1006140cBF.LIZJ(), true)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
        PoiFeedParam poiFeedParam3 = this.d;
        if (poiFeedParam3 != null) {
            awemeId = poiFeedParam3.getAwemeId();
        }
        eventMapBuilderNewBuilder.appendParam("outer_group_id", awemeId);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final void setClickFuc(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setMCurAweme(Aweme aweme) {
        this.b = aweme;
    }

    public final void setPoiFeedParam(PoiFeedParam poiFeedParam) {
        this.d = poiFeedParam;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.de.bot.BottomPoiTradeGoodsDouWidget", "com_ss_android_ugc_aweme_poi_detail_bottom_BottomPoiTradeGoodsDouWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1682840tmh(Context context, FeedParam feedParam) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = feedParam != null ? feedParam.getPoiFeedParam() : null;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28f3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 3369));
    }
}
