package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render.RenderTaskAIManagerV2;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryTextData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2325431Fta implements InterfaceC2325621Ftt, InterfaceC2326041FuZ {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2325571Fto LIZIZ;
    public final String LIZJ;
    public final C2325391FtW LIZLLL;
    public final InterfaceC2325041Fsx LJ;
    public final Function0<Unit> LJFF;
    public final C2326511FvK LJI;
    public final C2325121Ft5 LJII;
    public C2324941Fsn LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC2325621Ftt
    public final void LJFF() {
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIIJ(C1919830zww data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJII() {
        this.LIZIZ.LJIIZILJ();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIILL() {
        this.LIZIZ.LJIILLIIL();
    }

    public final void LJJIII() {
        this.LIZIZ.LJJIFFI(this.LIZLLL, this);
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LIZJ() {
        this.LJFF.invoke();
        this.LIZIZ.LJI(this);
    }

    public final C2324921Fsl LJJII() {
        return (C2324921Fsl) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIILLIIL() {
        int i;
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        InterfaceC2325571Fto interfaceC2325571Fto = this.LIZIZ;
        Lazy lazy = DataUtil.LIZ;
        if (Intrinsics.areEqual(LJJII().LIZ.LIZLLL, BuiltinFetcher.BUILTIN_DIR)) {
            i = 4;
        } else {
            i = -1;
        }
        interfaceC2325571Fto.LIZLLL(new C2325911FuM(new C2325811FuC(null, i, false, false), "local_text_-2147483648", 1), LJJII());
    }

    @Override // X.InterfaceC2326041FuZ
    public final void LJIILIIL(long j) {
        this.LJ.LIZ(j);
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIIIZ(C2324321Frn card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZIZ.LJIJ(card);
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIIL(C19913012ov data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LJJ(data);
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LIZ(List<C2324321Frn> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ.LJ(list, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LIZIZ(List<C2324321Frn> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJIILLIIL();
        this.LIZIZ.LJII(list, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJ(C14QC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LJIIIZ(data, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJI(C14QC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILLIIL();
        this.LIZIZ.LIZJ(data, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIIJJI(List<C2324321Frn> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ.LJFF(list, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIJ(C212602181t data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILLIIL();
        this.LIZIZ.LJIILL(data, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIJI(C212603181u data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILLIIL();
        this.LIZIZ.LJIJI(data, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIJJ(C2301081EvP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILLIIL();
        this.LIZIZ.LJJIIJ(data, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJJ(C1919830zww data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILLIIL();
        this.LIZIZ.LJJI(data, LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJJI(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        long jLIZIZ = this.LJI.LIZIZ();
        this.LIZIZ.LJIILIIL(jLIZIZ, data);
        this.LJ.LIZJ(new HistoryTextData(data, jLIZIZ), C1353620lDh.LIZ());
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LIZLLL(String data) {
        String str;
        int i;
        C2324911Fsk c2324911Fsk;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJIIJ = false;
        InterfaceC2325571Fto interfaceC2325571Fto = this.LIZIZ;
        Lazy lazy = DataUtil.LIZ;
        C2324921Fsl c2324921FslLJJII = LJJII();
        if (c2324921FslLJJII != null && (c2324911Fsk = c2324921FslLJJII.LIZ) != null) {
            str = c2324911Fsk.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, BuiltinFetcher.BUILTIN_DIR)) {
            i = 4;
        } else {
            i = -1;
        }
        interfaceC2325571Fto.LIZLLL(new C2325911FuM(new C2325811FuC(data, i, false, false), "local_text_-2147483648", this.LJIIJ ? 1 : 0), LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIJJLI(String data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC2325571Fto interfaceC2325571Fto = this.LIZIZ;
        Lazy lazy = DataUtil.LIZ;
        if (Intrinsics.areEqual(LJJII().LIZ.LIZLLL, BuiltinFetcher.BUILTIN_DIR)) {
            i = 4;
        } else {
            i = -1;
        }
        interfaceC2325571Fto.LJIIIIZZ(new C2325911FuM(new C2325811FuC(data, i, false, false), "local_text_-2147483648", this.LJIIJ ? 1 : 0), LJJII());
        LJJIII();
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIIIIZZ(C2325921FuN chatInfo) {
        String str;
        Intrinsics.checkNotNullParameter(chatInfo, "chatInfo");
        C2324911Fsk c2324911Fsk = LJJII().LIZ;
        c2324911Fsk.LJFF = chatInfo.LIZJ;
        if (chatInfo.LIZIZ == 0) {
            str = "online";
        } else {
            str = BuiltinFetcher.BUILTIN_DIR;
        }
        c2324911Fsk.LIZLLL = str;
        c2324911Fsk.LJ = chatInfo.LIZ;
        c2324911Fsk.LJI = chatInfo.LIZLLL;
        C2325781Fu9 c2325781Fu9 = new C2325781Fu9();
        c2325781Fu9.LJ = this.LIZLLL.LIZLLL.LJII;
        c2325781Fu9.LIZLLL = LJJII().LIZ.LIZ;
        c2325781Fu9.LJFF = LJJII().LIZ.LJII;
        c2325781Fu9.LJI = LJJII().LIZ.LJIIIIZZ;
        c2325781Fu9.LJII = LJJII().LIZ.LJIIIZ;
        c2325781Fu9.LJIIIIZZ = LJJII().LIZ.LJIIJ;
        c2325781Fu9.LJIIIZ = LJJII().LIZ.LJ;
        c2325781Fu9.LJIIJ = LJJII().LIZ.LIZLLL;
        c2325781Fu9.LIZJ(this.LIZ, null, null);
    }

    @Override // X.InterfaceC2325621Ftt
    public final void LJIIZILJ(C1918750zvC processInfo) {
        String str;
        Intrinsics.checkNotNullParameter(processInfo, "processInfo");
        C083F c083f = processInfo.LIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (c083f != null && c083f.LIZ() != null && processInfo.LIZ.LIZIZ() > 0 && (str = LJJII().LIZ.LIZIZ) != null) {
            this.LJ.LJFF(processInfo.LIZ.LIZIZ(), str, processInfo.LIZ.LIZ());
        }
        C2325121Ft5 c2325121Ft5 = this.LJII;
        Map<String, String> map = processInfo.LIZIZ;
        if (map != null) {
            C2325121Ft5.LJ.put(c2325121Ft5.LIZ, map);
        } else {
            C2325121Ft5.LJ.remove(c2325121Ft5.LIZ);
        }
        Keva keva = c2325121Ft5.LIZIZ;
        Intrinsics.checkNotNullParameter(keva, "keva");
        if (map != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        }
        keva.storeString("commerce_key_pass_through_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // X.InterfaceC2326041FuZ
    public final void LJIL(Function1<? super C2324941Fsn, ? extends InterfaceC2326081Fud> handle) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        C2324921Fsl c2324921FslLJJII = LJJII();
        String str = c2324921FslLJJII.LIZ.LIZIZ;
        if (str == null) {
            return;
        }
        C2324941Fsn c2324941Fsn = this.LJIIIIZZ;
        if (c2324941Fsn == null) {
            C2324911Fsk c2324911Fsk = c2324921FslLJJII.LIZ;
            c2324941Fsn = new C2324941Fsn(c2324911Fsk.LJII, c2324911Fsk.LJIIIIZZ, c2324911Fsk.LJIIIZ, c2324911Fsk.LJIIJ, c2324911Fsk.LJIIJJI, c2324911Fsk.LIZLLL, c2324911Fsk.LJ, c2324911Fsk.LJFF, c2324911Fsk.LJI, c2324911Fsk.LJIIL, c2324921FslLJJII.LIZIZ, c2324921FslLJJII.LIZLLL, this.LJI.LIZIZ());
            if (1 != 0) {
                this.LJIIIIZZ = c2324941Fsn;
                this.LJ.LIZJ(c2324941Fsn, str);
            }
        }
        InterfaceC2326081Fud interfaceC2326081FudInvoke = handle.invoke(c2324941Fsn);
        if (interfaceC2326081FudInvoke.getId() == c2324941Fsn.getId() && (interfaceC2326081FudInvoke instanceof C2324941Fsn)) {
            this.LJIIIIZZ = (C2324941Fsn) interfaceC2326081FudInvoke;
        }
        this.LJ.LIZJ(interfaceC2326081FudInvoke, str);
    }

    @Override // X.InterfaceC2326041FuZ
    public final void LJIILJJIL(long j, Function1<? super InterfaceC2326081Fud, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ.LIZLLL(j, callback);
    }

    public C2325431Fta(Context context, InterfaceC2325041Fsx historyOperator, RenderTaskAIManagerV2 renderManager, C2326511FvK snowFlake, C2325121Ft5 sessionHolder, C2325391FtW sendMessage, ShoppingGuideViewModel shoppingGuideViewModel, String sessionId, Function0 onNetworkEnd) {
        Intrinsics.checkNotNullParameter(renderManager, "renderManager");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sendMessage, "sendMessage");
        Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
        Intrinsics.checkNotNullParameter(onNetworkEnd, "onNetworkEnd");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        Intrinsics.checkNotNullParameter(sessionHolder, "sessionHolder");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = renderManager;
        this.LIZJ = sessionId;
        this.LIZLLL = sendMessage;
        this.LJ = historyOperator;
        this.LJFF = onNetworkEnd;
        this.LJI = snowFlake;
        this.LJII = sessionHolder;
        renderManager.LJJIJ();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 171));
    }
}
