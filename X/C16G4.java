package X;

import Y.ACListenerS29S0200000_16;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.poi.lynx.element.rateimage.RatePicturePreviewDataHelper;
import com.ss.android.ugc.aweme.poi.photodraweeview.videoline.PoiProgressLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16G4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16G4 extends FrameLayout implements IIndicatorView, JsEventSubscriber {
    public String a;
    public int b;
    public int c;
    public String d;
    public String e;
    public C790550Ut0 f;
    public Map<String, String> g;
    public String h;
    public final View i;
    public View j;
    public BulletContainerView k;
    public CustomizedUISeekBar l;

    /* renamed from: m, reason: collision with root package name */
    public PoiProgressLayout f4270m;
    public View n;
    public TextView o;
    public TextView p;
    public RemoteImageView q;
    public List<C207595165e> r;
    public final C20576615Wv s;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final String getLynxUrl() {
        return this.d;
    }

    public final C790550Ut0 getPerfMonitor() {
        return this.f;
    }

    public final int getPosition() {
        return this.c;
    }

    public final String getRateId() {
        return this.a;
    }

    public final String getRawData() {
        return this.e;
    }

    public final int getSize() {
        return this.b;
    }

    public final Map<String, String> getTrackParams() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventCenter.unregisterJsEventSubscriber("big_picture_lynx_ready", this);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    public final void setLynxUrl(String str) {
        this.d = str;
    }

    public final void setPerfMonitor(C790550Ut0 c790550Ut0) {
        this.f = c790550Ut0;
    }

    public final void setPosition(int i) {
        this.c = i;
    }

    public final void setRateId(String str) {
        this.a = str;
    }

    public final void setRawData(String str) {
        this.e = str;
    }

    public final void setSize(int i) {
        this.b = i;
    }

    public final void setTrackParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.g = map;
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) throws JSONException {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.i;
        if (view != null) {
            view.setVisibility(8);
        }
        LIZLLL("close");
        BulletContainerView bulletContainerView = this.k;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    public final String LIZIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual("big_picture_lynx_ready", jsEvent.getEventName())) {
            LIZLLL("show");
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        C790550Ut0 c790550Ut0;
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
        if (i != 0 || (c790550Ut0 = this.f) == null) {
            return;
        }
        c790550Ut0.LIZ("animation_start");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.lif36", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_LifeServiceCommentLynxIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16G4(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new LinkedHashMap();
        this.h = "picture";
        this.i = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d21a5, this);
        try {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.s = (C20576615Wv) ViewModelProviders.of((FragmentActivity) currentActivity).get(C20576615Wv.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.lif36", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ(boolean z) {
        CustomizedUISeekBar customizedUISeekBar = this.l;
        if (customizedUISeekBar != null) {
            if (z) {
                customizedUISeekBar.setThumb(customizedUISeekBar.getContext().getDrawable(R.drawable.__res_0x7f081382));
                ViewGroup.LayoutParams layoutParams = customizedUISeekBar.getLayoutParams();
                layoutParams.height = (int) UIUtils.dip2Px(customizedUISeekBar.getContext(), 18.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar, layoutParams);
            } else {
                customizedUISeekBar.setThumb(customizedUISeekBar.getContext().getDrawable(R.drawable.__res_0x7f081381));
                ViewGroup.LayoutParams layoutParams2 = customizedUISeekBar.getLayoutParams();
                layoutParams2.height = (int) UIUtils.dip2Px(customizedUISeekBar.getContext(), 25.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar, layoutParams2);
            }
            customizedUISeekBar.requestLayout();
        }
    }

    public final void LIZLLL(String str) throws JSONException {
        BulletContainerView bulletContainerView = this.k;
        if (bulletContainerView != null && bulletContainerView.isLoadSuccess()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_from", "native_rate_preview_picture");
            String str2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("rate_id", str2);
            jSONObject.put("action_type", str);
            jSONObject.put("content_type", this.h);
            jSONObject.put("index", this.c);
            EventCenter.enqueueEvent(new Event("poi_photo_detail_operation_rate", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        String str;
        BulletContainerView bulletContainerView;
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
        if (i != 0) {
            return;
        }
        C790550Ut0 c790550Ut0 = this.f;
        if (c790550Ut0 != null) {
            c790550Ut0.LIZ("animation_end");
        }
        C790550Ut0 c790550Ut02 = this.f;
        if (c790550Ut02 != null) {
            c790550Ut02.LIZIZ();
        }
        String str2 = this.d;
        if (str2 == null || str2.length() == 0 || (str = this.e) == null || str.length() == 0 || (bulletContainerView = this.k) == null) {
            return;
        }
        Uri uri = Uri.parse(this.d);
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        String bid = bulletContainerView.getBid();
        Intrinsics.checkNotNull(uri);
        BulletContext orCreateContext = companion.getOrCreateContext(bid, uri, null, false, null);
        ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = this.e;
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("raw_data", str3);
        bulletContainerView.loadUri(uri, null, orCreateContext, iCubeServiceCreateICubeServicebyMonsterPlugin.getContextProviderFactory(linkedHashMap), null);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.i;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) throws JSONException {
        C207595165e c207595165e;
        boolean z2;
        String str;
        C207595165e c207595165e2;
        List<String> list = RatePicturePreviewDataHelper.LIZ;
        List<C207595165e> list2 = this.r;
        if (list2 != null) {
            c207595165e = (C207595165e) CollectionsKt___CollectionsKt.getOrNull(list2, i);
        } else {
            c207595165e = null;
        }
        this.h = RatePicturePreviewDataHelper.LIZJ(c207595165e);
        List<C207595165e> list3 = this.r;
        if (list3 != null && (c207595165e2 = (C207595165e) CollectionsKt___CollectionsKt.getOrNull(list3, i)) != null && c207595165e2.LIZ == 0) {
            z2 = true;
            PoiProgressLayout poiProgressLayout = this.f4270m;
            if (poiProgressLayout != null) {
                poiProgressLayout.setVisibility(0);
            }
            RemoteImageView remoteImageView = this.q;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            CustomizedUISeekBar customizedUISeekBar = this.l;
            if (customizedUISeekBar != null) {
                customizedUISeekBar.setVisibility(8);
            }
        } else {
            z2 = false;
            RemoteImageView remoteImageView2 = this.q;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
        }
        PoiProgressLayout poiProgressLayout2 = this.f4270m;
        if (poiProgressLayout2 != null) {
            poiProgressLayout2.LIZJ(i, z2);
        }
        if (z) {
            LIZLLL("slide");
        }
        C16GB.LIZ(EventMapBuilder.newBuilder(), "show_poi_comment_content", this.g);
        C16GB.LIZ(EventMapBuilder.newBuilder(), "show_poi_comment_content_instant", this.g);
        if (z) {
            str = "slide_next";
        } else {
            str = "click_enlarge";
        }
        int i2 = i + 1;
        Map<String, String> map = this.g;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("content_type", this.h);
        eventMapBuilderNewBuilder.appendParam("pic_enlarge_method", str);
        eventMapBuilderNewBuilder.appendParam("pic_order", i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append('_');
        sb.append(i2);
        eventMapBuilderNewBuilder.appendParam("rate_pic_order", StringBuilderCache.release(sb));
        C16GB.LIZ(eventMapBuilderNewBuilder, "show_poi_comment_pic_large", map);
    }

    public static void LIZJ(final C16G4 c16g4, List photoList) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CustomizedUISeekBar customizedUISeekBar;
        PoiProgressLayout poiProgressLayout;
        BulletContainerView bulletContainerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        QArchLiveData<Boolean> qArchLiveData;
        MutableLiveData<C20576515Wu> mutableLiveData;
        RemoteImageView remoteImageView;
        C207595165e c207595165e;
        int i = 0;
        if (((ArrayList) photoList).size() == 1 && (c207595165e = (C207595165e) CollectionsKt___CollectionsKt.firstOrNull(photoList)) != null && c207595165e.LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        Intrinsics.checkNotNullParameter(photoList, "photoList");
        c16g4.r = photoList;
        View view = c16g4.i;
        RemoteImageView remoteImageView2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xz__res_0x7f0a9c9d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        c16g4.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(52)));
        }
        View view2 = c16g4.i;
        if (view2 != null) {
            customizedUISeekBar = (CustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4i8_res_0x7f0ac61b);
        } else {
            customizedUISeekBar = null;
        }
        c16g4.l = customizedUISeekBar;
        if (customizedUISeekBar != null) {
            customizedUISeekBar.setMax(10000);
        }
        View view3 = c16g4.i;
        if (view3 != null) {
            poiProgressLayout = (PoiProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4gf_res_0x7f0ac5ae);
        } else {
            poiProgressLayout = null;
        }
        c16g4.f4270m = poiProgressLayout;
        if (poiProgressLayout != null) {
            poiProgressLayout.LIZ(photoList);
        }
        View view4 = c16g4.i;
        if (view4 != null) {
            bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b_p_res_0x7f0a12b7);
        } else {
            bulletContainerView = null;
        }
        c16g4.k = bulletContainerView;
        View view5 = c16g4.i;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4i__res_0x7f0ac61e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        c16g4.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view6 = c16g4.i;
        if (view6 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fg3);
        } else {
            textView = null;
        }
        c16g4.o = textView;
        View view7 = c16g4.i;
        if (view7 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._03b_res_0x7f0ab017);
        } else {
            textView2 = null;
        }
        c16g4.p = textView2;
        View view8 = c16g4.i;
        if (view8 != null && (remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._4gu_res_0x7f0ac5bd)) != null) {
            remoteImageView.setActualImageResource(R.drawable.__res_0x7f08346a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS29S0200000_16(c16g4, remoteImageView, 57));
            remoteImageView2 = remoteImageView;
        }
        c16g4.q = remoteImageView2;
        C20576615Wv c20576615Wv = c16g4.s;
        if (c20576615Wv != null && (mutableLiveData = c20576615Wv.b) != null) {
            mutableLiveData.observeForever(new C510860Jtx(new ALambdaS926S0100000_42(c16g4, 404)));
        }
        C20576615Wv c20576615Wv2 = c16g4.s;
        if (c20576615Wv2 != null && (qArchLiveData = c20576615Wv2.d) != null) {
            qArchLiveData.observeForever(new C510860Jtx(new ALambdaS926S0100000_42(c16g4, 405)));
        }
        CustomizedUISeekBar customizedUISeekBar2 = c16g4.l;
        if (customizedUISeekBar2 != null) {
            customizedUISeekBar2.setOnSeekBarChangeListener(new AbstractC1681660tkn() { // from class: X.16G5
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.LIZ(false);
                    View view9 = this.a.n;
                    if (view9 != null) {
                        view9.setVisibility(0);
                    }
                    BulletContainerView bulletContainerView2 = this.a.k;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.setVisibility(8);
                    }
                    C16GB.LIZ(EventMapBuilder.newBuilder(), "drag_rate_item_progress_bar", this.a.getTrackParams());
                }

                @Override // X.AbstractC1681660tkn
                public final void LIZJ(SeekBar seekBar, boolean z3) {
                    this.a.LIZ(true);
                    View view9 = this.a.n;
                    if (view9 != null) {
                        view9.setVisibility(8);
                    }
                    BulletContainerView bulletContainerView2 = this.a.k;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.setVisibility(0);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i2, boolean z3) {
                    MutableLiveData<C20576515Wu> mutableLiveData2;
                    C20576515Wu value;
                    MutableLiveData<Integer> mutableLiveData3;
                    C20576615Wv c20576615Wv3 = this.a.s;
                    if (c20576615Wv3 != null && (mutableLiveData3 = c20576615Wv3.c) != null) {
                        mutableLiveData3.setValue(Integer.valueOf(i2));
                    }
                    C20576615Wv c20576615Wv4 = this.a.s;
                    if (c20576615Wv4 != null && (mutableLiveData2 = c20576615Wv4.b) != null && (value = mutableLiveData2.getValue()) != null) {
                        int i3 = (int) (value.LIZ * (i2 / 10000.0f));
                        TextView textView3 = this.a.o;
                        if (textView3 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            int i4 = i3 / 1000;
                            sb.append(this.a.LIZIZ(i4 / 60));
                            sb.append(':');
                            sb.append(this.a.LIZIZ(i4 % 60));
                            textView3.setText(StringBuilderCache.release(sb));
                        }
                    }
                }
            });
        }
        View view9 = c16g4.i;
        if (view9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.csb)) != null) {
            if (!z2) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i);
        }
        EventCenter.registerJsEventSubscriber("big_picture_lynx_ready", c16g4);
    }
}
