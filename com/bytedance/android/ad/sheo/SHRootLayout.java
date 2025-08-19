package com.bytedance.android.ad.sheo;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.SHRootLayout;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHRootLayout extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    public final Context context;
    public final SHEngine engine;
    public final LifecycleEventObserver lifecycleEventObserver;
    public final SHComponent<?> root;

    /* loaded from: classes52.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.SHRootLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ad.sheo.SHRootLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.ad.sheo.SHRootLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.ad.sheo.SHRootLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final int getSheoMeasureMode(int i) {
        if (i != Integer.MIN_VALUE) {
            return i != 1073741824 ? 0 : 1;
        }
        return 2;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = map.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return null;
            }
            map.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public boolean com_bytedance_android_ad_sheo_SHRootLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ad_sheo_SHRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Object obj = this.context;
        if ((obj instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.lifecycleEventObserver);
        }
        this.root.release();
    }

    public static boolean com_bytedance_android_ad_sheo_SHRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SHRootLayout sHRootLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(sHRootLayout.com_bytedance_android_ad_sheo_SHRootLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, sHRootLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.SHRootLayout", "com_bytedance_android_ad_sheo_SHRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int sheoMeasureMode = getSheoMeasureMode(View.MeasureSpec.getMode(i));
        int sheoMeasureMode2 = getSheoMeasureMode(View.MeasureSpec.getMode(i2));
        int width = this.root.getWidth();
        int height = this.root.getHeight();
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("容器尺寸： width: ");
        sb.append(size);
        sb.append(" height: ");
        sb.append(size2);
        sb.append(", widthMode: ");
        sb.append(sheoMeasureMode);
        sb.append(", heightMode: ");
        sb.append(sheoMeasureMode2);
        sHLogger.logD(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Sheo计算尺寸： width: ");
        sb2.append(width);
        sb2.append(" height: ");
        sb2.append(height);
        sHLogger.logD(StringBuilderCache.release(sb2));
        if (height == 0 && width == 0) {
            setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            sHLogger.alogI("SHRootLayout updateLayout");
            SHEngine sHEngine = this.engine;
            SHUtils sHUtils = SHUtils.INSTANCE;
            sHEngine.updateLayout(sHUtils.px2dp(this.context, size), sHUtils.px2dp(this.context, size2), 1, 1);
            return;
        }
        if (this.engine.getWidthMode$sheo_core_release() != 1 && size != 0) {
            setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
            if (size2 == height && size == width) {
                return;
            }
            sHLogger.alogI("SHRootLayout updateLayout");
            SHEngine sHEngine2 = this.engine;
            SHUtils sHUtils2 = SHUtils.INSTANCE;
            sHEngine2.updateLayout(sHUtils2.px2dp(this.context, size), sHUtils2.px2dp(this.context, height), sheoMeasureMode, sheoMeasureMode2);
            return;
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SHRootLayout(Context context, SHComponent<?> root, SHEngine engine) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this._$_findViewCache = new LinkedHashMap();
        this.context = context;
        this.root = root;
        this.engine = engine;
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: X.18m6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                SHRootLayout.lifecycleEventObserver$lambda$0(this.a, lifecycleOwner2, event);
            }
        };
        this.lifecycleEventObserver = lifecycleEventObserver;
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(lifecycleEventObserver);
        }
    }

    public static final void lifecycleEventObserver$lambda$0(SHRootLayout this$0, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this$0.root.onStop();
                        return;
                    }
                    return;
                }
                this$0.root.onStart();
                return;
            }
            this$0.root.onPause();
            return;
        }
        this$0.root.onResume();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        SHLogger.INSTANCE.logD("SHRootLayout onLayout");
        SHComponent<?> sHComponent = this.root;
        sHComponent.applyLayout(sHComponent);
    }
}
