package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.pitaya.AdRankDepend;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.impl.recommend.AwemeRankSimpleModel;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRDataProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13FI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FI implements C03I3 {
    public final C13F5 LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final TransmitHandler LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1293370jeW
    public final String LIZIZ() {
        return LJIIJ().LJIJJ();
    }

    public final AdPitayaReRankClientAbModel LJIIIZ() {
        return (AdPitayaReRankClientAbModel) this.LIZIZ.getValue();
    }

    public final RFRDataProvider LJIIJ() {
        return (RFRDataProvider) this.LJFF.getValue();
    }

    public final C13FG<Aweme, AwemeRankSimpleModel> LJIIJJI() {
        return (C13FG) this.LJI.getValue();
    }

    @Override // X.C03I3
    public final void LIZLLL() {
        LJIIJ().getClass();
        Integer curIndex = this.LIZ.getCurIndex();
        if (curIndex != null) {
            int iIntValue = curIndex.intValue();
            if (LJIIIZ().LJIIIZ() && iIntValue >= LJIIJ().LJIJI()) {
                LJIIJJI().LIZLLL(LJIIIIZZ(3, null));
            }
        }
    }

    public final void LJIIL() {
        if (LJIIIZ().LJIJJ()) {
            QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
            this.LJ.postDelayed(new Runnable() { // from class: X.13FK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    Integer curIndex = this.a.LIZ.getCurIndex();
                    if (curIndex != null) {
                        iIntValue = curIndex.intValue();
                    } else {
                        iIntValue = -10;
                    }
                    if (!AppMonitor.INSTANCE.isAppBackground() && iIntValue >= this.a.LJIIJ().LJIJI()) {
                        this.a.LJIIJJI().LIZLLL(this.a.LJIIIIZZ(2, null));
                    }
                    this.a.LJIIL();
                }
            }, LJIIIZ().LJJIIZ() * 1000);
        }
    }

    @Override // X.InterfaceC1293370jeW
    public final void LJ(String pitayaFeature) {
        Intrinsics.checkNotNullParameter(pitayaFeature, "pitayaFeature");
        RFRDataProvider rFRDataProviderLJIIJ = LJIIJ();
        rFRDataProviderLJIIJ.getClass();
        rFRDataProviderLJIIJ.LIZ = pitayaFeature;
    }

    @Override // X.C03I3
    public final void onCompletedPlay(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        LJIIJ().getClass();
        Integer curIndex = this.LIZ.getCurIndex();
        if (curIndex != null) {
            int iIntValue = curIndex.intValue();
            if (LJIIIZ().LJFF() && iIntValue >= LJIIJ().LJIJI()) {
                LJIIJJI().LIZLLL(LJIIIIZZ(1, null));
            }
        }
    }

    public C13FI(AdRankDepend fragmentPanelRef) {
        Intrinsics.checkNotNullParameter(fragmentPanelRef, "fragmentPanelRef");
        this.LIZ = fragmentPanelRef;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(812));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(813));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 242));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RFRDelegate_<init>_handler");
        this.LJ = transmitHandler;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 243));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 244));
    }

    @Override // X.InterfaceC1293320jeR
    public final void LJII(int i, int i2) {
        LJIIJ().LJII(i, i2);
    }

    @Override // X.InterfaceC1293320jeR
    public final void LIZ(Integer num, List list) {
        Set<String> set = C13FH.LIZ;
        C13FH.LIZ(LJIIJJI());
        LJIIJ().LIZ(num, list);
    }

    @Override // X.C03I3
    public final void LIZJ(int i, Aweme aweme) throws JSONException {
        LJIIJ().LIZJ(i, aweme);
        if (i >= LJIIJ().LJIJI()) {
            if (LJIIIZ().LJIIZILJ()) {
                LJIIJJI().LIZLLL(LJIIIIZZ(0, null));
            }
            LJIIL();
        }
    }

    public final C13GR LJIIIIZZ(int i, JSONObject jSONObject) {
        C13GR c13gr = new C13GR(i, LJIIJJI().LIZ.LIZ, (String) this.LIZLLL.getValue(), ((C13FP) this.LIZJ.getValue()).LIZIZ(), jSONObject, null, 32);
        c13gr.LIZ = LJIIJ().LJI;
        return c13gr;
    }
}
