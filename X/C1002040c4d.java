package X;

import Y.ACListenerS34S1100000_23;
import Y.ACListenerS36S0200000_23;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantAction;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantState;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0c4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002040c4d extends FrameLayout {
    public final Context a;
    public final String b;
    public final NearbyPageType c;
    public final NearbyFeedStyle d;
    public final Pair<Integer, Integer> e;
    public final Pair<Integer, Integer> f;
    public final MutableLiveData<NearbyPendantState> g;
    public final Lazy h;
    public final Lazy i;
    public final MutableLiveData<NearbyPendantAction> j;
    public final SmartImageView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f2781m;
    public final C1002070c4g n;
    public AnimatorSet o;
    public AnimatorSet p;
    public NearbyPendantStruct q;
    public final C980810bWO r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f2782t;

    public final String getFeedMode() {
        return this.b;
    }

    public final NearbyPageType getPageType() {
        return this.c;
    }

    public final MutableLiveData<NearbyPendantAction> getPendantAction() {
        return this.j;
    }

    private final int getExpandPlaceholderResId() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final int getFoldPlaceholderResId() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final boolean LIZ() {
        if (this.g.getValue() == NearbyPendantState.CLOSED) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.g.getValue() != NearbyPendantState.SHOW_EXPAND && this.g.getValue() != NearbyPendantState.SHOW_FOLD) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{NearbyPendantView: {data: ");
        sb.append(GsonUtil.toJson(this.q));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL() {
        String widgetType;
        String reportParams;
        String trackParams;
        CrashlyticsWrapper.log("nearby pendant is impressed");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("impression_type", "expose");
        NearbyPendantStruct nearbyPendantStruct = this.q;
        if (nearbyPendantStruct != null) {
            widgetType = nearbyPendantStruct.getWidgetType();
        } else {
            widgetType = null;
        }
        jSONObject.put("object_type", widgetType);
        NearbyPendantStruct nearbyPendantStruct2 = this.q;
        if (nearbyPendantStruct2 != null) {
            reportParams = nearbyPendantStruct2.getReportParams();
        } else {
            reportParams = null;
        }
        jSONObject.put("object_index", reportParams);
        MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        MsgUploadManager.LIZ(msgUploadManager, context, 7, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null, 24);
        if (this.s) {
            this.r.LIZIZ("fresh_widget_show", this.c, this.q, this.b, null);
            this.s = false;
        }
        C978850bTE c978850bTE = new C978850bTE(this.c);
        NearbyPendantStruct nearbyPendantStruct3 = this.q;
        if (nearbyPendantStruct3 != null) {
            trackParams = nearbyPendantStruct3.getTrackParams();
        } else {
            trackParams = null;
        }
        c978850bTE.LIZ(0, "resource_entrance_show", trackParams, null);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.pen1.NearbyPendantView", "com_ss_android_ugc_aweme_bizmodule_common_pendant_NearbyPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(NearbyPendantStruct nearbyPendantStruct, boolean z) {
        List<String> urlListImpl;
        if (LIZ()) {
            return;
        }
        this.q = nearbyPendantStruct;
        if (z) {
            this.f2782t = true;
        }
        List<String> urlListImpl2 = null;
        if (nearbyPendantStruct != null) {
            if (LIZIZ() && this.f2782t) {
                LIZLLL();
                this.f2782t = false;
            }
            UrlStruct imgExpand = nearbyPendantStruct.getImgExpand();
            UrlStruct imgFold = nearbyPendantStruct.getImgFold();
            String jumpUrl = nearbyPendantStruct.getJumpUrl();
            this.k.setVisibility(0);
            if (imgExpand != null) {
                urlListImpl = imgExpand.getUrlListImpl();
            } else {
                urlListImpl = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlListImpl));
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into(this.k);
            ScaleType scaleType = ScaleType.FIT_XY;
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad.placeholder(getExpandPlaceholderResId());
            lightenImageRequestBuilderLoad.display(this.n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS34S1100000_23(this, jumpUrl, 0));
            if (imgFold != null) {
                urlListImpl2 = imgFold.getUrlListImpl();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(urlListImpl2));
            lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad2.into(this.l);
            lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad2.placeholder(getFoldPlaceholderResId());
            lightenImageRequestBuilderLoad2.display(this.n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS34S1100000_23(this, jumpUrl, 1));
            setVisibility(0);
            this.f2781m.setVisibility(0);
            if (!LIZIZ()) {
                this.j.setValue(NearbyPendantAction.SHOW);
                return;
            }
            return;
        }
        setVisibility(8);
        this.f2781m.setVisibility(8);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load("");
        lightenImageRequestBuilderLoad3.placeholder(R.color.transparent);
        lightenImageRequestBuilderLoad3.into(this.k);
        lightenImageRequestBuilderLoad3.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, null);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load("");
        lightenImageRequestBuilderLoad4.placeholder(R.color.transparent);
        lightenImageRequestBuilderLoad4.into(this.l);
        lightenImageRequestBuilderLoad4.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v62, types: [X.0c4g] */
    public C1002040c4d(Context mContext, String feedMode, NearbyPageType pageType, NearbyFeedStyle feedStyle) {
        super(mContext, null, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(feedMode, "feedMode");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        this.a = mContext;
        this.b = feedMode;
        this.c = pageType;
        this.d = feedStyle;
        Pair<Integer, Integer> pair = new Pair<>(76, 76);
        this.e = pair;
        Pair<Integer, Integer> pair2 = new Pair<>(26, 101);
        this.f = pair2;
        Pair pair3 = new Pair(15, 15);
        this.g = new MutableLiveData<>(NearbyPendantState.UNDEFINED);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 268));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 269));
        this.j = new MutableLiveData<>();
        SmartImageView smartImageView = new SmartImageView(mContext);
        addView(smartImageView);
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = C983060ba1.LIZIZ(pair.getFirst());
        layoutParams2.height = C983060ba1.LIZIZ(pair.getSecond());
        layoutParams2.gravity = 83;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = C983060ba1.LIZIZ(Integer.valueOf(pair2.getSecond().intValue() - pair.getSecond().intValue()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
        smartImageView.setVisibility(8);
        this.k = smartImageView;
        SmartImageView smartImageView2 = new SmartImageView(mContext);
        addView(smartImageView2);
        ViewGroup.LayoutParams layoutParams3 = smartImageView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.width = C983060ba1.LIZIZ(pair2.getFirst());
        layoutParams4.height = C983060ba1.LIZIZ(pair2.getSecond());
        smartImageView2.setTranslationX(-C983060ba1.LIZ(pair2.getFirst()));
        layoutParams4.gravity = 83;
        ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = C983060ba1.LIZIZ(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams4);
        smartImageView2.setVisibility(8);
        this.l = smartImageView2;
        ImageView imageView = new ImageView(mContext);
        addView(imageView);
        ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
        layoutParams6.width = C983060ba1.LIZIZ((Number) pair3.getFirst()) + C983060ba1.LIZIZ(10);
        layoutParams6.height = C983060ba1.LIZIZ((Number) pair3.getSecond()) + C983060ba1.LIZIZ(10);
        layoutParams6.gravity = 8388661;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams6);
        imageView.setPadding(C983060ba1.LIZIZ(5), C983060ba1.LIZIZ(5), C983060ba1.LIZIZ(5), C983060ba1.LIZIZ(5));
        imageView.setImageResource(R.drawable.__res_0x7f084a4e);
        imageView.setImportantForAccessibility(1);
        imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f1114c1));
        imageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS36S0200000_23(this, imageView, 6));
        this.f2781m = imageView;
        this.n = new ImageDisplayListener() { // from class: X.0c4g
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                if (this.LIZIZ.LIZIZ() && ViewExtensionsKt.isVisibile(this.LIZIZ.f2781m)) {
                    this.LIZIZ.f2781m.setVisibility(8);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                if (this.LIZIZ.LIZIZ() && !ViewExtensionsKt.isVisibile(this.LIZIZ.f2781m)) {
                    this.LIZIZ.f2781m.setVisibility(0);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (this.LIZIZ.LIZIZ() && !ViewExtensionsKt.isVisibile(this.LIZIZ.f2781m)) {
                    this.LIZIZ.f2781m.setVisibility(0);
                }
            }
        };
        this.r = new C980810bWO();
        this.s = true;
        this.f2782t = true;
    }
}
