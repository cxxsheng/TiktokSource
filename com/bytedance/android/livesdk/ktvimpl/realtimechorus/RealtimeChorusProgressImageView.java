package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C04FF;
import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.FrescoCustomCacheUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RealtimeChorusProgressImageView extends FrameLayout {
    public C04FF a;
    public TextView b;
    public HSImageView c;
    public Drawable d;
    public HSImageView e;

    public final void setTextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(text);
        }
    }

    public final void LIZ(IImageModel iImageModel) {
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView);
            FrescoCustomCacheUtilKt.showImage(hSImageView, iImageModel, this.d, ImageView.ScaleType.FIT_XY, 0, new ImageLoadListenerAdapter() { // from class: X.0QA4
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter, com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onImageInfo(ImageInfo imageInfo, boolean z) {
                    Bitmap underlyingBitmap;
                    if ((imageInfo instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableBitmap) imageInfo).getUnderlyingBitmap()) != null && !underlyingBitmap.isRecycled()) {
                        this.LIZ.d = new BitmapDrawable(C1621630sBy.LJIJI(), underlyingBitmap.copy(underlyingBitmap.getConfig(), true));
                    }
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.RealtimeChorusProgressImageView", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_RealtimeChorusProgressImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeChorusProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
