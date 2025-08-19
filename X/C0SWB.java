package X;

import Y.ACListenerS54S0100000_17;
import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS3S0120000_17;
import Y.ARunnableS2S0202000_17;
import Y.ARunnableS353S0100000_17;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.collection.RenamedArrayMap;
import androidx.core.util.Pair;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.timeedit.TimeEditLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SWB, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SWB implements InterfaceC741650SwK, C0SX4 {
    public int A;
    public Rect B;
    public InterfaceC726650SVo C;
    public Rect D;
    public InterfaceC726630SVm E;
    public InterfaceC726870SWk F;
    public InterfaceC726860SWj G;
    public C0SWV H;
    public final RenamedArrayMap I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2196J;
    public boolean K;
    public PinHelper L;
    public final InterfaceC699930RQu M;
    public final InterfaceC726820SWf N;

    /* renamed from: O, reason: collision with root package name */
    public final C2182381AMn f2197O;
    public final C0SWX P;
    public VideoCoverDataSource Q;
    public C2200071Aws R;
    public final C0SWC S;
    public FragmentActivity a;
    public InfoStickerEditView b;
    public View c;
    public View d;
    public TimeEditLayout e;
    public View f;
    public TextView g;
    public TextView h;
    public SeekBar i;
    public ViewGroup j;
    public C0S1H k;
    public C0SW8 l;

    /* renamed from: m, reason: collision with root package name */
    public EditInfoStickerConfigure f2198m;
    public View n;
    public InterfaceC726810SWe o;
    public boolean p;
    public boolean q;
    public String r;
    public List<MediaModel> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2199t;
    public HandlerC285110Azi u;
    public C0SEW v;
    public FrameLayout w;
    public MutableLiveData<Bitmap> x;
    public MutableLiveData<Boolean> y;
    public int z;

    public final boolean LIZLLL() {
        MutableLiveData<Boolean> mutableLiveData = this.l.d;
        if (mutableLiveData != null && mutableLiveData.getValue() != null) {
            return mutableLiveData.getValue().booleanValue();
        }
        return false;
    }

    public final boolean LJ() {
        MutableLiveData<Boolean> mutableLiveData = this.l.c;
        if (mutableLiveData != null && mutableLiveData.getValue() != null) {
            return mutableLiveData.getValue().booleanValue();
        }
        return false;
    }

    public final void LIZ() {
        if (!this.f2196J) {
            return;
        }
        Pair<Long, Long> playBoundary = this.e.getVideoEditView().getPlayBoundary();
        long jLJJIJL = this.k.LJJIJL(this.e.getVideoEditView().getPlayBoundary().first.intValue());
        LJIILIIL(Math.max(playBoundary.first.intValue() - 30, 0), Math.min(playBoundary.second.intValue() + 150, this.k.getDuration() - 1), true, false);
        this.l.Z31().setValue(C715290Ruu.LIZIZ(jLJJIJL));
    }

    public final void LIZIZ() {
        C0SE6 c0se6;
        List<C0SVZ> list;
        this.b.F.LIZIZ(true);
        InfoStickerEditView infoStickerEditView = this.b;
        if (infoStickerEditView != null && (c0se6 = infoStickerEditView.i) != null && (list = c0se6.LIZ) != null && ((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) this.b.i.LIZ).iterator();
            boolean z = false;
            while (it.hasNext()) {
                C0SVZ c0svz = (C0SVZ) it.next();
                if (c0svz.e) {
                    c0svz.e = false;
                    CrashlyticsWrapper.log(4, "InfoStickerView", "InfoStickerHelper hideAllViewHelperBox: false");
                    z = true;
                }
            }
            if (z) {
                InfoStickerEditView infoStickerEditView2 = this.b;
                infoStickerEditView2.C = false;
                infoStickerEditView2.invalidate();
            }
        }
    }

    public final void LJFF() {
        if (!this.f2196J) {
            return;
        }
        Pair<Long, Long> playBoundary = this.e.getVideoEditView().getPlayBoundary();
        this.l.Z31().setValue(C715290Ruu.LIZIZ(this.k.LJJIJL(playBoundary.first.intValue())));
        LJIILIIL(Math.max(playBoundary.first.intValue() - 30, 0), Math.min(playBoundary.second.intValue() + 150, this.k.getDuration() - 1), false, true);
    }

    public final void LJIIJ() {
        boolean z = !this.f2199t;
        this.f2199t = z;
        LJIIJJI(z);
        if (this.f2199t) {
            this.e.LJFF();
        } else {
            this.e.LJ();
        }
        InterfaceC726870SWk interfaceC726870SWk = this.F;
        if (interfaceC726870SWk != null) {
            interfaceC726870SWk.onPlay();
        }
        if (!this.f2199t) {
            this.l.Z31().setValue(C715290Ruu.LIZIZ(this.k.getCurPosition()));
            this.l.Z31().setValue(C715290Ruu.LIZJ());
            C0SWV c0swv = this.H;
            if (c0swv != null) {
                c0swv.setAlpha(true);
                if (this.e.getVideoEditView() != null) {
                    this.e.getVideoEditView().LIZJ();
                    return;
                }
                return;
            }
            return;
        }
        this.l.Z31().setValue(C715290Ruu.LIZ());
    }

    public final void LIZJ() {
        VideoCoverDataSource videoCoverDataSource;
        if (!this.q) {
            this.q = true;
            int frameWidth = this.e.getVideoEditView().getFrameWidth();
            int frameHeight = this.e.getVideoEditView().getFrameHeight();
            int iCeil = (int) Math.ceil((UIUtils.getScreenWidth(this.a) - (this.e.getVideoEditView().getLeftRightMargin() * 2)) / (frameWidth * 1.0f));
            VEEditor.GET_FRAMES_FLAGS get_frames_flags = null;
            if (this.f2198m.LIZLLL.invoke().booleanValue()) {
                int duration = this.k.getDuration();
                int iLongValue = (int) this.f2198m.LJ.invoke().longValue();
                C0S1H c0s1h = this.k;
                LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(this.e, this.a);
                if (this.f2198m.LJIIJ.invoke().booleanValue()) {
                    get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
                }
                videoCoverDataSource = new VideoCoverDataSource(new C0S46(c0s1h, lifecycleOwnerLIZLLL, iCeil, duration, iLongValue, get_frames_flags), frameWidth, frameHeight, iCeil);
            } else {
                C0S1H c0s1h2 = this.k;
                LifecycleOwner lifecycleOwnerLIZLLL2 = C0R66.LIZLLL(this.e, this.a);
                if (this.f2198m.LJIIJ.invoke().booleanValue()) {
                    get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
                }
                videoCoverDataSource = new VideoCoverDataSource(new C0S4B(c0s1h2, lifecycleOwnerLIZLLL2, iCeil, get_frames_flags, "sticker_select_time"), frameWidth, frameHeight, iCeil);
            }
            this.Q = videoCoverDataSource;
            this.e.LIZJ(this.a, this.k, this.r, this.x, this.y, this.s, this.Q, new C1ANU(this.f2198m.LIZJ.invoke().booleanValue(), this.f2198m.LJIIJJI.invoke().booleanValue(), false));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0SWX] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0SWC] */
    public C0SWB(C2182381AMn c2182381AMn) {
        C726770SWa c726770SWa = new InterfaceC699930RQu() { // from class: X.0SWa
            @Override // X.InterfaceC699930RQu
            public final void d(String str) {
                CrashlyticsWrapper.log(3, "TeenCreationLogger", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void e(String str) {
                CrashlyticsWrapper.log(6, "TeenCreationLogger", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void i(String str) {
                CrashlyticsWrapper.log(4, "TeenCreationLogger", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void w(String str) {
                CrashlyticsWrapper.log(5, "TeenCreationLogger", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void LIZ(Throwable th) {
                String message;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                CrashlyticsWrapper.log(6, "TeenCreationLogger", message);
            }
        };
        C706850RhI c706850RhI = C706850RhI.LIZ;
        this.I = new RenamedArrayMap();
        this.P = new C0GR3() { // from class: X.0SWX
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    C0SWB c0swb = this.a;
                    if (c0swb.K) {
                        c0swb.LJII(false, null, false);
                        return true;
                    }
                }
                return false;
            }
        };
        this.S = new C1ANQ() { // from class: X.0SWC
            @Override // X.C1ANQ
            public final void LIZLLL() {
            }

            @Override // X.C1ANQ
            public final void LJI() {
            }

            @Override // X.C1ANQ
            public final void LJIIIZ(C0SWV<?> c0swv) {
            }

            @Override // X.C1ANQ
            public final void LJIIJJI() {
            }

            @Override // X.C1ANQ
            public final void LJ() {
                this.LIZ.LIZ();
            }

            @Override // X.C1ANQ
            public final void LJIIIIZZ() {
                this.LIZ.LJFF();
            }

            @Override // X.C1ANQ
            public final void LJIIJ() {
                this.LIZ.LJFF();
            }

            @Override // X.C1ANQ
            public final void LJIILJJIL() {
                this.LIZ.LIZ();
            }

            @Override // X.C1ANQ
            public final void LJIILL() {
                C0SWB c0swb = this.LIZ;
                if (c0swb.f2199t) {
                    c0swb.LJIIJ();
                }
            }

            @Override // X.C1ANQ
            public final void onVideoPlay() {
                C0SWB c0swb = this.LIZ;
                if (!c0swb.f2199t) {
                    c0swb.LJIIJ();
                }
            }

            @Override // X.C1ANQ
            public final void LJFF() {
                this.LIZ.b.setVisibility(4);
                C0SWB c0swb = this.LIZ;
                c0swb.b.o = 1;
                c0swb.k.LJIIL(true);
            }

            @Override // X.C1ANQ
            public final void LIZIZ() {
                this.LIZ.b.setVisibility(0);
                this.LIZ.b.LIZ();
                C0SWB c0swb = this.LIZ;
                c0swb.b.o = 0;
                c0swb.l.Z31().setValue(C715290Ruu.LIZLLL(0L));
                this.LIZ.k.LJIIL(true);
                this.LIZ.l.Z31().setValue(C715290Ruu.LIZ());
            }

            @Override // X.C1ANQ
            public final void LIZ() {
                InfoStickerEditView infoStickerEditView = this.LIZ.b;
                C0SE6 c0se6 = infoStickerEditView.i;
                Iterator it = ((ArrayList) c0se6.LIZ).iterator();
                while (it.hasNext()) {
                    C0SEB.LIZ("infosep#resetAlpha", c0se6.LJ, new AObjectS308S0100000_17((C0SVZ) it.next(), 50));
                }
                infoStickerEditView.invalidate();
                this.LIZ.I.clear();
                C0SWV c0swv = this.LIZ.H;
                if ((c0swv instanceof C0SVZ) && (c0swv instanceof C0SVZ)) {
                    c0swv.getClass();
                }
                this.LIZ.LJIIIIZZ(false, null);
            }

            @Override // X.C1ANQ
            public final void LIZJ() {
                C0SWB c0swb = this.LIZ;
                if (!c0swb.f2196J) {
                    return;
                }
                if (c0swb.f2199t) {
                    c0swb.LJIIJ();
                }
                C0SWB c0swb2 = this.LIZ;
                c0swb2.LJIILIIL(0, c0swb2.k.LJJJJI(), false, false);
                C0SWB c0swb3 = this.LIZ;
                this.LIZ.l.Z31().setValue(C715290Ruu.LIZIZ(Math.min(c0swb3.k.LJJIJL(c0swb3.e.getVideoEditView().getPlayBoundary().second.intValue()), this.LIZ.k.getDuration() - 1)));
            }

            @Override // X.C1ANQ
            public final void LJII() {
                C0SWB c0swb = this.LIZ;
                if (c0swb.f2196J) {
                    Pair<Long, Long> playBoundary = c0swb.e.getVideoEditView().getPlayBoundary();
                    c0swb.l.Z31().setValue(C715290Ruu.LIZIZ(Math.min(c0swb.k.LJJIJL(playBoundary.second.intValue()), c0swb.k.getDuration() - 1)));
                    c0swb.LJIILIIL(Math.max(playBoundary.first.intValue() - 30, 0), Math.min(playBoundary.second.intValue() + 150, c0swb.k.getDuration() - 1), false, false);
                }
            }

            @Override // X.C1ANQ
            public final void LJIIL() {
                InfoStickerEditView infoStickerEditView = this.LIZ.b;
                C0SE6 c0se6 = infoStickerEditView.i;
                Iterator it = ((ArrayList) c0se6.LIZ).iterator();
                while (it.hasNext()) {
                    C0SEB.LIZ("infosep#resetAlpha", c0se6.LJ, new AObjectS308S0100000_17((C0SVZ) it.next(), 50));
                }
                infoStickerEditView.invalidate();
                C0SWV c0swv = this.LIZ.H;
                if ((c0swv instanceof C0SVZ) && (c0swv instanceof C0SVZ)) {
                    c0swv.getClass();
                }
                this.LIZ.LJIIIIZZ(false, null);
            }

            @Override // X.C1ANQ
            public final void LJIILIIL(long j) {
                this.LIZ.l.Z31().setValue(C715290Ruu.LIZIZ(this.LIZ.k.LJJIJL((int) j)));
            }
        };
        this.M = c726770SWa;
        this.N = c706850RhI;
        this.f2197O = c2182381AMn;
    }

    public final void LJI(kotlin.Pair<Integer, Integer> pair) {
        Integer first = pair.getFirst();
        Integer second = pair.getSecond();
        InfoStickerEditView infoStickerEditView = this.b;
        if (infoStickerEditView != null) {
            infoStickerEditView.i.LIZJ = second.intValue();
        }
        if (!this.q) {
            return;
        }
        this.e.setVideoDuration(first.intValue());
    }

    public final void LJIIJJI(boolean z) {
        InfoStickerEditView infoStickerEditView = this.b;
        if (z) {
            C0SE6 c0se6 = infoStickerEditView.i;
            Iterator it = ((ArrayList) c0se6.LIZ).iterator();
            while (it.hasNext()) {
                C0SEB.LIZ("infosep#resetAlpha", c0se6.LJ, new AObjectS308S0100000_17((C0SVZ) it.next(), 50));
            }
        } else {
            infoStickerEditView.i.LJI();
        }
        C0SWV c0swv = this.H;
        if (c0swv != null && (c0swv instanceof C0SVZ)) {
            c0swv.setAlpha(true);
        }
    }

    public final void LJIIIIZZ(boolean z, C0SWV c0swv) {
        this.f2196J = z;
        LJIIJJI(!z);
        if (z) {
            LIZJ();
            this.e.LJI(this.a, this.S, this.k);
        }
        LJIIIZ(c0swv, 0);
        this.e.getVideoEditView().LIZJ();
        InterfaceC726870SWk interfaceC726870SWk = this.F;
        if (interfaceC726870SWk != null) {
            interfaceC726870SWk.onShow();
        }
        InterfaceC726860SWj interfaceC726860SWj = this.G;
        if (interfaceC726860SWj != null) {
            interfaceC726860SWj.LIZIZ();
        }
        this.A = (int) UIUtils.dip2Px(this.a, 208.0f);
        if (z) {
            this.l.Yk1().setValue(C719470S3y.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f061b1a), C706770RhA.LJIILIIL(this.a), this.A + 16, (((C706770RhA.LIZJ(this.a) - this.A) - C706770RhA.LJIILIIL(this.a)) - C706770RhA.LJFF(this.a)) - ((int) UIUtils.dip2Px(this.a, 36.0f)), this.N.LIZLLL(), (int) UIUtils.dip2Px(this.a, 16.0f), false, false, 960));
            this.l.Z31().setValue(C715290Ruu.LIZLLL(0L));
        } else {
            this.l.Z31().setValue(C715290Ruu.LIZJ());
            this.l.Yk1().setValue(C719470S3y.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f061b1c), C706770RhA.LJIILIIL(this.a), this.A + 16, ((C706770RhA.LIZJ(this.a) - this.A) - C706770RhA.LJIILIIL(this.a)) - C706770RhA.LJFF(this.a), this.N.LIZLLL()));
            this.f2199t = false;
        }
    }

    public final void LJIIIZ(C0SWV c0swv, int i) {
        if (c0swv != null) {
            if (c0swv.equals(this.H)) {
                return;
            }
            if (!this.I.containsKey(c0swv)) {
                this.I.put(c0swv, c0swv.LJIIIIZZ());
            }
            c0swv.setAlpha(true);
            boolean z = c0swv instanceof C0SVZ;
            if (z) {
                this.u.post(new ARunnableS353S0100000_17(this, 14));
            }
            if (this.q && i == 0) {
                if (this.f2196J && this.f2198m.LJIIJJI.invoke().booleanValue()) {
                    C2182341AMj.LIZIZ(this.e.getVideoEditView());
                }
                int iLJFF = c0swv.LJFF();
                int iLIZIZ = c0swv.LIZIZ(this.k.LJJJJI());
                if (iLJFF >= 0 && iLIZIZ >= 0 && !LJIIL(iLJFF, iLIZIZ, c0swv)) {
                    this.u.postDelayed(new ARunnableS2S0202000_17(this, iLJFF, iLIZIZ, c0swv, 2), 300L);
                }
            }
            C0SWV c0swv2 = this.H;
            if (c0swv2 != null) {
                if (i != 0) {
                    if (i == 1 && this.p) {
                        c0swv2.setAlpha(false);
                    }
                } else if (this.q) {
                    c0swv2.setAlpha(false);
                }
                if (this.H instanceof C0SVZ) {
                    this.k.LLIL();
                }
            }
            if (i == 0) {
                if (!z) {
                }
            } else if (i == 1) {
                this.i.setProgress((int) (((this.k.getCurPosition() - c0swv.getStartTime()) / (c0swv.LJII(this.k.getDuration()) - c0swv.getStartTime())) * 100.0f));
            }
        } else {
            for (Map.Entry entry : this.I.entrySet()) {
                C0SWV c0swv3 = (C0SWV) entry.getKey();
                InterfaceC726530SVc interfaceC726530SVc = (InterfaceC726530SVc) entry.getValue();
                if (c0swv3 != null && interfaceC726530SVc != null) {
                    InfoStickerEditView infoStickerEditView = this.b;
                    c0swv3.LIZJ(interfaceC726530SVc, infoStickerEditView.c, infoStickerEditView.d);
                }
            }
            this.I.clear();
        }
        this.e.setTimeEditingView(c0swv);
        this.H = c0swv;
        if (this.e.getVideoEditView() != null) {
            this.e.getVideoEditView().LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF rectF, InfoStickerModel infoStickerModel) {
        EditInfoStickerConfigure editInfoStickerConfigure = this.f2198m;
        if (editInfoStickerConfigure != null && editInfoStickerConfigure.LJFF.invoke().booleanValue()) {
            VESize vESizeLJJ = this.k.LJJ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            RectF rectF2 = new RectF();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel.isImageSticker()) {
                    return true;
                }
                if (stickerItemModel.isSubtitleRule()) {
                    try {
                        C0SEB.LIZ("", this.k, new AObjectS189S0200000_17(objectRef, stickerItemModel, 24));
                        float[] fArr = (float[]) objectRef.element;
                        float f = fArr[0];
                        float f2 = vESizeLJJ.width;
                        float f3 = fArr[3];
                        float f4 = vESizeLJJ.height;
                        rectF2.set(f * f2, f3 * f4, fArr[2] * f2, fArr[1] * f4);
                        Iterator<StickerItemModel> it = infoStickerModel.stickers.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            StickerItemModel next = it.next();
                            if (next.isSubtitle() && next.getText().length() >= 16) {
                                float f5 = rectF2.top;
                                float f6 = rectF2.bottom;
                                float f7 = f5 - ((f6 - f5) / 2.0f);
                                rectF2.top = f7;
                                rectF2.bottom = f6 + ((f6 - f7) / 2.0f);
                                break;
                            }
                        }
                        if (rectF2.top < rectF.top || rectF2.bottom > rectF.bottom) {
                            return true;
                        }
                    } catch (VEException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.inf19", "stiout2vi", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                        InterfaceC699930RQu interfaceC699930RQu = this.M;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getInfoStickerBoundingBox of subtitle error, index is ");
                        sb.append(stickerItemModel.getId());
                        sb.append(" veState is ");
                        sb.append(this.k.getState().getValue());
                        interfaceC699930RQu.e(StringBuilderCache.release(sb));
                        return false;
                    }
                } else if (stickerItemModel.isSubtitle()) {
                    continue;
                } else {
                    try {
                        C0SEB.LIZ("", this.k, new AObjectS189S0200000_17(objectRef, stickerItemModel, 25));
                        float[] fArr2 = (float[]) objectRef.element;
                        float f8 = fArr2[0];
                        float f9 = vESizeLJJ.width;
                        float f10 = fArr2[3];
                        float f11 = vESizeLJJ.height;
                        rectF2.set(f8 * f9, f10 * f11, fArr2[2] * f9, fArr2[1] * f11);
                        if (rectF2.top < rectF.top || rectF2.bottom > rectF.bottom) {
                            return true;
                        }
                    } catch (VEException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.edi.st.inf3.inf19", "stiout2vi", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                        InterfaceC699930RQu interfaceC699930RQu2 = this.M;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getInfoStickerBoundingBox error, index is ");
                        sb2.append(stickerItemModel.getId());
                        sb2.append(" veState is ");
                        sb2.append(this.k.getState().getValue());
                        interfaceC699930RQu2.e(StringBuilderCache.release(sb2));
                        return false;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final boolean LJIIL(int i, int i2, C0SWV c0swv) {
        boolean zLJJIIZ = this.e.getVideoEditView().LJJIIZ(i, i2, true);
        if (zLJJIIZ && c0swv != null) {
            this.e.setOriginVideoPlayProgress(c0swv.getStartTime());
            this.l.Z31().setValue(C715290Ruu.LIZLLL(c0swv.getStartTime()));
        }
        return zLJJIIZ;
    }

    public final void LJII(boolean z, C0SWV c0swv, boolean z2) {
        this.K = z;
        if (!this.p) {
            this.p = true;
            Typeface typefaceLIZ = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
            if (typefaceLIZ == null) {
                typefaceLIZ = Typeface.defaultFromStyle(1);
            }
            this.h.setTypeface(typefaceLIZ);
            this.g.setTypeface(typefaceLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS54S0100000_17(this, 59));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS54S0100000_17(this, 60));
            LIZJ();
            this.i.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0SWD
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z3) {
                    C0SWV c0swv2;
                    if (z3) {
                        C0SWB c0swb = this.a;
                        if (c0swb.K && (c0swv2 = c0swb.H) != null) {
                            float startTime = c0swb.H.getStartTime() + (((c0swv2.LJII(c0swb.k.getDuration()) - c0swb.H.getStartTime()) * i) / 100.0f);
                            List<VideoSegment> listBl1 = c0swb.e.getVideoEditView().getVideoEditViewModel().bl1();
                            float fEl1 = c0swb.e.getVideoEditView().getVideoEditViewModel().el1();
                            MutableLiveData<C715290Ruu> mutableLiveDataZ31 = c0swb.l.Z31();
                            ArrayList arrayList = new ArrayList();
                            int i2 = 0;
                            for (int i3 = 0; i3 < listBl1.size(); i3++) {
                                if (!listBl1.get(i3).j) {
                                    arrayList.add(listBl1.get(i3));
                                }
                            }
                            long jLJIIIIZZ = 0;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= arrayList.size()) {
                                    break;
                                }
                                VideoSegment videoSegment = (VideoSegment) arrayList.get(i4);
                                if (startTime <= (videoSegment.LJ() - videoSegment.LJIIIIZZ()) / (videoSegment.LJII() * fEl1)) {
                                    i2 = i4;
                                    break;
                                } else {
                                    jLJIIIIZZ = (long) (jLJIIIIZZ + ((videoSegment.LJ() - videoSegment.LJIIIIZZ()) / (videoSegment.LJII() * fEl1)));
                                    startTime -= (videoSegment.LJ() - videoSegment.LJIIIIZZ()) / (videoSegment.LJII() * fEl1);
                                    i4++;
                                }
                            }
                            if (i4 != arrayList.size()) {
                                jLJIIIIZZ = (long) (jLJIIIIZZ + ((VideoSegment) arrayList.get(i2)).LJIIIIZZ() + (startTime * fEl1));
                            }
                            mutableLiveDataZ31.setValue(C715290Ruu.LIZIZ(jLJIIIIZZ));
                        }
                    }
                }
            });
        }
        LJIIJJI(!z);
        LJIIIZ(c0swv, 1);
        int height = this.f.getHeight();
        this.A = height;
        if (height == 0) {
            this.A = (int) UIUtils.dip2Px(this.a, 120.0f);
        }
        this.i.setProgress((int) ((this.k.getCurPosition() * 100.0f) / this.k.getDuration()));
        View view = this.f;
        C040V.LIZIZ(view, z, this.A, view, new AObjectS3S0120000_17(this, z, z2, 1));
        InterfaceC726870SWk interfaceC726870SWk = this.F;
        if (interfaceC726870SWk != null) {
            interfaceC726870SWk.onShow();
        }
        InterfaceC726860SWj interfaceC726860SWj = this.G;
        if (interfaceC726860SWj != null) {
            interfaceC726860SWj.LIZ();
        }
        if (z) {
            this.l.Yk1().setValue(C719470S3y.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f061b1a), 0, this.A + 16, (C706770RhA.LIZJ(this.a) - this.A) - C706770RhA.LJFF(this.a), this.N.LIZLLL(), 0, true, z2, 512));
            KeyEventDispatcher.Component component = this.a;
            if (component instanceof C0GX3) {
                ((C0GX3) component).LJL(this.P);
                return;
            }
            return;
        }
        this.l.Z31().setValue(C715290Ruu.LIZJ());
        this.l.Yk1().setValue(C719470S3y.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), R.color.__res_0x7f061b1c), C706770RhA.LJIILIIL(this.a), this.A + 16, (C706770RhA.LIZJ(this.a) - this.A) - C706770RhA.LJFF(this.a), this.N.LIZLLL(), z2));
        this.f2199t = false;
        KeyEventDispatcher.Component component2 = this.a;
        if (!(component2 instanceof C0GX3)) {
            return;
        }
        ((C0GX3) component2).LJJIJIIJIL(this.P);
    }

    public final void LJIILIIL(int i, int i2, boolean z, boolean z2) {
        if (this.H == null) {
            return;
        }
        int iLJJIJL = this.k.LJJIJL(i);
        int iLJJIJL2 = this.k.LJJIJL(i2);
        C0SWV c0swv = this.H;
        if (c0swv instanceof C0SVZ) {
            C0SVZ c0svz = (C0SVZ) c0swv;
            C0SE6 c0se6 = this.b.i;
            if (c0svz != null) {
                c0se6.LJII(c0svz, iLJJIJL, iLJJIJL2);
            } else {
                c0se6.getClass();
            }
        }
    }
}
