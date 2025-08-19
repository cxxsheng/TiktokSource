package com.bytedance.android.format.live.rips.interaction.cleanscreen.audio;

import X.C0XNL;
import X.C776560URn;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes14.dex */
public final class VoiceWaveAnimView extends View {
    public final Paint a;
    public final List<C776560URn> b;
    public float c;
    public float d;
    public boolean e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;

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
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.au.VoiceWaveAnimView", "com_bytedance_android_format_live_rips_interaction_cleanscreen_audio_VoiceWaveAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVolume(float f) {
        if (this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSetVolume ");
            sb.append(f);
            ALogger.i("VoiceWaveView", StringBuilderCache.release(sb));
            this.c = Math.max(0.0f, Math.min(1.0f, f));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.d;
        float f2 = this.c;
        float f3 = f + ((f2 - f) * 0.3f);
        this.d = f3;
        int i = 0;
        if (f2 <= 0.01d && f3 <= 0.01d) {
            float height = getHeight() / 2.0f;
            float width = (getWidth() - ((this.h * 36) + (this.i * 35))) / 2.0f;
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                float f4 = i;
                float f5 = this.h;
                float f6 = width + (f4 * (this.i + f5));
                float f7 = this.f / 2;
                float f8 = height + f7;
                float f9 = this.j;
                canvas.drawRoundRect(f6, height - f7, f6 + f5, f8, f9, f9, this.a);
                i = i2;
            }
        } else {
            float fMin = Math.min(f3, 1.0f);
            float height2 = getHeight() / 2.0f;
            float width2 = (getWidth() - ((this.h * 36) + (this.i * 35))) / 2.0f;
            Iterator it2 = ((ArrayList) this.b).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C776560URn c776560URn = (C776560URn) next;
                float f10 = i;
                float fAbs = Math.abs(f10 - this.k) / this.k;
                float f11 = 1.0f - (fAbs * fAbs);
                float fNextFloat = Random.Default.nextFloat() * f11;
                float f12 = this.f;
                float f13 = this.g;
                float f14 = c776560URn.LIZ;
                float f15 = f14 + (((((((f13 - f12) * fMin) * fNextFloat) * ((f11 * 2.0f) + 1.0f)) + f12) - f14) * 0.2f);
                c776560URn.LIZ = f15;
                float fMax = Math.max(f12, Math.min(f15, f13));
                c776560URn.LIZ = fMax;
                float f16 = this.h;
                float f17 = (f10 * (this.i + f16)) + width2;
                float f18 = fMax / 2;
                float f19 = this.j;
                canvas.drawRoundRect(f17, height2 - f18, f17 + f16, height2 + f18, f19, f19, this.a);
                i = i3;
            }
        }
        ALogger.i("VoiceWaveView", "onDraw " + this.c + ' ' + this.d);
        postInvalidateDelayed(50L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceWaveAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        Paint paint = new Paint(1);
        this.a = paint;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.f = FormatUtil.LIZIZ(5, context);
        this.g = FormatUtil.LIZIZ(26, context);
        this.h = FormatUtil.LIZIZ(3, context);
        this.i = FormatUtil.LIZIZ(3, context);
        this.j = FormatUtil.LIZIZ(2, context);
        this.k = 17.5f;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.FILL);
        arrayList.clear();
        do {
            ((ArrayList) this.b).add(new C776560URn(this.f));
            i++;
        } while (i < 36);
    }
}
