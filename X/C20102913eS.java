package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.13eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20102913eS extends AbstractC20103013eT {
    public List<Double> LJFF;
    public boolean[] LJI;
    public final boolean LJ = true;
    public final C20103213eV LJII = new C1312200k8t() { // from class: X.13eV
        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            C20102913eS c20102913eS = this.a;
            if (c20102913eS.LJFF == null) {
                C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
                c20102913eS.LJFF = Arrays.asList(Double.valueOf(1000.0d));
            }
            List<Double> list = c20102913eS.LJFF;
            if (list != null && list.size() != 0) {
                c20102913eS.LJI = new boolean[c20102913eS.LJFF.size()];
            } else {
                c20102913eS.LJI = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayProgressTrigger reset, target:");
            sb.append(c20102913eS.LJFF);
            sb.append(", record:");
            Object obj = c20102913eS.LJI;
            if (obj == null) {
                obj = "null";
            }
            sb.append(obj);
            StringBuilderCache.release(sb);
            C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
            this.a.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("triggered by onRenderFirstFrame. sourceId:");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            C20102913eS c20102913eS2 = this.a;
            c20102913eS2.LJIILIIL(0, c20102913eS2.LJ);
        }

        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public final void onBufferedPercent(String str, long j, int i) {
            C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
            if (i < 90) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggered by onBufferedPercent. percent not enough, return. sourceId:");
                sb.append(str);
                sb.append(" percent:");
                sb.append(i);
                StringBuilderCache.release(sb);
                return;
            }
            this.a.getClass();
            C20102913eS c20102913eS = this.a;
            c20102913eS.LJIILIIL(2, c20102913eS.LJ);
        }

        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public final void onPlayProgressChange(String str, long j, long j2) {
            C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggered by onPlayProgressChange. switch not open, return. sourceId:");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    };
    public final C20104413eh LJIIIIZZ = new InterfaceC20099413dt() { // from class: X.13eh
    };

    @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
    public final IPlayListener LIZJ() {
        return this.LJII;
    }

    @Override // X.AbstractC20103013eT
    public final InterfaceC20099413dt LJIIJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC20103013eT
    public final boolean LJIIL() {
        C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
        return true;
    }

    @Override // X.AbstractC20103013eT
    public final void LJIIIIZZ(ISimPlayer iSimPlayer) {
        this.LIZJ = iSimPlayer;
    }

    @Override // X.AbstractC20103013eT, X.InterfaceC20104613ej
    public void onReceiveEvent(InterfaceC19899312mi interfaceC19899312mi) {
        if (interfaceC19899312mi instanceof C19899212mh) {
            LJIILIIL(3, this.LJ);
        } else {
            if (!(interfaceC19899312mi instanceof C19899412mj)) {
                return;
            }
            C19899412mj c19899412mj = (C19899412mj) interfaceC19899312mi;
            if (c19899412mj.LIZIZ != c19899412mj.LIZJ) {
                return;
            }
            LJIILIIL(3, this.LJ);
        }
    }

    public final void LJIILIIL(int i, boolean z) {
        List listLIZ;
        InterfaceC20076613aD interfaceC20076613aD;
        C20103313eW c20103313eW = (C20103313eW) this.LIZ;
        InterfaceC20076613aD interfaceC20076613aD2 = c20103313eW.LIZJ;
        if (interfaceC20076613aD2 == null) {
            String.format("triggerPreRender. currentPlayRequest null, return. type:%s, isBelowCurrent:%s", Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        if (z) {
            listLIZ = c20103313eW.LIZ(0, 1);
        } else {
            listLIZ = c20103313eW.LIZ(1, 0);
        }
        if (listLIZ != null && listLIZ.size() > 0 && (interfaceC20076613aD = (InterfaceC20076613aD) listLIZ.get(0)) != null) {
            if (i == 1) {
                C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
            }
            List<InterfaceC20079613ah> listLJIIIIZZ = interfaceC20076613aD.LJIIIIZZ();
            if (listLJIIIIZZ != null && listLJIIIIZZ.size() != 0) {
                C13ZU.LIZLLL(interfaceC20076613aD, listLJIIIIZZ.get(0));
                C01VX.LIZ().getConfig().getSimPlayerConfig().getPreRenderConfig().getClass();
                LJIIJJI(new C20104313eg(new C20104513ei(interfaceC20076613aD, z, i)));
                String.format("triggerPreRender. trigger successfully. type:%s, isBelowCurrent:%s, aid:%s, current:%s", Integer.valueOf(i), Boolean.valueOf(z), interfaceC20076613aD.getKey(), interfaceC20076613aD2.getKey());
                return;
            }
            String.format("triggerPreRender. playItems null, return. type:%s, isBelowCurrent:%s", Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        String.format("triggerPreRender. preRenderTarget null, return. type:%s, isBelowCurrent:%s", Integer.valueOf(i), Boolean.valueOf(z));
    }
}
