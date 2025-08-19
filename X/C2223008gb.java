package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiProductSimpleInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiRoomBookBottomWidget;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.08gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2223008gb extends LinearLayout implements InterfaceC2223508gg {
    public final FeedParam a;
    public Map<Integer, View> b;
    public Aweme c;
    public final PoiStruct d;

    public final FeedParam getFeedParam() {
        return this.a;
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiRoomBookWidget", "com_ss_android_ugc_aweme_poi_ui_feed_PoiRoomBookWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2223508gg
    public void setupContent(Aweme aweme) {
        PoiStruct poiStruct;
        Long longOrNull;
        String lowestPrice;
        Long longOrNull2;
        setVisibility(8);
        this.c = aweme;
        if ((aweme == null || (poiStruct = aweme.getPoiStruct()) == null) && (poiStruct = this.d) == null) {
            return;
        }
        setVisibility(0);
        FrescoHelper.LJIIJJI(poiStruct.coverItem, (RemoteImageView) LIZ(R.id.t26));
        ((TextView) LIZ(R.id.t63)).setText(poiStruct.poiName);
        LIZ(R.id.xkj).setVisibility(8);
        PoiProductSimpleInfo poiProductSimpleInfo = poiStruct.getPoiProductSimpleInfo();
        if (poiProductSimpleInfo != null && (lowestPrice = poiProductSimpleInfo.getLowestPrice()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(lowestPrice)) != null && longOrNull2.longValue() > 0) {
            long jLongValue = longOrNull2.longValue();
            LIZ(R.id.xkj).setVisibility(0);
            TextView textView = (TextView) LIZ(R.id.xkj);
            String string = getContext().getString(R.string.__res_0x7f111bc5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{C1HGI.LIZ(jLongValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        LIZ(R.id.xkm).setVisibility(8);
        String str2 = poiStruct.collectCount;
        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null && longOrNull.longValue() > 0) {
            long jLongValue2 = longOrNull.longValue();
            LIZ(R.id.xkm).setVisibility(0);
            TextView textView2 = (TextView) LIZ(R.id.xkm);
            String string2 = getContext().getString(R.string.__res_0x7f111bae);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str3 = String.format(string2, Arrays.copyOf(new Object[]{C1HGI.LIZ(jLongValue2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView2.setText(str3);
        }
        if (LIZ(R.id.pqn).getVisibility() == 0) {
            ((PoiRoomBookBottomWidget) LIZ(R.id.pqn)).setupContent(this.c);
        }
        ((TextView) LIZ(R.id.tsb)).setText(poiStruct.getAddressStr());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2223008gb(Context context, FeedParam feedParam) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.a = feedParam;
        this.b = new LinkedHashMap();
        this.d = feedParam.getPoiFeedParam().getFallbackPoiStruct();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28f1, this);
        View viewLIZ = LIZ(R.id.t3t);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(viewLIZ, 3430));
        if (C14HE.LJIJ > 0) {
            LIZ(R.id.pqn).setVisibility(8);
        } else {
            LIZ(R.id.pqn).setVisibility(0);
            ((PoiRoomBookBottomWidget) LIZ(R.id.pqn)).setFeedParam(feedParam);
        }
    }
}
