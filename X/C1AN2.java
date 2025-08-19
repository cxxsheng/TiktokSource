package X;

import Y.ARunnableS382S0100000_46;
import Y.ASListenerS32S0100000_46;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.AllowLvLongVideoThreshold;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.rtlview.RTLLinearLayout;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.AutoPollRecyclerView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.InterceptFrameLayout;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.SpeedyLinearLayoutManager;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AN2, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AN2 extends AbstractC2181831AKk implements View.OnTouchListener {
    public SpeedyLinearLayoutManager A;
    public float B;
    public int C;
    public final ASListenerS32S0100000_46 C1;
    public int D;
    public C1AMT E;
    public boolean F;
    public int G;
    public int H;
    public long H0;
    public float H1;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f4572J;
    public int K;
    public int L;
    public long L0;
    public float L1;
    public final int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f4573O;
    public int P;
    public boolean P0;
    public float P1;
    public int Q;
    public int R;
    public final int S;
    public long T;
    public long U;
    public long V;
    public boolean V0;
    public long W;
    public final DecelerateInterpolator b;
    public boolean b1;
    public View c;
    public View d;
    public View e;
    public View f;
    public ImageView g;
    public long g1;
    public C1365770lXI h;
    public C1365770lXI i;
    public RTLLinearLayout j;
    public AutoPollRecyclerView k;
    public AutoPollRecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public InterceptFrameLayout f4574m;
    public int n;
    public final float o;
    public long p;
    public Boolean p1;
    public long q;
    public FragmentActivity r;
    public VideoEditViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public CutMultiVideoViewModel f4575t;
    public boolean u;
    public float u1;
    public boolean v;
    public long v1;
    public C1AN3 w;
    public C1783040wOJ x;
    public final C1295840jiV x1;
    public C1783040wOJ y;
    public C1AN5 y1;
    public SpeedyLinearLayoutManager z;

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public abstract /* synthetic */ int getCurrentRotate();

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public abstract /* synthetic */ float getCurrentSpeed();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ int getEditState();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getLeftSeekingValue();

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public abstract /* synthetic */ long getMaxCutDuration();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getMultiPlayingPosition();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getMultiSeekTime();

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public abstract /* synthetic */ Pair<Long, Long> getPlayBoundary();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getPlayingPosition();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getRightSeekingValue();

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public abstract /* synthetic */ float getSelectedTime();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getSinglePlayingPosition();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ long getSingleSeekTime();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ Pair<Float, Float> getSlideX();

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setCanEdit(boolean z);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setCurrentRotate(int i);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setDefaultMode(boolean z);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setExtractFramesInRoughMode(boolean z);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setLoadThumbnailDirectly(boolean z);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setMaxVideoLength(long j);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setMinVideoLength(long j);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setMultiEditEnableForStickPointMode(boolean z);

    @Override // X.AbstractC2181831AKk
    public abstract /* synthetic */ void setUseCustomMaxVideoLengthDirectly(boolean z);

    @Override // X.AbstractC2181831AKk
    public View getEndSlide() {
        return this.h;
    }

    @Override // X.AbstractC2181831AKk
    public View getStartSlide() {
        return this.i;
    }

    public final void LJIIJ() {
        TimonTransmit.android_view_View_postDelayed(this, new ARunnableS382S0100000_46(this, 18), 100L);
    }

    public C1783040wOJ getFrameAdapter() {
        if (this.C == 1) {
            return this.x;
        }
        return this.y;
    }

    public SpeedyLinearLayoutManager getLayoutManager() {
        if (this.C == 1) {
            return this.z;
        }
        return this.A;
    }

    public AutoPollRecyclerView getRecyclerView() {
        if (this.C == 1) {
            return this.k;
        }
        return this.l;
    }

    private long getSelectedTimeV2() {
        return Math.round(((this.h.getStartX() - this.i.getStartX()) - C0RFP.LIZJ) * this.w.LIZ);
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIL() {
        int i;
        C1AMT c1amt = this.E;
        if (c1amt != null && (i = this.C) != 1) {
            float f = this.U;
            float f2 = c1amt.LIZLLL;
            c1amt.LIZ = (long) (f * f2);
            c1amt.LIZIZ = (long) (this.V * f2);
            if (i == 0) {
                this.s.il1(c1amt, this.D);
            }
        }
    }

    public final void LIZ() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        getRecyclerView().LJJ();
        if (this.C == 1) {
            long j = this.W;
            C1AN3 c1an3 = this.w;
            if (j != c1an3.LIZIZ) {
                c1an3.LIZIZ = j;
                long j2 = this.T;
                this.s.el1();
                c1an3.LIZJ(j2);
                this.x.LLLLIL(this.w.LIZ, 0.0f);
            }
        } else {
            long j3 = this.W;
            C1AN3 c1an32 = this.w;
            if (j3 != c1an32.LIZIZ) {
                c1an32.LIZIZ = j3;
                long jMin = Math.min(Math.min(j3, this.T), c1an32.LIZLLL);
                c1an32.LIZIZ = jMin;
                c1an32.LIZ = jMin / c1an32.LIZJ;
                this.y.LLLLIL(this.w.LIZ, this.E.LIZLLL);
            }
        }
        LJIILL();
        LJIILJJIL(this.h, (this.n - this.S) - C0RFP.LIZJ, false);
        LJIILJJIL(this.i, this.S, true);
    }

    public final void LJIIJJI() {
        int x;
        int i;
        View view = this.f;
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        float startX = this.h.getStartX() + (C0RFP.LIZJ / 2.0f);
        if (!this.v) {
            startX -= this.o;
        }
        View viewFindViewByPosition = getLayoutManager().findViewByPosition(getLayoutManager().getItemCount() - 1);
        if (viewFindViewByPosition != null) {
            x = (int) ((viewFindViewByPosition.getX() + viewFindViewByPosition.getWidth()) - startX);
        } else {
            x = (int) (this.n - startX);
        }
        if (x <= 0) {
            i = 0;
        } else {
            i = x + 1;
        }
        this.f.setX(startX);
        layoutParams.width = i;
        layoutParams.height = this.L;
        layoutParams.topMargin = this.f4573O;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
    }

    public final void LJIIL() {
        int x;
        View view = this.e;
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        float startX = this.i.getStartX() + (C0RFP.LIZJ / 2.0f);
        if (!this.v) {
            startX += this.o;
        }
        int i = 0;
        View viewFindViewByPosition = getLayoutManager().findViewByPosition(0);
        if (viewFindViewByPosition != null) {
            x = (int) (startX - viewFindViewByPosition.getX());
        } else {
            x = (int) startX;
        }
        if (x > 0) {
            i = x + 1;
        }
        this.e.setX(startX - i);
        layoutParams.width = i;
        layoutParams.height = this.L;
        layoutParams.topMargin = this.f4573O;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
    }

    public final void LJIILL() {
        if (this.W == 0 || (this.h.getStartX() - this.i.getStartX()) - C0RFP.LIZJ == this.B) {
            return;
        }
        float f = this.w.LIZ;
        int i = this.K;
        float f2 = f * i;
        if (this.C == 1) {
            kotlin.Pair pairLIZIZ = C1AN3.LIZIZ(this.U, i, f2, this.s.bl1());
            this.k.LJIJJLI(((Integer) pairLIZIZ.getFirst()).intValue(), -Math.round(((Float) pairLIZIZ.getSecond()).floatValue()));
        } else {
            long j = this.U;
            int i2 = (int) (j / f2);
            this.l.LJIJJLI(i2, -Math.round(((j - (i2 * f2)) / f2) * i));
        }
        LJIIJ();
    }

    public final void LIZLLL() throws Resources.NotFoundException {
        this.e = new View(this.r);
        this.f = new View(this.r);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.r.getResources(), R.color.__res_0x7f06176a);
        this.e.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        this.f.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, this.L);
        layoutParams.topMargin = this.f4573O;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        float startX = this.h.getStartX();
        int i = (int) (startX + (r5 / 2));
        int i2 = ((int) ((this.T - this.V) / this.w.LIZ)) - (C0RFP.LIZJ / 2);
        int i3 = this.n;
        if (i2 > i3 - i) {
            i2 = i3 - i;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2 + 2, this.L);
        layoutParams2.topMargin = this.f4573O;
        this.f.setX(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams2);
        addView(this.e);
        addView(this.f);
    }

    public final void LJFF() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        if (this.p1.booleanValue()) {
            long j = this.v1;
            if (j < 0) {
                long j2 = this.U + j;
                this.U = j2;
                if (j2 <= 0) {
                    this.U = 0L;
                }
                this.V = this.U + this.g1;
            } else {
                long j3 = this.V + j;
                this.V = j3;
                long j4 = this.T;
                if (j3 >= j4) {
                    this.V = j4;
                }
                this.U = this.V - this.g1;
            }
            this.s.l.setValue(null);
            return;
        }
        getRecyclerView().LJJ();
        if (this.C == 1) {
            long j5 = this.W;
            C1AN3 c1an3 = this.w;
            if (j5 != c1an3.LIZIZ) {
                c1an3.LIZIZ = j5;
                long j6 = this.T;
                this.s.el1();
                c1an3.LIZJ(j6);
                this.x.LLLLIL(this.w.LIZ, 0.0f);
            }
        } else {
            long j7 = this.W;
            C1AN3 c1an32 = this.w;
            if (j7 != c1an32.LIZIZ) {
                c1an32.LIZIZ = j7;
                long jMin = Math.min(Math.min(j7, this.T), c1an32.LIZLLL);
                c1an32.LIZIZ = jMin;
                c1an32.LIZ = jMin / c1an32.LIZJ;
                this.y.LLLLIL(this.w.LIZ, this.E.LIZLLL);
            }
        }
        LJIILL();
        LJIILJJIL(this.h, (this.n - this.S) - C0RFP.LIZJ, false);
        LJIILJJIL(this.i, this.S, true);
    }

    public final void LJIIZILJ() {
        if (this.W == 0) {
            return;
        }
        float f = this.w.LIZ;
        int i = this.K;
        float f2 = i;
        float f3 = f * f2;
        if (this.C == 1) {
            kotlin.Pair pairLIZIZ = C1AN3.LIZIZ(this.U, i, f3, this.s.bl1());
            this.k.LJIJJLI(((Integer) pairLIZIZ.getFirst()).intValue(), -Math.round(((Float) pairLIZIZ.getSecond()).floatValue()));
        } else {
            float f4 = this.U;
            int i2 = (int) (f4 / f3);
            this.l.LJIJJLI(i2, -Math.round(((f4 - (i2 * f3)) / f3) * f2));
        }
        if (this.p1.booleanValue() && this.C == 0 && this.g1 < 1000) {
            VideoSegment videoSegment = this.s.bl1().get(this.D);
            if (this.U > videoSegment.c - this.W) {
                float f5 = (r4 - r2) / this.w.LIZ;
                C1365770lXI c1365770lXI = this.i;
                c1365770lXI.setStartX(c1365770lXI.getStartX() + f5);
                C1365770lXI c1365770lXI2 = this.h;
                c1365770lXI2.setStartX(c1365770lXI2.getStartX() + f5);
                LJIILIIL((int) this.i.getStartX(), (int) this.h.getStartX());
            }
        }
        LJIIJ();
    }

    public void LIZJ() {
        VideoEditViewModel videoEditViewModel;
        this.D = 0;
        View viewInflate = View.inflate(this.r, R.layout.__res_0x7f0d4433, this);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fgv);
        this.j = (RTLLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fgw);
        this.k = (AutoPollRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jj8);
        this.l = (AutoPollRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ye4);
        this.f4574m = (InterceptFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vqf);
        VideoSegment videoSegment = this.s.bl1().get(this.D);
        if (this.C != 1) {
            VideoSegment videoSegment2 = this.s.bl1().get(0);
            this.E = new C1AMT(videoSegment2);
            this.T = (long) (videoSegment2.c / videoSegment2.LJII());
        } else {
            this.T = C1AN3.LIZ(this.s.el1(), this.s.bl1());
        }
        this.W = LIZIZ(this.T, true);
        float f = this.B;
        C1AN3 c1an3 = new C1AN3(f);
        this.w = c1an3;
        c1an3.LIZLLL = this.q;
        long j = this.W;
        c1an3.LIZIZ = j;
        this.U = 0L;
        this.V = j + 0;
        this.s.gl1(f);
        if (this.C == 1) {
            C1AN3 c1an32 = this.w;
            long j2 = this.T;
            this.s.el1();
            c1an32.LIZJ(j2);
        } else {
            this.w.LIZLLL(videoSegment.LJII(), videoSegment.c);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l.getLayoutParams();
        layoutParams.topMargin = this.f4573O;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, layoutParams);
        AutoPollRecyclerView autoPollRecyclerView = this.l;
        int i = this.S;
        int i2 = C0RFP.LIZJ;
        int i3 = i + i2;
        autoPollRecyclerView.setPadding(i3, 0, i3, 0);
        C1783040wOJ c1783040wOJ = new C1783040wOJ(this.r, new int[]{this.K, this.L}, this.w.LIZ, this.x1, 0);
        this.y = c1783040wOJ;
        c1783040wOJ.b.a = this.P0;
        this.l.setAdapter(c1783040wOJ);
        SpeedyLinearLayoutManager speedyLinearLayoutManager = new SpeedyLinearLayoutManager(this.r);
        this.A = speedyLinearLayoutManager;
        this.l.setLayoutManager(speedyLinearLayoutManager);
        this.l.addOnScrollListener(this.C1);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.k.getLayoutParams();
        layoutParams2.topMargin = this.f4573O;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams2);
        AutoPollRecyclerView autoPollRecyclerView2 = this.k;
        int i4 = this.S + i2;
        autoPollRecyclerView2.setPadding(i4, 0, i4, 0);
        C1783040wOJ c1783040wOJ2 = new C1783040wOJ(this.r, new int[]{this.K, this.L}, this.w.LIZ, this.x1, 1);
        this.x = c1783040wOJ2;
        c1783040wOJ2.b.a = this.P0;
        this.k.setAdapter(c1783040wOJ2);
        SpeedyLinearLayoutManager speedyLinearLayoutManager2 = new SpeedyLinearLayoutManager(this.r);
        this.z = speedyLinearLayoutManager2;
        this.k.setLayoutManager(speedyLinearLayoutManager2);
        this.k.addOnScrollListener(this.C1);
        if (this.C == 0) {
            this.l.setVisibility(0);
            this.k.setVisibility(8);
        } else {
            this.l.setVisibility(8);
            this.k.setVisibility(0);
        }
        if (this.F && (videoEditViewModel = this.s) != null) {
            if (this.C == 0) {
                C1783040wOJ c1783040wOJ3 = this.y;
                if (c1783040wOJ3 != null) {
                    c1783040wOJ3.setData(videoEditViewModel.bl1());
                }
            } else {
                C1783040wOJ c1783040wOJ4 = this.x;
                if (c1783040wOJ4 != null) {
                    c1783040wOJ4.setData(videoEditViewModel.bl1());
                }
            }
        }
        LJ();
        LIZLLL();
        this.i.bringToFront();
        this.h.bringToFront();
        this.j.bringToFront();
    }

    public final void LJ() {
        C1365770lXI c1365770lXI = new C1365770lXI(this.r);
        this.i = c1365770lXI;
        c1365770lXI.setScaleType(ImageView.ScaleType.FIT_XY);
        C1365770lXI c1365770lXI2 = this.i;
        int i = C0RFP.LIZJ;
        int i2 = i / 2;
        c1365770lXI2.setPadding(i2, 0, 0, 0);
        this.i.setImageResource(R.drawable.__res_0x7f08744b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, this.N);
        layoutParams.topMargin = this.P;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, this);
        this.i.setTag("startSlide");
        this.i.setStartX(this.S);
        addView(this.i);
        C1365770lXI c1365770lXI3 = new C1365770lXI(this.r);
        this.h = c1365770lXI3;
        c1365770lXI3.setScaleType(ImageView.ScaleType.FIT_XY);
        this.h.setPadding(0, 0, i2, 0);
        this.h.setImageResource(R.drawable.__res_0x7f08744a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, this.N);
        layoutParams2.topMargin = this.P;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.h, this);
        this.h.setTag("endSlide");
        this.h.setStartX((this.n - this.S) - i);
        addView(this.h);
        this.c = new View(this.r);
        this.d = new View(this.r);
        setBorderColor(R.color.__res_0x7f0624b0);
        addView(this.c);
        addView(this.d);
        LJIILIIL((int) this.i.getStartX(), (int) this.h.getStartX());
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams3.leftMargin = this.S + i;
        layoutParams3.height = this.H;
        layoutParams3.topMargin = this.f4572J;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams3);
        this.j.setTag("curPoint");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
        layoutParams4.width = this.G;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams4);
        this.g.setImageDrawable(C674970QSu.LIZIZ(0, -1, 1, this.G / 2));
    }

    public void setSelfAdaptiontoastAnimListener(C1AN5 c1an5) {
        this.y1 = c1an5;
    }

    public void setFocusOnMode(boolean z) {
        this.s.r.setValue(Boolean.valueOf(z));
    }

    public final void LJIILLIIL(float f) {
        float f2 = this.L1;
        if (f2 == 0.0f) {
            this.L1 = f;
        } else {
            if (Math.abs(f2 - f) <= 3.0f) {
                return;
            }
            this.L1 = f;
            this.s.k.setValue(null);
        }
    }

    public void setBorderColor(int i) {
        this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.r.getResources(), i));
        this.d.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.r.getResources(), i));
    }

    public final void LJIIIIZZ(float f) throws Resources.NotFoundException {
        if (this.W < this.p) {
            LJIJI(false);
            long j = this.p;
            this.W = j;
            this.V = this.U + j;
        } else {
            LJIJ(f, false);
        }
        LJJIL();
        if (this.R == 2) {
            this.s.e.setValue(null);
        }
    }

    public final void LJIIIZ(float f) throws Resources.NotFoundException {
        if (this.W < this.p) {
            LJIJI(false);
            long j = this.p;
            this.W = j;
            this.U = this.V - j;
        } else {
            LJIJ(f, true);
        }
        LJJIL();
        if (this.R == 1) {
            this.s.f.setValue(null);
        }
    }

    @Override // X.AbstractC2181831AKk, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoeditv2.VideoEditViewV2", "com_ss_android_ugc_aweme_shortvideo_cut_videoeditv2_VideoEditViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f4574m.setIntercept(!z);
        if (z) {
            this.i.setEnabled(true);
            this.h.setEnabled(true);
            this.j.setEnabled(true);
        } else {
            if (this.R != 0) {
                return;
            }
            this.i.setEnabled(false);
            this.h.setEnabled(false);
            this.j.setEnabled(false);
        }
    }

    @Override // X.AbstractC2181831AKk
    public void setEditViewHeight(boolean z) {
        if (z) {
            this.H = this.I;
            this.L = C0RFP.LIZ;
            this.f4572J = 0;
        } else {
            this.H = (int) UIUtils.dip2Px(getContext(), 44.0f);
            this.L = this.M;
            this.f4572J = (int) UIUtils.dip2Px(getContext(), 2.0f);
        }
        int i = this.L;
        this.N = (this.Q * 2) + i;
        C1783040wOJ c1783040wOJ = this.x;
        c1783040wOJ.h = i;
        c1783040wOJ.b.h = i;
        C1783040wOJ c1783040wOJ2 = this.y;
        c1783040wOJ2.h = i;
        c1783040wOJ2.b.h = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.f);
        LJ();
        LIZLLL();
        this.i.bringToFront();
        this.h.bringToFront();
        this.j.bringToFront();
    }

    public final void LJI(int i) {
        if (this.R != 0) {
            if (i < 0) {
                C1365770lXI c1365770lXI = this.h;
                c1365770lXI.setStartX(c1365770lXI.getStartX() - i);
            } else {
                C1365770lXI c1365770lXI2 = this.i;
                c1365770lXI2.setStartX(c1365770lXI2.getStartX() - i);
            }
            LJIIL();
            LJIIJJI();
            LJIILIIL((int) this.i.getStartX(), (int) this.h.getStartX());
            long selectedTimeV2 = getSelectedTimeV2();
            this.W = selectedTimeV2;
            int i2 = this.R;
            if (i2 != 1) {
                if (i2 == 2) {
                    long j = this.U + selectedTimeV2;
                    this.V = j;
                    long j2 = this.T;
                    if (j >= j2) {
                        this.V = j2;
                    }
                }
            } else {
                long j3 = this.V - selectedTimeV2;
                this.U = j3;
                if (j3 <= 0) {
                    this.U = 0L;
                }
            }
            long j4 = this.V - this.U;
            this.W = j4;
            long j5 = this.q;
            if (j4 > j5) {
                this.W = j5;
                LJIJI(true);
                getRecyclerView().LJJ();
            }
        } else {
            if (i > 0) {
                long jAbs = (long) (this.V + (Math.abs(i) * this.w.LIZ));
                this.V = jAbs;
                long j6 = this.T;
                if (jAbs >= j6) {
                    this.V = j6;
                }
                this.U = this.V - this.W;
            } else {
                long jAbs2 = (long) (this.U - (Math.abs(i) * this.w.LIZ));
                this.U = jAbs2;
                if (jAbs2 <= 0) {
                    this.U = 0L;
                }
                this.V = this.U + this.W;
            }
            LJIIL();
            LJIIJJI();
        }
        LJJIL();
    }

    public final void LJIJI(boolean z) throws Resources.NotFoundException {
        String string;
        long jVideoThreshold;
        if (this.u) {
            return;
        }
        this.u = true;
        FragmentActivity context = this.r;
        int i = C0RFP.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(10L);
        if (z) {
            if (this.a) {
                Context context2 = getContext().getApplicationContext();
                Intrinsics.checkNotNullParameter(context2, "context");
                if (C1AMW.LIZ) {
                    jVideoThreshold = AllowLvLongVideoThreshold.INSTANCE.videoThreshold();
                } else {
                    jVideoThreshold = 900000;
                }
                string = context2.getResources().getString(R.string.__res_0x7f1155a6, Long.valueOf(jVideoThreshold / 60000));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = getResources().getString(R.string.__res_0x7f11b562, Long.valueOf(this.q / 1000));
            }
        } else {
            string = getResources().getString(R.string.__res_0x7f11b563, Float.valueOf(this.p / 1000.0f));
        }
        CreativeStyleToastFactory.LIZJ(this.r, string);
    }

    public final long LIZIZ(long j, boolean z) {
        long jMin = Math.min(j, this.q);
        if (z) {
            return Math.min(jMin, 3600000L);
        }
        return jMin;
    }

    public final void LJIJ(float f, boolean z) {
        if (z) {
            this.i.setStartX(f);
        } else {
            this.h.setStartX(f);
        }
        LJIILIIL((int) this.i.getStartX(), (int) this.h.getStartX());
        if (z) {
            LJIIL();
        } else {
            LJIIJJI();
        }
    }

    public final void LJII(float f, boolean z) {
        float startX = this.i.getStartX();
        float f2 = C0RFP.LIZJ;
        if (f < startX + f2) {
            f = this.i.getStartX() + f2;
        }
        if (f > this.h.getStartX() - this.g.getWidth()) {
            f = this.h.getStartX() - this.g.getWidth();
        }
        this.j.setStartX(f);
        if (z) {
            if (this.C == 2) {
                this.s.d.setValue(Long.valueOf(getSinglePlayingPosition()));
            } else {
                this.s.d.setValue(Long.valueOf(getMultiPlayingPosition()));
            }
        }
    }

    public final void LJIILIIL(int i, int i2) {
        View view = this.c;
        if (view == null || this.d == null || i > i2) {
            return;
        }
        int i3 = C0RFP.LIZJ;
        int i4 = i + i3;
        int i5 = ((i2 - i) - i3) + 1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = i5;
        layoutParams.height = this.Q;
        layoutParams.leftMargin = i4;
        layoutParams.topMargin = this.P;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams2.width = i5;
        int i6 = this.Q;
        layoutParams2.height = i6;
        layoutParams2.leftMargin = i4;
        layoutParams2.topMargin = (this.P + this.N) - i6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
    }

    public C1AN2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new DecelerateInterpolator();
        this.n = 0;
        this.o = C04AB.LIZ(getContext(), 6.0f);
        int i = C0RFP.LIZ;
        String str = ShortVideoConfig.LJJIIZI;
        this.p = Math.max(0L, 1000L);
        C2268221DjV.LIZ().getBridgeService().getClass();
        this.q = 3600000L;
        this.v = true;
        this.F = true;
        this.L = C0RFP.LIZ;
        this.M = C423810Gcq.LIZ(32.0d);
        this.R = 0;
        int i2 = C0RFP.LIZLLL;
        this.S = i2;
        this.T = 0L;
        this.U = 0L;
        this.V = 0L;
        this.W = 0L;
        this.H0 = 0L;
        this.L0 = 0L;
        this.V0 = false;
        this.b1 = false;
        this.g1 = 0L;
        this.p1 = Boolean.FALSE;
        this.u1 = 0.0f;
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) this;
        this.C1 = new ASListenerS32S0100000_46(vEVideoEditViewV2, 17);
        this.L1 = 0.0f;
        this.n = C706770RhA.LJIIIZ(context);
        this.Q = (int) UIUtils.dip2Px(context, 2.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040454, R.attr.__res_0x7f040498, R.attr.__res_0x7f040499, R.attr.__res_0x7f04060b, R.attr.__res_0x7f04060e, R.attr.__res_0x7f040829, R.attr.__res_0x7f04090b, R.attr.__res_0x7f04090c, R.attr.__res_0x7f04094b, R.attr.__res_0x7f040a00, R.attr.__res_0x7f040c36, R.attr.__res_0x7f040c5f, R.attr.__res_0x7f040cf5});
            this.G = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
            int iRound = Math.round(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
            this.I = iRound;
            this.H = iRound;
            this.N = this.L + (this.Q * 2);
            float f = (this.n - (C0RFP.LIZJ * 2)) - (i2 * 2);
            this.B = f;
            this.K = Math.round(f / 6.0f);
            int i3 = this.H;
            this.P = (i3 - C0RFP.LIZIZ) / 2;
            this.f4573O = (i3 - this.L) / 2;
            typedArrayObtainStyledAttributes.recycle();
        }
        setLoadThumbnailDirectly(true);
        this.x1 = new C1295840jiV(context, vEVideoEditViewV2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a0  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r16, android.view.MotionEvent r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AN2.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC2181971AKy
    public final boolean LJJIZ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, String str) {
        this.f4575t = cutMultiVideoViewModel;
        MediaModel mediaModelLIZ = C0RFP.LIZ(str, cutMultiVideoViewModel);
        if (mediaModelLIZ == null) {
            return false;
        }
        LJJIJLIJ(fragmentActivity, cutMultiVideoViewModel, Collections.singletonList(mediaModelLIZ));
        return true;
    }

    public final void LJIILJJIL(C1365770lXI c1365770lXI, float f, final boolean z) {
        if (c1365770lXI != null && Math.abs(c1365770lXI.getStartX() - f) > 1.0f) {
            if (z) {
                float startX = c1365770lXI.getStartX();
                int i = C0RFP.LIZJ;
                if (startX < (-i)) {
                    c1365770lXI.setStartX(-i);
                }
            } else {
                float startX2 = c1365770lXI.getStartX();
                int i2 = this.n;
                if (startX2 > i2 + 1) {
                    c1365770lXI.setStartX(i2 + 1);
                }
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c1365770lXI.getStartX(), f);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(this.b);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1AN4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) throws Resources.NotFoundException {
                    C1AN2 c1an2 = this.a;
                    boolean z2 = z;
                    c1an2.getClass();
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (z2) {
                        c1an2.LJIIIZ(fFloatValue);
                    } else {
                        c1an2.LJIIIIZZ(fFloatValue);
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIJLIJ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, List list) {
        int i = 1;
        if (list.size() <= 1) {
            i = 0;
        }
        ArrayList<VideoSegment> arrayListLIZ = C702830Rao.LIZ(list);
        this.r = fragmentActivity;
        this.f4575t = cutMultiVideoViewModel;
        this.s = (VideoEditViewModel) ViewModelProviders.of(fragmentActivity).get(VideoEditViewModel.class);
        this.C = i;
        if (cutMultiVideoViewModel.l) {
            Iterator<VideoSegment> it = arrayListLIZ.iterator();
            while (it.hasNext()) {
                VideoSegment next = it.next();
                next.c = cutMultiVideoViewModel.f12377m;
                next.g = OpenOptimizeTakePhotoMaxW.OPTION_W;
                next.h = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
        }
        this.s.kl1(arrayListLIZ);
        LIZJ();
    }
}
