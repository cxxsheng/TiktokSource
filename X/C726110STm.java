package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder;
import com.ss.ugc.android.editor.track.fuctiontrack.video.DividerPainter;
import defpackage.v2;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0STm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726110STm extends AbstractC726050STg implements CoroutineScope {
    public static final int v;
    public static final int w;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f2188m;
    public final DividerPainter n;
    public final C726160STr o;
    public final TextPaint p;
    public final Rect q;
    public final Rect r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final CoroutineDispatcher f2189t;
    public String u;

    @Override // X.InterfaceC726240STz
    public final boolean LIZIZ() {
        return this.h;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public int getBgColor() {
        return this.k;
    }

    @Override // X.AbstractC726050STg
    public int getBgRadius() {
        return this.l;
    }

    @Override // X.AbstractC726050STg
    public float getClipLength() {
        return this.i;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f2189t;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public boolean getDrawDivider() {
        return this.g;
    }

    public final String getText() {
        return this.u;
    }

    @Override // X.AbstractC726050STg
    public float getTimelineScale() {
        return this.j;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5E76EE");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECC66B");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#AB6D36");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C4425B");
        v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBAED8");
        w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9f76c6");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#6b7cca");
    }

    private final float getBaseLine() {
        return (getMeasuredHeight() / 2) + ((Math.abs(this.p.ascent()) - this.p.descent()) / 2) + C0SW1.LIZ(1.0f);
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setBgColor(int i) {
        this.k = i;
    }

    @Override // X.AbstractC726050STg
    public void setBgRadius(int i) {
        this.l = i;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setClipLength(float f) {
        this.i = f;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setItemSelected(boolean z) {
        this.h = z;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setTimelineScale(float f) {
        this.j = f;
    }

    @Override // X.AbstractC726050STg, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.h) {
            LIZJ(canvas);
        }
        getNleTrackSlot();
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setDrawDivider(boolean z) {
        if (this.g != z) {
            this.g = z;
            invalidate();
        }
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(value, this.u)) {
            this.u = value;
            invalidate();
        }
    }

    @Override // X.AbstractC726050STg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.videoEffect.EffectItemView", "com_ss_ugc_android_editor_track_fuctiontrack_videoEffect_EffectItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C726110STm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.j = C726000STb.LIZIZ();
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#51c7b1");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f2188m = paint;
        this.n = new DividerPainter(this);
        this.o = new C726160STr(this);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(C0SUO.LIZ);
        textPaint.setStrokeWidth(C0SW1.LIZ(1.0f));
        textPaint.setStyle(Paint.Style.FILL);
        this.p = textPaint;
        new Path();
        C0SW1.LIZ(2.0f);
        this.q = new Rect();
        this.r = new Rect();
        this.s = -1;
        this.f2189t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        this.u = "";
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setSegment(NLETrackSlot slot) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(slot, "slot");
        super.setSegment(slot);
        setNleTrackSlot(slot);
        setBgColor(w);
        NLESegment nLESegmentLJJLIIIJILLIZJL = slot.LJJLIIIJILLIZJL();
        NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentEffectLIZLLL != null) {
            String strLJI = nLESegmentEffectLIZLLL.getResource().LJI();
            Intrinsics.checkNotNullExpressionValue(strLJI, "getResourceName(...)");
            setText(strLJI);
            if (NLESegmentEffect.LIZLLL(nLESegmentLJJLIIIJILLIZJL) != null) {
                Integer num = ThemeStore.LJIIJ().LJIILL;
                Integer num2 = null;
                if (num != null) {
                    Intrinsics.checkNotNull(num);
                    Context context = getContext();
                    Integer num3 = ThemeStore.LJIIJ().LJIILL;
                    if (num3 != null) {
                        Intrinsics.checkNotNull(num3);
                        num2 = num3;
                    }
                    Intrinsics.checkNotNull(num2);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, num2.intValue());
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = v;
                }
                setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public final void LIZJ(Canvas canvas) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.getClipBounds(this.q);
        this.f2188m.setColor(getBgColor());
        canvas.drawRect(this.q, this.f2188m);
        int i = this.s;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C726160STr c726160STr = this.o;
                    String string = getResources().getString(R.string.__res_0x7f110595);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c726160STr.LIZ(getBgColor(), canvas, string);
                }
            } else {
                C726160STr c726160STr2 = this.o;
                String string2 = getResources().getString(R.string.__res_0x7f116733);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c726160STr2.LIZ(getBgColor(), canvas, string2);
            }
        } else {
            C726160STr c726160STr3 = this.o;
            String string3 = getResources().getString(R.string.__res_0x7f115665);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c726160STr3.LIZ(getBgColor(), canvas, string3);
        }
        TextPaint textPaint = this.p;
        int i2 = AudioItemHolder.j;
        textPaint.setTextSize(AudioItemHolder.o);
        this.p.setColor(-1);
        TextPaint textPaint2 = this.p;
        String str = this.u;
        textPaint2.getTextBounds(str, 0, str.length(), this.r);
        canvas.drawText(this.u, this.o.LJII + AudioItemHolder.n + AudioItemHolder.k, getBaseLine(), this.p);
        this.n.LIZ(canvas, this.q);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.p.setTextSize(C0SW1.LIZ(10.0f));
        int iLIZ = C0SW1.LIZ(8.0f);
        setPadding(iLIZ, 0, iLIZ, 0);
    }
}
