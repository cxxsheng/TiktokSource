package X;

import Y.AUListenerS202S0100000_17;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0STV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STV {
    public final TrackGroup LIZ;
    public final Function0<C0SSB> LIZIZ;
    public final Bitmap LIZJ;
    public final Bitmap LIZLLL;
    public final Rect LJ;
    public final int LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final int LJIILIIL;
    public final Paint LJIILJJIL;
    public final int LJIILL;
    public final Path LJIILLIIL;
    public final Paint LJIIZILJ;
    public HorizontallyState LJIJ;
    public final ValueAnimator LJIJI;
    public TrackStyle LJIJJ;
    public final RectF LJIJJLI;
    public final RectF LJIL;
    public HorizontallyState LJJ;
    public float LJJI;
    public float LJJIFFI;
    public float LJJII;
    public float LJJIII;
    public boolean LJJIIJ;
    public Pair<? extends NLETrackSlot, C0SSS> LJJIIJZLJL;
    public long LJJIIZ;
    public final TransmitHandler LJJIIZI;
    public float LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;

    public final C0SSB LIZIZ() {
        return this.LIZIZ.invoke();
    }

    public final float LIZJ(float f) {
        float f2 = this.LJIL.left;
        float f3 = C0SUB.LIZIZ;
        float clipMinDuration$davinci_editor_trackpanel_release = (f2 - f3) - (this.LIZ.getClipMinDuration$davinci_editor_trackpanel_release() * this.LIZ.getTimelineScale());
        if (f > clipMinDuration$davinci_editor_trackpanel_release) {
            f = clipMinDuration$davinci_editor_trackpanel_release;
        }
        float f4 = this.LJIL.left - f3;
        float f5 = f4 - f;
        float f6 = this.LJJI;
        if (f5 > f6) {
            f = f4 - f6;
        }
        float f7 = this.LJJII;
        if (f < f7) {
            return f7;
        }
        return f;
    }

    public final float LIZLLL(float f) {
        float f2 = this.LJIJJLI.right;
        float f3 = C0SUB.LIZIZ;
        float clipMinDuration$davinci_editor_trackpanel_release = f2 + f3 + (this.LIZ.getClipMinDuration$davinci_editor_trackpanel_release() * this.LIZ.getTimelineScale());
        if (f < clipMinDuration$davinci_editor_trackpanel_release) {
            f = clipMinDuration$davinci_editor_trackpanel_release;
        }
        float f4 = this.LJIJJLI.right;
        float f5 = f - (f4 + f3);
        float f6 = this.LJJIFFI;
        if (f5 > f6) {
            f = f6 + f4 + f3;
        }
        float f7 = this.LJJIII;
        if (f > f7) {
            return f7;
        }
        return f;
    }

    public final void LJIIIIZZ(boolean z) {
        if (z) {
            this.LJIJJ = TrackStyle.LINE;
        } else {
            Pair<? extends NLETrackSlot, C0SSS> pair = this.LJJIIJZLJL;
            if (pair != null) {
                LJII(null, pair.getSecond().LIZIZ);
                LJIIL(null);
                this.LJIJJ = TrackStyle.NONE;
            }
        }
        this.LIZ.invalidate();
    }

    public final void LJIIJJI(HorizontallyState horizontallyState) {
        NLETrackSlot first;
        C0SSB c0ssbLIZIZ;
        if (this.LJIJ == horizontallyState) {
            return;
        }
        this.LJIJ = horizontallyState;
        if (C726030STe.LIZ[horizontallyState.ordinal()] == 1) {
            this.LJIJI.cancel();
            Pair<? extends NLETrackSlot, C0SSS> pair = this.LJJIIJZLJL;
            if (pair != null && (first = pair.getFirst()) != null && (c0ssbLIZIZ = LIZIZ()) != null) {
                c0ssbLIZIZ.LJFF(first, HorizontallyState.NULL);
                return;
            }
            return;
        }
        C0SSB c0ssbLIZIZ2 = LIZIZ();
        if (c0ssbLIZIZ2 != null) {
            c0ssbLIZIZ2.LJ();
        }
        this.LJIJI.start();
    }

    public final void LJIIL(Pair<? extends NLETrackSlot, C0SSS> pair) {
        NLETrackSlot first;
        NLETrackSlot first2;
        C0STW c0stw;
        C0SSS second;
        C0STW c0stw2;
        C0SSS second2;
        C0STW c0stw3;
        C0SSS second3;
        C0STW c0stw4;
        C0SSS second4;
        C0SSS second5;
        C0SSS second6;
        C0STW c0stw5;
        if (Intrinsics.areEqual(this.LJJIIJZLJL, pair)) {
            Pair<? extends NLETrackSlot, C0SSS> pair2 = this.LJJIIJZLJL;
            if (pair2 != null && (second6 = pair2.getSecond()) != null && (c0stw5 = second6.LIZIZ) != null) {
                c0stw5.setItemSelected(true);
                return;
            }
            return;
        }
        Pair<? extends NLETrackSlot, C0SSS> pair3 = this.LJJIIJZLJL;
        C0STW c0stw6 = null;
        if (pair3 != null) {
            first = pair3.getFirst();
        } else {
            first = null;
        }
        if (pair != null) {
            first2 = pair.getFirst();
        } else {
            first2 = null;
        }
        if (Intrinsics.areEqual(first, first2)) {
            InterfaceC725990STa interfaceC725990STa = this.LIZ.I;
            if (interfaceC725990STa != null) {
                interfaceC725990STa.LJIIIZ(true, pair);
            }
        } else {
            TrackGroup trackGroup = this.LIZ;
            int i = TrackGroup.P;
            InterfaceC725990STa interfaceC725990STa2 = trackGroup.I;
            if (interfaceC725990STa2 != null) {
                interfaceC725990STa2.LJIIIZ(false, pair);
            }
        }
        Pair<? extends NLETrackSlot, C0SSS> pair4 = this.LJJIIJZLJL;
        if (pair4 != null && (second5 = pair4.getSecond()) != null) {
            c0stw = second5.LIZIZ;
        } else {
            c0stw = null;
        }
        if (pair != null && (second4 = pair.getSecond()) != null) {
            c0stw6 = second4.LIZIZ;
        }
        if (!Intrinsics.areEqual(c0stw, c0stw6)) {
            Pair<? extends NLETrackSlot, C0SSS> pair5 = this.LJJIIJZLJL;
            if (pair5 != null && (second3 = pair5.getSecond()) != null && (c0stw4 = second3.LIZIZ) != null) {
                c0stw4.setItemSelected(false);
            }
            if (pair != null && (second2 = pair.getSecond()) != null && (c0stw3 = second2.LIZIZ) != null) {
                c0stw3.setItemSelected(true);
            }
        } else if (pair != null && (second = pair.getSecond()) != null && (c0stw2 = second.LIZIZ) != null) {
            c0stw2.setItemSelected(true);
        }
        this.LJJIIJZLJL = pair;
    }

    public static void LJII(C0STW c0stw, C0STW c0stw2) {
        if (Intrinsics.areEqual(c0stw, c0stw2)) {
            if (c0stw != null) {
                c0stw.setDrawDivider(false);
            }
        } else {
            if (c0stw2 != null) {
                c0stw2.setDrawDivider(true);
            }
            if (c0stw == null) {
                return;
            }
            c0stw.setDrawDivider(false);
        }
    }

    public final void LJFF(float f, boolean z) {
        C0SSB c0ssbLIZIZ;
        Float fValueOf;
        float fLIZJ = LIZJ(f);
        float f2 = this.LJIL.left;
        float f3 = C0SUB.LIZIZ;
        if (fLIZJ != (f2 - f3) - this.LJJI && (c0ssbLIZIZ = LIZIZ()) != null) {
            int i = TrackGroup.P;
            if (c0ssbLIZIZ.LIZJ((long) ((fLIZJ - TrackGroup.R) / this.LIZ.getTimelineScale()), (long) (((this.LJIJJLI.right + f3) - TrackGroup.R) / this.LIZ.getTimelineScale())) != null && (fValueOf = Float.valueOf(r0.longValue() * this.LIZ.getTimelineScale())) != null) {
                float fFloatValue = this.LJIJJLI.right + f3 + fValueOf.floatValue();
                fLIZJ = LIZJ(fFloatValue);
                if (!Intrinsics.areEqual(fValueOf, 0.0f) && fFloatValue == fLIZJ) {
                    C726090STk.LIZJ(this.LIZ);
                }
            }
        }
        RectF rectF = this.LJIJJLI;
        float f4 = rectF.right + f3;
        rectF.left = (fLIZJ - C0SUB.LIZJ) - f3;
        rectF.right = fLIZJ - f3;
        LIZ(fLIZJ, f4, z);
    }

    public final void LJI(float f, boolean z) {
        C0SSB c0ssbLIZIZ;
        Float fValueOf;
        float fLIZLLL = LIZLLL(f);
        float f2 = this.LJJIFFI + this.LJIJJLI.right;
        float f3 = C0SUB.LIZIZ;
        if (fLIZLLL != f2 + f3 && (c0ssbLIZIZ = LIZIZ()) != null) {
            int i = TrackGroup.P;
            if (c0ssbLIZIZ.LIZJ((long) ((fLIZLLL - TrackGroup.R) / this.LIZ.getTimelineScale()), (long) (((this.LJIL.left - f3) - TrackGroup.R) / this.LIZ.getTimelineScale())) != null && (fValueOf = Float.valueOf(r0.longValue() * this.LIZ.getTimelineScale())) != null) {
                float fFloatValue = (this.LJIL.left - f3) + fValueOf.floatValue();
                fLIZLLL = LIZLLL(fFloatValue);
                if (!Intrinsics.areEqual(fValueOf, 0.0f) && MathKt__MathJVMKt.roundToInt(fFloatValue) == MathKt__MathJVMKt.roundToInt(fLIZLLL)) {
                    C726090STk.LIZJ(this.LIZ);
                }
            }
        }
        RectF rectF = this.LJIL;
        float f4 = rectF.left - f3;
        rectF.left = fLIZLLL + f3;
        rectF.right = C0SUB.LIZJ + fLIZLLL + f3;
        LIZ(fLIZLLL, f4, z);
    }

    public final void LJIIIZ(final C0STW tappedItem, Map<NLETrackSlot, C0SSS> trackParamsMap) {
        NLETrackSlot first;
        NLETrackSlot first2;
        InterfaceC725820SSj trackGroupActionListener;
        NLETrackSlot first3;
        NLETrackSlot first4;
        C0SSS second;
        Intrinsics.checkNotNullParameter(tappedItem, "tappedItem");
        Intrinsics.checkNotNullParameter(trackParamsMap, "trackParamsMap");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final LinkedHashMap linkedHashMap = (LinkedHashMap) trackParamsMap;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            first = null;
            c0stw = null;
            C0STW c0stw = null;
            first4 = null;
            first2 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            C0SSS c0sss = (C0SSS) entry.getValue();
            if (c0sss.LIZIZ == tappedItem) {
                Pair<? extends NLETrackSlot, C0SSS> pair = this.LJJIIJZLJL;
                if (pair != null && Intrinsics.areEqual(pair.getFirst(), key)) {
                    booleanRef.element = true;
                } else {
                    C0STW c0stw2 = c0sss.LIZIZ;
                    if (pair != null && (second = pair.getSecond()) != null) {
                        c0stw = second.LIZIZ;
                    }
                    LJII(c0stw2, c0stw);
                    LJIIL(new Pair<>(key, c0sss));
                }
            }
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJJIIZI, null);
        if (booleanRef.element) {
            if (this.LJJIJIIJIL && (trackGroupActionListener = this.LIZ.getTrackGroupActionListener()) != null) {
                Pair<? extends NLETrackSlot, C0SSS> pair2 = this.LJJIIJZLJL;
                if (pair2 != null) {
                    first3 = pair2.getFirst();
                } else {
                    first3 = null;
                }
                if (trackGroupActionListener.LJ(first3)) {
                    if (SystemClock.elapsedRealtime() - this.LJJIIZ <= 200) {
                        InterfaceC725820SSj trackGroupActionListener2 = this.LIZ.getTrackGroupActionListener();
                        if (trackGroupActionListener2 != null) {
                            Pair<? extends NLETrackSlot, C0SSS> pair3 = this.LJJIIJZLJL;
                            if (pair3 != null) {
                                first4 = pair3.getFirst();
                            }
                            trackGroupActionListener2.LJJJJZ(first4);
                            return;
                        }
                        return;
                    }
                    this.LJJIIZI.postDelayed(new Runnable(this) { // from class: X.0SSy
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C0STV b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            NLETrackSlot first5;
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            C0STV.LJIIJ(this.b, tappedItem, linkedHashMap, booleanRef2);
                            InterfaceC725820SSj trackGroupActionListener3 = this.b.LIZ.getTrackGroupActionListener();
                            if (trackGroupActionListener3 != null) {
                                Pair<? extends NLETrackSlot, C0SSS> pair4 = this.b.LJJIIJZLJL;
                                if (pair4 != null) {
                                    first5 = pair4.getFirst();
                                } else {
                                    first5 = null;
                                }
                                trackGroupActionListener3.LJFF(first5, this.b.LJIJJ, true);
                            }
                        }
                    }, 200L);
                    this.LJJIIZ = SystemClock.elapsedRealtime();
                    return;
                }
            }
            LJIIJ(this, tappedItem, linkedHashMap, booleanRef);
            InterfaceC725820SSj trackGroupActionListener3 = this.LIZ.getTrackGroupActionListener();
            if (trackGroupActionListener3 != null) {
                Pair<? extends NLETrackSlot, C0SSS> pair4 = this.LJJIIJZLJL;
                if (pair4 != null) {
                    first2 = pair4.getFirst();
                }
                trackGroupActionListener3.LJFF(first2, this.LJIJJ, true);
            }
            this.LJJIIZ = SystemClock.elapsedRealtime();
            return;
        }
        LJIIJ(this, tappedItem, linkedHashMap, booleanRef);
        InterfaceC725820SSj trackGroupActionListener4 = this.LIZ.getTrackGroupActionListener();
        if (trackGroupActionListener4 != null) {
            Pair<? extends NLETrackSlot, C0SSS> pair5 = this.LJJIIJZLJL;
            if (pair5 != null) {
                first = pair5.getFirst();
            }
            trackGroupActionListener4.LIZLLL(first, true);
        }
        this.LJJIIZ = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.util.Map<com.bytedance.ies.nle.editor_jni.NLETrackSlot, X.C0SSS> r21, kotlin.Pair<? extends com.bytedance.ies.nle.editor_jni.NLETrackSlot, X.C0SSS> r22) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0STV.LJIILIIL(java.util.Map, kotlin.Pair):void");
    }

    public final void LIZ(float f, float f2, boolean z) {
        boolean z2 = true;
        if (z && f == f2) {
            LJIIJJI(HorizontallyState.NULL);
            return;
        }
        int i = TrackGroup.P;
        int i2 = ((int) f2) - TrackGroup.R;
        int i3 = ((int) f) - TrackGroup.R;
        C0SSB c0ssbLIZIZ = LIZIZ();
        if (c0ssbLIZIZ != null && i3 != i2) {
            this.LJJIIJ = true;
            c0ssbLIZIZ.LIZIZ();
            if (z) {
                c0ssbLIZIZ.LJII(this.LIZ, i3 - i2, 0, false);
            }
        }
        if (this.LJIIJJI) {
            float f3 = this.LJIIIZ;
            float f4 = this.LJIILIIL - f3;
            float f5 = C726000STb.LJI;
            if (f4 > f5 && f3 > f5) {
                z2 = false;
            }
            this.LJIIJJI = z2;
        }
        int i4 = C726000STb.LIZ;
        this.LJJIJ = C726000STb.LIZ(this.LJIIIZ, this.LJIILIIL);
        HorizontallyState horizontallyState = HorizontallyState.NULL;
        float f6 = this.LJIILIIL;
        float f7 = this.LJIIIZ;
        float f8 = f6 - f7;
        float f9 = C726000STb.LJI;
        if (f8 <= f9 && (!this.LJIIJJI || f7 - this.LJIIIIZZ > 0.0f)) {
            horizontallyState = HorizontallyState.RIGHT;
        } else if (f7 <= f9 && (!this.LJIIJJI || f7 - this.LJIIIIZZ < 0.0f)) {
            horizontallyState = HorizontallyState.LEFT;
        }
        LJIIJJI(horizontallyState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0STV(Context context, TrackGroup trackGroup, Function0<? extends C0SSB> callbackFetcher) throws Resources.NotFoundException {
        int iIntValue;
        int iIntValue2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        Intrinsics.checkNotNullParameter(callbackFetcher, "callbackFetcher");
        this.LIZ = trackGroup;
        this.LIZIZ = callbackFetcher;
        Resources resources = context.getResources();
        Integer num = null;
        if (ThemeStore.LJIIJ().LIZLLL != null) {
            Integer num2 = ThemeStore.LJIIJ().LIZLLL;
            num2 = num2 == null ? null : num2;
            Intrinsics.checkNotNull(num2);
            iIntValue = num2.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f08104d;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, iIntValue);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.LIZJ = bitmapDecodeResource;
        Resources resources2 = context.getResources();
        if (ThemeStore.LJIIJ().LJ != null) {
            Integer num3 = ThemeStore.LJIIJ().LJ;
            num3 = num3 == null ? null : num3;
            Intrinsics.checkNotNull(num3);
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = R.drawable.__res_0x7f08104e;
        }
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(resources2, iIntValue2);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.LIZLLL = bitmapDecodeResource2;
        this.LJ = new Rect(0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        this.LJFF = ViewConfiguration.get(context).getScaledTouchSlop();
        this.LJIIL = true;
        this.LJIILIIL = C0SW1.LIZJ(context);
        Paint paint = new Paint();
        this.LJIILJJIL = paint;
        Integer num4 = ThemeStore.LJIIJ().LJIIJJI;
        if (num4 != null) {
            Intrinsics.checkNotNull(num4);
            Integer num5 = ThemeStore.LJIIJ().LJIIJJI;
            if (num5 != null) {
                Intrinsics.checkNotNull(num5);
                num = num5;
            }
            Intrinsics.checkNotNull(num);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, num.intValue());
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0624c3);
        }
        this.LJIILL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.LJIILLIIL = new Path();
        Paint paint2 = new Paint();
        float f = C0SUB.LIZ;
        paint2.setStrokeWidth(f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        this.LJIIZILJ = paint2;
        HorizontallyState horizontallyState = HorizontallyState.NULL;
        this.LJIJ = horizontallyState;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJIJI = valueAnimatorOfFloat;
        this.LJIJJ = TrackStyle.NONE;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 19));
        this.LJIJJLI = new RectF();
        this.LJIL = new RectF();
        this.LJJ = horizontallyState;
        int i = TrackGroup.P;
        this.LJJII = TrackGroup.R;
        this.LJJIII = 2.14748365E9f;
        this.LJJIIZ = -1L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TrackClipHelper_<init>_doubleClickHandler");
        this.LJJIIZI = transmitHandler;
        this.LJJIJ = 1.0f;
        this.LJJIJIIJI = true;
    }

    public static final void LJIIJ(C0STV c0stv, C0STW c0stw, Map map, Ref.BooleanRef booleanRef) {
        TrackStyle trackStyleLIZLLL;
        NLETrackSlot first;
        NLETrackSlot first2;
        if (booleanRef.element) {
            trackStyleLIZLLL = c0stw.LIZLLL(c0stv.LJIJJ);
        } else {
            trackStyleLIZLLL = c0stw.LIZLLL(TrackStyle.NONE);
        }
        if (trackStyleLIZLLL == TrackStyle.CLIP && !c0stv.LJJIJIIJI) {
            c0stv.LJIJJ = TrackStyle.LINE;
            Pair<? extends NLETrackSlot, C0SSS> pair = c0stv.LJJIIJZLJL;
            if (pair != null) {
                c0stv.LJIILIIL(map, pair);
            }
            Pair<? extends NLETrackSlot, C0SSS> pair2 = c0stv.LJJIIJZLJL;
            if (pair2 != null && (first2 = pair2.getFirst()) != null) {
                TrackGroup trackGroup = c0stv.LIZ;
                trackGroup.getClass();
                trackGroup.LJIIIZ(trackGroup.LJFF(first2));
            }
            c0stv.LIZ.invalidate();
            return;
        }
        if (trackStyleLIZLLL == TrackStyle.NONE) {
            c0stv.LJIIIIZZ(false);
            return;
        }
        c0stv.LJIJJ = trackStyleLIZLLL;
        Pair<? extends NLETrackSlot, C0SSS> pair3 = c0stv.LJJIIJZLJL;
        if (pair3 != null) {
            c0stv.LJIILIIL(map, pair3);
        }
        Pair<? extends NLETrackSlot, C0SSS> pair4 = c0stv.LJJIIJZLJL;
        if (pair4 != null && (first = pair4.getFirst()) != null) {
            TrackGroup trackGroup2 = c0stv.LIZ;
            trackGroup2.getClass();
            trackGroup2.LJIIIZ(trackGroup2.LJFF(first));
        }
        c0stv.LIZ.invalidate();
    }

    public final void LJ(NLETrackSlot nLETrackSlot, C0SUA c0sua, int i, boolean z) {
        long jLIZLLL;
        double dFloor;
        boolean z2;
        HorizontallyState horizontallyState = this.LJJ;
        HorizontallyState horizontallyState2 = HorizontallyState.LEFT;
        if (horizontallyState == horizontallyState2) {
            Math.ceil(this.LJIJJLI.right);
        } else {
            Math.floor(this.LJIL.left - 2);
        }
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLJIIIZ = NLESegmentImageSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLJIIIZ2 = NLESegmentInfoSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLJIIIZ3 = NLESegmentTextSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLIZJ = NLESegmentTextTemplate.LIZJ(nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLIZLLL = NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLIZ = NLESegmentFilter.LIZ(nLETrackSlot.LJJLIIIJILLIZJL());
        NLESegment nLESegmentLIZ2 = NLESegmentNewTextTemplate.LIZ(nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast != null) {
            nLESegmentLJIIIZ = nLESegmentVideoDynamicCast;
        } else if (nLESegmentAudioDynamicCast != null) {
            nLESegmentLJIIIZ = nLESegmentAudioDynamicCast;
        } else if (nLESegmentLJIIIZ == null) {
            if (nLESegmentLJIIIZ2 != null) {
                nLESegmentLJIIIZ = nLESegmentLJIIIZ2;
            } else if (nLESegmentLJIIIZ3 != null) {
                nLESegmentLJIIIZ = nLESegmentLJIIIZ3;
            } else if (nLESegmentLIZLLL != null) {
                nLESegmentLJIIIZ = nLESegmentLIZLLL;
            } else if (nLESegmentLIZJ != null) {
                nLESegmentLJIIIZ = nLESegmentLIZJ;
            } else if (nLESegmentLIZ != null) {
                nLESegmentLJIIIZ = nLESegmentLIZ;
            } else if (nLESegmentLIZ2 == null) {
                return;
            } else {
                nLESegmentLJIIIZ = nLESegmentLIZ2;
            }
        }
        if (this.LJJ == horizontallyState2) {
            jLIZLLL = nLETrackSlot.LJ() / 1000;
        } else {
            jLIZLLL = nLETrackSlot.LIZLLL() / 1000;
        }
        if (this.LJJIIJ) {
            if (nLESegmentVideoDynamicCast != null) {
                nLESegmentVideoDynamicCast.getTimeClipStart();
            } else if (nLESegmentAudioDynamicCast != null) {
                nLESegmentAudioDynamicCast.getTimeClipStart();
            }
            long j = 1000;
            long jLJIIJJI = nLETrackSlot.LJIIJJI() / j;
            long duration = nLETrackSlot.getDuration() / j;
            long jRound = Math.round(((this.LJIL.left - this.LJIJJLI.right) - (2 * C0SUB.LIZIZ)) / this.LIZ.getTimelineScale());
            long j2 = jRound - duration;
            int i2 = (int) j2;
            if (jRound != duration) {
                if (!(nLESegmentLJIIIZ instanceof NLESegmentInfoSticker) && !(nLESegmentLJIIIZ instanceof NLESegmentTextSticker) && !(nLESegmentLJIIIZ instanceof NLESegmentImageSticker)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if ((nLESegmentLJIIIZ instanceof NLESegmentSticker) && z2) {
                    NLESegmentSticker nLESegmentSticker = (NLESegmentSticker) nLESegmentLJIIIZ;
                    if (nLESegmentSticker.LIZIZ() != null) {
                        if (nLESegmentSticker.LIZIZ().LIZIZ() != null) {
                            nLESegmentSticker.LIZIZ().LJIIIZ((int) ((jRound / duration) * nLESegmentSticker.LIZIZ().LIZJ()));
                        }
                        if (nLESegmentSticker.LIZIZ().LJ() != null) {
                            nLESegmentSticker.LIZIZ().LJIIL((int) ((jRound / duration) * nLESegmentSticker.LIZIZ().LJFF()));
                        }
                    }
                }
                if (this.LJJ == horizontallyState2) {
                    long j3 = jLJIIJJI - j2;
                    if (nLESegmentVideoDynamicCast != null) {
                        C721520SBv.LIZ(nLESegmentVideoDynamicCast);
                    } else if (nLESegmentAudioDynamicCast != null) {
                        nLESegmentAudioDynamicCast.getAbsSpeed();
                    }
                    c0sua.LIZ(nLETrackSlot, -j2, j3, jRound, z, horizontallyState2);
                    jLIZLLL = (nLETrackSlot.LJ() / j) - j2;
                } else {
                    c0sua.LIZ(nLETrackSlot, 0L, jLJIIJJI, jRound, z, HorizontallyState.RIGHT);
                    jLIZLLL = (nLETrackSlot.LJ() / j) + jRound;
                }
            }
            if (z) {
                InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
                if (trackGroupActionListener != null) {
                    trackGroupActionListener.LIZJ(this.LJJ, nLETrackSlot, i2);
                }
            } else {
                return;
            }
        } else {
            if (!z) {
                return;
            }
            C0SSB c0ssbLIZIZ = LIZIZ();
            if (c0ssbLIZIZ != null) {
                int i3 = TrackGroup.P;
                int i4 = TrackGroup.P;
                c0ssbLIZIZ.LIZIZ();
            }
        }
        if (this.LJJ == horizontallyState2) {
            dFloor = Math.ceil(jLIZLLL * this.LIZ.getTimelineScale());
        } else {
            dFloor = Math.floor((jLIZLLL * this.LIZ.getTimelineScale()) - 1);
        }
        float f = (float) dFloor;
        C0SSB c0ssbLIZIZ2 = LIZIZ();
        if (c0ssbLIZIZ2 != null) {
            c0ssbLIZIZ2.LJLL(((int) f) - i);
        }
        this.LJJIIJ = false;
    }
}
