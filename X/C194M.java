package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.collection.RenamedSimpleArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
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

/* renamed from: X.194M, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194M extends AbsLynxBtnMigratorController implements InterfaceC2072407xP, InterfaceC21376618eP {
    public InterfaceC879330YUu V0;
    public final C1569180qpN b1;

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJ() {
        return false;
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIII() {
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC2072407xP
    public final void onFollowSuccess(FollowStatus followStatus) {
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJLI() {
        return C21376718eQ.LIZ(this);
    }

    @Override // X.InterfaceC21376618eP
    public final Map LJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        this.b1.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        SplashAdServices.getSplashServiceV2().LJIJ(this, 0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        SplashAdServices.getSplashServiceV2().LJIIZILJ(0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
    public final String LJJLL() throws JSONException {
        String strLJJLL;
        if (SplashAdServices.LIZIZ().LIZ(LJJLIIIJLJLI()) && (strLJJLL = super.LJJLL()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strLJJLL);
                jSONObject.put("is_gray_theme", 1);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.lynxbtn.FeedLynxBtnMigratorController", "glyrad", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return super.LJJLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
    public final String LJJZZI() {
        AwemeRawAd awemeRawAdLJJZ = LJJZ();
        if (awemeRawAdLJJZ != null && awemeRawAdLJJZ.getFontScaleType() == 1) {
            return CommonAdUtilsKt.LIZ(super.LJJZZI(), MapsKt__MapsKt.mapOf(TuplesKt.to("enable_font_scale", ProfileManager.VERSION), TuplesKt.to("font_scale", String.valueOf(CommonAdUtilsKt.LIZLLL()))));
        }
        return super.LJJZZI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
    public final JSONObject LJJLIIJ() throws JSONException {
        List<AdQpons> adQpons;
        List<AdQpons> adQpons2;
        String downloadToast;
        AwemeRawAd awemeRawAdLJJZ = LJJZ();
        String downloadToast2 = null;
        if (awemeRawAdLJJZ == null || (adQpons = awemeRawAdLJJZ.getAdQpons()) == null || adQpons.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Gson gson = new Gson();
        AwemeRawAd awemeRawAdLJJZ2 = LJJZ();
        if (awemeRawAdLJJZ2 != null) {
            adQpons2 = awemeRawAdLJJZ2.getAdQpons();
        } else {
            adQpons2 = null;
        }
        jSONObject.put("ad_qpons", new JSONArray(GsonProtectorUtils.toJson(gson, adQpons2)));
        AwemeRawAd awemeRawAdLJJZ3 = LJJZ();
        if (awemeRawAdLJJZ3 != null && (downloadToast = awemeRawAdLJJZ3.getDownloadToast()) != null && downloadToast.length() != 0) {
            AwemeRawAd awemeRawAdLJJZ4 = LJJZ();
            if (awemeRawAdLJJZ4 != null) {
                downloadToast2 = awemeRawAdLJJZ4.getDownloadToast();
            }
            jSONObject.put("download_toast", downloadToast2);
        }
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
    public final void LJJZZIII(C1566690qlM buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.b1.LJJJLZIJ(buttonClickEvent);
    }

    @Override // X.InterfaceC2072407xP
    public final void onFollowFail(Exception exc) {
        C196Y.LIZIZ.LIZ(this.a.getContext(), exc);
    }

    @Override // X.InterfaceC21376618eP
    public final Rect LJIJ(C2234208iP c2234208iP) {
        View viewRealView;
        IComponentView iComponentViewLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
        if (iComponentViewLJJLIIIJLLLLLLLZ != null && (viewRealView = iComponentViewLJJLIIIJLLLLLLLZ.realView()) != null) {
            Context context = this.a.getContext();
            Rect rect = new Rect();
            viewRealView.getGlobalVisibleRect(rect);
            if (c2234208iP != null && c2234208iP.LIZ && c2234208iP.LIZIZ) {
                rect.right = (int) (rect.right - UIUtils.dip2Px(context, 8.0f));
                rect.top = (int) (rect.top + UIUtils.dip2Px(context, 12.0f));
                rect.left = (int) (rect.right - UIUtils.dip2Px(context, 86.0f));
                rect.bottom = (int) (rect.bottom - UIUtils.dip2Px(context, 12.0f));
            }
            return rect;
        }
        return new Rect();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
    public final void LJJLIL(C215209194a model) throws JSONException {
        int iIntValue;
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        Lazy lazy = FollowModelHelper.LIZ;
        String strLIZ = model.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        Integer num = (Integer) ((RenamedSimpleArrayMap) FollowModelHelper.LIZ.getValue()).get(strLIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("follow_status", iIntValue);
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            if (!(jSONObject instanceof JSONObject)) {
                jSONObject = null;
            }
            iLokiBusLIZ.LJ("videoFollowStatusUpdate", jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
    public final void LJJLIIIJL(C194T clickModel) {
        int i;
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(clickModel, "clickModel");
        InterfaceC879330YUu interfaceC879330YUu = null;
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.a.getContext(), "", "", null, null);
            return;
        }
        if (this.V0 == null) {
            InterfaceC879330YUu interfaceC879330YUuLIZJ = C196Y.LIZIZ.LIZJ();
            this.V0 = interfaceC879330YUuLIZJ;
            if (interfaceC879330YUuLIZJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followPresenter");
                interfaceC879330YUuLIZJ = null;
            }
            interfaceC879330YUuLIZJ.LIZ(this);
        }
        if (clickModel.LIZ() == 1) {
            i = 0;
        } else {
            i = 1;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Integer numLIZLLL = clickModel.LIZLLL();
            String str = GeckoXAdapter.INVALID_BUCKET_ID;
            if (numLIZLLL == null || (string = numLIZLLL.toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("from_pre", string);
            Integer numLIZJ = clickModel.LIZJ();
            if (numLIZJ == null || (string2 = numLIZJ.toString()) == null) {
                string2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("from_label", string2);
            Integer numLIZIZ = clickModel.LIZIZ();
            if (numLIZIZ != null && (string3 = numLIZIZ.toString()) != null) {
                str = string3;
            }
            eventMapBuilderNewBuilder.appendParam("from_action", str);
            eventMapBuilderNewBuilder.appendParam("business", UGCMonitor.TYPE_VIDEO);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_jsb_call", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.FeedLynxBtnMigratorController", "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.FeedLynxBtnMigratorController", "followClick", "(Lcom/ss/android/ugc/aweme/commercialize/button/VideoFollowButtonClickModel;)V", "0");
        }
        InterfaceC879330YUu interfaceC879330YUu2 = this.V0;
        if (interfaceC879330YUu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followPresenter");
        } else {
            interfaceC879330YUu = interfaceC879330YUu2;
        }
        interfaceC879330YUu.LIZJ(i, clickModel.LJFF(), clickModel.LJ());
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) throws JSONException {
        Aweme awemeLJJLIIIJLJLI;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIIIJLJLI2;
        AwemeRawAd awemeRawAdLIZIZ2;
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(status, "status");
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = status.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(status.getFollowStatus(), secUserId);
        if (this.P) {
            int followStatus = status.getFollowStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("follow_status", followStatus);
            C191Z c191zLIZIZ = this.x.LIZIZ();
            if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                if (!(jSONObject instanceof JSONObject)) {
                    jSONObject = null;
                }
                iLokiBusLIZ.LJ("videoFollowStatusUpdate", jSONObject);
            }
        }
        if (status.getFollowStatus() == 1 && (awemeLJJLIIIJLJLI = LJJLIIIJLJLI()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null && awemeRawAdLIZIZ.isHardAd() && (awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI2)) != null && awemeRawAdLIZIZ2.getFollowLibraId() == 3) {
            LJLIIIL();
            Runnable runnable = this.f9160Y;
            if (runnable != null) {
                QmiHandler.removeCallbacks2(this.a.LJIIIIZZ(0, null), runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.0tY5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ILokiBus iLokiBusLIZ2;
                    C191Z c191zLIZIZ2 = this.a.x.LIZIZ();
                    if (c191zLIZIZ2 != null && (iLokiBusLIZ2 = c191zLIZIZ2.LIZ()) != null) {
                        iLokiBusLIZ2.LJ("feedButtonStartFlash", null);
                    }
                }
            };
            this.f9160Y = runnable2;
            this.a.LJIIIIZZ(0, null).post(runnable2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194M(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.b1 = new C1569180qpN(provider);
    }
}
