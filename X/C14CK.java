package X;

import Y.AObserverS270S0100000_40;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.ab.AdSpecialCardLoadTimeExp;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.insertionad.AdVideoPlayerState;
import com.ss.android.ugc.aweme.ad.insertionad.state.CardState;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14CK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CK implements InterfaceC202502145h {
    public static final /* synthetic */ int LJIIJJI = 0;
    public C202506145l LIZ;
    public C1567930qnM LIZIZ;
    public Context LIZJ;
    public Aweme LIZLLL;
    public C215109190e LJ;
    public C1032900csP LJFF;
    public C14CM LJI;
    public final TransmitHandler LJII;
    public final AObserverS270S0100000_40 LJIIIIZZ;
    public final C14CL LJIIIZ;
    public final C14CN LJIIJ;

    @Override // X.InterfaceC202502145h
    public final void onShow() {
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " onShow ");
        FeedRawAdLogServiceImpl.LJLLI().LJFF(this.LIZJ, this.LIZLLL);
        LJ();
    }

    @Override // X.InterfaceC202502145h
    public final void onUnBind() {
        AwemeRawAd awemeRawAdLIZIZ;
        LJFF();
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1033020csb.LIZ(awemeRawAdLIZIZ, "component_destroy", null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14CN] */
    public C14CK() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdLongVideoInsertCardComponent_<init>_oBindHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = new AObserverS270S0100000_40(this, 21);
        this.LJIIIZ = new C14CL(this);
        this.LJIIJ = new Runnable() { // from class: X.14CN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AdALogHelper.LIZIZ("AdSpecialCardComponent", " showDelayRunnable ");
                this.a.LJ();
            }
        };
    }

    public final void LJFF() {
        C1673830tYA<Boolean> c1673830tYA;
        C1567930qnM c1567930qnM = this.LIZIZ;
        if (c1567930qnM != null && (c1673830tYA = c1567930qnM.b) != null) {
            c1673830tYA.removeObserver(this.LJIIIIZZ);
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
        C1032900csP c1032900csP = this.LJFF;
        if (c1032900csP != null) {
            c1032900csP.LIZJ();
        }
        this.LJFF = null;
        C215109190e c215109190e = this.LJ;
        if (c215109190e != null) {
            c215109190e.LIZIZ();
        }
        this.LJ = null;
        C14CM c14cm = this.LJI;
        if (c14cm != null) {
            c14cm.LIZIZ();
        }
        this.LJI = null;
    }

    @Override // X.InterfaceC202502145h
    public final void onLoad() {
        AwemeRawAd awemeRawAdLIZIZ;
        InterfaceC215114190j interfaceC215114190j;
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " onLoad ");
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1033020csb.LIZ(awemeRawAdLIZIZ, "component_load", null);
        C14CM c14cm = this.LJI;
        if (c14cm != null) {
            AdALogHelper.LIZIZ("AdSpecialCardComponent", "InsertCardStateManager: onLoadStart");
            c14cm.LIZIZ = System.currentTimeMillis();
            c14cm.LIZ = CardState.CARD_START;
        }
        C215109190e c215109190e = this.LJ;
        if (c215109190e != null && (interfaceC215114190j = c215109190e.LJ) != null) {
            interfaceC215114190j.render();
        }
    }

    public final void LJ() {
        C14CM c14cm = this.LJI;
        if (c14cm != null) {
            C14CL callback = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(callback, "callback");
            AdALogHelper.LIZIZ("AdSpecialCardComponent", "InsertCardStateManager: onShow");
            long jCurrentTimeMillis = System.currentTimeMillis() - c14cm.LIZIZ;
            CardState cardState = c14cm.LIZ;
            CardState cardState2 = CardState.CARD_READY;
            if (cardState == cardState2) {
                callback.LIZ();
                return;
            }
            CardState cardState3 = CardState.CARD_FAIL;
            if (cardState == cardState3) {
                callback.LIZJ();
                return;
            }
            if (jCurrentTimeMillis >= 0) {
                Lazy lazy = AdSpecialCardLoadTimeExp.LIZ;
                if (jCurrentTimeMillis < ((Number) lazy.getValue()).intValue()) {
                    c14cm.LIZ = CardState.CARD_DELAY;
                    callback.LIZIZ(((Number) lazy.getValue()).intValue() - jCurrentTimeMillis);
                    return;
                }
            }
            if (c14cm.LIZ == cardState2) {
                callback.LIZ();
            } else {
                c14cm.LIZ = cardState3;
                callback.LIZJ();
            }
        }
    }

    @Override // X.InterfaceC202502145h
    public final void onHide() {
        AwemeRawAd awemeRawAdLIZIZ;
        CardState cardState;
        AwemeRawAd awemeRawAdLIZIZ2;
        InterfaceC215114190j interfaceC215114190j;
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " onHide ");
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1033020csb.LIZ(awemeRawAdLIZIZ, "show_over", null);
        C14CM c14cm = this.LJI;
        if (c14cm != null) {
            cardState = c14cm.LIZ;
        } else {
            cardState = null;
        }
        if (cardState == CardState.CARD_SUCCESS) {
            AdALogHelper.LIZIZ("AdSpecialCardComponent", " hideMannorComponent ");
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            C1033020csb.LIZ(awemeRawAdLIZIZ2, "othershow_over", null);
            C215109190e c215109190e = this.LJ;
            if (c215109190e != null && (interfaceC215114190j = c215109190e.LJ) != null) {
                interfaceC215114190j.be();
                return;
            }
            return;
        }
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " hideDowngradeComponent ");
        C1032900csP c1032900csP = this.LJFF;
        if (c1032900csP == null) {
            return;
        }
        c1032900csP.LIZIZ();
    }

    @Override // X.InterfaceC202502145h
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" updateWidth = ");
        sb.append(i);
        sb.append(' ');
        AdALogHelper.LIZIZ("AdSpecialCardComponent", StringBuilderCache.release(sb));
        C215109190e c215109190e = this.LJ;
        if (c215109190e != null) {
            c215109190e.LIZJ(i);
        }
        C1032900csP c1032900csP = this.LJFF;
        if (c1032900csP != null) {
            c1032900csP.LIZLLL(i);
        }
    }

    @Override // X.InterfaceC202502145h
    public final void LIZIZ(AdVideoPlayerState value) {
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        Aweme aweme = this.LIZLLL;
        switch (C202498145d.LIZ[value.ordinal()]) {
            case 1:
                str = "play";
                break;
            case 2:
                str = "play_pause";
                break;
            case 3:
                str = "play_over";
                break;
            case 4:
                str = "play_failed";
                break;
            case 5:
                str = "play_continue";
                break;
            case 6:
                str = "play_break";
                break;
            case 7:
                str = "";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (str.length() > 0) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C1033020csb.LIZ(awemeRawAdLIZIZ, str, null);
        }
    }

    @Override // X.InterfaceC202502145h
    public final void LIZJ(C202506145l c202506145l) {
        AwemeRawAd awemeRawAdLIZIZ;
        Fragment fragment;
        C1567930qnM c1567930qnM;
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ2;
        Fragment fragment2;
        C1673830tYA<Boolean> c1673830tYA;
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " onBind ");
        if (c202506145l.LIZ != null && c202506145l.LIZIZ != null && c202506145l.LIZJ != null && c202506145l.LIZLLL != null && c202506145l.LJ != null) {
            Aweme aweme = this.LIZLLL;
            String microAppUrl = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C1033020csb.LIZ(awemeRawAdLIZIZ, "component_init", null);
            this.LIZ = c202506145l;
            Context context = c202506145l.LIZ;
            this.LIZJ = context;
            Aweme aweme2 = c202506145l.LIZIZ;
            this.LIZLLL = aweme2;
            C21615119bm c21615119bm = c202506145l.LJIIIIZZ;
            if (c21615119bm != null) {
                c21615119bm.LIZJ(context, aweme2);
            }
            LJFF();
            C202506145l c202506145l2 = this.LIZ;
            if (c202506145l2 != null) {
                fragment = c202506145l2.LIZJ;
            } else {
                fragment = null;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1567930qnM = (C1567930qnM) viewModelProviderLIZ.get(C1567930qnM.class);
            } else {
                c1567930qnM = null;
            }
            this.LIZIZ = c1567930qnM;
            C202506145l c202506145l3 = this.LIZ;
            if (c202506145l3 != null && (fragment2 = c202506145l3.LIZJ) != null && c1567930qnM != null && (c1673830tYA = c1567930qnM.b) != null) {
                c1673830tYA.observe(fragment2, this.LJIIIIZZ, false);
            }
            if (this.LJI == null) {
                this.LJI = new C14CM();
            }
            C215109190e c215109190e = new C215109190e();
            this.LJ = c215109190e;
            C202506145l c202506145l4 = this.LIZ;
            if (c202506145l4 != null) {
                c215109190e.LIZ(c202506145l4, this.LJI);
            }
            C202506145l c202506145l5 = this.LIZ;
            if (c202506145l5 != null) {
                C1032900csP c1032900csP = new C1032900csP(c202506145l5);
                this.LJFF = c1032900csP;
                c1032900csP.LIZ();
            }
            Aweme aweme3 = this.LIZLLL;
            if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                openUrl = awemeRawAdLIZIZ2.getOpenUrl();
                microAppUrl = awemeRawAdLIZIZ2.getMicroAppUrl();
            } else {
                openUrl = null;
            }
            if (BdpApiUtils.isAppBrandSchema(openUrl)) {
                MiniAppServiceProxy.inst().getService().preloadMiniApp(openUrl);
                return;
            } else {
                if (!BdpApiUtils.isAppBrandSchema(microAppUrl)) {
                    return;
                }
                MiniAppServiceProxy.inst().getService().preloadMiniApp(microAppUrl);
                return;
            }
        }
        AdALogHelper.LIZJ("AdSpecialCardComponent", "initCardData params is null");
    }

    @Override // X.InterfaceC202502145h
    public final void LIZLLL(Long l, String str) {
        String aid;
        C1567930qnM c1567930qnM;
        C1673830tYA<Long> c1673830tYA;
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && l != null && l.longValue() > 0 && (c1567930qnM = this.LIZIZ) != null && (c1673830tYA = c1567930qnM.a) != null) {
            c1673830tYA.setValue(l);
        }
    }
}
