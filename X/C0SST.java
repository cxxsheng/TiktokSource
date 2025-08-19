package X;

import Y.AUListenerS202S0100000_17;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder;
import com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SST, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SST extends C0SSX {
    public final TrackPanel LJIIIIZZ;
    public final ArrayList<C0SS9> LJIIIZ;
    public final String LJIIJ;
    public final C0SSY LJIIJJI;
    public final C0SSV LJIIL;
    public final C0SSZ LJIILIIL;
    public final C0SSW LJIILJJIL;
    public final C725830SSk LJIILL;

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final boolean LJ() {
        return false;
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final boolean LJI() {
        return false;
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void LJII() {
        this.LJIIIIZZ.LJIJ();
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void LJIIL() {
        super.LJIIL();
        this.LJIIIIZZ.LJJIFFI();
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void onScrollChanged() {
        this.LJIIJJI.onScrollChanged();
        getClass();
        getClass();
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final int LIZJ(int i) {
        return LIZJ(i);
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void LJIIJJI(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LJIIJJI.getClass();
        getClass();
        getClass();
    }

    public final C0SSX LJIIZILJ(int i) {
        if (i >= 0) {
            Iterator<C0SS9> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                C0SS9 next = it.next();
                if (next.LIZ == i) {
                    int i2 = C712200Rpv.LIZ[next.LIZIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 == 5) {
                                        return this.LJIILJJIL;
                                    }
                                } else {
                                    return this.LJIILIIL;
                                }
                            } else {
                                return this.LJIIL;
                            }
                        } else {
                            return this.LJIILL;
                        }
                    } else {
                        return this.LJIIJJI;
                    }
                }
            }
        }
        return this.LJIIL;
    }

    public final void LJIJ(ArrayList<C0SS9> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJIIIZ.clear();
        this.LJIIIZ.addAll(list);
        if (this.LJ) {
            this.LJ = false;
            this.LIZ.setAdapter(this);
        }
        this.LJIIJJI.LJ = false;
        this.LJIIL.LJ = false;
        this.LJIILL.LJ = false;
        LJIILLIIL(this.LJIIIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.LJFF).entrySet()) {
            Object key = entry.getKey();
            C0SSS c0sss = (C0SSS) entry.getValue();
            Iterator<C0SS9> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                C0SS9 next = it.next();
                if (next.LIZ == c0sss.LIZ && next.LIZIZ == NLETrackType.VIDEO) {
                    linkedHashMap.put(key, c0sss);
                }
            }
        }
        C0SSY c0ssy = this.LJIIJJI;
        c0ssy.getClass();
        C0STM c0stm = c0ssy.LJIIJJI;
        c0stm.getClass();
        c0stm.d.clear();
        c0stm.d.putAll(linkedHashMap);
        TrackPanel.LJIJJ(c0ssy.LJIIIZ, false, null, 3);
    }

    @Override // X.InterfaceC725990STa
    public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(slot, "slot");
        return LJIIZILJ(i).LJIIIIZZ(parent, slot, i);
    }

    @Override // X.C0SSX
    public final void LJIILJJIL(C0STW holder, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(slot, "slot");
        LJIIZILJ(i).LJIILJJIL(holder, slot, i);
    }

    @Override // X.InterfaceC725990STa
    public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(side, "side");
        InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
        if (trackGroupActionListener != null) {
            trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0SSk] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0SSV] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0SSZ] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0SSW] */
    public C0SST(final AppCompatActivity activity, TrackPanel trackPanel, final TrackGroup trackGroup, final C0SSA container, final C0SSO playController, final C0SSM frameDelegate) {
        super(trackGroup, container, playController, frameDelegate);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trackPanel, "trackPanel");
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(playController, "playController");
        Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
        this.LJIIIIZZ = trackPanel;
        this.LJIIIZ = new ArrayList<>();
        this.LJIIJ = "MultiTrackAdapter";
        this.LJIIJJI = new C0SSY(activity, trackPanel, trackGroup, container, playController, frameDelegate);
        this.LJIIL = new C0SSX(activity, trackGroup, container, playController, frameDelegate) { // from class: X.0SSV
            @Override // X.InterfaceC725990STa
            public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
                Intrinsics.checkNotNullParameter(slot, "slot");
            }

            @Override // X.InterfaceC725990STa
            public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(slot, "slot");
                final Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new AbstractC726070STi<StickerItemView>(context) { // from class: X.0SSc
                    public final StickerItemView d;

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.d = new StickerItemView(context, null, 0);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(trackGroup, container, playController, frameDelegate);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(playController, "playController");
                Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
            }

            @Override // X.InterfaceC725990STa
            public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(side, "side");
                InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
                if (trackGroupActionListener != null) {
                    trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
                }
            }
        };
        this.LJIILIIL = new C0SSX(activity, trackGroup, container, playController, frameDelegate) { // from class: X.0SSZ
            @Override // X.InterfaceC725990STa
            public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
                Intrinsics.checkNotNullParameter(slot, "slot");
            }

            @Override // X.C0SSX, X.InterfaceC725990STa
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC725990STa
            public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(slot, "slot");
                final Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new AbstractC726070STi<C726110STm>(context) { // from class: X.0SSe
                    public final C726110STm d;

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.d = new C726110STm(context);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(trackGroup, container, playController, frameDelegate);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(playController, "playController");
                Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
            }

            @Override // X.InterfaceC725990STa
            public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(side, "side");
                InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
                if (trackGroupActionListener != null) {
                    trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
                }
            }
        };
        this.LJIILJJIL = new C0SSX(activity, trackGroup, container, playController, frameDelegate) { // from class: X.0SSW
            @Override // X.InterfaceC725990STa
            public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
                Intrinsics.checkNotNullParameter(slot, "slot");
            }

            @Override // X.C0SSX, X.InterfaceC725990STa
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC725990STa
            public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(slot, "slot");
                final Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new AbstractC726070STi<C726120STn>(context) { // from class: X.0SSd
                    public final C726120STn d;

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.d = new C726120STn(context);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(trackGroup, container, playController, frameDelegate);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(playController, "playController");
                Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
            }

            @Override // X.InterfaceC725990STa
            public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(side, "side");
                InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
                if (trackGroupActionListener != null) {
                    trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
                }
            }
        };
        this.LJIILL = new C0SSX(activity, trackGroup, container, playController, frameDelegate) { // from class: X.0SSk
            public final AppCompatActivity LJIIIIZZ;
            public final C0SSA LJIIIZ;

            @Override // X.InterfaceC725990STa
            public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
                Intrinsics.checkNotNullParameter(slot, "slot");
            }

            @Override // X.C0SSX, X.InterfaceC725990STa
            public final void LJIIJJI(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }

            @Override // X.C0SSX, X.InterfaceC725990STa
            public final int LIZJ(int i) {
                if (i <= -1) {
                    return super.LIZJ(i) + C0SSX.LJI;
                }
                return super.LIZJ(i);
            }

            @Override // X.C0SSX, X.InterfaceC725990STa
            public final void LJIIIZ(boolean z, Pair pair) {
                super.LJIIIZ(z, pair);
                if (!z) {
                    LJIILL(pair);
                }
            }

            @Override // X.InterfaceC725990STa
            public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(slot, "slot");
                return new AudioItemHolder(this.LJIIIIZZ, false, false);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                super(trackGroup, container, playController, frameDelegate);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
                Intrinsics.checkNotNullParameter(container, "scrollContainer");
                Intrinsics.checkNotNullParameter(playController, "playController");
                Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
                this.LJIIIIZZ = activity;
                this.LJIIIZ = container;
                Paint paint = new Paint();
                Paint paint2 = new Paint();
                Paint paint3 = new Paint();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                paint.setAntiAlias(true);
                paint.setColor(C725840SSl.LIZIZ);
                paint.setTextSize(AudioItemHolder.f14151m);
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66101010"));
                paint2.setAntiAlias(true);
                if (ThemeStore.LJIIJ().LJIILLIIL != null) {
                    Integer num = ThemeStore.LJIIJ().LJIILLIIL;
                    Integer num2 = num != null ? num : null;
                    Intrinsics.checkNotNull(num2);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, num2.intValue());
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = AudioItemHolder.p;
                }
                paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(C0SW1.LIZ(1.0f));
                paint3.setAntiAlias(true);
                paint3.setStrokeCap(Paint.Cap.ROUND);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setDuration(100L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(trackGroup, 18));
                new Rect();
                Intrinsics.checkNotNullExpressionValue(activity.getResources().getString(R.string.__res_0x7f117400), "getString(...)");
                new Path();
            }

            @Override // X.InterfaceC725990STa
            public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(side, "side");
                InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
                if (trackGroupActionListener != null) {
                    trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
                }
            }
        };
    }

    @Override // X.InterfaceC725990STa
    public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        String str = this.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMove from ");
        sb.append(i);
        sb.append(" to index ");
        sb.append(i2);
        sb.append("  offsetTime ");
        sb.append(j);
        sb.append(" currentTime ");
        sb.append(j2);
        sb.append(" \n ");
        sb.append(slot);
        C721270SAw.LIZIZ(str, StringBuilderCache.release(sb));
        C0SQD trackPanelActionListener = this.LJIIIIZZ.getTrackPanelActionListener();
        if (trackPanelActionListener != null) {
            long j4 = 1000;
            trackPanelActionListener.LIZLLL(i, i2, j * j4, j2 * j4, j4 * j3, slot, z);
        }
    }
}
