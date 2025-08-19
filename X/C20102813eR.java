package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13eR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20102813eR implements InterfaceC20103613eZ, InterfaceC20099413dt {
    public OnUIPlayListenerImpl LIZJ;
    public ISimPlayer LIZLLL;
    public List<InterfaceC20103613eZ> LIZ = new ArrayList();
    public List<InterfaceC20099413dt> LIZIZ = new ArrayList();
    public final Stack<String> LJI = new Stack<>();
    public C20103913ec LJFF = new C20103913ec();
    public C20103313eW LJ = new C20103313eW();

    @Override // X.InterfaceC20103613eZ
    public final /* synthetic */ IPlayListener LIZJ() {
        return null;
    }

    @Override // X.InterfaceC20103613eZ
    public final void pause() {
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC20103613eZ) it.next()).pause();
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void resume() {
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC20103613eZ) it.next()).resume();
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void stop() {
        OnUIPlayListenerImpl onUIPlayListenerImpl;
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC20103613eZ interfaceC20103613eZ = (InterfaceC20103613eZ) it.next();
            interfaceC20103613eZ.stop();
            if (interfaceC20103613eZ.LIZJ() != null && (onUIPlayListenerImpl = this.LIZJ) != null) {
                ((CopyOnWriteArrayList) onUIPlayListenerImpl.d).remove(interfaceC20103613eZ.LIZJ());
            }
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void release() {
        C20103313eW c20103313eW = this.LJ;
        if (c20103313eW != null) {
            c20103313eW.LIZJ = null;
            c20103313eW.LIZIZ.clear();
        }
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC20103613eZ interfaceC20103613eZ = (InterfaceC20103613eZ) it.next();
            interfaceC20103613eZ.release();
            if (interfaceC20103613eZ.LIZJ() != null) {
                OnUIPlayListenerImpl onUIPlayListenerImpl = this.LIZJ;
                ((CopyOnWriteArrayList) onUIPlayListenerImpl.d).remove(interfaceC20103613eZ.LIZJ());
            }
        }
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZIZ).clear();
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    @Override // X.InterfaceC20103613eZ
    public final void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator<InterfaceC20103613eZ> it = list.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(interfaceC20091213cZ);
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void LIZLLL(InterfaceC20091213cZ interfaceC20091213cZ) {
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator<InterfaceC20103613eZ> it = list.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(interfaceC20091213cZ);
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void LJ(InterfaceC20091213cZ interfaceC20091213cZ) {
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC20103613eZ) it.next()).LJ(interfaceC20091213cZ);
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void LJFF(List<InterfaceC20076613aD> list) {
        C20103313eW c20103313eW = this.LJ;
        if (c20103313eW != null) {
            c20103313eW.getClass();
            if (list != null && list.size() != 0) {
                c20103313eW.LIZIZ.addAll(list);
            }
        }
        List<InterfaceC20103613eZ> list2 = this.LIZ;
        if (list2 == null) {
            return;
        }
        Iterator<InterfaceC20103613eZ> it = list2.iterator();
        while (it.hasNext()) {
            it.next().LJFF(list);
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
        OnUIPlayListenerImpl onUIPlayListenerImpl;
        int i;
        C20103313eW c20103313eW = this.LJ;
        if (c20103313eW != null && c20103313eW.LIZIZ.size() != 0) {
            boolean z = false;
            if (interfaceC20076613aD != null) {
                int i2 = 0;
                while (i2 < c20103313eW.LIZIZ.size()) {
                    if (TextUtils.equals(c20103313eW.LIZIZ.get(i2).getKey(), interfaceC20076613aD.getKey())) {
                        if (i2 == -1 || (i = c20103313eW.LIZ) == -1 || i2 > i) {
                            z = true;
                        }
                        c20103313eW.LIZLLL = z;
                        c20103313eW.LIZ = i2;
                        c20103313eW.LIZJ = interfaceC20076613aD;
                    } else {
                        i2++;
                    }
                }
                i2 = -1;
                z = true;
                c20103313eW.LIZLLL = z;
                c20103313eW.LIZ = i2;
                c20103313eW.LIZJ = interfaceC20076613aD;
            } else {
                i2 = -1;
                z = true;
                c20103313eW.LIZLLL = z;
                c20103313eW.LIZ = i2;
                c20103313eW.LIZJ = interfaceC20076613aD;
            }
        }
        List<InterfaceC20103613eZ> list = this.LIZ;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC20103613eZ interfaceC20103613eZ = (InterfaceC20103613eZ) it.next();
            interfaceC20103613eZ.LIZ(interfaceC20076613aD);
            if (interfaceC20103613eZ.LIZJ() != null && (onUIPlayListenerImpl = this.LIZJ) != null) {
                IPlayListener iPlayListenerLIZJ = interfaceC20103613eZ.LIZJ();
                if (!((CopyOnWriteArrayList) onUIPlayListenerImpl.d).contains(iPlayListenerLIZJ)) {
                    ((CopyOnWriteArrayList) onUIPlayListenerImpl.d).add(iPlayListenerLIZJ);
                }
            }
        }
    }

    public final void LJII(AbstractC20103013eT abstractC20103013eT) {
        if (abstractC20103013eT.LJIIL() && !((ArrayList) this.LIZ).contains(abstractC20103013eT)) {
            SimRadar.keyScan("StrategyManager", "registerStrategy", abstractC20103013eT.getClass().getSimpleName());
            abstractC20103013eT.LJIIIIZZ(this.LIZLLL);
            abstractC20103013eT.LJII(this.LIZJ);
            C20103913ec c20103913ec = this.LJFF;
            abstractC20103013eT.LIZIZ = c20103913ec;
            if (!((CopyOnWriteArrayList) c20103913ec.LIZ).contains(abstractC20103013eT)) {
                ((CopyOnWriteArrayList) c20103913ec.LIZ).add(abstractC20103013eT);
            }
            abstractC20103013eT.LIZLLL = this.LJI;
            abstractC20103013eT.LIZ = this.LJ;
            if (abstractC20103013eT.LJIIJ() != null && !((ArrayList) this.LIZIZ).contains(abstractC20103013eT.LJIIJ())) {
                ((ArrayList) this.LIZIZ).add(abstractC20103013eT.LJIIJ());
            }
            ((ArrayList) this.LIZ).add(abstractC20103013eT);
        }
    }

    @Override // X.InterfaceC20103613eZ
    public final void LJI(String str, List<InterfaceC20076613aD> list) {
        C20103313eW c20103313eW = this.LJ;
        if (c20103313eW != null) {
            c20103313eW.getClass();
            if (str != null && list != null && list.size() != 0) {
                c20103313eW.LIZ = -1;
                c20103313eW.LIZIZ.clear();
                c20103313eW.LIZIZ.addAll(list);
            }
        }
        List<InterfaceC20103613eZ> list2 = this.LIZ;
        if (list2 == null) {
            return;
        }
        Iterator<InterfaceC20103613eZ> it = list2.iterator();
        while (it.hasNext()) {
            it.next().LJI(str, list);
        }
    }

    public C20102813eR(final C1675980tbd c1675980tbd, ISimPlayer iSimPlayer, final OnUIPlayListenerImpl onUIPlayListenerImpl) {
        this.LIZJ = onUIPlayListenerImpl;
        this.LIZLLL = iSimPlayer;
        LJII(new AbstractC20103013eT() { // from class: X.13aW
            @Override // X.AbstractC20103013eT
            public final boolean LJIIL() {
                return true;
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
                if (interfaceC20076613aD != null) {
                    SimRadar.keyScan("PlayerImpl", "play", interfaceC20076613aD.LIZIZ(), interfaceC20076613aD.getKey());
                }
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LJFF(List<InterfaceC20076613aD> list) {
                if (list != null) {
                    SimRadar.keyScan("PlayerImpl", "appendPlayList", "size", Integer.valueOf(list.size()));
                }
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LJI(String str, List<InterfaceC20076613aD> list) {
                if (list != null) {
                    SimRadar.keyScan("PlayerImpl", "setPlayList", "sceneID", str, "size", Integer.valueOf(list.size()));
                }
            }
        });
        LJII(new AbstractC20103013eT(onUIPlayListenerImpl) { // from class: X.13ee
            public C20104013ed LJ;
            public C20103713ea LJFF;
            public final OnPreRenderListener LJI;
            public OnUIPlayListenerImpl LJII;

            @Override // X.AbstractC20103013eT
            public final boolean LJIIL() {
                return true;
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void pause() {
                InterfaceC20104213ef interfaceC20104213ef;
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null && (interfaceC20104213ef = c20104013ed.LIZ) != null) {
                    interfaceC20104213ef.pause();
                }
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void resume() {
                InterfaceC20104213ef interfaceC20104213ef;
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null && (interfaceC20104213ef = c20104013ed.LIZ) != null) {
                    interfaceC20104213ef.resume();
                }
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void release() {
                super.release();
                OnUIPlayListenerImpl onUIPlayListenerImpl2 = this.LJII;
                if (onUIPlayListenerImpl2 != null) {
                    ((CopyOnWriteArrayList) onUIPlayListenerImpl2.d).remove(this.LJFF);
                }
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null) {
                    C20105113eo c20105113eo = c20104013ed.LIZJ.LIZIZ;
                    Iterator<C0ODB> it = c20105113eo.LIZ.keySet().iterator();
                    while (it.hasNext()) {
                        InterfaceC20105613et relatedSurfaceHolder = it.next().getRelatedSurfaceHolder();
                        if (relatedSurfaceHolder != null) {
                            relatedSurfaceHolder.release();
                        }
                    }
                    c20105113eo.LIZ.clear();
                }
            }

            {
                this.LJI = onUIPlayListenerImpl;
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
                InterfaceC20104213ef interfaceC20104213ef;
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null && (interfaceC20104213ef = c20104013ed.LIZ) != null) {
                    interfaceC20104213ef.LIZ(interfaceC20076613aD);
                }
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
                InterfaceC20104213ef interfaceC20104213ef;
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null && (interfaceC20104213ef = c20104013ed.LIZ) != null) {
                    interfaceC20104213ef.LIZIZ(interfaceC20091213cZ);
                }
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LJ(InterfaceC20091213cZ interfaceC20091213cZ) {
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed == null) {
                    return;
                }
                c20104013ed.LIZ.LJ(interfaceC20091213cZ);
            }

            @Override // X.AbstractC20103013eT
            public final void LJIIIIZZ(ISimPlayer iSimPlayer2) {
                this.LIZJ = iSimPlayer2;
                this.LJ = new C20104013ed(iSimPlayer2);
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LIZLLL(InterfaceC20091213cZ interfaceC20091213cZ) {
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed == null) {
                    return;
                }
                if (interfaceC20091213cZ.getPlayViewContainer() != null) {
                    c20104013ed.LIZ = c20104013ed.LIZJ;
                } else {
                    c20104013ed.LIZ = c20104013ed.LIZIZ;
                }
                c20104013ed.LIZ.LIZLLL(interfaceC20091213cZ);
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20104613ej
            public void onReceiveEvent(InterfaceC19899312mi interfaceC19899312mi) {
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null && (interfaceC19899312mi instanceof C20104313eg)) {
                    C20104513ei c20104513ei = ((C20104313eg) interfaceC19899312mi).LIZ;
                    InterfaceC20104213ef interfaceC20104213ef = c20104013ed.LIZ;
                    if (interfaceC20104213ef != null) {
                        interfaceC20104213ef.LJFF(c20104513ei);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.13ea, java.lang.Object] */
            @Override // X.AbstractC20103013eT
            public final void LJII(OnUIPlayListenerImpl onUIPlayListenerImpl2) {
                this.LJII = onUIPlayListenerImpl2;
                ?? r2 = new C1312200k8t(this.LIZJ, this.LJ) { // from class: X.13ea
                    public final ISimPlayer a;
                    public final C20104013ed b;

                    @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                    }

                    {
                        this.a = iSimPlayer;
                        this.b = c20104013ed;
                    }

                    @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        boolean z;
                        InterfaceC20104213ef interfaceC20104213ef;
                        if (this.a.getVideoInfoProvider().LJIILL() != 6 && this.a.getVideoInfoProvider().LJIILL() != 4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onRenderFirstFrame softwareDecode: ");
                        sb.append(z);
                        StringBuilderCache.release(sb);
                        if (z && (interfaceC20104213ef = this.b.LIZ) != null) {
                            interfaceC20104213ef.LJI();
                        }
                    }
                };
                this.LJFF = r2;
                if (!((CopyOnWriteArrayList) onUIPlayListenerImpl2.d).contains(r2)) {
                    ((CopyOnWriteArrayList) onUIPlayListenerImpl2.d).add(r2);
                }
                C20104013ed c20104013ed = this.LJ;
                if (c20104013ed != null) {
                    OnPreRenderListener onPreRenderListener = this.LJI;
                    InterfaceC20104213ef interfaceC20104213ef = c20104013ed.LIZ;
                    if (interfaceC20104213ef != null) {
                        interfaceC20104213ef.LIZJ(onPreRenderListener);
                    }
                    c20104013ed.LIZJ.LJFF = onPreRenderListener;
                    c20104013ed.LIZIZ.LIZJ = onPreRenderListener;
                }
            }
        });
        LJII(new C20102713eQ(c1675980tbd));
        LJII(new AbstractC20103013eT(c1675980tbd) { // from class: X.13aX
            public final C1675980tbd LJ;
            public final C1319310kKM LJFF;
            public final C20094313d4 LJI;

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final IPlayListener LIZJ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20103013eT
            public final InterfaceC20099413dt LJIIJ() {
                return this.LJI;
            }

            @Override // X.AbstractC20103013eT
            public final boolean LJIIL() {
                this.LJ.getClass();
                return false;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0kKM] */
            /* JADX WARN: Type inference failed for: r0v2, types: [X.13d4] */
            {
                Intrinsics.checkNotNullParameter(c1675980tbd, "playerParams");
                this.LJ = c1675980tbd;
                this.LJFF = new IPlayListener() { // from class: X.0kKM
                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z) {
                        IPlayListener.CC.$default$onBuffering(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBuffering(boolean z) {
                        IPlayListener.CC.$default$onBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onDecoderBuffering(boolean z) {
                        IPlayListener.CC.$default$onDecoderBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPausePlay(String str) {
                        IPlayListener.CC.$default$onPausePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str) {
                        IPlayListener.CC.$default$onPlayCompleted(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str, int i) {
                        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                        IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                        IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayPause(String str) {
                        IPlayListener.CC.$default$onPlayPause(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayPrepare(String str) {
                        IPlayListener.CC.$default$onPlayPrepare(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayProgressChange(float f) {
                        IPlayListener.CC.$default$onPlayProgressChange(this, f);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                        IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayRelease(String str) {
                        IPlayListener.CC.$default$onPlayRelease(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayStop(String str) {
                        IPlayListener.CC.$default$onPlayStop(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlaying(String str) {
                        IPlayListener.CC.$default$onPlaying(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                    public final /* synthetic */ void onPreRenderReady(String str) {
                        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        IPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onResumePlay(String str) {
                        IPlayListener.CC.$default$onResumePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                        IPlayListener.CC.$default$onSeekEnd(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                        IPlayListener.CC.$default$onSeekStart(this, str, i, f);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPreparePlay(String str) {
                        IPlayListener.CC.$default$onPreparePlay(this, str);
                        C20078613aX c20078613aX = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPreparePlay:");
                        sb.append(LJIIIZ());
                        StringBuilderCache.release(sb);
                        c20078613aX.getClass();
                        C13J7.LIZ().LJJJJLI(LJIIIZ());
                    }
                };
                this.LJI = new InterfaceC20099413dt() { // from class: X.13d4
                };
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LJFF(List<InterfaceC20076613aD> list) {
                List listLJIILIIL = LJIILIIL(list);
                if (listLJIILIIL != null) {
                    C13J7.LIZ().LJJIJL(LJIIIZ(), false, false, listLJIILIIL);
                }
            }

            public static List LJIILIIL(List list) {
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    SimVideoUrlModel simVideoUrlModelLIZ = C20062613Vd.LIZ(C13ZU.LIZJ((InterfaceC20076613aD) it.next()), Config.getInstance().getPlayerType());
                    Intrinsics.checkNotNull(simVideoUrlModelLIZ);
                    arrayList.add(simVideoUrlModelLIZ);
                }
                return arrayList;
            }

            @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
            public final void LJI(String str, List<InterfaceC20076613aD> list) {
                List listLJIILIIL = LJIILIIL(list);
                if (listLJIILIIL != null) {
                    C13J7.LIZ().LJJIJL(LJIIIZ(), true, true, listLJIILIIL);
                }
            }
        });
        LJII(new C20103813eb());
        LJII(new C20102913eS());
    }
}
