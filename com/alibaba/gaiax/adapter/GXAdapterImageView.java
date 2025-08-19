package com.alibaba.gaiax.adapter;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.render.view.basic.GXImageView;
import com.alibaba.gaiax.template.GXMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class GXAdapterImageView extends GXImageView {

    /* loaded from: classes14.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 2;
            iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            iArr[ImageView.ScaleType.CENTER.ordinal()] = 4;
        }
    }

    public void com_alibaba_gaiax_adapter_GXAdapterImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_alibaba_gaiax_adapter_GXAdapterImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_alibaba_gaiax_adapter_GXAdapterImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXImageView, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_adapter_GXAdapterImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ScaleType innerGetScaleType() {
        String mode;
        GXMode mode2 = getMode();
        String modeType = null;
        if (mode2 != null) {
            modeType = mode2.getModeType();
        }
        if (Intrinsics.areEqual(modeType, "crop")) {
            ImageView.ScaleType scaleType = getScaleType();
            if (scaleType != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[scaleType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                return ScaleType.CENTER;
                            }
                        } else {
                            return ScaleType.FIT_CENTER;
                        }
                    } else {
                        return ScaleType.FIT_XY;
                    }
                } else {
                    return ScaleType.CENTER_CROP;
                }
            }
            return ScaleType.FIT_XY;
        }
        GXMode mode3 = getMode();
        if (mode3 != null && (mode = mode3.getMode()) != null) {
            switch (mode.hashCode()) {
                case -1687059567:
                    if (mode.equals("top right")) {
                        return ScaleType.FIT_END;
                    }
                    break;
                case -1383228885:
                    if (mode.equals("bottom")) {
                        return ScaleType.FIT_END;
                    }
                    break;
                case -1364013995:
                    if (mode.equals("center")) {
                        return ScaleType.CENTER;
                    }
                    break;
                case -1362001767:
                    if (mode.equals("aspectFit")) {
                        return ScaleType.FIT_CENTER;
                    }
                    break;
                case -1024435214:
                    if (mode.equals("top left")) {
                        return ScaleType.FIT_START;
                    }
                    break;
                case -797304696:
                    if (mode.equals("scaleToFill")) {
                        return ScaleType.FIT_XY;
                    }
                    break;
                case -667379492:
                    if (mode.equals("bottom left")) {
                        return ScaleType.FIT_START;
                    }
                    break;
                case 115029:
                    if (mode.equals("top")) {
                        return ScaleType.FIT_START;
                    }
                    break;
                case 3317767:
                    if (mode.equals("left")) {
                        return ScaleType.FIT_START;
                    }
                    break;
                case 108511772:
                    if (mode.equals("right")) {
                        return ScaleType.FIT_END;
                    }
                    break;
                case 727618043:
                    if (mode.equals("aspectFill")) {
                        return ScaleType.CENTER_CROP;
                    }
                    break;
                case 791733223:
                    if (mode.equals("bottom right")) {
                        return ScaleType.FIT_END;
                    }
                    break;
            }
        }
        return ScaleType.FIT_XY;
    }

    public static void com_alibaba_gaiax_adapter_GXAdapterImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(GXAdapterImageView gXAdapterImageView) {
        gXAdapterImageView.com_alibaba_gaiax_adapter_GXAdapterImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(gXAdapterImageView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXAdapterImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_alibaba_gaiax_adapter_GXAdapterImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXAdapterImageView gXAdapterImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXAdapterImageView.com_alibaba_gaiax_adapter_GXAdapterImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXAdapterImageView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXImageView
    public void bindNetUri(JSONObject data, List<String> uriList, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        if (str != null) {
            bindRes(str);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(uriList));
        lightenImageRequestBuilderLoad.actualImageScaleType(innerGetScaleType());
        lightenImageRequestBuilderLoad.intoImageView(this);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: com.alibaba.gaiax.adapter.GXAdapterImageView.bindNetUri.4
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public void onStart(Uri uri, View view) {
                longRef.element = SystemClock.elapsedRealtime();
                super.onStart(uri, view);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                GXRegisterCenterApi.GXMonitor monitor = GXRegisterCenter.Companion.getInstance().getMonitor();
                if (monitor != null) {
                    monitor.onImageLoadSuccess(longRef.element, String.valueOf(uri));
                }
            }
        });
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXImageView
    public void bindNetUri(JSONObject data, String uri, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uri, "uri");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        if (str != null) {
            bindRes(str);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(uri);
        lightenImageRequestBuilderLoad.actualImageScaleType(innerGetScaleType());
        lightenImageRequestBuilderLoad.intoImageView(this);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: com.alibaba.gaiax.adapter.GXAdapterImageView.bindNetUri.2
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public void onFailed(Uri uri2, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public void onStart(Uri uri2, View view) {
                longRef.element = SystemClock.elapsedRealtime();
                super.onStart(uri2, view);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public void onComplete(Uri uri2, View view, ImageInfo imageInfo, Animatable animatable) {
                GXRegisterCenterApi.GXMonitor monitor = GXRegisterCenter.Companion.getInstance().getMonitor();
                if (monitor != null) {
                    monitor.onImageLoadSuccess(longRef.element, String.valueOf(uri2));
                }
            }
        });
    }
}
