package X;

import android.content.Context;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x79, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810840x79 extends TextureView {
    public final Matrix a;
    public int b;
    public int c;
    public IGameTTLivePlayer.DisplayMode d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1810840x79(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Matrix();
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.liv16.v.LivePlayerTextureView", "com_minigame_merge_miniapp_component_nativeview_liveplayer_view_LivePlayerTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        IGameTTLivePlayer.Orientation displayOrientation;
        float size = View.MeasureSpec.getSize(i);
        float size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.b;
        if (i4 != 0 && (i3 = this.c) != 0) {
            this.a.reset();
            float f = i4;
            float f2 = 2;
            float f3 = i3;
            this.a.preTranslate((size - f) / f2, (size2 - f3) / f2);
            this.a.preScale(f / size, f3 / size2);
            IGameTTLivePlayer.DisplayMode displayMode = this.d;
            IGameTTLivePlayer.ObjectFit objectFit = null;
            if (displayMode != null) {
                displayOrientation = displayMode.getDisplayOrientation();
            } else {
                displayOrientation = null;
            }
            if (displayOrientation == IGameTTLivePlayer.Orientation.HORIZONTAL) {
                this.a.postRotate(90.0f, size / f2, size2 / f2);
                i3 = i4;
                i4 = i3;
            }
            float f4 = size / i4;
            float f5 = size2 / i3;
            IGameTTLivePlayer.DisplayMode displayMode2 = this.d;
            if (displayMode2 != null) {
                objectFit = displayMode2.getObjectFit();
            }
            if (objectFit == IGameTTLivePlayer.ObjectFit.FILLCROP) {
                float fMax = Math.max(f4, f5);
                this.a.postScale(fMax, fMax, size / f2, size2 / f2);
            } else {
                float fMin = Math.min(f4, f5);
                this.a.postScale(fMin, fMin, size / f2, size2 / f2);
            }
            setTransform(this.a);
            postInvalidate();
        }
        super.onMeasure(i, i2);
    }
}
