package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1689480txP extends AbstractC1685710trK implements C09DR {
    public final C1689470txO d;
    public final C1689490txQ e;
    public final C1689730txo f;
    public final C1689680txj g;
    public final C1689700txl h;
    public final C1685050tqG i;
    public final C1685060tqH j;
    public final C1689600txb k;
    public final C1689500txR l;

    @Override // X.InterfaceC1685720trL
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1685720trL
    public final void LJJLIIJ() {
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJIIZ() {
        super.LJJIIZ();
    }

    @Override // X.InterfaceC1687590tuM
    public final IResolution[] LIZ() {
        return this.d.LIZ();
    }

    @Override // X.InterfaceC1689670txi
    public final ManualResolution LJI() {
        return this.e.LJI();
    }

    @Override // X.InterfaceC1687590tuM
    public final ManualResolution[] LJII() {
        return this.d.LJII();
    }

    @Override // X.InterfaceC20120713hK
    public final int LJIILIIL() {
        return this.l.LJIILIIL();
    }

    @Override // X.InterfaceC1689670txi
    public final int LJIILJJIL() {
        return this.e.LJIILJJIL();
    }

    @Override // X.InterfaceC1689670txi
    public final float LJIJI() {
        return this.e.LJIJI();
    }

    @Override // X.InterfaceC1689670txi
    public final SimVideoUrlModel LJJII() {
        return this.e.LJJII();
    }

    @Override // X.InterfaceC1689670txi
    public final int LJJIIZI() {
        return this.e.LJJIIZI();
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LJJLIIIIJ() {
        return this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LJJLIIIJJIZ() {
        return this.l.LJJLIIIJJIZ();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LJJLIIIJL() {
        return this.l.LJJLIIIJL();
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LJJLL() {
        return this.e.LJJLL();
    }

    @Override // X.InterfaceC1689510txS
    public final C1689700txl LJLI() {
        C1689700txl c1689700txl = this.h;
        c1689700txl.getClass();
        return c1689700txl;
    }

    @Override // X.InterfaceC1689550txW
    public final C1689730txo LJLIIL() {
        C1689730txo c1689730txo = this.f;
        c1689730txo.getClass();
        return c1689730txo;
    }

    @Override // X.InterfaceC1689630txe
    public final boolean LJLJI() {
        return this.i.LJLJI();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LJLJJL() {
        return this.l.LJLJJL();
    }

    @Override // X.InterfaceC1689670txi
    public final DashPlayInfo LJLJJLL() {
        return this.e.LJLJJLL();
    }

    @Override // X.InterfaceC1689550txW
    public final C1689730txo LJLLLL() {
        C1689730txo c1689730txo = this.f;
        c1689730txo.getClass();
        return c1689730txo;
    }

    @Override // X.InterfaceC1689670txi
    public final String LJZI() {
        return this.e.LJZI();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LLD() {
        return this.l.LLD();
    }

    @Override // X.InterfaceC20120713hK
    public final ISimPlayer.IPlayState LLII() {
        return this.l.LLII();
    }

    @Override // X.InterfaceC20120713hK
    public final void LLIIIL() {
        this.l.LLIIIL();
    }

    @Override // X.InterfaceC1689670txi
    public final long LLIILZL() {
        return this.e.LLIILZL();
    }

    @Override // X.InterfaceC1689670txi
    public final long getCurrentPosition() {
        return this.e.getCurrentPosition();
    }

    @Override // X.InterfaceC1689670txi
    public final IResolution getCurrentResolution() {
        return this.e.getCurrentResolution();
    }

    @Override // X.InterfaceC1687590tuM
    public final long getDuration() {
        return this.d.getDuration();
    }

    @Override // X.InterfaceC1687590tuM
    public final int getHeight() {
        return this.d.getHeight();
    }

    @Override // X.InterfaceC1689550txW
    public final OnUIPlayListener getOnUIPlayListener() {
        C1689730txo c1689730txo = this.f;
        c1689730txo.getClass();
        return c1689730txo;
    }

    @Override // X.InterfaceC1689630txe
    public final DPlayerState getPlayerState() {
        return this.i.k;
    }

    @Override // X.InterfaceC1689670txi
    public final String getPlayerVersion() {
        return this.e.getPlayerVersion();
    }

    @Override // X.InterfaceC1689670txi
    public final float getSpeed() {
        return this.e.getSpeed();
    }

    @Override // X.InterfaceC1689670txi
    public final String getTraceId() {
        return this.e.getTraceId();
    }

    @Override // X.InterfaceC1689670txi
    public final ISimPlayer.IVideoInfoProvider getVideoInfoProvider() {
        return this.e.getVideoInfoProvider();
    }

    @Override // X.InterfaceC1687590tuM
    public final int getWidth() {
        return this.d.getWidth();
    }

    @Override // X.InterfaceC1689670txi
    public final boolean isLoop() {
        return this.e.isLoop();
    }

    @Override // X.InterfaceC1689670txi
    public final boolean isMute() {
        return this.e.isMute();
    }

    @Override // X.InterfaceC1689630txe
    public final boolean isPaused() {
        return this.i.isPaused();
    }

    @Override // X.InterfaceC1689630txe
    public final boolean isPlaying() {
        return this.i.isPlaying();
    }

    @Override // X.InterfaceC1689630txe
    public final boolean isReleased() {
        return this.i.isReleased();
    }

    @Override // X.C09DR
    public final C1689490txQ getPlayInfo() {
        if (!this.e.LJJLIIIIJ()) {
            return null;
        }
        return this.e;
    }

    @Override // X.C09DR
    public final C1689470txO getVideoInfo() {
        if (!this.e.LJJLIIIIJ()) {
            return null;
        }
        return this.d;
    }

    public final void LLJJ() {
        List<C1689540txV> list;
        AbstractC1685700trJ abstractC1685700trJ;
        C1689520txT c1689520txT = this.a.LJIJJ;
        if (c1689520txT != null && (list = c1689520txT.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C1689540txV) next).LIZ instanceof InterfaceC1685740trN) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC1685720trL interfaceC1685720trL = ((C1689540txV) it2.next()).LIZ;
                if (interfaceC1685720trL != null) {
                    ((ArrayList) this.c).add(interfaceC1685720trL);
                    if ((interfaceC1685720trL instanceof AbstractC1685700trJ) && (abstractC1685700trJ = (AbstractC1685700trJ) interfaceC1685720trL) != null) {
                        List<InterfaceC1685720trL> list2 = this.b;
                        Intrinsics.checkNotNullParameter(list2, "<set-?>");
                        abstractC1685700trJ.b = list2;
                    }
                }
            }
        }
        if (this.a.LJIJJLI.LIZLLL) {
            this.f.LJLZ(this.i);
        }
        if (this.a.LJIJJLI.LIZJ) {
            this.f.LJLZ(this.j);
        }
    }

    @Override // X.InterfaceC20120713hK
    public final int LJLIIIL(String str) {
        return this.l.LJLIIIL(str);
    }

    @Override // X.InterfaceC1685720trL
    public final void LJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LLIFFJFJJ(String str) {
        return this.l.LLIFFJFJJ(str);
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LLIZLLLIL(String str) {
        return this.e.LLIZLLLIL(str);
    }

    @Override // X.InterfaceC1689510txS
    public final void LJJJJJ(C20058813Tr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.LJJJJJ(listener);
    }

    @Override // X.InterfaceC1689550txW
    public final void LJJJJLL(OnPreRenderListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.LJJJJLL(listener);
    }

    @Override // X.InterfaceC1689510txS
    public final void LJJJZ(InterfaceC1689720txn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.LJJJZ(listener);
    }

    @Override // X.InterfaceC1685730trM
    public final void LJJLIIIJLLLLLLLZ(InterfaceC1685070tqI provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.j.LJJLIIIJLLLLLLLZ(provider);
    }

    @Override // X.InterfaceC1689510txS
    public final void LLFII(C20058813Tr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.LLFII(listener);
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public void LLIIJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LLIIJLIL(config);
        LLJJ();
    }

    @Override // X.InterfaceC1689630txe
    public final void LLIIL(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.i.LLIIL(newState);
    }

    @Override // X.InterfaceC1689510txS
    public final void LLILLIZIL(C20120613hJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.LLILLIZIL(listener);
    }

    @Override // X.InterfaceC1689510txS
    public final void LLJI(InterfaceC1689720txn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.LLJI(listener);
    }

    @Override // X.InterfaceC1689550txW
    public final void LJL(C2399981IqX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener = ");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DBasePlayAbility", "removePlayListenerAndSyncSimPlayer", StringBuilderCache.release(sb), null, 48);
        this.f.LJL(listener);
    }

    @Override // X.InterfaceC1689550txW
    public final void LJLZ(InterfaceC1689750txq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener = ");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DBasePlayAbility", "addPlayListener", StringBuilderCache.release(sb), null, 48);
        this.f.LJLZ(listener);
    }

    @Override // X.InterfaceC1689550txW
    public final void LLIIZ(InterfaceC1689750txq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener = ");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DBasePlayAbility", "addPlayListenerAndSyncSimPlayer", StringBuilderCache.release(sb), null, 48);
        this.f.LLIIZ(listener);
    }

    @Override // X.InterfaceC1689550txW
    public final void LLJIJIL(InterfaceC1689750txq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener = ");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DBasePlayAbility", "removePlayListener", StringBuilderCache.release(sb), null, 48);
        this.f.LLJIJIL(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1689480txP(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        C1689470txO c1689470txO = new C1689470txO(clientConfig);
        LLJILLL(c1689470txO);
        this.d = c1689470txO;
        C1689490txQ c1689490txQ = new C1689490txQ(clientConfig);
        LLJILLL(c1689490txQ);
        this.e = c1689490txQ;
        C1689730txo c1689730txo = new C1689730txo(clientConfig);
        LLJILLL(c1689730txo);
        this.f = c1689730txo;
        C1689680txj c1689680txj = new C1689680txj(clientConfig);
        LLJILLL(c1689680txj);
        this.g = c1689680txj;
        C1689700txl c1689700txl = new C1689700txl(clientConfig);
        LLJILLL(c1689700txl);
        this.h = c1689700txl;
        C1685050tqG c1685050tqG = new C1685050tqG(clientConfig);
        LLJILLL(c1685050tqG);
        this.i = c1685050tqG;
        C1685060tqH c1685060tqH = new C1685060tqH(clientConfig);
        LLJILLL(c1685060tqH);
        this.j = c1685060tqH;
        C1689600txb c1689600txb = new C1689600txb(clientConfig);
        LLJILLL(c1689600txb);
        this.k = c1689600txb;
        C1689500txR c1689500txR = new C1689500txR(clientConfig);
        LLJILLL(c1689500txR);
        this.l = c1689500txR;
        LLJJ();
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LJJIIJ(String str, String str2) {
        return this.e.LJJIIJ(str, str2);
    }
}
