package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.commercialize.feed.photo.view.LinesChangeTextView;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573770qwm extends QPresenter {
    public C1665340tKT a;
    public RemoteRoundImageView b;
    public DmtTextView c;
    public FrameLayout d;
    public DmtTextView e;
    public ViewGroup f;
    public LinesChangeTextView g;
    public AwemeRawAd h;
    public C1659990tBq i;
    public final ViewOnLayoutChangeListenerC1573780qwn j = new View.OnLayoutChangeListener() { // from class: X.0qwn
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C1659990tBq c1659990tBq;
            QArchLiveData<Integer> qArchLiveData;
            if (i6 != i2 && (c1659990tBq = this.a.i) != null && (qArchLiveData = c1659990tBq.g) != null) {
                qArchLiveData.setValue(Integer.valueOf(i2));
            }
        }
    };

    public final void T(String str) {
        Aweme aweme;
        String openUrl;
        String microAppUrl;
        String strLIZLLL;
        WeChatMiniAppInfo weChatMiniAppInfoLJ;
        String lynxScheme;
        C1665340tKT c1665340tKT;
        Aweme aweme2;
        C1665340tKT c1665340tKT2 = this.a;
        if (c1665340tKT2 != null) {
            aweme = c1665340tKT2.a;
        } else {
            aweme = null;
        }
        ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(C1672940tWj.LIZ, aweme);
        if (imageProductDataLJJ == null || (openUrl = imageProductDataLJJ.LIZJ()) == null) {
            AwemeRawAd awemeRawAd = this.h;
            if (awemeRawAd != null) {
                openUrl = awemeRawAd.getOpenUrl();
            } else {
                openUrl = null;
            }
        }
        if (imageProductDataLJJ == null || (microAppUrl = imageProductDataLJJ.LIZ()) == null) {
            AwemeRawAd awemeRawAd2 = this.h;
            if (awemeRawAd2 != null) {
                microAppUrl = awemeRawAd2.getMicroAppUrl();
            } else {
                microAppUrl = null;
            }
        }
        if (imageProductDataLJJ != null) {
            strLIZLLL = imageProductDataLJJ.LIZLLL();
            weChatMiniAppInfoLJ = imageProductDataLJJ.LJ();
            NativeSiteConfig nativeSiteConfigLIZIZ = imageProductDataLJJ.LIZIZ();
            if (nativeSiteConfigLIZIZ != null) {
                lynxScheme = nativeSiteConfigLIZIZ.getLynxScheme();
            }
            c1665340tKT = this.a;
            if (c1665340tKT == null && (aweme2 = c1665340tKT.a) != null) {
                AdOpenUtilsService.LIZ().LJJIJIIJIL(getQContext().context(), aweme2, weChatMiniAppInfoLJ, openUrl, microAppUrl, lynxScheme, strLIZLLL, 0, new C1566330qkm("attention_ad", str, false, null), 9, null, null);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                C19818112Zc c19818112ZcLIZIZ = C1573830qws.LIZIZ(awemeRawAdLIZIZ, "click");
                c19818112ZcLIZIZ.LIZLLL(str, "refer");
                c19818112ZcLIZIZ.LJIIIZ();
                if (awemeRawAdLIZIZ != null) {
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                    return;
                }
                return;
            }
        }
        strLIZLLL = null;
        weChatMiniAppInfoLJ = null;
        lynxScheme = null;
        c1665340tKT = this.a;
        if (c1665340tKT == null) {
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1665340tKT c1665340tKT;
        C1659990tBq c1659990tBq;
        RemoteRoundImageView remoteRoundImageView;
        Object objCreateFailure;
        ViewGroup viewGroup;
        AwemeRawAd awemeRawAdLIZIZ;
        String nickname = null;
        if (qModel instanceof C1665340tKT) {
            c1665340tKT = (C1665340tKT) qModel;
        } else {
            c1665340tKT = null;
        }
        this.a = c1665340tKT;
        if (c1665340tKT != null) {
            Aweme aweme = c1665340tKT.a;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            this.h = awemeRawAdLIZIZ;
        }
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1659990tBq = (C1659990tBq) viewModelProviderLIZ.get(C1659990tBq.class);
        } else {
            c1659990tBq = null;
        }
        this.i = c1659990tBq;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._1t_res_0x7f0a04ac);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.j);
        }
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.user_name);
        this.b = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.user_avatar);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fxh);
        this.g = (LinesChangeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fw__res_0x7f0a2a58);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x6);
        ViewCompat.setTransitionName(frameLayout, getQContext().context().getResources().getString(R.string.__res_0x7f11027e));
        this.d = frameLayout;
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5);
        RemoteRoundImageView remoteRoundImageView2 = this.b;
        if (remoteRoundImageView2 != null) {
            ViewCompat.setTransitionName(remoteRoundImageView2, getQContext().context().getResources().getString(R.string.__res_0x7f11027f));
        }
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            ViewCompat.setTransitionName(dmtTextView, getQContext().context().getResources().getString(R.string.__res_0x7f110280));
        }
        AwemeRawAd awemeRawAd = this.h;
        if (awemeRawAd != null) {
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(awemeRawAd.getButtonText());
                String learnMoreBgColor = awemeRawAd.getLearnMoreBgColor();
                if (learnMoreBgColor != null) {
                    try {
                        ViewParent parent = dmtTextView2.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor));
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.pho.com7.ads26", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
            }
            C1665340tKT c1665340tKT2 = this.a;
            if (c1665340tKT2 != null && c1665340tKT2.l) {
                LinesChangeTextView linesChangeTextView = this.g;
                if (linesChangeTextView != null) {
                    linesChangeTextView.setInitState(2);
                }
            } else {
                LinesChangeTextView linesChangeTextView2 = this.g;
                if (linesChangeTextView2 != null) {
                    linesChangeTextView2.setInitState(1);
                }
            }
            LinesChangeTextView linesChangeTextView3 = this.g;
            if (linesChangeTextView3 != null) {
                linesChangeTextView3.setText(awemeRawAd.getTitle());
            }
            C1665340tKT c1665340tKT3 = this.a;
            Intrinsics.checkNotNull(c1665340tKT3);
            Aweme aweme2 = c1665340tKT3.a;
            Intrinsics.checkNotNull(aweme2);
            User author = aweme2.getAuthor();
            DmtTextView dmtTextView3 = this.c;
            if (dmtTextView3 != null) {
                String source = awemeRawAd.getSource();
                if (source == null) {
                    if (author != null) {
                        nickname = author.getNickname();
                    }
                    source = nickname;
                }
                dmtTextView3.setText(source);
            }
            UrlModel avatarUser = awemeRawAd.getAvatarUser();
            if (avatarUser != null && (remoteRoundImageView = this.b) != null) {
                FrescoHelper.LJIIJJI(avatarUser, remoteRoundImageView);
            }
            RemoteRoundImageView remoteRoundImageView3 = this.b;
            if (remoteRoundImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteRoundImageView3, new ACListenerS40S0100000_2(this, 1675));
            }
            DmtTextView dmtTextView4 = this.c;
            if (dmtTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 1676));
            }
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(this, 1677));
            }
            FrameLayout frameLayout2 = this.d;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS40S0100000_2(this, 1678));
            }
        }
    }
}
