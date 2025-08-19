package X;

import Y.ACListenerS54S0100000_17;
import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS3S0120000_17;
import Y.AObjectS78S0101000_17;
import Y.ARunnableS2S0202000_17;
import Y.ARunnableS353S0100000_17;
import Y.ATListenerS623S0100000_17;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedArrayMap;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.timeedit.TimeEditLayout;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SWH, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SWH implements InterfaceC741650SwK, InterfaceC726760SVz {
    public boolean A;
    public String B;
    public List<MediaModel> C;
    public boolean D;
    public HandlerC285110Azi E;
    public C0SEV F;
    public FrameLayout G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public Rect f2200J;
    public C0SXG K;
    public Rect L;
    public InterfaceC726580SVh M;
    public C0SX0 N;

    /* renamed from: O, reason: collision with root package name */
    public C0SWV f2201O;
    public final RenamedArrayMap P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public PinHelper T;
    public final InterfaceC699930RQu U;
    public final InterfaceC726820SWf V;
    public final C2182381AMn W;

    /* renamed from: X, reason: collision with root package name */
    public final C0SWZ f2202X;

    /* renamed from: Y, reason: collision with root package name */
    public VideoCoverDataSource f2203Y;
    public boolean a;
    public FragmentActivity b;
    public InfoStickerEditView c;
    public View d;
    public View e;
    public TimeEditLayout f;
    public View g;
    public TextView h;
    public TextView i;
    public SeekBar j;
    public ViewGroup k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f2204m;
    public View n;
    public View o;
    public TextView p;
    public Button q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public int f2205t;
    public C0S1H u;
    public InterfaceC679930Qey v;
    public C0SWT w;
    public EditInfoStickerConfigure x;
    public View y;
    public boolean z;

    public final boolean LJFF() {
        C0SWV c0swv = this.f2201O;
        if (c0swv instanceof C0SVY) {
            return true;
        }
        return c0swv instanceof C744010T0i ? false : false;
    }

    public final boolean LJ() {
        MutableLiveData<Boolean> mutableLiveData = this.w.c;
        if (mutableLiveData != null && mutableLiveData.getValue() != null) {
            return mutableLiveData.getValue().booleanValue();
        }
        return false;
    }

    public final void LIZ() {
        if (!this.Q) {
            return;
        }
        Pair<Long, Long> playBoundary = this.f.getVideoEditView().getPlayBoundary();
        long jLJJIJL = this.u.LJJIJL(this.f.getVideoEditView().getPlayBoundary().first.intValue());
        LJIIZILJ(Math.max(playBoundary.first.intValue() - 30, 0), Math.min(playBoundary.second.intValue() + 150, this.u.getDuration() - 1), true, false);
        this.w.Z31().setValue(C715290Ruu.LIZIZ(jLJJIJL));
    }

    public final void LIZIZ() {
        C718760S1f c718760S1f;
        List<C0SVY> list;
        InfoStickerEditView infoStickerEditView = this.c;
        if (infoStickerEditView != null && (c718760S1f = infoStickerEditView.i) != null && (list = c718760S1f.LIZ) != null && ((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) this.c.i.LIZ).iterator();
            boolean z = false;
            while (it.hasNext()) {
                C0SVY c0svy = (C0SVY) it.next();
                c0svy.getClass();
                if (c0svy.e) {
                    c0svy.e = false;
                    z = true;
                }
            }
            if (z) {
                InfoStickerEditView infoStickerEditView2 = this.c;
                infoStickerEditView2.B = false;
                infoStickerEditView2.invalidate();
            }
        }
    }

    public final void LJI() {
        boolean z;
        if (LJFF()) {
            C0SWV c0swv = this.f2201O;
            if (c0swv instanceof C0SVY) {
                z = ((C0SVY) c0swv).r;
            } else {
                z = false;
            }
            MobClickBus.LIZ(new C0SXF(this.x, z, LiveAudienceAvatarConfig.DEFAULT));
            return;
        }
        C0SWV c0swv2 = this.f2201O;
        if (c0swv2 instanceof C744010T0i) {
            boolean hasReadTextAudio = ((C744010T0i) c0swv2).getData().getHasReadTextAudio();
            EditInfoStickerConfigure editInfoStickerConfigure = this.x;
            editInfoStickerConfigure.LJIILLIIL = hasReadTextAudio;
            MobClickBus.LIZ(new C0SXD(editInfoStickerConfigure));
            return;
        }
        if (!(c0swv2 instanceof C733530SjE)) {
            return;
        }
        boolean hasReadTextAudio2 = ((C733530SjE) c0swv2).a.R.getHasReadTextAudio();
        EditInfoStickerConfigure editInfoStickerConfigure2 = this.x;
        editInfoStickerConfigure2.LJIILLIIL = hasReadTextAudio2;
        MobClickBus.LIZ(new C0SXD(editInfoStickerConfigure2));
    }

    public final void LJII() {
        if (!this.Q) {
            return;
        }
        Pair<Long, Long> playBoundary = this.f.getVideoEditView().getPlayBoundary();
        this.w.Z31().setValue(C715290Ruu.LIZIZ(this.u.LJJIJL(playBoundary.first.intValue())));
        LJIIZILJ(Math.max(playBoundary.first.intValue() - 30, 0), Math.min(playBoundary.second.intValue() + 150, this.u.getDuration() - 1), false, true);
        LJI();
    }

    public final void LJIIJ() {
        C0SWV c0swv = this.f2201O;
        if (c0swv instanceof C744010T0i) {
            TextStickerData data = ((C744010T0i) c0swv).getData();
            if (this.f.getVideoEditView() != null) {
                if (data != null && data.getHasReadTextAudio()) {
                    this.f.getVideoEditView().LJIJI(data.getAudioTrackDuration(), this.u.LJJJJI());
                    return;
                }
                C0SWV c0swv2 = this.f2201O;
                if (c0swv2 instanceof C733520SjD) {
                    LJIIJJI(((C733520SjD) c0swv2).a.S);
                    return;
                } else {
                    this.f.getVideoEditView().LIZJ();
                    return;
                }
            }
            return;
        }
        if (c0swv instanceof C733530SjE) {
            LJIIJJI(((C733530SjE) c0swv).a.R);
        } else {
            this.f.getVideoEditView().LIZJ();
        }
    }

    public final void LJIIL() {
        C0SWV c0swv = this.f2201O;
        if (c0swv instanceof C744010T0i) {
            TextStickerData data = ((C744010T0i) c0swv).getData();
            if (this.f.getVideoEditView() != null && data != null && data.getHasReadTextAudio()) {
                this.f.getVideoEditView().LJIJJ(data.getAudioTrackDuration(), this.u.LJJJJI());
                return;
            }
        } else if (c0swv instanceof C733530SjE) {
            TextStickerModel textStickerModel = ((C733530SjE) c0swv).a.LLIILII().LIZIZ;
            if (textStickerModel.getHasReadTextAudio()) {
                this.f.getVideoEditView().LJIJJ(textStickerModel.getAudioTrackDuration(), this.u.LJJJJI());
                return;
            }
        }
        this.f.getVideoEditView().LIZJ();
    }

    public final void LIZJ() {
        this.Q = false;
        LJIILJJIL(true);
        LJIIIZ(null, 0);
        LJIIJ();
        C0SX0 c0sx0 = this.N;
        if (c0sx0 != null) {
            ((C0SWL) c0sx0).LIZ(false);
        }
        try {
            this.I = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 208.0f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf19", "setied", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dip2px: ");
            sb.append(e.getMessage());
            C737430SpW.LIZIZ(StringBuilderCache.release(sb));
        }
        this.w.Z31().setValue(C715290Ruu.LIZJ());
        C0SWT c0swt = this.w;
        if (c0swt.b == null) {
            c0swt.b = new MutableLiveData<>();
        }
        c0swt.b.setValue(C719470S3y.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), R.color.__res_0x7f061be3), C706770RhA.LJIILIIL(this.b), this.I + 16, ((C706770RhA.LIZJ(this.b) - this.I) - C706770RhA.LJIILIIL(this.b)) - C706770RhA.LJFF(this.b), this.V.LIZLLL()));
        this.D = false;
    }

    public final void LJIILIIL() {
        C0S1H c0s1h;
        C0S1H c0s1h2;
        this.D = !this.D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchPlay isPlaying=");
        sb.append(this.D);
        StringBuilderCache.release(sb);
        LJIILJJIL(this.D);
        if (this.D) {
            this.f.LJFF();
        } else {
            this.f.LJ();
        }
        C0SX0 c0sx0 = this.N;
        if (c0sx0 != null) {
            C0SWL c0swl = (C0SWL) c0sx0;
            if (this.D) {
                C0SZP c0szp = c0swl.LIZ.LJIIJ;
                if (c0szp != null) {
                    c0szp.LJII(true);
                }
                C0SXL c0sxl = c0swl.LIZ.LJIIJJI;
                if (c0sxl != null && (c0s1h2 = c0sxl.LIZIZ) != null) {
                    c0s1h2.LJLJLJ(1.0f);
                }
            } else {
                C0SZP c0szp2 = c0swl.LIZ.LJIIJ;
                if (c0szp2 != null) {
                    c0szp2.LJII(false);
                }
                C0SXL c0sxl2 = c0swl.LIZ.LJIIJJI;
                if (c0sxl2 != null && (c0s1h = c0sxl2.LIZIZ) != null) {
                    c0s1h.LJLJLJ(0.3137255f);
                }
            }
        }
        if (!this.D) {
            this.w.Z31().setValue(C715290Ruu.LIZIZ(this.u.getCurPosition()));
            this.w.Z31().setValue(C715290Ruu.LIZJ());
            C0SWV c0swv = this.f2201O;
            if (c0swv != null) {
                c0swv.setAlpha(true);
                LJIIL();
                return;
            }
            return;
        }
        this.w.Z31().setValue(C715290Ruu.LIZ());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0SWZ] */
    public C0SWH(C2182381AMn c2182381AMn) {
        C0RQ1 c0rq1 = C0RQ1.LIZ;
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        this.f2205t = 30;
        this.P = new RenamedArrayMap();
        this.f2202X = new C0GR3() { // from class: X.0SWZ
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    C0SWH c0swh = this.a;
                    if (c0swh.R) {
                        c0swh.LJIIIIZZ(false, null, false);
                        return true;
                    }
                }
                return false;
            }
        };
        new C0SWR(this);
        new C1ANQ() { // from class: X.0SWI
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
                this.LIZ.LJII();
            }

            @Override // X.C1ANQ
            public final void LJIIJ() {
                this.LIZ.LJII();
            }

            @Override // X.C1ANQ
            public final void LJIILJJIL() {
                this.LIZ.LIZ();
            }

            @Override // X.C1ANQ
            public final void LJIILL() {
                C0SWH c0swh = this.LIZ;
                if (c0swh.D) {
                    c0swh.LJIILIIL();
                }
            }

            @Override // X.C1ANQ
            public final void onVideoPlay() {
                C0SWH c0swh = this.LIZ;
                if (!c0swh.D) {
                    c0swh.LJIILIIL();
                }
            }

            @Override // X.C1ANQ
            public final void LJFF() {
                this.LIZ.c.setVisibility(4);
                C0SWH c0swh = this.LIZ;
                c0swh.c.n = 1;
                c0swh.u.LJIIL(true);
            }

            @Override // X.C1ANQ
            public final void LIZIZ() {
                this.LIZ.c.setVisibility(0);
                this.LIZ.c.LIZ();
                C0SWH c0swh = this.LIZ;
                c0swh.c.n = 0;
                c0swh.w.Z31().setValue(C715290Ruu.LIZLLL(0L));
                this.LIZ.u.LJIIL(true);
                this.LIZ.w.Z31().setValue(C715290Ruu.LIZ());
            }

            @Override // X.C1ANQ
            public final void LIZJ() {
                C0SWH c0swh = this.LIZ;
                if (!c0swh.Q) {
                    return;
                }
                if (c0swh.D) {
                    c0swh.LJIILIIL();
                }
                C0SWH c0swh2 = this.LIZ;
                c0swh2.LJIILLIIL(0, c0swh2.u.LJJJJI());
                C0SWH c0swh3 = this.LIZ;
                this.LIZ.w.Z31().setValue(C715290Ruu.LIZIZ(Math.min(c0swh3.u.LJJIJL(c0swh3.f.getVideoEditView().getPlayBoundary().second.intValue()), this.LIZ.u.getDuration() - 1)));
            }

            @Override // X.C1ANQ
            public final void LJII() {
                C0SWH c0swh = this.LIZ;
                if (c0swh.Q) {
                    Pair<Long, Long> playBoundary = c0swh.f.getVideoEditView().getPlayBoundary();
                    c0swh.w.Z31().setValue(C715290Ruu.LIZIZ(Math.min(c0swh.u.LJJIJL(playBoundary.second.intValue()), c0swh.u.getDuration() - 1)));
                    c0swh.LJIILLIIL(Math.max(playBoundary.first.intValue() - 30, 0), Math.min(playBoundary.second.intValue() + 150, c0swh.u.getDuration() - 1));
                    c0swh.LJI();
                }
            }

            @Override // X.C1ANQ
            public final void LIZ() {
                String str;
                this.LIZ.c.LJI();
                this.LIZ.P.clear();
                boolean z = false;
                if (this.LIZ.LJFF()) {
                    C0SWH c0swh = this.LIZ;
                    C0SWV c0swv = c0swh.f2201O;
                    if (c0swv instanceof C0SVY) {
                        z = ((C0SVY) c0swv).r;
                    }
                    EditInfoStickerConfigure editInfoStickerConfigure = c0swh.x;
                    if (c0swv instanceof C0SVY) {
                        str = ((C0SVY) c0swv).c.stickerId;
                    } else if (c0swv instanceof C744010T0i) {
                        str = "text_sticker";
                    } else {
                        str = "";
                    }
                    MobClickBus.LIZ(new C0SXA(str, editInfoStickerConfigure, c0swh.a, z));
                } else {
                    C0SWV c0swv2 = this.LIZ.f2201O;
                    if (c0swv2 instanceof C744010T0i) {
                        TextStickerData data = ((C744010T0i) c0swv2).getData();
                        if (data != null && data.getHasReadTextAudio()) {
                            z = true;
                        }
                        MobClickBus.LIZ(new C0SXC(this.LIZ.x, z));
                    } else if (c0swv2 instanceof C733530SjE) {
                        MobClickBus.LIZ(new C0SXC(this.LIZ.x, ((C733530SjE) c0swv2).a.LLIILII().LIZIZ.getHasReadTextAudio()));
                    }
                }
                this.LIZ.LIZJ();
            }

            @Override // X.C1ANQ
            public final void LJIIL() {
                String str;
                this.LIZ.c.LJI();
                boolean z = false;
                if (this.LIZ.LJFF()) {
                    C0SWH c0swh = this.LIZ;
                    C0SWV c0swv = c0swh.f2201O;
                    if (c0swv instanceof C0SVY) {
                        z = ((C0SVY) c0swv).r;
                    }
                    EditInfoStickerConfigure editInfoStickerConfigure = c0swh.x;
                    if (c0swv instanceof C0SVY) {
                        str = ((C0SVY) c0swv).c.stickerId;
                    } else if (c0swv instanceof C744010T0i) {
                        str = "text_sticker";
                    } else {
                        str = "";
                    }
                    MobClickBus.LIZ(new C0SXA(str, editInfoStickerConfigure, c0swh.a, z));
                } else {
                    C0SWV c0swv2 = this.LIZ.f2201O;
                    if (c0swv2 instanceof C744010T0i) {
                        TextStickerData data = ((C744010T0i) c0swv2).getData();
                        if (data != null && data.getHasReadTextAudio()) {
                            z = true;
                        }
                        MobClickBus.LIZ(new C0SXB(this.LIZ.x, z));
                    } else if (c0swv2 instanceof C733530SjE) {
                        MobClickBus.LIZ(new C0SXB(this.LIZ.x, ((C733530SjE) c0swv2).a.LLIILII().LIZIZ.getHasReadTextAudio()));
                    }
                }
                this.LIZ.LIZJ();
            }

            @Override // X.C1ANQ
            public final void LJIILIIL(long j) {
                this.LIZ.w.Z31().setValue(C715290Ruu.LIZIZ(this.LIZ.u.LJJIJL((int) j)));
            }
        };
        this.U = c0rq1;
        this.V = aVScreenAdaptPresenter;
        this.W = c2182381AMn;
        this.v = this.v;
    }

    public final void LJIIJJI(C1FGX c1fgx) {
        if (c1fgx.getHasReadTextAudio()) {
            this.f.getVideoEditView().LJIJI(c1fgx.getAudioTrackDuration(), this.u.LJJJJI());
        } else {
            this.f.getVideoEditView().LIZJ();
        }
    }

    public final void LJIILJJIL(boolean z) {
        InfoStickerEditView infoStickerEditView = this.c;
        if (z) {
            C718760S1f c718760S1f = infoStickerEditView.i;
            Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
            while (it.hasNext()) {
                C715310Ruw.LIZLLL("infosep#resetAlpha", c718760S1f.LJ, new AObjectS308S0100000_17((C0SVY) it.next(), 3));
            }
        } else {
            C718760S1f c718760S1f2 = infoStickerEditView.i;
            Iterator it2 = ((ArrayList) c718760S1f2.LIZ).iterator();
            while (it2.hasNext()) {
                C715310Ruw.LIZLLL("infosep#setEditAlpha", c718760S1f2.LJ, new AObjectS308S0100000_17((C0SVY) it2.next(), 8));
            }
        }
        if (this.f2201O != null && LJFF()) {
            this.f2201O.setAlpha(true);
        }
    }

    public final void LJIILLIIL(int i, int i2) {
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "InfoStickerHelper->updateWhenSelectChange1: startTime: %d, endTime: %d", Integer.valueOf(i), Integer.valueOf(i2)));
        LJIIZILJ(i, i2, false, false);
    }

    public final void LJIIIZ(C0SWV c0swv, int i) {
        if (c0swv != null) {
            if (c0swv.equals(this.f2201O)) {
                return;
            }
            if (!this.P.containsKey(c0swv)) {
                this.P.put(c0swv, c0swv.LJIIIIZZ());
            }
            c0swv.setAlpha(true);
            boolean z = c0swv instanceof C0SVY;
            if (z) {
                this.E.post(new ARunnableS353S0100000_17(this, 4));
            }
            if (this.A && i == 0) {
                if (this.Q && this.x.LJIIZILJ.invoke().booleanValue()) {
                    C2182341AMj.LIZIZ(this.f.getVideoEditView());
                }
                int iLJFF = c0swv.LJFF();
                int iLIZIZ = c0swv.LIZIZ(this.u.LJJJJI());
                CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "InfoStickerHelper->reloadUI: startTime: %d, endTime: %d", Integer.valueOf(iLJFF), Integer.valueOf(iLIZIZ)));
                if (iLJFF >= 0 && iLIZIZ >= 0 && !LJIILL(iLJFF, iLIZIZ, c0swv)) {
                    this.E.postDelayed(new ARunnableS2S0202000_17(this, iLJFF, iLIZIZ, c0swv, 1), 300L);
                }
            }
            C0SWV c0swv2 = this.f2201O;
            if (c0swv2 != null) {
                if (i != 0) {
                    if (i == 1 && this.z) {
                        c0swv2.setAlpha(false);
                    }
                } else if (this.A) {
                    c0swv2.setAlpha(false);
                }
                if (this.f2201O instanceof C0SVY) {
                    this.u.LLIL();
                }
            }
            if (i == 0) {
                if (z) {
                    MobClickBus.LIZ(new C727980SaH(((C0SVY) c0swv).c.stickerId, this.x, this.f2201O, this.a, ((C0SVY) c0swv).r));
                }
            } else if (i == 1) {
                this.j.setProgress((int) (((this.u.getCurPosition() - c0swv.getStartTime()) / (c0swv.LJII(this.u.getDuration()) - c0swv.getStartTime())) * 100.0f));
            }
        } else {
            for (Map.Entry entry : this.P.entrySet()) {
                C0SWV c0swv3 = (C0SWV) entry.getKey();
                InterfaceC726530SVc interfaceC726530SVc = (InterfaceC726530SVc) entry.getValue();
                if (c0swv3 != null && interfaceC726530SVc != null) {
                    InfoStickerEditView infoStickerEditView = this.c;
                    c0swv3.LIZJ(interfaceC726530SVc, infoStickerEditView.c, infoStickerEditView.d);
                    if (interfaceC726530SVc instanceof TextStickerData) {
                        TextStickerData textStickerData = (TextStickerData) interfaceC726530SVc;
                        if (textStickerData.getHasReadTextAudio()) {
                            C715310Ruw.LIZLLL("InfoStickerHelper#setTimeEditSelectedViewA", this.u, new AObjectS308S0100000_17(textStickerData, 13));
                        }
                    } else if (interfaceC726530SVc instanceof TextStickerModel) {
                        TextStickerModel textStickerModel = (TextStickerModel) interfaceC726530SVc;
                        if (textStickerModel.getHasReadTextAudio()) {
                            C715310Ruw.LIZLLL("InfoStickerHelper#setTimeEditSelectedViewB", this.u, new AObjectS308S0100000_17(textStickerModel, 14));
                        }
                    }
                }
            }
            this.P.clear();
        }
        this.f.setTimeEditingView(c0swv);
        this.f2201O = c0swv;
        LJIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF rectF, InfoStickerModel infoStickerModel) {
        EditInfoStickerConfigure editInfoStickerConfigure = this.x;
        if (editInfoStickerConfigure != null && editInfoStickerConfigure.LJIIJJI.invoke().booleanValue()) {
            VESize vESizeLJJ = this.u.LJJ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            RectF rectF2 = new RectF();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel.isImageSticker()) {
                    return true;
                }
                if (stickerItemModel.isSubtitleRule()) {
                    try {
                        C715310Ruw.LIZLLL("", this.u, new AObjectS189S0200000_17(objectRef, stickerItemModel, 11));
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf19", "stiout2vi", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                        InterfaceC699930RQu interfaceC699930RQu = this.U;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getInfoStickerBoundingBox of subtitle error, index is ");
                        sb.append(stickerItemModel.getId());
                        sb.append(" veState is ");
                        sb.append(this.u.getState().getValue());
                        interfaceC699930RQu.e(StringBuilderCache.release(sb));
                        return false;
                    }
                } else if (stickerItemModel.isSubtitle()) {
                    continue;
                } else {
                    try {
                        C715310Ruw.LIZLLL("", this.u, new AObjectS189S0200000_17(objectRef, stickerItemModel, 12));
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
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.inf3.inf19", "stiout2vi", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                        InterfaceC699930RQu interfaceC699930RQu2 = this.U;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getInfoStickerBoundingBox error, index is ");
                        sb2.append(stickerItemModel.getId());
                        sb2.append(" veState is ");
                        sb2.append(this.u.getState().getValue());
                        interfaceC699930RQu2.e(StringBuilderCache.release(sb2));
                        return false;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILL(int i, int i2, C0SWV c0swv) {
        boolean zLJJIIZ = this.f.getVideoEditView().LJJIIZ(i, i2, true);
        if (zLJJIIZ && c0swv != null) {
            this.f.setOriginVideoPlayProgress(c0swv.getStartTime());
            this.w.Z31().setValue(C715290Ruu.LIZLLL(c0swv.getStartTime()));
        }
        return zLJJIIZ;
    }

    public final void LJIIIIZZ(boolean z, C0SWV c0swv, boolean z2) {
        VideoCoverDataSource videoCoverDataSource;
        this.R = z;
        if (!this.z) {
            this.z = true;
            Typeface typefaceLIZ = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
            if (typefaceLIZ == null) {
                typefaceLIZ = Typeface.defaultFromStyle(1);
            }
            this.i.setTypeface(typefaceLIZ);
            this.h.setTypeface(typefaceLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS54S0100000_17(this, 42));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS54S0100000_17(this, 43));
            if (!this.A) {
                this.A = true;
                int frameWidth = this.f.getVideoEditView().getFrameWidth();
                int frameHeight = this.f.getVideoEditView().getFrameHeight();
                int iCeil = (int) Math.ceil((UIUtils.getScreenWidth(this.b) - (this.f.getVideoEditView().getLeftRightMargin() * 2)) / (frameWidth * 1.0f));
                VEEditor.GET_FRAMES_FLAGS get_frames_flags = null;
                if (this.x.LJIIIZ.invoke().booleanValue()) {
                    int duration = this.u.getDuration();
                    int iLongValue = (int) this.x.LJIIJ.invoke().longValue();
                    C0S1H c0s1h = this.u;
                    LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(this.f, this.b);
                    if (this.x.LJIILL.invoke().booleanValue()) {
                        get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
                    }
                    videoCoverDataSource = new VideoCoverDataSource(new C0S46(c0s1h, lifecycleOwnerLIZLLL, iCeil, duration, iLongValue, get_frames_flags), frameWidth, frameHeight, iCeil);
                } else {
                    C0S1H c0s1h2 = this.u;
                    LifecycleOwner lifecycleOwnerLIZLLL2 = C0R66.LIZLLL(this.f, this.b);
                    if (this.x.LJIILL.invoke().booleanValue()) {
                        get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
                    }
                    videoCoverDataSource = new VideoCoverDataSource(new C0S4B(c0s1h2, lifecycleOwnerLIZLLL2, iCeil, get_frames_flags, "sticker_select_time"), frameWidth, frameHeight, iCeil);
                }
                this.f2203Y = videoCoverDataSource;
                this.f.LIZJ(this.b, this.u, this.B, null, null, this.C, this.f2203Y, new C1ANU(this.x.LJIIIIZZ.invoke().booleanValue(), this.x.LJIIZILJ.invoke().booleanValue(), this.S));
            }
            this.j.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0SWK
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
                        C0SWH c0swh = this.a;
                        if (c0swh.R && (c0swv2 = c0swh.f2201O) != null) {
                            float startTime = c0swh.f2201O.getStartTime() + (((c0swv2.LJII(c0swh.u.getDuration()) - c0swh.f2201O.getStartTime()) * i) / 100.0f);
                            List<VideoSegment> listBl1 = c0swh.f.getVideoEditView().getVideoEditViewModel().bl1();
                            float fEl1 = c0swh.f.getVideoEditView().getVideoEditViewModel().el1();
                            MutableLiveData<C715290Ruu> mutableLiveDataZ31 = c0swh.w.Z31();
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, new ACListenerS54S0100000_17(this, 44));
        }
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.f2204m.setVisibility(0);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        LJIILJJIL(!z);
        LJIIIZ(c0swv, 1);
        int height = this.g.getHeight();
        this.I = height;
        if (height == 0) {
            try {
                this.I = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 120.0f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf19", "sepined", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dip2px: ");
                sb.append(e.getMessage());
                C737430SpW.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        this.j.setProgress((int) ((this.u.getCurPosition() * 100.0f) / this.u.getDuration()));
        View view = this.g;
        C040V.LIZIZ(view, z, this.I, view, new AObjectS3S0120000_17(this, z, z2, 0));
        C0SX0 c0sx0 = this.N;
        if (c0sx0 != null) {
            ((C0SWL) c0sx0).LIZ(z);
        }
        if (z) {
            C0SWT c0swt = this.w;
            if (c0swt.b == null) {
                c0swt.b = new MutableLiveData<>();
            }
            c0swt.b.setValue(C719470S3y.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), R.color.__res_0x7f061bc6), 0, this.I + 16, (C706770RhA.LIZJ(this.b) - this.I) - C706770RhA.LJFF(this.b), this.V.LIZLLL(), 0, true, z2, 512));
            KeyEventDispatcher.Component component = this.b;
            if (component instanceof C0GX3) {
                ((C0GX3) component).LJL(this.f2202X);
                return;
            }
            return;
        }
        this.w.Z31().setValue(C715290Ruu.LIZJ());
        C0SWT c0swt2 = this.w;
        if (c0swt2.b == null) {
            c0swt2.b = new MutableLiveData<>();
        }
        c0swt2.b.setValue(C719470S3y.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.__res_0x7f061be3), C706770RhA.LJIILIIL(this.b), this.I + 16, (C706770RhA.LIZJ(this.b) - this.I) - C706770RhA.LJFF(this.b), this.V.LIZLLL(), z2));
        this.D = false;
        KeyEventDispatcher.Component component2 = this.b;
        if (!(component2 instanceof C0GX3)) {
            return;
        }
        ((C0GX3) component2).LJJIJIIJIL(this.f2202X);
    }

    public final void LJIIZILJ(int i, int i2, boolean z, boolean z2) {
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "InfoStickerHelper->updateWhenSelectChange2: startTime: %d, endTime: %d", Integer.valueOf(i), Integer.valueOf(i2)));
        if (this.f2201O == null) {
            return;
        }
        int iLJJIJL = this.u.LJJIJL(i);
        int iLJJIJL2 = this.u.LJJIJL(i2);
        if (LJFF()) {
            this.c.i.LJIIJJI((C0SVY) this.f2201O, iLJJIJL, iLJJIJL2);
            return;
        }
        C0SWV c0swv = this.f2201O;
        if (c0swv instanceof C744010T0i) {
            TextStickerData data = ((C744010T0i) c0swv).getData();
            if (data == null) {
                return;
            }
            data.setStartTime(iLJJIJL);
            data.setEndTime(iLJJIJL2);
            data.setUiStartTime(i);
            data.setUiEndTime(i2);
            if (z) {
                LJIIJ();
            }
            if (!z2 || !data.getHasReadTextAudio()) {
                return;
            }
            C715310Ruw.LIZLLL("InfoStickerHelper#updateWhenSelectChangeA", this.u, new AObjectS78S0101000_17(data, iLJJIJL, 1));
            return;
        }
        if (c0swv instanceof C733530SjE) {
            TextStickerV2 textStickerV2 = ((C733530SjE) c0swv).a;
            textStickerV2.LLIIIILZ(iLJJIJL);
            textStickerV2.LLI(iLJJIJL2);
            textStickerV2.LLIIIL(i);
            textStickerV2.LLIIIJ(i2);
            textStickerV2.LLIILII().getClass();
            if (z) {
                LJIIJ();
            }
            if (!z2) {
                return;
            }
            TextStickerModel textStickerModel = ((C733530SjE) this.f2201O).a.R;
            if (!textStickerModel.getHasReadTextAudio()) {
                return;
            }
            C715310Ruw.LIZLLL("InfoStickerHelper#updateWhenSelectChangeB", this.u, new AObjectS78S0101000_17(textStickerModel, iLJJIJL, 0));
            return;
        }
        if (!(c0swv instanceof InterfaceC726910SWo)) {
            return;
        }
        ((InterfaceC726910SWo) c0swv).setStartTime(iLJJIJL);
        ((InterfaceC726910SWo) this.f2201O).setEndTime(iLJJIJL2);
    }

    public final void LIZLLL(AppCompatActivity appCompatActivity, View view, String str, boolean z, InterfaceC679930Qey interfaceC679930Qey) {
        C737430SpW.LIZJ("[InfoStickerHelper:init]");
        this.S = z;
        this.b = appCompatActivity;
        this.B = str;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LIZLLL(view, appCompatActivity));
        QmiHandler.setName2(handlerC285110Azi, "InfoStickerHelper_init_handler");
        this.E = handlerC285110Azi;
        this.w = (C0SWT) C738830Srm.LIZ(appCompatActivity, view).get(C0SWT.class);
        this.y = view;
        this.v = interfaceC679930Qey;
        C0T1D c0t1dLIZIZ = C728670SbO.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerHelper#initView ");
        sb.append(toString());
        c0t1dLIZIZ.d(StringBuilderCache.release(sb));
        this.G = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.root_view);
        this.c = (InfoStickerEditView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.lvm);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.e7k);
        ViewCompat.setAccessibilityDelegate(this.c, new AccessibilityDelegateCompat() { // from class: X.0SWQ
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (this.a.d.getVisibility() == 0) {
                    accessibilityNodeInfoCompat.setText(this.a.d.getContext().getString(R.string.__res_0x7f1185d7));
                } else {
                    accessibilityNodeInfoCompat.setText(this.a.d.getContext().getString(R.string.__res_0x7f11863a));
                }
            }
        });
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.iv_play);
        this.f = (TimeEditLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id._0is_res_0x7f0aacc8);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tdq);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tdo);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tdv);
        this.j = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tds);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tdt);
        this.f2204m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tdn);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.tdl);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.y_t);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.y_p);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.y_r);
        this.q = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.y_q);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.y_v);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5393B44"));
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(12.0f));
        this.r.setBackground(gradientDrawable);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.y, R.id.wv7);
        PinHelper pinHelper = new PinHelper(this.u, this.b, this.v, this.G);
        this.T = pinHelper;
        pinHelper.LJI = new C0SWU(this);
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS623S0100000_17(this, 3));
        }
        C0T1D c0t1dLIZIZ2 = C728670SbO.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("InfoStickerHelper#initEditView");
        sb2.append(toString());
        c0t1dLIZIZ2.d(StringBuilderCache.release(sb2));
        InfoStickerEditView infoStickerEditView = this.c;
        infoStickerEditView.z = this.a;
        infoStickerEditView.setVisibility(0);
        InfoStickerEditView infoStickerEditView2 = this.c;
        FragmentActivity fragmentActivity = this.b;
        HandlerC285110Azi handlerC285110Azi2 = this.E;
        C0S1H c0s1h = this.u;
        EditInfoStickerConfigure editInfoStickerConfigure = this.x;
        InterfaceC726820SWf interfaceC726820SWf = this.V;
        infoStickerEditView2.g = c0s1h;
        infoStickerEditView2.h = handlerC285110Azi2;
        infoStickerEditView2.j = interfaceC726820SWf;
        infoStickerEditView2.k = editInfoStickerConfigure;
        C728670SbO.LIZIZ().d("InfoStickerEditView#init");
        infoStickerEditView2.i = new C718760S1f(infoStickerEditView2, infoStickerEditView2.g, infoStickerEditView2.k.LJIILIIL, editInfoStickerConfigure);
        infoStickerEditView2.C = new C726670SVq(infoStickerEditView2);
        infoStickerEditView2.F = (C0SWT) C738830Srm.LIZ(fragmentActivity, infoStickerEditView2).get(C0SWT.class);
        infoStickerEditView2.LIZJ();
        this.f.setVisibility(8);
        if (this.W != null) {
            this.f.getVideoEditView().setViewConfig(this.W);
        }
        this.c.setITimeEditListener(this);
        this.c.setPinHelper(this.T);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.G.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0SWP
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C0SWH c0swh = this.a;
                C0S1H c0s1h2 = c0swh.u;
                if (c0s1h2 != null) {
                    c0swh.H = (C706770RhA.LJIIIZ(c0swh.b) - c0s1h2.LJJ().width) >> 1;
                    C706770RhA.LIZJ(c0swh.b);
                    c0swh.V.getBottomMargin();
                    c0swh.V.LIZLLL();
                }
            }
        });
        if (this.a) {
            this.F.LIZJ();
        }
        this.c.setStickerOnMoveListener(new C726550SVe(this));
        this.c.i.LJIIJJI = new AObjectS308S0100000_17(this, 2);
    }
}
