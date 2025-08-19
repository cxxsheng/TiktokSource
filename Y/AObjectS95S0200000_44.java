package Y;

import X.AbstractC2194381Anh;
import X.C10761042q;
import X.C1231970i3U;
import X.C146D;
import X.C1673230tXC;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1680020ti9;
import X.C18DY;
import X.C18FL;
import X.C191Z;
import X.C193P;
import X.C196H;
import X.C199R;
import X.C19NQ;
import X.C21398218ht;
import X.C215136191f;
import X.C215155191y;
import X.C21563019Kf;
import X.C2191621AjF;
import X.C2193361Am3;
import X.C2202291B1c;
import X.C929260aBF;
import X.C951760alX;
import X.C969303js;
import X.C978530bSi;
import X.CountDownTimerC21562819Kd;
import X.InterfaceC1659530tB6;
import X.InterfaceC215114190j;
import X.InterfaceC215305197s;
import X.InterfaceC21570519Nc;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCommerceEggComponent;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import com.ss.android.ugc.aweme.commercialize.ab.LokiComponentBindRenderExp;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponent;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponent$showConfirmTips$1;
import com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardNativePendantCenterPresenter;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardNativePendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantGuideView;
import com.ss.android.ugc.aweme.ui.DoubleBallTextDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AObjectS95S0200000_44 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
        }
    }

    public static final void onChanged$5(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        ((OtherAnchor) aObjectS95S0200000_44.l0).LJJIJL((ViewGroup) aObjectS95S0200000_44.l1, (C18DY) obj);
    }

    public AObjectS95S0200000_44(C2193361Am3 c2193361Am3, int i) {
        this.$t = i;
        this.l1 = c2193361Am3;
    }

    public static final void onChanged$10(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNull(pair);
        C215136191f.LIZ(pair, ((LokiComponent) aObjectS95S0200000_44.l0).B, (C146D) aObjectS95S0200000_44.l1).LIZ();
    }

    public static final void onChanged$15(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        Boolean bool = (Boolean) obj;
        if (((C19NQ) aObjectS95S0200000_44.l0).b) {
            ((InterfaceC21570519Nc) aObjectS95S0200000_44.l1).setVisibility(!bool.booleanValue());
        }
    }

    public static final void onChanged$8(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNull(pair);
        C215136191f.LIZ(pair, ((AsyncLokiComponent) aObjectS95S0200000_44.l0).H, (C146D) aObjectS95S0200000_44.l1).LIZ();
    }

    public static final void onChanged$0(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String str;
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aObjectS95S0200000_44.l0;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) aObjectS95S0200000_44.l1;
        gamePromoteFeedAnchorImpl.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPausePlay data = ");
        sb.append((String) obj);
        sb.append("，gameName=");
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        gamePromoteFeedAnchorImpl.LJJIIZ(StringBuilderCache.release(sb));
        C21563019Kf c21563019Kf = gamePromoteFeedAnchorImpl.c;
        if (c21563019Kf != null) {
            c21563019Kf.LIZ();
        }
    }

    public static final void onChanged$14(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        BaseListFragmentPanel baseListFragmentPanel;
        QPlayVM qPlayVM;
        C1680020ti9 c1680020ti9;
        C2202291B1c.LIZJ(HotSpotChannelLaunchState.VIDEO_FIRST_FRAME);
        C2202291B1c.LIZLLL();
        androidx.lifecycle.Observer observer = (androidx.lifecycle.Observer) ((Ref.ObjectRef) aObjectS95S0200000_44.l0).element;
        if (observer != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aObjectS95S0200000_44.l1;
            if ((interfaceC1659530tB6 instanceof C1231970i3U) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && (qPlayVM = baseListFragmentPanel.getQPlayVM()) != null && (c1680020ti9 = qPlayVM.c) != null) {
                c1680020ti9.removeObserver(observer);
            }
        }
    }

    public static final void onChanged$4(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        AdIndicationStateContext stateContext;
        C193P c193p = ((AdIndicationLinkComponent) aObjectS95S0200000_44.l0).A;
        if (c193p != null && (stateContext = c193p.getStateContext()) != null) {
            stateContext.LJIIJJI = true;
        }
        Handler handlerLJIIIIZZ = ((C146D) aObjectS95S0200000_44.l1).LJIIIIZZ(2, null);
        final AdIndicationLinkComponent adIndicationLinkComponent = (AdIndicationLinkComponent) aObjectS95S0200000_44.l0;
        handlerLJIIIIZZ.postDelayed(new Runnable() { // from class: X.193e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AdIndicationStateContext stateContext2;
                C193T c193t;
                C193P c193p2 = adIndicationLinkComponent.A;
                if (c193p2 != null && (stateContext2 = c193p2.getStateContext()) != null && (c193t = stateContext2.LJIIIZ) != null) {
                    c193t.setVisibility(4);
                }
            }
        }, 1000L);
    }

    public static final void onChanged$1(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String str;
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aObjectS95S0200000_44.l0;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) aObjectS95S0200000_44.l1;
        gamePromoteFeedAnchorImpl.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoResumePlay data = ");
        sb.append((String) obj);
        sb.append("，gameName=");
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        gamePromoteFeedAnchorImpl.LJJIIZ(StringBuilderCache.release(sb));
        C21563019Kf c21563019Kf = gamePromoteFeedAnchorImpl.c;
        if (c21563019Kf != null) {
            c21563019Kf.LIZ();
            if (c21563019Kf.LIZLLL > 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CustomCountDownTimer_resume_handler");
                c21563019Kf.LJ = transmitHandler;
                CountDownTimerC21562819Kd countDownTimerC21562819Kd = new CountDownTimerC21562819Kd(c21563019Kf.LIZLLL, c21563019Kf);
                CallbackContextCarrier.captureAndSet(countDownTimerC21562819Kd);
                c21563019Kf.LIZIZ = countDownTimerC21562819Kd.start();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$12(Y.AObjectS95S0200000_44 r3, java.lang.Object r4) {
        /*
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent r0 = (com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent) r0
            X.190j r1 = r0.B
            if (r1 == 0) goto L66
            java.lang.String r0 = "1282"
            X.18zP r0 = r1.LIZLLL(r0)
            if (r0 == 0) goto L66
            boolean r1 = r0.LJIILIIL()
            r0 = 1
            if (r1 != r0) goto L66
        L17:
            r2 = 0
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.l1
            X.146D r0 = (X.C146D) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIJ(r0)
            if (r0 != 0) goto L57
            java.lang.String r1 = "图文lynxbutton加载失败"
            java.lang.Object r0 = r3.l1
            X.146D r0 = (X.C146D) r0
            com.ss.android.ugc.aweme.commercialize.feed.mannor.componentutils.NewConvertAreaUtils.LIZIZ(r0, r1)
            java.lang.Object r0 = r3.l1
            X.146D r0 = (X.C146D) r0
            androidx.fragment.app.Fragment r1 = r0.getFragment()
            r0 = 1
            androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r1, r2, r0)
            if (r1 == 0) goto L57
            java.lang.Class<X.0qnC> r0 = X.C1567830qnC.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0qnC r0 = (X.C1567830qnC) r0
            if (r0 == 0) goto L57
            X.0tYA<java.lang.Long> r2 = r0.b
            if (r2 == 0) goto L57
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.postValue(r0)
        L57:
            return
        L58:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent r0 = (com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent) r0
            X.190j r1 = r0.B
            if (r1 == 0) goto L57
            java.lang.String r0 = "mannor.showLynxButton"
            r1.LJ(r0, r2)
            return
        L66:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS95S0200000_44.onChanged$12(Y.AObjectS95S0200000_44, java.lang.Object):void");
    }

    public static final void onChanged$16(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        Activity activity;
        C18FL c18fl = (C18FL) obj;
        if (c18fl != null) {
            if (c18fl.LIZ) {
                DoubleBallTextDialog doubleBallTextDialog = new DoubleBallTextDialog(((C2193361Am3) aObjectS95S0200000_44.l1).LIZ);
                aObjectS95S0200000_44.l0 = doubleBallTextDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallTextDialog);
                return;
            }
            Context context = ((C2193361Am3) aObjectS95S0200000_44.l1).LIZ;
            if (context instanceof FragmentActivity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            DoubleBallTextDialog doubleBallTextDialog2 = (DoubleBallTextDialog) aObjectS95S0200000_44.l0;
            if (doubleBallTextDialog2 != null && (activity instanceof FragmentActivity) && activity != null && !activity.isFinishing()) {
                doubleBallTextDialog2.dismiss();
            }
            if (Intrinsics.areEqual(c18fl.LIZIZ, Boolean.FALSE)) {
                DuxToast.showText(((C2193361Am3) aObjectS95S0200000_44.l1).LIZ, c18fl.LIZJ);
                return;
            }
            AbstractC2194381Anh abstractC2194381AnhLIZIZ = C2191621AjF.LIZIZ();
            if (abstractC2194381AnhLIZIZ == null) {
                return;
            }
            abstractC2194381AnhLIZIZ.pause(null);
        }
    }

    public static final void onChanged$17(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        Boolean boolValueOf;
        FeedAdRewardLynxPendantManager feedAdRewardLynxPendantManager;
        FeedAdRewardPendantGuideView feedAdRewardPendantGuideView;
        C929260aBF c929260aBF = (C929260aBF) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFeedVisible: ");
        if (c929260aBF != null) {
            boolValueOf = Boolean.valueOf(c929260aBF.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (!c929260aBF.LIZ && (feedAdRewardPendantGuideView = (feedAdRewardLynxPendantManager = (FeedAdRewardLynxPendantManager) aObjectS95S0200000_44.l0).h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(feedAdRewardLynxPendantManager.c, feedAdRewardPendantGuideView);
            feedAdRewardPendantGuideView.setCallback(null);
            feedAdRewardLynxPendantManager.h = null;
        }
        if (c929260aBF.LIZ) {
            FeedAdRewardLynxPendantManager feedAdRewardLynxPendantManager2 = (FeedAdRewardLynxPendantManager) aObjectS95S0200000_44.l0;
            if (feedAdRewardLynxPendantManager2.h == null) {
                feedAdRewardLynxPendantManager2.LJ();
                ((FeedAdRewardLynxPendantManager) aObjectS95S0200000_44.l0).LJFF((Function0) aObjectS95S0200000_44.l1);
            }
        }
    }

    public static final void onChanged$18(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        TextSwitcher textSwitcher = (TextSwitcher) ((FeedAdRewardNativePendantCenterPresenter) aObjectS95S0200000_44.l0).f.getValue();
        String str = String.format(C21398218ht.LIZ(((InspireInfo) aObjectS95S0200000_44.l1).getPendantCenterCountdownText(), "看%d秒\n本视频"), Arrays.copyOf(new Object[]{Long.valueOf(((InspireInfo) aObjectS95S0200000_44.l1).getInspireTime() - (((C969303js) obj).LIZ / 1000))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textSwitcher.setCurrentText(str);
    }

    public static final void onChanged$19(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        Boolean boolValueOf;
        FeedAdRewardNativePendantManager feedAdRewardNativePendantManager;
        FeedAdRewardPendantGuideView feedAdRewardPendantGuideView;
        C929260aBF c929260aBF = (C929260aBF) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFeedVisible: ");
        if (c929260aBF != null) {
            boolValueOf = Boolean.valueOf(c929260aBF.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (!c929260aBF.LIZ && (feedAdRewardPendantGuideView = (feedAdRewardNativePendantManager = (FeedAdRewardNativePendantManager) aObjectS95S0200000_44.l0).h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(feedAdRewardNativePendantManager.c, feedAdRewardPendantGuideView);
            feedAdRewardPendantGuideView.setCallback(null);
            feedAdRewardNativePendantManager.h = null;
        }
        if (c929260aBF.LIZ) {
            FeedAdRewardNativePendantManager feedAdRewardNativePendantManager2 = (FeedAdRewardNativePendantManager) aObjectS95S0200000_44.l0;
            if (feedAdRewardNativePendantManager2.h == null) {
                feedAdRewardNativePendantManager2.LJFF();
                ((FeedAdRewardNativePendantManager) aObjectS95S0200000_44.l0).LJI((Function0) aObjectS95S0200000_44.l1);
            }
        }
    }

    public static final void onChanged$2(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String aid;
        FeedCommerceEggComponent feedCommerceEggComponent;
        InterfaceC215305197s interfaceC215305197s;
        C1673230tXC c1673230tXC = (C1673230tXC) obj;
        String str = c1673230tXC.LIZ;
        if (str != null) {
            Aweme aweme = ((FeedCommerceEggComponent) aObjectS95S0200000_44.l0).a.getAweme();
            if (((aweme != null && aweme.getUserDigg() == 0) || !AccountProxyService.userService().isLogin()) && c1673230tXC.LIZIZ) {
                Aweme aweme2 = ((C146D) aObjectS95S0200000_44.l1).getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (str.equals(aid) && (interfaceC215305197s = (feedCommerceEggComponent = (FeedCommerceEggComponent) aObjectS95S0200000_44.l0).B) != null) {
                    feedCommerceEggComponent.LJJLIIIJJIZ();
                    interfaceC215305197s.LIZ(new C199R("like", "", "", str, null, 16));
                }
            }
        }
    }

    public static final void onChanged$3(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String aid;
        InterfaceC215305197s interfaceC215305197s;
        C1673230tXC c1673230tXC = (C1673230tXC) obj;
        ((FeedCommerceEggComponent) aObjectS95S0200000_44.l0).LJJLIIIJJIZ();
        String str = c1673230tXC.LIZ;
        if (str != null && c1673230tXC.LIZIZ) {
            Aweme aweme = ((C146D) aObjectS95S0200000_44.l1).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (str.equals(aid) && (interfaceC215305197s = ((FeedCommerceEggComponent) aObjectS95S0200000_44.l0).B) != null) {
                interfaceC215305197s.LIZ(new C199R("like", "", "", str, null, 16));
            }
        }
    }

    public static final void onChanged$11(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String aid;
        int awemePosition;
        boolean z;
        InterfaceC215114190j interfaceC215114190j;
        C1673830tYA<C951760alX> c1673830tYA;
        C951760alX value;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        C215155191y c215155191y = (C215155191y) obj;
        String str = c215155191y.LIZ;
        int i = c215155191y.LIZIZ;
        int i2 = c215155191y.LIZJ;
        Aweme aweme = ((C146D) aObjectS95S0200000_44.l0).getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Object objLIZIZ = ((C146D) aObjectS95S0200000_44.l0).LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid);
        } else {
            awemePosition = -1;
        }
        int pageType = ((C146D) aObjectS95S0200000_44.l0).getPageType();
        C1673740tY1 c1673740tY1 = ((MannorVideoComponent) aObjectS95S0200000_44.l1).b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.v) != null && (value = c1673830tYA.getValue()) != null) {
            z = value.LIZIZ;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(str) && i == pageType && !TextUtils.equals(str, aid) && i2 == awemePosition - 1 && !z && ((Number) LokiComponentBindRenderExp.LIZ.getValue()).intValue() == 2) {
            MannorVideoComponent mannorVideoComponent = (MannorVideoComponent) aObjectS95S0200000_44.l1;
            if (mannorVideoComponent.LJFF() && (interfaceC215114190j = mannorVideoComponent.B) != null) {
                interfaceC215114190j.LIZ();
            }
        }
    }

    public static final void onChanged$13(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String authorUid;
        Aweme awemeLJJLIIIJJIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        if (((C196H) aObjectS95S0200000_44.l0).LJJLIIIJJIZ() != null) {
            String userId = followStatus.getUserId();
            Aweme awemeLJJLIIIJJIZ2 = ((C196H) aObjectS95S0200000_44.l0).LJJLIIIJJIZ();
            if (awemeLJJLIIIJJIZ2 != null) {
                authorUid = awemeLJJLIIIJJIZ2.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (TextUtils.equals(userId, authorUid) && (awemeLJJLIIIJJIZ = ((C196H) aObjectS95S0200000_44.l0).LJJLIIIJJIZ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                if (awemeRawAdLIZIZ.isHardAd() && Intrinsics.areEqual("follow", awemeRawAdLIZIZ.getType())) {
                    C196H c196h = (C196H) aObjectS95S0200000_44.l0;
                    if (c196h.C != null) {
                        C978530bSi c978530bSi = C978530bSi.LIZ;
                        ALambdaS318S0300000_44 aLambdaS318S0300000_44 = new ALambdaS318S0300000_44(followStatus, c196h, (C146D) aObjectS95S0200000_44.l1, 7);
                        c978530bSi.getClass();
                        C978530bSi.LIZJ(aLambdaS318S0300000_44);
                        return;
                    }
                }
                if (!awemeRawAdLIZIZ.isHardAd() || awemeRawAdLIZIZ.getFollowLibraId() != 3 || !followStatus.isFollowSuccess()) {
                    return;
                }
                if (followStatus.getFollowStatus() != 1 && followStatus.getFollowStatus() != 2) {
                    return;
                }
                C978530bSi c978530bSi2 = C978530bSi.LIZ;
                ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44((C196H) aObjectS95S0200000_44.l0, 244);
                c978530bSi2.getClass();
                C978530bSi.LIZJ(aLambdaS875S0100000_44);
            }
        }
    }

    public static final void onChanged$7(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String authorUid;
        Aweme awemeLJJLIIIJJIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        if (((NativeButtonComponent) aObjectS95S0200000_44.l0).LJJLIIIJJIZ() != null) {
            String userId = followStatus.getUserId();
            Aweme awemeLJJLIIIJJIZ2 = ((NativeButtonComponent) aObjectS95S0200000_44.l0).LJJLIIIJJIZ();
            if (awemeLJJLIIIJJIZ2 != null) {
                authorUid = awemeLJJLIIIJJIZ2.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (TextUtils.equals(userId, authorUid) && (awemeLJJLIIIJJIZ = ((NativeButtonComponent) aObjectS95S0200000_44.l0).LJJLIIIJJIZ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                if (awemeRawAdLIZIZ.isHardAd() && Intrinsics.areEqual("follow", awemeRawAdLIZIZ.getType())) {
                    NativeButtonComponent nativeButtonComponent = (NativeButtonComponent) aObjectS95S0200000_44.l0;
                    if (nativeButtonComponent.C != null) {
                        C978530bSi c978530bSi = C978530bSi.LIZ;
                        ALambdaS318S0300000_44 aLambdaS318S0300000_44 = new ALambdaS318S0300000_44(followStatus, nativeButtonComponent, (C146D) aObjectS95S0200000_44.l1, 6);
                        c978530bSi.getClass();
                        C978530bSi.LIZJ(aLambdaS318S0300000_44);
                        return;
                    }
                }
                if (!awemeRawAdLIZIZ.isHardAd() || awemeRawAdLIZIZ.getFollowLibraId() != 3 || !followStatus.isFollowSuccess()) {
                    return;
                }
                if (followStatus.getFollowStatus() != 1 && followStatus.getFollowStatus() != 2) {
                    return;
                }
                C978530bSi c978530bSi2 = C978530bSi.LIZ;
                ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28((NativeButtonComponent) aObjectS95S0200000_44.l0, 107);
                c978530bSi2.getClass();
                C978530bSi.LIZJ(aLambdaS859S0100000_28);
            }
        }
    }

    public static final void onChanged$9(AObjectS95S0200000_44 aObjectS95S0200000_44, Object obj) {
        String aid;
        int awemePosition;
        boolean z;
        C191Z c191z;
        C1673830tYA<C951760alX> c1673830tYA;
        C951760alX value;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        C215155191y c215155191y = (C215155191y) obj;
        String str = c215155191y.LIZ;
        int i = c215155191y.LIZIZ;
        int i2 = c215155191y.LIZJ;
        Aweme aweme = ((C146D) aObjectS95S0200000_44.l0).getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Object objLIZIZ = ((C146D) aObjectS95S0200000_44.l0).LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid);
        } else {
            awemePosition = -1;
        }
        int pageType = ((C146D) aObjectS95S0200000_44.l0).getPageType();
        C1673740tY1 c1673740tY1 = ((LokiComponent) aObjectS95S0200000_44.l1).b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.v) != null && (value = c1673830tYA.getValue()) != null) {
            z = value.LIZIZ;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(str) && i == pageType && !TextUtils.equals(str, aid) && i2 == awemePosition - 1 && !z && ((Number) LokiComponentBindRenderExp.LIZ.getValue()).intValue() == 2) {
            LokiComponent lokiComponent = (LokiComponent) aObjectS95S0200000_44.l1;
            if (lokiComponent.LJFF() && (c191z = lokiComponent.B) != null) {
                c191z.render();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$6(Y.AObjectS95S0200000_44 r39, java.lang.Object r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS95S0200000_44.onChanged$6(Y.AObjectS95S0200000_44, java.lang.Object):void");
    }

    public AObjectS95S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS95S0200000_44(com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent r2, X.C146D r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 11 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS95S0200000_44.<init>(com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent, X.146D, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS95S0200000_44(com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent r2, X.C146D r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 9 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS95S0200000_44.<init>(com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent, X.146D, int):void");
    }

    public static final void LIZIZ$1(JSONArray jSONArray, long j, JSONObject jSONObject, FeedConvertFeedbackSheetComponent feedConvertFeedbackSheetComponent, String str, C146D c146d) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        jSONArray.put(j);
        jSONObject.put("tips_show_array", jSONArray);
        ((Keva) feedConvertFeedbackSheetComponent.D.getValue()).storeString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Aweme aweme = c146d.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            awemeRawAdLIZIZ.setHasShownOrderCenterDialog(true);
        }
        feedConvertFeedbackSheetComponent.a.LJIIIIZZ(2, null).postDelayed(new FeedConvertFeedbackSheetComponent$showConfirmTips$1(feedConvertFeedbackSheetComponent), 300L);
    }

    public static final void LIZ$0(JSONObject jSONObject, JSONArray jSONArray, String str, JSONObject jSONObject2, FeedConvertFeedbackSheetComponent feedConvertFeedbackSheetComponent, String str2, C146D c146d) throws JSONException {
        FragmentManager parentFragmentManager;
        ConvertPopupInfo convertPopupInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        jSONObject.put("dialog_show_array", jSONArray);
        jSONObject.put(str, jSONObject2);
        ((Keva) feedConvertFeedbackSheetComponent.D.getValue()).storeString(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Aweme aweme = c146d.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            awemeRawAdLIZIZ2.setHasShownOrderCenterDialog(true);
        }
        Aweme aweme2 = feedConvertFeedbackSheetComponent.a.getAweme();
        Context context = feedConvertFeedbackSheetComponent.a.getContext();
        Fragment fragment = feedConvertFeedbackSheetComponent.a.getFragment();
        if (fragment != null) {
            parentFragmentManager = fragment.getParentFragmentManager();
        } else {
            parentFragmentManager = null;
        }
        Aweme aweme3 = feedConvertFeedbackSheetComponent.a.getAweme();
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            convertPopupInfo = awemeRawAdLIZIZ.getConvertPopupInfo();
        } else {
            convertPopupInfo = null;
        }
        String curSecUserId = AccountProxyService.get().userService().getCurSecUserId();
        if (aweme2 != null && convertPopupInfo != null && parentFragmentManager != null && convertPopupInfo.getType() == 2) {
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            DuxBasicPanel duxBasicPanelBuild = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null).build();
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS16S0200000_2(duxBasicPanelBuild, feedConvertFeedbackSheetComponent, 389));
            basicPanelDefaultHeader.switchToBlackIconStyle();
            String title = convertPopupInfo.getTitle();
            if (title != null) {
                basicPanelDefaultHeader.setTitle(title, 3);
            }
            duxBasicPanelBuild.setMaxPanelHeight(DuxUnitExtensionKt.dp2px(210));
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            C10761042q c10761042q = new C10761042q(context, null);
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            duxInfoPanelDoubleBtnActionView.configLeftBtn("暂未完成", new ACListenerS1S0400000_2(context, duxBasicPanelBuild, feedConvertFeedbackSheetComponent, convertPopupInfo, 13));
            duxInfoPanelDoubleBtnActionView.configRightBtn("我已完成", new ACListenerS4S1400000_2(context, convertPopupInfo, duxBasicPanelBuild, feedConvertFeedbackSheetComponent, curSecUserId, 0));
            duxInfoPanelDoubleBtnActionView.getView();
            c10761042q.h = duxInfoPanelDoubleBtnActionView;
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.topToBottom = c10761042q.b.getId();
            layoutParams.verticalBias = 1.0f;
            layoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            c10761042q.addView(duxInfoPanelDoubleBtnActionView, layoutParams);
            c10761042q.setTitleAttr(AFLambdaS401S0000000_42.get$arr$(36));
            c10761042q.setDesc(convertPopupInfo.getContent());
            builder.content(c10761042q);
            duxBasicPanelBuild.setPanelConfig(builder);
            duxBasicPanelBuild.setPanelHeader(basicPanelDefaultHeader);
            duxBasicPanelBuild.show(parentFragmentManager, "");
            feedConvertFeedbackSheetComponent.LJJLIIIJJIZ("othershow", "page");
        }
    }
}
