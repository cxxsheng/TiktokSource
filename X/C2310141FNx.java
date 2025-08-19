package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310141FNx extends C2310121FNv implements IAccountService.ILoginOrLogoutListener, C1FOH {
    public final boolean f;
    public FrameLayout g;
    public DmtStatusView h;
    public TextView i;
    public int j;
    public InterfaceC2310151FNy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4872m;
    public int n;

    @Override // X.C1FOH
    public final void LJFF() {
        this.l = true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "LiveAnnieCampaignView";
    }

    @Override // X.C1FOH
    public final void LIZLLL() throws Throwable {
        this.b.Zw(false);
        LJIIIZ();
        LJJI("onReceiveError");
    }

    public final HybridCard LJIL() {
        InterfaceC2310151FNy interfaceC2310151FNy = this.k;
        if (interfaceC2310151FNy != null) {
            return interfaceC2310151FNy.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC2310091FNs
    public final void onDestroy() {
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        InterfaceC2310151FNy interfaceC2310151FNy = this.k;
        if (interfaceC2310151FNy != null) {
            interfaceC2310151FNy.onDestroy();
        }
    }

    @Override // X.C1FOH
    public final void LJ() {
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        DmtStatusView dmtStatusView2 = this.h;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setStatus(-1);
        }
        this.b.Zw(false);
    }

    @Override // X.C1FOH
    public final void LJIIIZ() throws Throwable {
        LJJ();
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.h;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setStatus(2);
        }
        this.b.Zw(false);
    }

    @Override // X.InterfaceC2310091FNs
    public final void LJIIJJI() {
        LJJI(LJIJ("onPageHide"));
        this.e = false;
        InterfaceC2310151FNy interfaceC2310151FNy = this.k;
        if (interfaceC2310151FNy != null) {
            interfaceC2310151FNy.LIZIZ();
        }
        HybridCard hybridCardLJIL = LJIL();
        if (hybridCardLJIL != null) {
            hybridCardLJIL.visibleChange(false, "page");
        }
    }

    @Override // X.C1FOH
    public final void LJIILJJIL() throws Throwable {
        LJJ();
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.h;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setStatus(0);
        }
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void onPageSelected() {
        HybridCard hybridCardLJIL;
        try {
            LJJI("[FeedTabStable] activityPageSelected");
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty("activityPageSelected") && (hybridCardLJIL = LJIL()) != null) {
                hybridCardLJIL.sendJsEvent("activityPageSelected", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.xt.con.liv312", "opagsel1", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2310091FNs
    public final void LJIILLIIL() {
        if (this.f && this.g != null) {
            LJJI("tryReLoadPage-");
            InterfaceC2310151FNy interfaceC2310151FNy = this.k;
            if (interfaceC2310151FNy != null) {
                interfaceC2310151FNy.reload(false);
            }
        }
        LJJI(LJIJ("onPageShow"));
        if (this.l) {
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, LJIL());
            }
            InterfaceC2310151FNy interfaceC2310151FNy2 = this.k;
            if (interfaceC2310151FNy2 != null) {
                interfaceC2310151FNy2.LJ(false);
            }
            this.l = false;
        }
        this.e = true;
        InterfaceC2310151FNy interfaceC2310151FNy3 = this.k;
        if (interfaceC2310151FNy3 != null) {
            interfaceC2310151FNy3.LIZ();
        }
        HybridCard hybridCardLJIL = LJIL();
        if (hybridCardLJIL != null) {
            hybridCardLJIL.visibleChange(true, "page");
        }
    }

    public final void LJJ() throws Throwable {
        ViewGroup viewGroup;
        if (this.h == null) {
            DmtStatusView dmtStatusView = new DmtStatusView(UGFileUtilsKt.getContext());
            this.h = dmtStatusView;
            DmtStatusView.Builder builder = new DmtStatusView.Builder(UGFileUtilsKt.getContext());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(UGFileUtilsKt.getContext()), R.layout.__res_0x7f0d21ef, this.h, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n_x_res_0x7f0a5f44);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            lottieAnimationView.setAnimation("live_plugin_loading.json");
            lottieAnimationView.setRepeatCount(1);
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
            this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2li_res_0x7f0ab9dd);
            builder.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(UGFileUtilsKt.getContext()), R.layout.__res_0x7f0d21ee, this.h, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._1od_res_0x7f0ab406), new ACListenerS40S0100000_2(this, 4042));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            builder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            dmtStatusView.setBuilder(builder);
            DmtStatusView dmtStatusView2 = this.h;
            if (dmtStatusView2 != null) {
                ViewParent parent = dmtStatusView2.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, dmtStatusView2);
                }
                FrameLayout frameLayout = this.g;
                if (frameLayout != null) {
                    frameLayout.addView(dmtStatusView2);
                }
            }
        }
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void LJII(FeedTabCampaignHelper loadHelper) {
        Intrinsics.checkNotNullParameter(loadHelper, "loadHelper");
        this.k = loadHelper;
    }

    public final void LJJI(String str) {
        CampaignLogger.INSTANCE.i("LiveAnnieCampaignView", str);
    }

    @Override // X.C1FOH
    public final void LJIIL(HybridCard hybridCard) {
        FrameLayout frameLayout;
        if (hybridCard != null && hybridCard.getParent() == null && (frameLayout = this.g) != null) {
            frameLayout.addView(hybridCard);
        }
        LJJI("onFallback");
    }

    @Override // X.InterfaceC2310091FNs
    public final boolean LJIILIIL(boolean z) {
        if (LJIL() != null) {
            InterfaceC2310151FNy interfaceC2310151FNy = this.k;
            if (interfaceC2310151FNy != null) {
                interfaceC2310151FNy.reload(true);
            }
            return true;
        }
        return false;
    }

    @Override // X.C2310121FNv, X.InterfaceC2310091FNs
    public final void onConfigurationChanged(Configuration newConfig) {
        InterfaceC2310151FNy interfaceC2310151FNy;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        DisplayMetrics displayMetrics = UGFileUtilsKt.getContext().getResources().getDisplayMetrics();
        if (displayMetrics != null && (interfaceC2310151FNy = this.k) != null) {
            interfaceC2310151FNy.updateScreenMetrics(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
    }

    @Override // X.C1FOH
    public final void LJIIIIZZ(HybridCard hybridCard) {
        FrameLayout frameLayout;
        if (hybridCard != null && hybridCard.getParent() == null && (frameLayout = this.g) != null) {
            frameLayout.addView(hybridCard);
        }
        this.b.Zw(true);
        boolean z = this.e;
        HybridCard hybridCardLJIL = LJIL();
        if (hybridCardLJIL != null) {
            hybridCardLJIL.visibleChange(z, "page");
        }
        LJJI("onRuntimeReady");
    }

    @Override // X.C1FOH
    public final void LIZJ(int i) {
        if (i > this.j) {
            TextView textView = this.i;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView.setText(StringBuilderCache.release(sb));
            }
            this.j = i;
        } else if (i < this.n) {
            this.f4872m++;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[FeedTabStable] sjb tab plugin progressMinusTimes ");
            sb2.append(this.f4872m);
            sb2.append(" times");
            LJJI(StringBuilderCache.release(sb2));
            if (this.f4872m >= 3) {
                this.f4872m = 0;
                EnsureManager.ensureNotReachHere("sjb tab plugin progressMinusTimes exceed 3");
            }
        }
        this.n = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2310141FNx(String str, C1FO4 campaignContainer) {
        boolean zBooleanValue;
        Boolean bool;
        super(str, campaignContainer);
        Intrinsics.checkNotNullParameter(campaignContainer, "campaignContainer");
        Object objLIZ = C1AZR.LIZ("live_tab_recreate_when_scheme_change");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.f = zBooleanValue;
        new AtomicBoolean(false);
    }

    @Override // X.InterfaceC2310091FNs
    public final View LJIILL(FragmentActivity activity, Context context) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.g = new FrameLayout(context);
        InterfaceC2310151FNy interfaceC2310151FNy = this.k;
        if (interfaceC2310151FNy != null) {
            interfaceC2310151FNy.onCreateView(context);
        }
        InterfaceC2310151FNy interfaceC2310151FNy2 = this.k;
        if (interfaceC2310151FNy2 != null) {
            interfaceC2310151FNy2.LIZLLL(this);
        }
        InterfaceC2310151FNy interfaceC2310151FNy3 = this.k;
        if (interfaceC2310151FNy3 != null) {
            interfaceC2310151FNy3.LJ(false);
        }
        HybridCard hybridCardLJIL = LJIL();
        if (hybridCardLJIL != null) {
            ViewParent parent = hybridCardLJIL.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hybridCardLJIL);
            }
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                frameLayout.addView(hybridCardLJIL);
            }
        }
        AccountProxyService.get().addLoginOrLogoutListener(this);
        return C2310121FNv.LJIJI(context, this.g);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) throws JSONException {
        String uid;
        HybridCard hybridCardLJIL;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            jSONObject.put("uid", uid);
            if (!TextUtils.isEmpty("loginStatusChange") && (hybridCardLJIL = LJIL()) != null) {
                hybridCardLJIL.sendJsEvent("loginStatusChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.xt.con.liv312", "oacc1res", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
