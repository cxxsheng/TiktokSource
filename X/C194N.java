package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.194N, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194N extends AbsLynxAdButtonViewComponent implements InterfaceC2072407xP, InterfaceC21376618eP {
    public InterfaceC879330YUu P1;
    public final C1569180qpN T1;

    @Override // X.InterfaceC21376618eP
    public final void LJJIII() {
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC2072407xP
    public final void onFollowSuccess(FollowStatus followStatus) {
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.LYNX_BUTTON;
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJLI() {
        return C21376718eQ.LIZ(this);
    }

    @Override // X.InterfaceC21376618eP
    public final Map LJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        this.T1.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        SplashAdServices.getSplashServiceV2().LJIJ(this, 0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        SplashAdServices.getSplashServiceV2().LJIIZILJ(0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
    public final Bundle LJJLJLI() {
        C1552850qP2 c1552850qP2 = new C1552850qP2(LJLILLLLZI(), super.LJJLJLI(), FeedAdLynxOptScene.AD_BUTTON);
        c1552850qP2.LIZ();
        return c1552850qP2.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
    public final boolean LLD() {
        if (C1550810qLk.LIZ(LJLILLLLZI(), FeedAdLynxOptScene.AD_BUTTON) && !SplashAdServices.getSplashAdService().LJIIIIZZ(LJJLIL())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJ() {
        ViewModelProvider viewModelProviderLIZ;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Boolean value;
        Fragment fragment = this.a.getFragment();
        if (fragment == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (c1673830tYA = c1673720tXz.e) == null || (value = c1673830tYA.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
    public final String LJLI() throws JSONException {
        String strLJLI;
        if (SplashAdServices.LIZIZ().LIZ(LJJLIL()) && (strLJLI = super.LJLI()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strLJLI);
                jSONObject.put("is_gray_theme", 1);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ly.fee185", "glyrad", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return super.LJLI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
    public final String LJLILLLLZI() {
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL != null && awemeRawAdLJLIIL.getFontScaleType() == 1) {
            return CommonAdUtilsKt.LIZ(super.LJLILLLLZI(), MapsKt__MapsKt.mapOf(TuplesKt.to("enable_font_scale", ProfileManager.VERSION), TuplesKt.to("font_scale", String.valueOf(CommonAdUtilsKt.LIZLLL()))));
        }
        return super.LJLILLLLZI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
    public final JSONObject LJJZ() throws JSONException {
        List<AdQpons> adQpons;
        List<AdQpons> adQpons2;
        String downloadToast;
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        String downloadToast2 = null;
        if (awemeRawAdLJLIIL == null || (adQpons = awemeRawAdLJLIIL.getAdQpons()) == null || adQpons.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Gson gson = new Gson();
        AwemeRawAd awemeRawAdLJLIIL2 = LJLIIL();
        if (awemeRawAdLJLIIL2 != null) {
            adQpons2 = awemeRawAdLJLIIL2.getAdQpons();
        } else {
            adQpons2 = null;
        }
        jSONObject.put("ad_qpons", new JSONArray(GsonProtectorUtils.toJson(gson, adQpons2)));
        AwemeRawAd awemeRawAdLJLIIL3 = LJLIIL();
        if (awemeRawAdLJLIIL3 != null && (downloadToast = awemeRawAdLJLIIL3.getDownloadToast()) != null && downloadToast.length() != 0) {
            AwemeRawAd awemeRawAdLJLIIL4 = LJLIIL();
            if (awemeRawAdLJLIIL4 != null) {
                downloadToast2 = awemeRawAdLJLIIL4.getDownloadToast();
            }
            jSONObject.put("download_toast", downloadToast2);
        }
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
    public final void LJLLILLLL(C1566690qlM buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.T1.LJJJLZIJ(buttonClickEvent);
    }

    @Override // X.InterfaceC2072407xP
    public final void onFollowFail(Exception exc) {
        C196Y.LIZIZ.LIZ(LJJLL(), exc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194N(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme aweme = provider.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJI(awemeRawAdLIZIZ, AdFeedComponentEnum.LYNX_BUTTON, 1);
        C21426618mT.LIZ("LynxButton", "初始化");
        this.T1 = new C1569180qpN(provider);
    }

    @Override // X.InterfaceC21376618eP
    public final Rect LJIJ(C2234208iP c2234208iP) {
        Rect rect = new Rect();
        LJJLJ().getGlobalVisibleRect(rect);
        if (c2234208iP != null && c2234208iP.LIZ && c2234208iP.LIZIZ) {
            rect.right = (int) (rect.right - UIUtils.dip2Px(LJJLL(), 8.0f));
            rect.top = (int) (rect.top + UIUtils.dip2Px(LJJLL(), 12.0f));
            rect.left = (int) (rect.right - UIUtils.dip2Px(LJJLL(), 86.0f));
            rect.bottom = (int) (rect.bottom - UIUtils.dip2Px(LJJLL(), 12.0f));
        }
        return rect;
    }

    @Subscribe
    public final void getFollowStatus(C1555570qTQ videoFollowStatusEvent) throws JSONException {
        int iHashCode;
        Intrinsics.checkNotNullParameter(videoFollowStatusEvent, "videoFollowStatusEvent");
        int i = videoFollowStatusEvent.LIZ;
        BulletContainerView bulletContainerView = this.E;
        int iIntValue = 0;
        if (bulletContainerView != null) {
            iHashCode = bulletContainerView.hashCode();
        } else {
            iHashCode = 0;
        }
        if (i != iHashCode) {
            return;
        }
        Lazy lazy = FollowModelHelper.LIZ;
        String strLIZ = videoFollowStatusEvent.LIZIZ.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        Integer num = (Integer) ((RenamedSimpleArrayMap) FollowModelHelper.LIZ.getValue()).get(strLIZ);
        if (num != null) {
            iIntValue = num.intValue();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("follow_status", iIntValue);
        IKitViewService iKitViewService = this.B;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("videoFollowStatusUpdate", jSONObject);
        }
    }

    @Subscribe
    public final void followClick(C1555560qTP videoFollowButtonClickEvent) {
        int iHashCode;
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(videoFollowButtonClickEvent, "videoFollowButtonClickEvent");
        int i = videoFollowButtonClickEvent.LIZ;
        BulletContainerView bulletContainerView = this.E;
        int i2 = 0;
        if (bulletContainerView != null) {
            iHashCode = bulletContainerView.hashCode();
        } else {
            iHashCode = 0;
        }
        if (i != iHashCode) {
            return;
        }
        InterfaceC879330YUu interfaceC879330YUu = null;
        if (!AccountProxyService.userService().isLogin()) {
            Context contextLJJLL = LJJLL();
            Intrinsics.checkNotNull(contextLJJLL, "null cannot be cast to non-null type android.app.Activity");
            AccountProxyService.showLogin(contextLJJLL, "", "", null, null);
            return;
        }
        if (this.P1 == null) {
            InterfaceC879330YUu interfaceC879330YUuLIZJ = C196Y.LIZIZ.LIZJ();
            this.P1 = interfaceC879330YUuLIZJ;
            if (interfaceC879330YUuLIZJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followPresenter");
                interfaceC879330YUuLIZJ = null;
            }
            interfaceC879330YUuLIZJ.LIZ(this);
        }
        C194T c194t = videoFollowButtonClickEvent.LIZIZ;
        if (c194t.LIZ() != 1) {
            i2 = 1;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Integer numLIZLLL = c194t.LIZLLL();
            String str = GeckoXAdapter.INVALID_BUCKET_ID;
            if (numLIZLLL == null || (string = numLIZLLL.toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("from_pre", string);
            Integer numLIZJ = c194t.LIZJ();
            if (numLIZJ == null || (string2 = numLIZJ.toString()) == null) {
                string2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("from_label", string2);
            Integer numLIZIZ = c194t.LIZIZ();
            if (numLIZIZ != null && (string3 = numLIZIZ.toString()) != null) {
                str = string3;
            }
            eventMapBuilderNewBuilder.appendParam("from_action", str);
            eventMapBuilderNewBuilder.appendParam("business", UGCMonitor.TYPE_VIDEO);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_jsb_call", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.lynx.FeedLynxAdButtonViewComponent", "com.ss.android.ugc.aweme.commercialize.lynx.FeedLynxAdButtonViewComponent", "followClick", "(Lcom/ss/android/ugc/aweme/commercialize/button/VideoFollowButtonClickEvent;)V", "0");
        }
        InterfaceC879330YUu interfaceC879330YUu2 = this.P1;
        if (interfaceC879330YUu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followPresenter");
        } else {
            interfaceC879330YUu = interfaceC879330YUu2;
        }
        interfaceC879330YUu.LIZJ(i2, c194t.LJFF(), c194t.LJ());
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) throws JSONException {
        Aweme awemeLJJLIL;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIL2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(status, "status");
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = status.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(status.getFollowStatus(), secUserId);
        if (this.W) {
            int followStatus = status.getFollowStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("follow_status", followStatus);
            IKitViewService iKitViewService = this.B;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("videoFollowStatusUpdate", jSONObject);
            }
        }
        if (status.getFollowStatus() == 1 && (awemeLJJLIL = LJJLIL()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL)) != null && awemeRawAdLIZIZ.isHardAd() && (awemeLJJLIL2 = LJJLIL()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL2)) != null && awemeRawAdLIZIZ2.getFollowLibraId() == 3) {
            C194O c194o = this.F;
            if (c194o != null) {
                c194o.run();
            }
            Runnable runnable = this.L1;
            if (runnable != null) {
                QmiHandler.removeCallbacks2(this.a.LJIIIIZZ(0, null), runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.194U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IKitViewService iKitViewService2 = this.a.B;
                    if (iKitViewService2 != null) {
                        iKitViewService2.sendEvent("feedButtonStartFlash", null);
                    }
                }
            };
            this.L1 = runnable2;
            this.a.LJIIIIZZ(0, null).post(runnable2);
        }
    }
}
