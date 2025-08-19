package X;

import Y.ARunnableS368S0100000_32;
import android.content.Context;
import android.os.Handler;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.effect.utils.VideoGiftLinkMonitor;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftMemoryHelper;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.0sgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640370sgC {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public final C1640360sgB LIZJ;
    public final C1640430sgI LIZLLL;
    public final InterfaceC2354451GzI LJ;
    public InterfaceC1640390sgE LJFF;
    public final InterfaceC1639980sfZ LJI;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public EffectMessage LJIIL;
    public int LJIILIIL;
    public final ARunnableS368S0100000_32 LJII = new ARunnableS368S0100000_32(this, 18);
    public boolean LJIIIIZZ = true;
    public final GiftMemoryHelper LJIILJJIL = new GiftMemoryHelper();

    public final void LIZJ() {
        ReadOnlyProperty readOnlyProperty = C1640800sgt.LJIL;
        KProperty<?>[] kPropertyArr = C1640800sgt.LIZ;
        if (((C1640420sgH) readOnlyProperty.getValue(null, kPropertyArr[21])).LIZ) {
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJII);
            long j = ((C1640420sgH) readOnlyProperty.getValue(null, kPropertyArr[21])).LIZIZ;
            Handler handlerLIZIZ = GlobalHandler.LIZIZ();
            ARunnableS368S0100000_32 aRunnableS368S0100000_32 = this.LJII;
            if (j <= 0) {
                j = 15000;
            }
            handlerLIZIZ.postDelayed(aRunnableS368S0100000_32, j);
        }
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("controller release() called with [");
        sb.append(this.LJFF);
        sb.append("]");
        C21223317um.LIZ("GiftCtlManager", StringBuilderCache.release(sb));
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJII);
        InterfaceC1640390sgE interfaceC1640390sgE = this.LJFF;
        if (interfaceC1640390sgE != null) {
            interfaceC1640390sgE.LJI();
            this.LJFF.LJIIIZ();
            this.LJFF.LJII();
            this.LJFF.LIZJ(this.LIZIZ);
        }
        this.LJFF = null;
        this.LJIIL = null;
        this.LJIILIIL = 0;
        C2354311Gz4.LIZLLL().release(this.LIZ.hashCode());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0sgI] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0sgB] */
    public C1640370sgC(Context context, FrameLayout frameLayout, final C1634810sXE c1634810sXE, final C1639720sf9 c1639720sf9, InterfaceC1639980sfZ interfaceC1639980sfZ, C1640060sfh c1640060sfh) {
        this.LIZ = context;
        this.LIZIZ = frameLayout;
        this.LJ = c1640060sfh;
        this.LJI = interfaceC1639980sfZ;
        this.LIZLLL = new InterfaceC1640440sgJ() { // from class: X.0sgI
            @Override // X.InterfaceC1640440sgJ
            public final void onProgress(long j) {
                InterfaceC1640440sgJ interfaceC1640440sgJ = c1639720sf9;
                if (interfaceC1640440sgJ != null) {
                    interfaceC1640440sgJ.onProgress(j);
                }
            }
        };
        this.LIZJ = new InterfaceC1606650rno() { // from class: X.0sgB
            @Override // X.InterfaceC1606650rno
            public final /* synthetic */ void onFirstFrame() {
            }

            @Override // X.InterfaceC1606650rno
            public final void onStart() throws JSONException {
                this.LIZIZ.LJIIIIZZ = false;
                InterfaceC1606650rno interfaceC1606650rno = c1634810sXE;
                if (interfaceC1606650rno != null) {
                    interfaceC1606650rno.onStart();
                }
                this.LIZIZ.LJIILJJIL.LIZIZ(null);
                C1640370sgC c1640370sgC = this.LIZIZ;
                C1642800sk7.LJJI(c1640370sgC.LJIIIZ, "onStart", c1640370sgC.LJIIIIZZ);
            }

            @Override // X.InterfaceC1606650rno
            public final void onEnd() throws JSONException {
                this.LIZIZ.LJIIIIZZ = true;
                InterfaceC1606650rno interfaceC1606650rno = c1634810sXE;
                if (interfaceC1606650rno != null) {
                    interfaceC1606650rno.onEnd();
                }
                this.LIZIZ.LJIILJJIL.LIZ();
                C1640370sgC c1640370sgC = this.LIZIZ;
                C1642800sk7.LJJI(c1640370sgC.LJIIIZ, "effect_play_end", c1640370sgC.LJIIIIZZ);
                this.LIZIZ.LIZJ();
                VideoGiftLinkMonitor.Event event = VideoGiftLinkMonitor.Event.playcontroller_end;
                C1640370sgC c1640370sgC2 = this.LIZIZ;
                VideoGiftLinkMonitor.LIZ(event, c1640370sgC2.LJIIIZ, c1640370sgC2.LJIIJ, c1640370sgC2.LJIIJJI);
            }

            @Override // X.InterfaceC1606650rno
            public final void onStop() throws JSONException {
                this.LIZIZ.LJIIIIZZ = true;
                InterfaceC1606650rno interfaceC1606650rno = c1634810sXE;
                if (interfaceC1606650rno != null) {
                    interfaceC1606650rno.onStop();
                }
                this.LIZIZ.LJIILJJIL.LIZ();
                C1640370sgC c1640370sgC = this.LIZIZ;
                C1642800sk7.LJJI(c1640370sgC.LJIIIZ, "onStop", c1640370sgC.LJIIIIZZ);
                VideoGiftLinkMonitor.Event event = VideoGiftLinkMonitor.Event.playcontroller_end;
                C1640370sgC c1640370sgC2 = this.LIZIZ;
                VideoGiftLinkMonitor.LIZ(event, c1640370sgC2.LJIIIZ, c1640370sgC2.LJIIJ, c1640370sgC2.LJIIJJI);
                this.LIZIZ.LIZJ();
            }

            @Override // X.InterfaceC1606650rno
            public final void LIZIZ(Map<String, String> metrics) {
                Map<String, String> map = this.LIZIZ.LJIILJJIL.LIZIZ;
                if (map != null) {
                    ((HashMap) metrics).putAll(map);
                    this.LIZIZ.LJIILJJIL.LIZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ.LJIILIIL);
                sb.append("");
                ((HashMap) metrics).put("mask_src_size", StringBuilderCache.release(sb));
                EffectMessage effectMessage = this.LIZIZ.LJIIL;
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(metrics);
                C1645650soi.LIZ(linkedHashMap, effectMessage);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                new C20924216nd(c1611370rvQYP0);
                ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_gift_effect_play_metrics", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }

            @Override // X.InterfaceC1606650rno
            public final void LIZ(int i, int i2) throws JSONException {
                C1642800sk7.LJJI(this.LIZIZ.LJIIIZ, "onFileLoaded", false);
            }

            @Override // X.InterfaceC1606650rno
            public final void LIZJ(float f, float f2, float f3, float f4) throws JSONException {
                InterfaceC1606650rno interfaceC1606650rno = c1634810sXE;
                if (interfaceC1606650rno != null) {
                    interfaceC1606650rno.LIZJ(f, f2, f3, f4);
                }
                C1642800sk7.LJJI(this.LIZIZ.LJIIIZ, "updateTextEffectPosition", false);
            }
        };
    }

    public final boolean LIZIZ(String str, long j, long j2, long j3, List<MaskSrc> list, C1639810sfI c1639810sfI, String str2, EffectMessage effectMessage) throws JSONException {
        InterfaceC1640390sgE interfaceC1640390sgE;
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJII);
        if (this.LJFF == null) {
            InterfaceC1640390sgE interfaceC1640390sgE2 = ((IGiftService) ServiceManager.getService(IGiftService.class)).giftPlayControllerManager().get(this.LIZ.hashCode());
            this.LJFF = interfaceC1640390sgE2;
            if (interfaceC1640390sgE2 == null && (this.LIZ instanceof FragmentActivity)) {
                this.LJFF = ((IGiftService) ServiceManager.getService(IGiftService.class)).giftPlayControllerManager().LIZ(this.LIZ.hashCode(), (FragmentActivity) this.LIZ);
            }
            InterfaceC1640390sgE interfaceC1640390sgE3 = this.LJFF;
            if (interfaceC1640390sgE3 == null) {
                interfaceC1640390sgE = null;
            } else {
                interfaceC1640390sgE3.LJIIIIZZ(this.LIZJ);
                if (!C1640800sgt.LIZLLL().LIZ) {
                    this.LJFF.LJIIJJI(this.LIZLLL);
                }
                this.LJFF.LJIIJ(this.LJ);
                this.LJFF.LIZ(this.LIZIZ);
                interfaceC1640390sgE = this.LJFF;
            }
        } else {
            interfaceC1640390sgE = this.LJFF;
        }
        if (interfaceC1640390sgE == null) {
            C21223317um.LIZLLL("GiftCtlManager", "play gift video fail, because player is null.");
            C1642800sk7.LJIL("play gift video fail, because player is null", str2);
            return false;
        }
        this.LJIIIZ = j;
        this.LJIIJ = j2;
        this.LJIIJJI = j3;
        this.LJIIL = effectMessage;
        this.LJIILIIL = list.size();
        VideoGiftLinkMonitor.LIZ(VideoGiftLinkMonitor.Event.playcontroller_start, this.LJIIIZ, this.LJIIJ, this.LJIIJJI);
        for (MaskSrc maskSrc : list) {
            if (maskSrc.getType() == 0) {
                interfaceC1640390sgE.LJ(maskSrc.getTextSize(), maskSrc.getName(), maskSrc.getText(), maskSrc.getTextColor(), maskSrc.isBold());
            } else if (maskSrc.getType() == 1) {
                interfaceC1640390sgE.LIZLLL(maskSrc.getBitmap(), maskSrc.getName());
            }
        }
        interfaceC1640390sgE.LJIIL(c1639810sfI);
        int iLJFF = interfaceC1640390sgE.LJFF(j, str);
        C1642800sk7.LJJIFFI(iLJFF, j, j2, j3);
        if (iLJFF != 12 && iLJFF != 0) {
            return false;
        }
        return true;
    }
}
