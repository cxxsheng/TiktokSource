package X;

import Y.ACListenerS40S0200000_28;
import Y.AObjectS181S0100000_44;
import Y.AObjectS2S0001000_9;
import Y.AObjectS333S0100000_44;
import Y.AObjectS522S0100000_44;
import Y.ARunnableS11S0210000_44;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.ab.ImageAdCardNativeExperiment;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.commercialize.utils.AdHalfWebPageKeyBoardController;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer;
import com.ss.android.ugc.aweme.commercialize.views.cards.AdHalfWebPageFragment;
import com.ss.android.ugc.aweme.commercialize.views.cards.native_card.BaseAdCardNativeView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1955, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1955 implements C10VM, InterfaceC215292197f {
    public String LIZ = "3";
    public InterfaceC1573060qvd<AwemeRawAd> LIZIZ;
    public Context LIZJ;
    public Aweme LIZLLL;
    public int LJ;
    public AdHalfWebPageContainer LJFF;
    public AdHalfWebPageMaskLayer LJI;
    public Fragment LJII;
    public FragmentManager LJIIIIZZ;
    public View LJIIIZ;
    public C195K LJIIJ;
    public C195Y LJIIJJI;
    public AdHalfWebPageContainer LJIIL;
    public AdHalfWebPageMaskLayer LJIILIIL;
    public FragmentManager LJIILJJIL;
    public C195K LJIILL;
    public AnonymousClass1957 LJIILLIIL;
    public String LJIIZILJ;
    public TransmitHandler LJIJ;
    public ARunnableS380S0100000_44 LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public AdHalfWebPageKeyBoardController LJIL;
    public InterfaceC1555710qTe LJJ;
    public C195V LJJI;
    public boolean LJJIFFI;
    public String LJJII;
    public boolean LJJIII;
    public int LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public int LJJIJIIJI;
    public C1673740tY1 LJJIJIIJIL;
    public C1572540qun LJJIJIL;
    public C195J LJJIJL;
    public C1572910qvO LJJIJLIJ;
    public C1567840qnD LJJIL;
    public C2052207u9 LJJIZ;
    public C1573050qvc LJJJ;
    public final AnonymousClass1924 LJJJI;
    public final AObjectS181S0100000_44 LJJJIL;
    public final AObjectS181S0100000_44 LJJJJ;
    public final AObjectS181S0100000_44 LJJJJI;
    public final AObjectS181S0100000_44 LJJJJIZL;
    public final AObjectS181S0100000_44 LJJJJJ;
    public final AObjectS181S0100000_44 LJJJJJL;
    public final AObjectS181S0100000_44 LJJJJL;
    public final AObjectS181S0100000_44 LJJJJLI;
    public final AObjectS181S0100000_44 LJJJJLL;
    public final AObjectS181S0100000_44 LJJJJZ;
    public final AObjectS181S0100000_44 LJJJJZI;

    @Override // X.InterfaceC215292197f
    public final void onChanged() {
        if (this.LJFF != null && this.LJIIIZ != null) {
            ThreadUtils.LIZJ(250L, new Runnable() { // from class: X.195S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass1955 anonymousClass1955 = this.a;
                    AnonymousClass1938.LIZ(anonymousClass1955.LJFF, anonymousClass1955.LJIIIZ);
                }
            });
        }
    }

    public final void LJIIJ() {
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        if (this.LJIJI != null && this.LJIJJLI > 0) {
            long j = this.LJIJJ;
            if (j > 0) {
                this.LJIJJ = j - (System.currentTimeMillis() - this.LJIJJLI);
                QmiHandler.removeCallbacks2(this.LJIJ, this.LJIJI);
            }
        }
    }

    public final void LJIIL() {
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        if (this.LJIJI != null && this.LJIJJ > 0 && this.LJIJJLI > 0) {
            this.LJIJJLI = System.currentTimeMillis();
            QmiHandler.removeCallbacks2(this.LJIJ, this.LJIJI);
            this.LJIJ.postDelayed(this.LJIJI, this.LJIJJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r6 = this;
            X.195K r1 = r6.LJIIJ
            r5 = 0
            if (r1 == 0) goto L57
            boolean r0 = r1.loadSuccess()
            r4 = 1
            if (r0 == 0) goto L12
            boolean r0 = r1.loadError()
            if (r0 == 0) goto L1e
        L12:
            boolean r0 = r1.loadLynxSuccess()
            if (r0 == 0) goto L55
            boolean r0 = r1.loadLynxError()
            if (r0 != 0) goto L55
        L1e:
            r3 = 1
        L1f:
            X.195Y r1 = r6.LJIIJJI
            boolean r0 = r1 instanceof X.AnonymousClass1957
            if (r0 == 0) goto L58
            X.1957 r1 = (X.AnonymousClass1957) r1
            int r0 = r1.s
            if (r0 == r4) goto L5c
            r4 = 0
        L2c:
            if (r3 != 0) goto L52
            java.lang.String r2 = "data_load_fail"
        L30:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkLoadStatus() called isTopPage = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " loadSuccess = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " renderSuccess = "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.1938 r0 = X.AnonymousClass1938.LIZ
            return r2
        L52:
            java.lang.String r2 = "load_timeout"
            goto L30
        L55:
            r3 = 0
            goto L1f
        L57:
            r3 = 0
        L58:
            r4 = r3
            if (r4 != 0) goto L5c
            goto L2c
        L5c:
            r2 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1955.LIZIZ():java.lang.String");
    }

    public final boolean LJIILIIL() {
        boolean z;
        boolean z2;
        Aweme aweme = this.LIZLLL;
        if (aweme == null || !aweme.isAd()) {
            return false;
        }
        if (AwemeRawAdExtensions.LIZIZ(this.LIZLLL).getLiveCardStyle() != 2 && AwemeRawAdExtensions.LIZIZ(this.LIZLLL).getLiveCardStyle() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (AwemeRawAdExtensions.LIZIZ(this.LIZLLL).getDefaultCardInfo() != null && (AwemeRawAdExtensions.LIZIZ(this.LIZLLL).getDefaultCardInfo().getLiveCardStyle() == 1 || AwemeRawAdExtensions.LIZIZ(this.LIZLLL).getDefaultCardInfo().getLiveCardStyle() == 2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL() {
        View view = this.LJIIIZ;
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 0 && this.LJIIIZ.getAlpha() == 1.0f) {
            return;
        }
        if (AnonymousClass1938.LJIIZILJ(this.LIZLLL)) {
            this.LJIIIZ.setTranslationY(UnitUtils.dp2px(17.0d));
            this.LJIIIZ.animate().alpha(1.0f).translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(200L).start();
        } else {
            View view2 = this.LJIIIZ;
            C2128408Fj.LIZ(view2.getAlpha(), 1.0f, view2);
            View view3 = this.LJIIIZ;
            C1362180lRV.LIZIZ(view3, view3.getTranslationX(), 0.0f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1924] */
    public AnonymousClass1955() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdHalfWebPageController_<init>_mHandler");
        this.LJIJ = transmitHandler;
        this.LJIJJ = -1L;
        this.LJIJJLI = -1L;
        this.LJJIFFI = false;
        this.LJJII = null;
        this.LJJIII = false;
        this.LJJIIJ = 0;
        this.LJJIIJZLJL = false;
        this.LJJIIZ = false;
        this.LJJIIZI = false;
        this.LJJIJ = false;
        this.LJJIJIIJI = -532;
        this.LJJJI = new InterfaceC787820Uob() { // from class: X.1924
            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType convertPageType) {
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType convertPageType) throws JSONException {
                if (this.a.LJIIJ != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int i2 = AnonymousClass1923.LIZ[convertPageType.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                jSONObject.put("page", "goods_detail_page");
                                this.a.LJIIJ.sendJsEvent("onLeaveConvertPage", jSONObject);
                                return;
                            }
                            return;
                        }
                        jSONObject.put("visible", true);
                        this.a.LJIIJ.sendJsEvent("onContainerVisibilityChangeFromLive", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.AdHalfWebPageController$1", "olea1con1pag", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        };
        this.LJJJIL = new AObjectS181S0100000_44(this, 177);
        this.LJJJJ = new AObjectS181S0100000_44(this, 178);
        this.LJJJJI = new AObjectS181S0100000_44(this, 171);
        this.LJJJJIZL = new AObjectS181S0100000_44(this, 174);
        this.LJJJJJ = new AObjectS181S0100000_44(this, 168);
        this.LJJJJJL = new AObjectS181S0100000_44(this, 170);
        this.LJJJJL = new AObjectS181S0100000_44(this, 173);
        this.LJJJJLI = new AObjectS181S0100000_44(this, 176);
        this.LJJJJLL = new AObjectS181S0100000_44(this, 179);
        this.LJJJJZ = new AObjectS181S0100000_44(this, 180);
        this.LJJJJZI = new AObjectS181S0100000_44(this, 181);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new AObjectS522S0100000_44(this, 5));
    }

    public final void LIZ() {
        final C195K c195k;
        C195V c195v;
        if (this.LJJIFFI) {
            return;
        }
        String strLIZIZ = LIZIZ();
        if (!TextUtils.isEmpty(strLIZIZ)) {
            this.LJJIJL.g.setValue(strLIZIZ);
            return;
        }
        if (this.LJFF.c || (c195k = this.LJIIJ) == null) {
            return;
        }
        c195k.enableTouchWebViewInside(true);
        AdHalfWebPageKeyBoardController adHalfWebPageKeyBoardController = new AdHalfWebPageKeyBoardController((Activity) this.LIZJ, this.LJFF);
        this.LJIL = adHalfWebPageKeyBoardController;
        adHalfWebPageKeyBoardController.LIZ();
        this.LJIL.LJI = new InterfaceC215241195g() { // from class: X.195e
            @Override // X.InterfaceC215241195g
            public final void LIZ(boolean z) {
                c195k.enableScrollWebViewInside(z);
            }
        };
        C1321650kO8.LIZJ(this.LIZJ, c195k.getWebView());
        View view = this.LJIIIZ;
        if (view != null && (c195v = this.LJJI) != null) {
            view.removeOnLayoutChangeListener(c195v);
            this.LJJI = null;
        }
        int width = this.LJFF.getWidth();
        int iLJ = AnonymousClass1938.LJ(AnonymousClass1938.LIZIZ(this.LIZLLL), this.LJFF);
        AdHalfWebPageContainer adHalfWebPageContainer = this.LJFF;
        adHalfWebPageContainer.getClass();
        if (!ViewUtils.LJII(adHalfWebPageContainer)) {
            AdHalfWebPageContainer adHalfWebPageContainer2 = this.LJFF;
            adHalfWebPageContainer2.LJII();
            adHalfWebPageContainer2.setAlpha(1.0f);
            AdHalfWebPageContainer adHalfWebPageContainer3 = this.LJFF;
            adHalfWebPageContainer3.LJFF(adHalfWebPageContainer3.getWidth(), iLJ, 0L);
            this.LJFF.LIZ();
            this.LJFF.setNeedAdjustPositionX(true);
        }
        this.LJFF.LIZJ(width, iLJ);
        C195J c195j = this.LJJIJL;
        if (c195j != null) {
            c195j.f.setValue(null);
        }
        this.LJI.setCallback(new C195N(this));
        this.LJI.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1955.LIZLLL():void");
    }

    public final void LJIIJJI() {
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos2;
        C195V c195v;
        if (this.LJJIFFI) {
            return;
        }
        this.LJJIFFI = true;
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new AObjectS522S0100000_44(this, 4));
        AdHalfWebPageContainer adHalfWebPageContainer = this.LJFF;
        if (adHalfWebPageContainer != null && adHalfWebPageContainer.getVisibility() == 0 && adHalfWebPageContainer.getAlpha() == 1.0f) {
            this.LJIIJJI.LIZ(Boolean.FALSE);
        }
        C195K c195k = this.LJIIJ;
        if (c195k != null) {
            c195k.sendJsEvent("onContainerRelease", null);
            this.LJIIJ.detach(AnonymousClass1938.LIZLLL(this.LJFF), this.LJIIIIZZ);
            this.LJIIJ = null;
        }
        C195K c195k2 = this.LJIILL;
        if (c195k2 != null) {
            c195k2.detach(this.LJIIL, this.LJIILJJIL);
            this.LJIILL = null;
        }
        View view = this.LJIIIZ;
        if (view != null && (c195v = this.LJJI) != null) {
            view.removeOnLayoutChangeListener(c195v);
        }
        C195Y c195y = this.LJIIJJI;
        if (c195y != null) {
            c195y.release();
            this.LJIIJJI = null;
        }
        AnonymousClass1957 anonymousClass1957 = this.LJIILLIIL;
        if (anonymousClass1957 != null) {
            anonymousClass1957.release();
            this.LJIILLIIL = null;
        }
        TransmitHandler transmitHandler = this.LJIJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            this.LJIJ = null;
            this.LJIJI = null;
        }
        C1673740tY1 c1673740tY1 = this.LJJIJIIJIL;
        if (c1673740tY1 != null) {
            c1673740tY1.p.removeObserver(this.LJJJJL);
            this.LJJIJIIJIL.d.removeObserver(this.LJJJJLL);
        }
        C1572540qun c1572540qun = this.LJJIJIL;
        if (c1572540qun != null) {
            c1572540qun.a.removeObserver(this.LJJJIL);
        }
        C2052207u9 c2052207u9 = this.LJJIZ;
        if (c2052207u9 != null) {
            c2052207u9.a.removeObserver(this.LJJJJ);
        }
        C195J c195j = this.LJJIJL;
        if (c195j != null) {
            c195j.d.removeObserver(this.LJJJJI);
            this.LJJIJL.c.removeObserver(this.LJJJJIZL);
            this.LJJIJL.b.removeObserver(this.LJJJJJ);
            this.LJJIJL.s.removeObserver(this.LJJJJZI);
            this.LJJIJL.o.removeObserver(this.LJJJJZ);
        }
        C1567840qnD c1567840qnD = this.LJJIL;
        if (c1567840qnD != null) {
            c1567840qnD.a.removeObserver(this.LJJJJLI);
        }
        C1572910qvO c1572910qvO = this.LJJIJLIJ;
        if (c1572910qvO != null) {
            c1572910qvO.x.removeObserver(this.LJJJJJL);
        }
        Aweme aweme = this.LIZLLL;
        if (aweme == null) {
            AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        } else {
            AnonymousClass1938 anonymousClass19382 = AnonymousClass1938.LIZ;
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (cardInfos = awemeRawAdLIZIZ2.getCardInfos()) != null && (cardStruct = cardInfos.get("4")) != null && cardStruct.getCardType() == 1001 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos2 = awemeRawAdLIZIZ.getCardInfos()) != null) {
                cardInfos2.remove("4");
            }
        }
        this.LJJIIZI = false;
        this.LJJIJ = false;
        this.LJJIJIIJI = -532;
        C787810Uoa.LJII(this.LJJJI);
    }

    public final void LJI() {
        float fDip2Px;
        Integer numValueOf;
        if (!this.LJJIFFI && !this.LJJIIZI) {
            int i = this.LJ;
            if (i != 0 && i != 1) {
                if (i == 2) {
                    this.LJFF.LJFF((int) (UIUtils.getScreenWidth(this.LIZJ) - (UIUtils.dip2Px(this.LIZJ, 12.0f) * 2.0f)), (int) UIUtils.dip2Px(this.LIZJ, 112.0f), 0L);
                }
            } else {
                CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(this.LIZLLL);
                int width = this.LJFF.getWidth();
                int iDip2Px = (int) UIUtils.dip2Px(this.LIZJ, 138.0f);
                if (cardStructLIZIZ != null) {
                    int cardStyle = cardStructLIZIZ.getCardStyle();
                    if (cardStyle != 0) {
                        if (cardStyle != 1) {
                            if (cardStyle == 2) {
                                width = (int) UIUtils.dip2Px(this.LIZJ, 260.0f);
                            }
                        } else {
                            fDip2Px = UIUtils.dip2Px(this.LIZJ, 130.0f);
                            iDip2Px = (int) fDip2Px;
                        }
                    } else if (cardStructLIZIZ.getCardType() == 2) {
                        fDip2Px = UIUtils.dip2Px(this.LIZJ, 147.0f);
                        iDip2Px = (int) fDip2Px;
                    }
                }
                this.LJFF.LJFF(width, iDip2Px, 0L);
            }
            this.LJFF.setInCleanMode(false);
            this.LJFF.LJ();
            this.LJFF.LIZLLL();
            this.LJI.LIZIZ();
            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
            if (adCardDependManager.LIZ() != null && CommonAdDataBaseUtils.LJJLIIIJJIZ(this.LIZLLL)) {
                adCardDependManager.LIZ().LJJIJIIJIL(this.LIZLLL, this.LIZ);
            }
            if (adCardDependManager.LIZ() != null) {
                this.LJIIJ = LJIIIZ(this.LIZJ, adCardDependManager.LIZ().LJIL(this.LIZLLL, this.LIZ), this.LIZLLL, 0);
            }
            C195K c195k = this.LJIIJ;
            if (c195k != null) {
                Context context = this.LIZJ;
                Aweme aweme = this.LIZLLL;
                String cardStyleType = this.LIZ;
                AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
                Intrinsics.checkNotNullParameter(cardStyleType, "cardStyleType");
                IAdCardService iAdCardServiceLIZ = AdCardServiceImpl.LIZ();
                CardStruct cardStructLIZJ = AnonymousClass1938.LIZJ(aweme, cardStyleType);
                if (cardStructLIZJ != null) {
                    numValueOf = Integer.valueOf(cardStructLIZJ.getCardType());
                } else {
                    numValueOf = null;
                }
                C195Y c195yGenerateHalfWebPageAction = iAdCardServiceLIZ.generateHalfWebPageAction(numValueOf, context, aweme, c195k, cardStyleType);
                this.LJIIJJI = c195yGenerateHalfWebPageAction;
                c195yGenerateHalfWebPageAction.setFragment(this.LJII);
                this.LJIIJ.initCallback(new InterfaceC1333190kgk() { // from class: X.1959
                    @Override // X.InterfaceC1333190kgk
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1333190kgk
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1333190kgk
                    public final void LIZ() {
                        C195J c195j = this.LIZ.LJJIJL;
                        if (c195j != null) {
                            c195j.h.postValue(null);
                        }
                    }

                    @Override // X.InterfaceC1333190kgk
                    public final void onClickClose() {
                        AnonymousClass1955 anonymousClass1955 = this.LIZ;
                        if (anonymousClass1955.LJJIJL == null) {
                            return;
                        }
                        C195Y c195y = anonymousClass1955.LJIIJJI;
                        if (c195y != null && c195y.isExpanded()) {
                            this.LIZ.LJJIJL.d.setValue(Boolean.TRUE);
                        } else {
                            this.LIZ.LJJIJL.c.setValue(null);
                        }
                    }

                    @Override // X.InterfaceC1333190kgk
                    public final void onLoadStart() {
                        AwemeRawAd awemeRawAdLIZIZ;
                        if (AdDisableUnusedTraceExp.LIZ()) {
                            return;
                        }
                        AdCardTraceLogger adCardTraceLogger = AdCardTraceLogger.LIZ;
                        Aweme aweme2 = this.LIZ.LIZLLL;
                        adCardTraceLogger.getClass();
                        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && AdCardTraceLogger.LJIIIIZZ(aweme2)) {
                            CardStruct cardStructLIZIZ2 = AnonymousClass1938.LIZIZ(aweme2);
                            AdCardTraceLogger.LIZLLL = System.currentTimeMillis();
                            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(AdCardTraceLogger.LIZIZ(adCardTraceLogger, awemeRawAdLIZIZ, "preload_start"));
                            c1570200qr1LIZ.LJFF = Integer.valueOf(AdCardTraceLogger.LIZLLL(awemeRawAdLIZIZ));
                            c1570200qr1LIZ.LJIILIIL.LIZ(AdCardTraceLogger.LIZJ(cardStructLIZIZ2));
                            c1570200qr1LIZ.LIZIZ();
                            AdCardTraceLogger.LIZIZ = new C195P(aweme2);
                            Lazy lazy = ComponentTraceHelper.LIZ;
                            ComponentTraceHelper.LJII(aweme2, AdFeedComponentEnum.AD_V1_CARD, ComponentTraceHelper.CommonProcess.START_LOAD, null);
                        }
                    }

                    @Override // X.InterfaceC1333190kgk
                    public final void LIZIZ(Integer num, String str) {
                        if (!AdDisableUnusedTraceExp.LIZ()) {
                            return;
                        }
                        AdCardTraceLogger adCardTraceLogger = AdCardTraceLogger.LIZ;
                        Aweme aweme2 = this.LIZ.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("url:, msg:");
                        sb.append(str);
                        adCardTraceLogger.LJFF(aweme2, new C215237195c(1, num, StringBuilderCache.release(sb)));
                    }
                });
                C195K c195k2 = this.LJIIJ;
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                final AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                contextProviderFactory.registerHolder(InterfaceC1555250qSu.class, new InterfaceC1555250qSu() { // from class: X.195U
                    @Override // X.InterfaceC1555250qSu
                    public final void LIZ(int i2, int i3, int i4, int i5) {
                        AnonymousClass1955 anonymousClass1955 = this.LIZ;
                        anonymousClass1955.LJIIJ.enableScrollWebViewInside(true);
                        anonymousClass1955.LJFF.LJI(i2, i3, i4, i5);
                    }
                });
                contextProviderFactory.registerHolder(Fragment.class, this.LJII);
                contextProviderFactory.registerHolder(C2078507yO.class, new C2078507yO(c195k2.hashCode()));
                contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.193C
                    @Override // X.InterfaceC373400Edj
                    public final Map OD() throws JSONException {
                        AnonymousClass1955 anonymousClass1955 = this.a;
                        AnonymousClass1939 anonymousClass1939 = anonymousClass1939LIZ;
                        anonymousClass1955.getClass();
                        HashMap map = new HashMap();
                        if (anonymousClass1939 != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("type", anonymousClass1955.LIZ);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.adh1", "lam3halpagcon5pro36", "org/json/JSONException", ProfileManager.VERSION);
                                e.getMessage();
                                AnonymousClass1938 anonymousClass19382 = AnonymousClass1938.LIZ;
                            }
                            map.put("page_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(anonymousClass1939.LJJIIZI(anonymousClass1955.LIZJ, jSONObject)));
                            map.put("ad_type", Integer.valueOf(AwemeRawAdExtensions.LJIIJ(anonymousClass1955.LIZLLL) ? 1 : 0));
                            map.put("ad_font_scale", Float.valueOf(CommonAdUtilsKt.LIZLLL()));
                        }
                        return map;
                    }
                });
                c195k2.setContextProvider(contextProviderFactory);
                this.LJIIJ.attach(AnonymousClass1938.LIZLLL(this.LJFF), this.LJIIIIZZ, "card_default");
            }
            LIZLLL();
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.LJII, null, true);
            if (viewModelProviderLIZ != null) {
                this.LJJIJL = (C195J) viewModelProviderLIZ.get(C195J.class);
                this.LJJIJIIJIL = (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class);
                this.LJJIJIL = (C1572540qun) viewModelProviderLIZ.get(C1572540qun.class);
                this.LJJIZ = (C2052207u9) viewModelProviderLIZ.get(C2052207u9.class);
                this.LJJIJLIJ = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
                this.LJJJ = (C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class);
                this.LJJIJL.d.observe(this.LJII, this.LJJJJI, false);
                this.LJJIJL.c.observe(this.LJII, this.LJJJJIZL, false);
                this.LJJIJL.b.observe(this.LJII, this.LJJJJJ, false);
                this.LJJIJL.s.observe(this.LJII, this.LJJJJZI, false);
                this.LJJIJL.o.observe(this.LJII, this.LJJJJZ, false);
                this.LJJIJLIJ.x.observe(this.LJII, this.LJJJJJL);
                C1567840qnD c1567840qnD = (C1567840qnD) viewModelProviderLIZ.get(C1567840qnD.class);
                this.LJJIL = c1567840qnD;
                c1567840qnD.a.observe(this.LJII, this.LJJJJLI, false);
                C1673740tY1 c1673740tY1 = this.LJJIJIIJIL;
                if (c1673740tY1 != null) {
                    c1673740tY1.d.observe(this.LJII, this.LJJJJLL, false);
                    this.LJJIJIIJIL.p.observe(this.LJII, this.LJJJJL, false);
                }
                this.LJJIJIL.a.observe(this.LJII, this.LJJJIL);
                this.LJJIZ.a.observe(this.LJII, this.LJJJJ);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ConvertPageType.LIVE_PAGE);
            arrayList.add(ConvertPageType.GOODS_DETAIL_PAGE);
            C787810Uoa.LJFF(this.LJJJI, arrayList);
            this.LJJIIZI = true;
        }
    }

    public final void LIZJ(C1556320qUd c1556320qUd) {
        AdHalfWebPageContainer adHalfWebPageContainer = this.LJFF;
        boolean z = true;
        if (adHalfWebPageContainer.getVisibility() == 0 && adHalfWebPageContainer.getAlpha() == 1.0f) {
            AdHalfWebPageContainer adHalfWebPageContainer2 = this.LJFF;
            if (!AnonymousClass1938.LJIIZILJ(this.LIZLLL) && this.LJ != 2) {
                z = false;
            }
            adHalfWebPageContainer2.LJIIIIZZ(z);
            C195J c195j = this.LJJIJL;
            if (c195j != null) {
                MutableLiveData mutableLiveData = c195j.l;
                C215236195b c215236195b = new C215236195b();
                c215236195b.LIZ(new AObjectS333S0100000_44(this, 5));
                mutableLiveData.setValue(c215236195b.LIZ);
            }
            TimonTransmit.android_view_View_postDelayed(this.LJFF, new ARunnableS380S0100000_44(this, 47), 200L);
            C195J c195j2 = this.LJJIJL;
            if (c195j2 != null) {
                c195j2.f4490m.setValue(c1556320qUd);
            }
        }
    }

    public final void LJII(String reason) throws JSONException {
        int cardType;
        String cardUrl;
        this.LJJIJL.k.setValue(reason);
        if (AdDisableUnusedTraceExp.LIZ()) {
            return;
        }
        Aweme aweme = this.LIZLLL;
        Boolean bool = Boolean.TRUE;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (aweme != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
                if (cardStructLIZIZ != null) {
                    cardType = cardStructLIZIZ.getCardType();
                } else {
                    cardType = -1;
                }
                jSONObject.put("card_type", cardType);
                CardStruct cardStructLIZIZ2 = AnonymousClass1938.LIZIZ(aweme);
                if (cardStructLIZIZ2 != null) {
                    cardUrl = cardStructLIZIZ2.getCardUrl();
                } else {
                    cardUrl = null;
                }
                jSONObject.put("url", cardUrl);
                jSONObject.put("error_msg", reason);
                if (Intrinsics.areEqual(bool, bool)) {
                    jSONObject.put("card_opt_version", ProfileManager.VERSION);
                }
                if (aweme.isAd()) {
                    jSONObject.put("creative_id", C1986107jU.LIZ(aweme));
                }
                if (aweme.isLive()) {
                    jSONObject.put("sub_type", "feed_live");
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adh", "mocarscan1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error_rate_v2", 2, jSONObject);
            TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error", 2, jSONObject);
        }
        AdCardTraceLogger.LIZ.LJI(this.LIZLLL, new C215237195c(2, null, reason));
    }

    public final void LJIIIIZZ(String reason) throws JSONException {
        JSONArray jSONArrayErrorCache;
        int cardType;
        String cardUrl;
        C195J c195j = this.LJJIJL;
        if (c195j != null) {
            c195j.n.postValue(reason);
        }
        if (AdDisableUnusedTraceExp.LIZ()) {
            return;
        }
        Aweme aweme = this.LIZLLL;
        Boolean bool = Boolean.TRUE;
        C195K c195k = this.LJIIJ;
        if (c195k == null) {
            jSONArrayErrorCache = null;
        } else {
            jSONArrayErrorCache = c195k.errorCache();
        }
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (aweme != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
                if (cardStructLIZIZ != null) {
                    cardType = cardStructLIZIZ.getCardType();
                } else {
                    cardType = -1;
                }
                jSONObject.put("card_type", cardType);
                CardStruct cardStructLIZIZ2 = AnonymousClass1938.LIZIZ(aweme);
                if (cardStructLIZIZ2 != null) {
                    cardUrl = cardStructLIZIZ2.getCardUrl();
                } else {
                    cardUrl = null;
                }
                jSONObject.put("url", cardUrl);
                jSONObject.put("error_msg", reason);
                if (Intrinsics.areEqual(bool, bool)) {
                    jSONObject.put("card_opt_version", ProfileManager.VERSION);
                }
                if (aweme.isAd()) {
                    jSONObject.put("creative_id", C1986107jU.LIZ(aweme));
                }
                if (aweme.isLive()) {
                    jSONObject.put("sub_type", "feed_live");
                }
                jSONObject.put("error_details", jSONArrayErrorCache);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adh", "mocarsfa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error_rate", 1, jSONObject);
            TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error_rate_v2", 1, jSONObject);
            TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error", 1, jSONObject);
        }
        AdCardTraceLogger.LIZ.LJI(this.LIZLLL, new C215237195c(1, null, reason));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r10) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1955.LJIILL(int):void");
    }

    public final void LJ(int i, int i2) {
        if (this.LJJIFFI) {
            return;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.LJFF.getLayoutParams();
        if (i != 0) {
            layoutParams.width = UnitUtils.csspx2px(this.LIZJ, i);
        }
        if (i2 != 0) {
            layoutParams.height = UnitUtils.csspx2px(this.LIZJ, i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJFF, layoutParams);
    }

    public final void LJFF(int i, int i2) {
        if (this.LJJIFFI) {
            return;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.LJIIL.getLayoutParams();
        if (i != 0) {
            layoutParams.width = UnitUtils.csspx2px(this.LIZJ, i);
        }
        if (i2 != 0) {
            layoutParams.height = UnitUtils.csspx2px(this.LIZJ, i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIL, layoutParams);
    }

    public final void LJIILJJIL(C1355280lGN c1355280lGN, long j) {
        C1673830tYA<C20288214Jx> c1673830tYA;
        C1573050qvc c1573050qvc = this.LJJJ;
        if (c1573050qvc != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.postValue(new C20288214Jx("AdHalfWebPage", ""));
        }
        if (c1355280lGN == null) {
            return;
        }
        this.LJIJ.postDelayed(new ARunnableS11S0210000_44(this, c1355280lGN, 0), j);
    }

    public static C195K LJIIIZ(final Context context, Bundle bundle, Aweme aweme, int i) {
        CardStruct cardStructLJIJJ;
        String strOptString = null;
        boolean z = false;
        if (i == 0 && aweme != null) {
            try {
                if (((Number) ImageAdCardNativeExperiment.LIZ.getValue()).intValue() == 1 && (cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme)) != null && cardStructLJIJJ.getCardType() == 4) {
                    JSONObject cardData = cardStructLJIJJ.getCardData();
                    if (cardData != null) {
                        strOptString = cardData.optString("image_url", "");
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.nat11.adn1", "enaimnatcarv", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (z) {
            Intrinsics.checkNotNullParameter(context, "context");
            CardStruct cardStructLJIJJ2 = CommonAdDataBaseUtils.LJIJJ(aweme);
            if (cardStructLJIJJ2 != null && cardStructLJIJJ2.getCardType() == 4 && bundle != null) {
                BaseAdCardNativeView baseAdCardNativeView = new BaseAdCardNativeView(context) { // from class: X.0kgg
                    public static final /* synthetic */ int o = 0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View.inflate(context, R.layout.__res_0x7f0d4462, this);
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.views.cards.native_card.BaseAdCardNativeView
                    public final void LIZJ(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        setContentView(new ImageView(context2));
                        View contentView = getContentView();
                        if (contentView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(contentView, new FrameLayout.LayoutParams(-1, -1));
                        }
                        View contentView2 = getContentView();
                        if (contentView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentView2, new ACListenerS40S0200000_28(context2, this, 5));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.views.cards.native_card.BaseAdCardNativeView, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.vie3.car4.nat11.ImageAdCardNativeView", "com_ss_android_ugc_aweme_commercialize_views_cards_native_card_ImageAdCardNativeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.views.cards.native_card.BaseAdCardNativeView
                    public final void LIZIZ(Aweme aweme2) {
                        JSONObject cardData2;
                        String strOptString2;
                        if (getContentView() instanceof ImageView) {
                            CardStruct cardStructLJIJJ3 = CommonAdDataBaseUtils.LJIJJ(aweme2);
                            String str = "";
                            if (cardStructLJIJJ3 != null && (cardData2 = cardStructLJIJJ3.getCardData()) != null && (strOptString2 = cardData2.optString("image_url", "")) != null) {
                                str = strOptString2;
                            }
                            if (!TextUtils.isEmpty(str)) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                                View contentView = getContentView();
                                Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.widget.ImageView");
                                lightenImageRequestBuilderLoad.intoImageView((ImageView) contentView);
                                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kgh
                                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                    public final void onFailed(Uri uri, View view, Throwable th) {
                                        C1333150kgg c1333150kgg = this.LIZIZ;
                                        c1333150kgg.f = 0;
                                        c1333150kgg.LIZLLL();
                                    }

                                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                        C1333150kgg c1333150kgg = this.LIZIZ;
                                        c1333150kgg.f = 1;
                                        c1333150kgg.LIZLLL();
                                    }
                                });
                            }
                        }
                    }
                };
                baseAdCardNativeView.setAweme(aweme);
                baseAdCardNativeView.setArguments(bundle);
                AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
                C21426618mT.LIZIZ("卡片", "创建ImageAdCardNativeView");
                Lazy lazy = ComponentTraceHelper.LIZ;
                ComponentTraceHelper.LJFF(aweme, AdFeedComponentEnum.AD_V1_CARD, 3, new AObjectS2S0001000_9(i, 0));
                return baseAdCardNativeView;
            }
        }
        C21426618mT.LIZIZ("卡片", "创建AdHalfWebPageFragment");
        Lazy lazy2 = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(aweme, AdFeedComponentEnum.AD_V1_CARD, 2, new AObjectS2S0001000_9(i, 1));
        bundle.putString("aweme_id", aweme.getAid());
        return AdHalfWebPageFragment.newInstance(bundle);
    }
}
