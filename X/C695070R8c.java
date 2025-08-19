package X;

import Y.AConsumerS275S0200000_16;
import Y.AOSubscribeS365S0200000_16;
import Y.AOSubscribeS52S1200000_16;
import Y.AOSubscribeS767S0100000_16;
import Y.AObjectS496S0100000_16;
import Y.ARunnableS153S0200000_16;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.setting.EnablePreReleaseGPUResource;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.EmbaddedWindowInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.vesdk.runtime.VEMem;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0R8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C695070R8c implements C0R5G, ByteXGenericLifecycleObserver {
    public final ICaptureSessionService a;
    public final C694390R5m b;
    public long c;
    public final FragmentActivity d;
    public final Intent e;
    public final LifecycleOwner f;
    public final InterfaceC690560Qw7 g;
    public final AwemeRecordControlComponent h;
    public final ShortVideoContext i;
    public final RecordStage j;
    public ObjectContainer k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC694960R7r> f2061m = new ArrayList();
    public AbstractC695140R8j n = null;
    public C0R8X o = null;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            processActionOnResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            removeObserver();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private void processActionOnResume() {
        AbstractC695140R8j abstractC695140R8j = this.n;
        if (abstractC695140R8j != null) {
            this.j.LIZ(abstractC695140R8j, this.o);
        }
        removeObserver();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void removeObserver() {
        this.n = null;
        this.o = null;
        this.f.getLifecycle().removeObserver(this);
    }

    public final boolean LJI() {
        long j;
        ShortVideoContext shortVideoContext = this.i;
        if (shortVideoContext.b.k) {
            return false;
        }
        String str = ShortVideoConfig.LJJIIZI;
        if (shortVideoContext.LJJIL()) {
            j = 1000;
        } else {
            j = 0;
        }
        if (this.i.LJII() >= j) {
            return false;
        }
        return true;
    }

    @Override // X.C0R5G
    public final void LIZ(RecordDuetComponent.AnonymousClass8 anonymousClass8) {
        ((ArrayList) this.f2061m).add(anonymousClass8);
    }

    public static boolean LIZLLL(ShortVideoContext shortVideoContext) {
        if (C701330RWe.LJJLIIIJJI(shortVideoContext) || shortVideoContext.b.y == 1) {
            return false;
        }
        if (shortVideoContext.LJLLLL()) {
            return shortVideoContext.isMuted();
        }
        return shortVideoContext.isMuted();
    }

    public static String LJ(ShortVideoContext shortVideoContext) {
        List<EmbaddedWindowInfo> list;
        String path = shortVideoContext.b.j.sv().getPath();
        Integer numValueOf = Integer.valueOf((int) shortVideoContext.b.i);
        Integer numValueOf2 = Integer.valueOf(shortVideoContext.b.d);
        Integer numValueOf3 = Integer.valueOf(shortVideoContext.b.e);
        if (shortVideoContext.LJLLLL()) {
            list = shortVideoContext.b.s.l;
        } else {
            list = null;
        }
        return C1280490jJk.LIZ(path, numValueOf, numValueOf2, numValueOf3, list);
    }

    public AbstractC695140R8j<?> LIZJ(C0RXF c0rxf) {
        AObjectS496S0100000_16 aObjectS496S0100000_16 = new AObjectS496S0100000_16(this, 3);
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) this.k.LJIILIIL(null, InterfaceC690940Qwj.class);
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) this.k.LJIILIIL(null, RecordRatioApiComponent.class);
        this.k.LJIILIIL(null, Intent.class);
        return new C695120R8h(c0rxf, interfaceC690940Qwj, aObjectS496S0100000_16, recordRatioApiComponent);
    }

    @Override // X.C0R5G
    public void LIZIZ(C0R5P c0r5p) {
        ShortVideoContext shortVideoContext = this.i;
        EditorMobHelper.LIZJ(shortVideoContext.F, shortVideoContext.getEditReportModel().getShootWay(), this.i.getEditReportModel().getContentType(), "multi_segment_shoot");
        this.l = c0r5p.LIZ;
        if (this.b.Yk1()) {
            this.h.getClass();
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "GoNextFactoryFactory", "doGoNext has already go next");
            return;
        }
        long jLJFF = C0RE4.LJFF(this.i.U6);
        if (LJI() || (jLJFF > 0 && this.i.LJII() < jLJFF)) {
            if (jLJFF > 0) {
                FragmentActivity fragmentActivity = this.d;
                CreativeStyleToastFactory.LIZJ(fragmentActivity, String.format(fragmentActivity.getString(R.string.__res_0x7f1121f4), Long.valueOf(jLJFF / 1000)));
            } else if (!this.i.LJLLLL()) {
                FragmentActivity fragmentActivity2 = this.d;
                CreativeStyleToastFactory.LIZJ(fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f11b778));
            }
            this.h.W0(false);
            RuntimeBehaviorManager.LIZLLL("record_error", "3", "is short");
            this.h.getClass();
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "GoNextFactoryFactory", "doGoNext tooShort");
            return;
        }
        Iterator it = ((ArrayList) this.f2061m).iterator();
        while (it.hasNext()) {
            InterfaceC694960R7r interfaceC694960R7r = (InterfaceC694960R7r) it.next();
            if (interfaceC694960R7r.LIZ(c0r5p)) {
                this.h.W0(false);
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doGoNext intercepted by:");
                sb.append(interfaceC694960R7r.getClass().getName());
                C1G59.LJIILJJIL(c1339120kqJ, "GoNextFactoryFactory", StringBuilderCache.release(sb));
                return;
            }
        }
        this.b.Zk1("GoNextFactoryFactory#startDoStartConcatCommandEventHandlerFactory", true);
        this.c = System.currentTimeMillis();
        if (this.i.b.y == 1) {
            this.a.getMediaController().enableAudio(true);
        }
        if (this.i.LIZ()) {
            if (this.i.isMuted()) {
                this.a.getMediaController().enableAudio(false);
            } else {
                this.a.getMediaController().enableAudio(true);
            }
        }
        if (C685550Qo2.LIZ(this.i) && this.i.b.s.g) {
            float[] fArrLJJIJL = this.a.getMediaController().LJJIJL();
            if (fArrLJJIJL.length == 2) {
                float f = fArrLJJIJL[0];
                if (f != 0.0f) {
                    float f2 = fArrLJJIJL[1];
                    if (f2 != 0.0f) {
                        DuetContext duetContext = this.i.b.s;
                        duetContext.e = f;
                        duetContext.f = f2;
                    }
                }
            }
        }
        C695260R8v c695260R8vLJJ = this.g.aE().LJJ();
        c695260R8vLJJ.LIZ = this.i.b.j.sv().getPath();
        c695260R8vLJJ.LIZIZ = this.i.b.j.M4().getPath();
        c695260R8vLJJ.LJ = this.a.getMediaController();
        c695260R8vLJJ.LIZLLL = false;
        c695260R8vLJJ.LJI = true;
        c695260R8vLJJ.LJII = VEMem.getInstance().inLowMemMode();
        c695260R8vLJJ.LJFF = EnablePreReleaseGPUResource.enable();
        c695260R8vLJJ.LIZJ = LJ(this.i);
        c695260R8vLJJ.LIZ(new C0R91() { // from class: X.0R8S
            @Override // X.C0R91
            public final void LIZ(int i, String str, String str2, String str3) {
                C695070R8c c695070R8c = this.LIZ;
                c695070R8c.getClass();
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiEditLog: concat statusCode");
                sb2.append(i);
                C1G59.LJIILIIL(c1339120kqJ2, StringBuilderCache.release(sb2));
                C695040R7z c695040R7z = new C695040R7z(str, str2, str3, i);
                c695070R8c.h.U.LIZ();
                Observable.zip(Observable.create(new AOSubscribeS767S0100000_16(c695070R8c.i, 1)), Observable.create(new AOSubscribeS52S1200000_16(c695070R8c, c695070R8c.i, str3, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()), Observable.create(new AOSubscribeS365S0200000_16(c695070R8c, c695040R7z, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()), new Function3() { // from class: X.0R8V
                    @Override // io.reactivex.functions.Function3
                    public final Object apply(Object obj, Object obj2, Object obj3) {
                        return new C0R8W((Optional) obj, (Optional) obj2, obj3);
                    }
                }).subscribe(new AConsumerS275S0200000_16(c695070R8c, c695040R7z, 1), C548001y7.a);
            }
        }, new C1764500vuP(new ASRecorderWorkspaceProvider(this.i.b.j)), LIZLLL(this.i));
    }

    public C695070R8c(InterfaceC690560Qw7 interfaceC690560Qw7, AwemeRecordControlComponent awemeRecordControlComponent, ObjectContainer objectContainer) {
        FragmentActivity fragmentActivity = (FragmentActivity) objectContainer.LJII(null, FragmentActivity.class);
        this.d = fragmentActivity;
        this.e = (Intent) objectContainer.LJII(null, Intent.class);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) objectContainer.LJII(null, LifecycleOwner.class);
        this.f = lifecycleOwner;
        this.g = interfaceC690560Qw7;
        this.h = awemeRecordControlComponent;
        this.a = interfaceC690560Qw7.l0();
        this.i = (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class);
        this.j = (RecordStage) objectContainer.LJII(null, RecordStage.class);
        this.k = objectContainer;
        Lazy lazy = SCreationConfig.LIZ;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(SCreationConfig.LIZ() ? lifecycleOwner : fragmentActivity);
        QmiHandler.setName2(handlerC285110Azi, "GoNextFactoryFactory_<init>_mHandler");
        this.b = (C694390R5m) C0R63.LIZJ(objectContainer, fragmentActivity).get(C694390R5m.class);
        handlerC285110Azi.post(new ARunnableS153S0200000_16(this, objectContainer, 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData LJFF(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r14, java.lang.String r15, java.lang.String r16, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r17) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C695070R8c.LJFF(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, java.lang.String, java.lang.String, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService):com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData");
    }
}
