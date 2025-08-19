package Y;

import X.AbstractC339970DEi;
import X.C02YC;
import X.C08N4;
import X.C0CWP;
import X.C0CWZ;
import X.C0CYK;
import X.C0D0O;
import X.C0D4L;
import X.C0DA5;
import X.C0DBM;
import X.C0DC7;
import X.C0DCB;
import X.C0DE8;
import X.C0DEZ;
import X.C0DGN;
import X.C0DK0;
import X.C0DK3;
import X.C0DK7;
import X.C0DKA;
import X.C0DMN;
import X.C0E2X;
import X.C0E2Y;
import X.C0E62;
import X.C0E63;
import X.C0E6Y;
import X.C0XNL;
import X.C15UM;
import X.C2148508Nc;
import X.C2207108e2;
import X.C320660Car;
import X.C321760Ccd;
import X.C322830CeM;
import X.C323160Cet;
import X.C326650CkW;
import X.C326810Ckm;
import X.C327350Cle;
import X.C335400Cyd;
import X.C335420Cyf;
import X.C337620D5h;
import X.C338990DAo;
import X.C339980DEj;
import X.C340250DFk;
import X.C492101p6;
import X.C5804027z;
import X.InterfaceC20565515So;
import X.InterfaceC321340Cbx;
import X.InterfaceC321930Ccu;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.response.CommentSurveyDTO;
import com.bytedance.android.ec.model.response.SurveyOptionStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.comment.PostSource;
import com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentInteractiveView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.detailimages.AnchorV4DetailImageGalleryViewer;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.resourcecard.model.SearchItem;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.view.InflowSkuThumbnail;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InflowBottomCommonButton;
import com.bytedance.android.shopping.feed.widget.InflowSkuWidget;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonHeaderShowMenuFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonOrderShowMoreMenuFunction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

/* loaded from: classes53.dex */
public class ACListenerS8S0300000_7 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$0(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$1(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$10(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$10(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$11(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$11(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$12(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$12(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$13(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$13(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$14(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$14(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$15(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$15(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$16(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$16(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$17(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$17(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$18(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$18(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$19(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$19(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$2(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$2(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$20(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$20(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$21(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$21(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$3(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$3(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$4(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$4(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$5(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$5(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$6(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$6(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$7(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$7(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$8(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$8(aCListenerS8S0300000_7, view);
        }
    }

    public static final void onClick$9(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS8S0300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0300000_7.class.getName());
            LIZ$9(aCListenerS8S0300000_7, view);
        }
    }

    public static void LIZ$5(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName = null;
        SlcBaseViewHolderKt.handleAction(((C327350Cle) aCListenerS8S0300000_7.l0).LIZ, null, (IAction) aCListenerS8S0300000_7.l1, (FrameLayout) aCListenerS8S0300000_7.l2, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.top48.CommentButtonProvider$fillButtons$1$1$1", "com_bytedance_android_shopping_anchorv4_topnav_CommentButtonProvider$fillButtons$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName;
        CommentNodeVO commentNodeVO;
        String userPageSchema;
        String userPageSchema2;
        aCListenerS8S0300000_7.getClass();
        if (C02YC.LIZ() && (commentNodeVO = (CommentNodeVO) aCListenerS8S0300000_7.l0) != null && (userPageSchema = commentNodeVO.getUserPageSchema()) != null && C337620D5h.LIZJ(userPageSchema)) {
            CommentHeaderView commentHeaderView = (CommentHeaderView) aCListenerS8S0300000_7.l1;
            CommentNodeVO item = (CommentNodeVO) aCListenerS8S0300000_7.l0;
            InterfaceC20565515So mViewModel = (InterfaceC20565515So) aCListenerS8S0300000_7.l2;
            commentHeaderView.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
            C15UM c15um = C15UM.LIZ;
            CommentParams commentParamsLJI = mViewModel.LJI();
            Context context = commentHeaderView.getContext();
            c15um.getClass();
            C15UM.LJIIIZ(item, commentParamsLJI, context, "user_head");
            CommentHeaderView commentHeaderView2 = (CommentHeaderView) aCListenerS8S0300000_7.l1;
            CommentNodeVO commentNodeVO2 = (CommentNodeVO) aCListenerS8S0300000_7.l0;
            if (commentNodeVO2 == null || (userPageSchema2 = commentNodeVO2.getUserPageSchema()) == null) {
                userPageSchema2 = "";
            }
            CommentNodeVO commentNodeVO3 = (CommentNodeVO) aCListenerS8S0300000_7.l0;
            InterfaceC20565515So interfaceC20565515So = (InterfaceC20565515So) aCListenerS8S0300000_7.l2;
            commentHeaderView2.getClass();
            String strLIZIZ = CommentHeaderView.LIZIZ(commentNodeVO3, interfaceC20565515So, userPageSchema2);
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                ECRouterService.INSTANCE.openSchema(((CommentHeaderView) aCListenerS8S0300000_7.l1).getContext(), strLIZIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView$bind$2", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        List<Long> arrayList;
        String opDesc;
        String simpleName;
        SurveyOptionStruct surveyOptionStruct;
        SurveyOptionStruct surveyOptionStruct2;
        Integer opId;
        ((CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0).setVisibility(8);
        UIUtils.displayToast(((TextView) aCListenerS8S0300000_7.l1).getContext(), R.string.__res_0x7f111689);
        List<SurveyOptionStruct> options = ((CommentSurveyDTO) aCListenerS8S0300000_7.l2).getOptions();
        if (options != null && (surveyOptionStruct2 = (SurveyOptionStruct) CollectionsKt___CollectionsKt.firstOrNull((List) options)) != null && (opId = surveyOptionStruct2.getOpId()) != null) {
            CommentQuestionnaireLayout commentQuestionnaireLayout = (CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0;
            int iIntValue = opId.intValue();
            InterfaceC20565515So interfaceC20565515So = commentQuestionnaireLayout.b;
            if (interfaceC20565515So != null) {
                interfaceC20565515So.LJIIZILJ(PostSource.CLICK, iIntValue, 0);
            }
        }
        Disposable disposable = ((CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0).g;
        if (disposable != null) {
            disposable.dispose();
        }
        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
        InterfaceC20565515So interfaceC20565515So2 = ((CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0).b;
        if (interfaceC20565515So2 == null || (arrayList = interfaceC20565515So2.LJIIJJI()) == null) {
            arrayList = new ArrayList<>();
        }
        C0DMN.LIZ.getClass();
        String str = C0DMN.LIZIZ;
        List<SurveyOptionStruct> options2 = ((CommentSurveyDTO) aCListenerS8S0300000_7.l2).getOptions();
        if (options2 == null || (surveyOptionStruct = (SurveyOptionStruct) CollectionsKt___CollectionsKt.firstOrNull((List) options2)) == null || (opDesc = surveyOptionStruct.getOpDesc()) == null) {
            opDesc = "";
        }
        Context context = ((TextView) aCListenerS8S0300000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c335400Cyd.getClass();
        C335400Cyd.LIZJ(context, opDesc, str, arrayList);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentQuestionnaireLayout$bindQuestionnaireLayout$1$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentQuestionnaireLayout$bindQuestionnaireLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String strLIZJ;
        String str;
        C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l0;
        if (c0de8 != null) {
            C0DK0 c0dk0 = (C0DK0) aCListenerS8S0300000_7.l1;
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            if (c0dk0.f) {
                str = "button";
            } else {
                str = "coupon_get";
            }
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(c0de8, str, null, null, bool, null, null);
        }
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((C0DK0) aCListenerS8S0300000_7.l1).getContext();
        C0DKA c0dkaLJII = ((C0DK3) aCListenerS8S0300000_7.l2).LJII();
        String simpleName = null;
        if (c0dkaLJII != null) {
            strLIZJ = c0dkaLJII.LIZJ();
        } else {
            strLIZJ = null;
        }
        eCRouterService.openSchema(context, strLIZJ);
        ((C0DK0) aCListenerS8S0300000_7.l1).LIZIZ();
        ((C0DK0) aCListenerS8S0300000_7.l1).f = true;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.CouponNodeViewStyle4$bind$1", "com_bytedance_android_shopping_feed_resourcecard_view_CouponNodeViewStyle4$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String strLIZJ;
        aCListenerS8S0300000_7.getClass();
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l0;
        String simpleName = null;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de8, "button", null, null, bool, null, null);
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((C0DK7) aCListenerS8S0300000_7.l1).getContext();
        C0DKA c0dkaLJII = ((C0DK3) aCListenerS8S0300000_7.l2).LJII();
        if (c0dkaLJII != null) {
            strLIZJ = c0dkaLJII.LIZJ();
        } else {
            strLIZJ = null;
        }
        eCRouterService.openSchema(context, strLIZJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.CouponNodeViewStyle67$bind$3", "com_bytedance_android_shopping_feed_resourcecard_view_CouponNodeViewStyle67$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String str;
        FragmentActivity fragmentActivity;
        String recommendInfo;
        aCListenerS8S0300000_7.getClass();
        EventBus.getDefault().post(new C340250DFk("forward"));
        if (((C0DE8) aCListenerS8S0300000_7.l0).LJIJJLI) {
            str = "a1.b7365.c3865.d60364";
        } else {
            str = "a1.b7365.c4701.d05311";
        }
        Intrinsics.checkNotNull(view);
        Context context = ((C0DCB) aCListenerS8S0300000_7.l1).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        final C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l0;
        final C0DCB c0dcb = (C0DCB) aCListenerS8S0300000_7.l1;
        ILogClickBuyButtonCallback iLogClickBuyButtonCallback = new ILogClickBuyButtonCallback() { // from class: X.0DCD
            @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
            public final void logWhenClickBuyButton(String enterPageType, boolean z, Map<String, String> map) {
                String productId;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                Promotion promotion = c0dcb.getPromotion();
                Promotion promotion2 = c0dcb.getPromotion();
                ProductFeedViewModel productFeedViewModel = null;
                if (promotion2 != null && (promotionInfo = promotion2.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                    productId = baseInfo.getProductId();
                } else {
                    productId = null;
                }
                C0DE8 c0de82 = c0de8;
                Boolean bool = Boolean.FALSE;
                feedProductEventTracker.getClass();
                FeedProductEventTracker.LJIIJJI(c0de82, "buynow", productId, promotion, bool, null, null);
                Context context2 = c0dcb.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C0DE8 c0de83 = c0de8;
                if (c0de83 != null) {
                    productFeedViewModel = c0de83.LJIJ;
                }
                FeedProductEventTracker.LJIIIZ(context2, productFeedViewModel, c0de83, c0dcb.getPromotion(), null, null);
                EventBusWrapper.post(new C331890Csy());
            }
        };
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCListenerS8S0300000_7.l2;
        Promotion promotion = c0dcb.getPromotion();
        if (promotion != null) {
            recommendInfo = promotion.getRecommendInfo();
        } else {
            recommendInfo = null;
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
        btmItemBuilder.withPageFinder(PageFinder.via(view));
        ProductFeedActionHelper.LIZLLL(view, fragmentActivity, c0de8, iLogClickBuyButtonCallback, null, promotionProductStruct, recommendInfo, btmItemBuilder, null, false, null, null, null, 7952);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS8S0300000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.RowPanelView$bind$1$2", "com_bytedance_android_shopping_feed_resourcecard_view_RowPanelView$bind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        aCListenerS8S0300000_7.getClass();
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = ((InflowBottomCommonButton) aCListenerS8S0300000_7.l0).getContext();
        C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l1;
        Intrinsics.checkNotNull(view);
        String strLIZIZ = C338990DAo.LIZIZ(view, ((InflowFeedBottomBarView) aCListenerS8S0300000_7.l2).LIZIZ((C0DE8) aCListenerS8S0300000_7.l1));
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIJ(context, c0de8, true, strLIZIZ);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strLIZIZ2 = ((InflowFeedBottomBarView) aCListenerS8S0300000_7.l2).LIZIZ((C0DE8) aCListenerS8S0300000_7.l1);
        PageFinder pageFinderVia = PageFinder.via((View) aCListenerS8S0300000_7.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        ECRouterService.INSTANCE.openSchema(view.getContext(), C0DA5.LIZ(((InflowBottomCommonButton) aCListenerS8S0300000_7.l0).getJumpUrl(), btmSDK.createJumpSourceBtmToken(strLIZIZ2, pageFinderVia, null)));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS8S0300000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.bo.InflowFeedBottomBarView$bind$8$1", "com_bytedance_android_shopping_feed_view_bottombar_InflowFeedBottomBarView$bind$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName;
        Context context = ((C0DGN) aCListenerS8S0300000_7.l0).itemView.getContext();
        C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l1;
        if (context != null && c0de8 != null) {
            FeedProductEventTracker.LIZ.getClass();
            FeedProductEventTracker.LJJIIJZLJL(context, c0de8);
        }
        InflowSkuWidget inflowSkuWidget = (InflowSkuWidget) aCListenerS8S0300000_7.l2;
        if (inflowSkuWidget != null) {
            inflowSkuWidget.LIZ(view.getTag().toString());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.vie.InflowSkuThumbnailVH$bind$1", "com_bytedance_android_shopping_feed_viewholder_InflowSkuThumbnailVH$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName;
        String curImageUrl;
        C339980DEj videoProductFeedBanner;
        aCListenerS8S0300000_7.getClass();
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            final BaseCardDetailView baseCardDetailView = (BaseCardDetailView) aCListenerS8S0300000_7.l0;
            final ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aCListenerS8S0300000_7.l1;
            final C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l2;
            baseCardDetailView.LJ();
            ECFrescoService eCFrescoService = ECFrescoService.INSTANCE;
            AbstractC339970DEi cardHeaderView = baseCardDetailView.getCardHeaderView();
            if (cardHeaderView == null || (videoProductFeedBanner = cardHeaderView.getVideoProductFeedBanner()) == null || (curImageUrl = videoProductFeedBanner.getCurImageUrl()) == null) {
                curImageUrl = "";
            }
            eCFrescoService.downloadImageToCache(currentActivity, curImageUrl, new DownloadImageToCacheCallback() { // from class: X.0DET
                @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                public final void onError(String str) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(baseCardDetailView.getContext(), str, 0));
                }

                @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                public final void onFinish(String path) {
                    String curImageUrl2;
                    C339980DEj videoProductFeedBanner2;
                    Intrinsics.checkNotNullParameter(path, "path");
                    ECRouterService eCRouterService = ECRouterService.INSTANCE;
                    Context context = baseCardDetailView.getContext();
                    ProductFeedViewModel productFeedViewModel2 = productFeedViewModel;
                    C0DE8 c0de82 = c0de8;
                    AbstractC339970DEi cardHeaderView2 = baseCardDetailView.getCardHeaderView();
                    if (cardHeaderView2 == null || (videoProductFeedBanner2 = cardHeaderView2.getVideoProductFeedBanner()) == null || (curImageUrl2 = videoProductFeedBanner2.getCurImageUrl()) == null) {
                        curImageUrl2 = "";
                    }
                    eCRouterService.openSchema(context, productFeedViewModel2.Yk1(c0de82, path, curImageUrl2));
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.BaseCardDetailView$bindNewSameProductEntrance$1", "com_bytedance_android_shopping_feed_widget_BaseCardDetailView$bindNewSameProductEntrance$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName;
        List<? extends ECUrlModel> list;
        Context context = ((InflowSkuThumbnail) aCListenerS8S0300000_7.l0).getContext();
        C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l1;
        if (context != null && c0de8 != null) {
            FeedProductEventTracker.LIZ.getClass();
            FeedProductEventTracker.LJJIIJZLJL(context, c0de8);
        }
        ((InflowSkuWidget) aCListenerS8S0300000_7.l2).LIZ("main_pic");
        C339980DEj c339980DEj = ((InflowSkuWidget) aCListenerS8S0300000_7.l2).c;
        if (c339980DEj != null && (list = c339980DEj.h) != null && list.size() > 0) {
            c339980DEj.a.scrollToPosition(0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InflowSkuWidget$bind$1$1", "com_bytedance_android_shopping_feed_widget_InflowSkuWidget$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName;
        ((AbstractC339970DEi) aCListenerS8S0300000_7.l0).LIZJ();
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            final AbstractC339970DEi abstractC339970DEi = (AbstractC339970DEi) aCListenerS8S0300000_7.l0;
            final ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aCListenerS8S0300000_7.l1;
            final C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l2;
            ECFrescoService.INSTANCE.downloadImageToCache(currentActivity, abstractC339970DEi.getVideoProductFeedBanner().getCurImageUrl(), new DownloadImageToCacheCallback() { // from class: X.0DEW
                @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                public final void onError(String str) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(abstractC339970DEi.getContext(), str, 0));
                }

                @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                public final void onFinish(String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    ECRouterService.INSTANCE.openSchema(abstractC339970DEi.getContext(), productFeedViewModel.Yk1(c0de8, path, abstractC339970DEi.getVideoProductFeedBanner().getCurImageUrl()));
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.BaseCardHeaderView$bindNewSameProductEntrance$2", "com_bytedance_android_shopping_feed_widget_BaseCardHeaderView$bindNewSameProductEntrance$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) throws JSONException {
        ArrayList<String> arrayList;
        AnchorV3Param anchorV3ParamAl1;
        C0DBM c0dbm;
        String schema = ((TopicItemInfo) aCListenerS8S0300000_7.l0).getSchema();
        String simpleName = null;
        if (schema != null) {
            C0DEZ c0dez = (C0DEZ) aCListenerS8S0300000_7.l1;
            TopicItemInfo topicItemInfo = (TopicItemInfo) aCListenerS8S0300000_7.l0;
            List list = (List) aCListenerS8S0300000_7.l2;
            Context context = c0dez.getContext();
            String id = topicItemInfo.getId();
            ProductFeedViewModel viewModel = c0dez.getViewModel();
            if (viewModel != null && (c0dbm = viewModel.C) != null) {
                arrayList = c0dbm.LIZIZ;
            } else {
                arrayList = null;
            }
            ProductFeedViewModel viewModel2 = c0dez.getViewModel();
            if (viewModel2 != null) {
                anchorV3ParamAl1 = viewModel2.al1();
            } else {
                anchorV3ParamAl1 = null;
            }
            C0DC7.LIZIZ(context, schema, id, arrayList, list, anchorV3ParamAl1);
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context2 = ((C0DEZ) aCListenerS8S0300000_7.l1).getContext();
        TopicItemInfo topicItemInfo2 = (TopicItemInfo) aCListenerS8S0300000_7.l0;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIJIIJIL(context2, "label_click", topicItemInfo2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.GuessULikeProductCardHeaderView$bindTopicView$1", "com_bytedance_android_shopping_feed_widget_GuessULikeProductCardHeaderView$bindTopicView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        List<Long> arrayList;
        String opDesc;
        String simpleName;
        SurveyOptionStruct surveyOptionStruct;
        SurveyOptionStruct surveyOptionStruct2;
        Integer opId;
        ((CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0).setVisibility(8);
        UIUtils.displayToast(((TextView) aCListenerS8S0300000_7.l1).getContext(), R.string.__res_0x7f111689);
        List<SurveyOptionStruct> options = ((CommentSurveyDTO) aCListenerS8S0300000_7.l2).getOptions();
        if (options != null && (surveyOptionStruct2 = (SurveyOptionStruct) C492101p6.LIZ(options)) != null && (opId = surveyOptionStruct2.getOpId()) != null) {
            CommentQuestionnaireLayout commentQuestionnaireLayout = (CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0;
            int iIntValue = opId.intValue();
            InterfaceC20565515So interfaceC20565515So = commentQuestionnaireLayout.b;
            if (interfaceC20565515So != null) {
                interfaceC20565515So.LJIIZILJ(PostSource.CLICK, iIntValue, 0);
            }
        }
        Disposable disposable = ((CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0).g;
        if (disposable != null) {
            disposable.dispose();
        }
        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
        InterfaceC20565515So interfaceC20565515So2 = ((CommentQuestionnaireLayout) aCListenerS8S0300000_7.l0).b;
        if (interfaceC20565515So2 == null || (arrayList = interfaceC20565515So2.LJIIJJI()) == null) {
            arrayList = new ArrayList<>();
        }
        C0DMN.LIZ.getClass();
        String str = C0DMN.LIZIZ;
        List<SurveyOptionStruct> options2 = ((CommentSurveyDTO) aCListenerS8S0300000_7.l2).getOptions();
        if (options2 == null || (surveyOptionStruct = (SurveyOptionStruct) C492101p6.LIZ(options2)) == null || (opDesc = surveyOptionStruct.getOpDesc()) == null) {
            opDesc = "";
        }
        Context context = ((TextView) aCListenerS8S0300000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c335400Cyd.getClass();
        C335400Cyd.LIZJ(context, opDesc, str, arrayList);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentQuestionnaireLayout$bindQuestionnaireLayout$2$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentQuestionnaireLayout$bindQuestionnaireLayout$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        String strLJIJJ;
        YaTaInstance yaTaInstance = ((OrderCommonHeaderShowMenuFunction) aCListenerS8S0300000_7.l0).LIZJ;
        String simpleName = null;
        if (yaTaInstance != null && (absYataEventCenterLJIIJJI = yaTaInstance.LJIIJJI()) != null) {
            C0E63 c0e63 = C0E62.LIZIZ;
            YaTaInstance yaTaInstance2 = ((OrderCommonHeaderShowMenuFunction) aCListenerS8S0300000_7.l0).LIZJ;
            View viewLJIJJLI = ((C0E62) aCListenerS8S0300000_7.l1).LJIJJLI();
            C0E6Y c0e6yLJIJI = ((C0E62) aCListenerS8S0300000_7.l1).LJIJI();
            if (c0e6yLJIJI != null) {
                strLJIJJ = c0e6yLJIJI.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            C0E2X c0e2x = (C0E2X) aCListenerS8S0300000_7.l2;
            absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance2, viewLJIJJLI, strLJIJJ, c0e2x.LIZLLL, c0e2x.LIZ, "OrderCommonHeaderShowMenuFunction"));
        }
        Function0<Unit> function0 = ((OrderCommonHeaderShowMenuFunction) aCListenerS8S0300000_7.l0).LJFF;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.eve.fun1.OrderCommonHeaderShowMenuFunction$createItemView$1", "com_bytedance_android_shopping_orderlist_common_eventcenter_function_OrderCommonHeaderShowMenuFunction$createItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        String strLJIJJ;
        YaTaInstance yaTaInstance = ((OrderCommonOrderShowMoreMenuFunction) aCListenerS8S0300000_7.l0).LIZJ;
        String simpleName = null;
        if (yaTaInstance != null && (absYataEventCenterLJIIJJI = yaTaInstance.LJIIJJI()) != null) {
            C0E63 c0e63 = C0E62.LIZIZ;
            YaTaInstance yaTaInstance2 = ((OrderCommonOrderShowMoreMenuFunction) aCListenerS8S0300000_7.l0).LIZJ;
            View viewLJIJJLI = ((C0E62) aCListenerS8S0300000_7.l1).LJIJJLI();
            C0E6Y c0e6yLJIJI = ((C0E62) aCListenerS8S0300000_7.l1).LJIJI();
            if (c0e6yLJIJI != null) {
                strLJIJJ = c0e6yLJIJI.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            C0E2Y c0e2y = (C0E2Y) aCListenerS8S0300000_7.l2;
            absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance2, viewLJIJJLI, strLJIJJ, c0e2y.LIZJ, c0e2y.LIZ, "OrderCommonOrderShowMoreMenuFunction"));
        }
        Function0<Unit> function0 = ((OrderCommonOrderShowMoreMenuFunction) aCListenerS8S0300000_7.l0).LJFF;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.eve.fun1.OrderCommonOrderShowMoreMenuFunction$createTextView$1", "com_bytedance_android_shopping_orderlist_common_eventcenter_function_OrderCommonOrderShowMoreMenuFunction$createTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String simpleName;
        aCListenerS8S0300000_7.getClass();
        CommentPublishHelper commentPublishHelper = CommentPublishHelper.LIZ;
        Context context = ((CommentInteractiveView) aCListenerS8S0300000_7.l0).getContext();
        CommentNodeVO commentNodeVO = (CommentNodeVO) aCListenerS8S0300000_7.l1;
        commentPublishHelper.getClass();
        CommentPublishHelper.LJI(context, commentNodeVO);
        ((CommentInteractiveView) aCListenerS8S0300000_7.l0).LIZIZ((CommentNodeVO) aCListenerS8S0300000_7.l1, (InterfaceC20565515So) aCListenerS8S0300000_7.l2, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentInteractiveView$bindPublishWorkButton$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentInteractiveView$bindPublishWorkButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        boolean z;
        Integer bannerType;
        Function1 function1 = (Function1) aCListenerS8S0300000_7.l0;
        if (function1 != null) {
            function1.invoke(((C326650CkW) aCListenerS8S0300000_7.l1).c);
        }
        PromotionProductBannerStruct promotionProductBannerStruct = (PromotionProductBannerStruct) aCListenerS8S0300000_7.l2;
        if (promotionProductBannerStruct != null && (bannerType = promotionProductBannerStruct.getBannerType()) != null && bannerType.intValue() == 14) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            C0D4L c0d4l = C0D4L.LIZ;
            Context context = ((C326650CkW) aCListenerS8S0300000_7.l1).getContext();
            c0d4l.getClass();
            C323160Cet c323160Cet = new C323160Cet();
            c323160Cet.a = "security_source";
            C335420Cyf.LIZJ(c323160Cet, context, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3CommonBannerView$bind$4", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3CommonBannerView$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) throws JSONException {
        String simpleName;
        aCListenerS8S0300000_7.getClass();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = ((C322830CeM) aCListenerS8S0300000_7.l0).n;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZ("wuyou_service_info_card_click", true, "", false, null);
        }
        Context context = ((SimpleDraweeView) aCListenerS8S0300000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String link = ((C0CWZ) aCListenerS8S0300000_7.l2).h.getLink();
        if (link == null) {
            link = "";
        }
        ECLiveHybridUtil.LIZLLL(context, link, null, false, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det20.AnchorV4DetailHeadView$bindTagCard$1$1$1", "com_bytedance_android_shopping_anchorv4_voavhs_detailhead_AnchorV4DetailHeadView$bindTagCard$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        Object orNull;
        aCListenerS8S0300000_7.getClass();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = (AnchorV4VM) aCListenerS8S0300000_7.l0;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        String simpleName = null;
        if (anchorV4TrackerImplLIZIZ != null) {
            C0CYK c0cyk = (C0CYK) aCListenerS8S0300000_7.l1;
            List<String> list = c0cyk.g;
            if (list != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, c0cyk.c);
            } else {
                orNull = null;
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pic_type", orNull));
            anchorV4TrackerImplLIZIZ.LIZ("pd_picture_click", true, "", false, null);
        }
        C2207108e2 c2207108e2 = (C2207108e2) aCListenerS8S0300000_7.l2;
        List<ECUrlModel> list2 = ((C0CYK) aCListenerS8S0300000_7.l1).f;
        Intrinsics.checkNotNull(view);
        int i = ((C0CYK) aCListenerS8S0300000_7.l1).c;
        c2207108e2.getClass();
        if (list2 != null) {
            Context context = c2207108e2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AnchorV4DetailImageGalleryViewer anchorV4DetailImageGalleryViewer = new AnchorV4DetailImageGalleryViewer(context);
            anchorV4DetailImageGalleryViewer.setOpenLocation(2);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(GalleryMediaModel.Companion.fromECUrlModel((ECUrlModel) it.next(), false, null, null));
            }
            GalleryViewer.setMedias$default(anchorV4DetailImageGalleryViewer, arrayList, false, 2, null);
            anchorV4DetailImageGalleryViewer.showAnimated(i, view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det11.AnchorV4DetailImageView$bindUI$1", "com_bytedance_android_shopping_anchorv4_voavhs_detailimages_AnchorV4DetailImageView$bindUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
        Integer type;
        CommonFindSameElement commonFindSameElement;
        InterfaceC321340Cbx interfaceC321340Cbx;
        String strLIZJ;
        Integer type2;
        CommonFindSameElement commonFindSameElement2;
        CommonFindSameElement commonFindSameElement3;
        String schema;
        C0CWP c0cwp = ((C321760Ccd) aCListenerS8S0300000_7.l0).a;
        String simpleName = null;
        if (c0cwp != null && (interfaceC321340Cbx = c0cwp.LIZIZ) != null) {
            C320660Car c320660Car = (C320660Car) aCListenerS8S0300000_7.l1;
            if (c320660Car != null && (commonFindSameElement3 = c320660Car.LJIIZILJ) != null && (schema = commonFindSameElement3.getSchema()) != null) {
                strLIZJ = C0D0O.LIZJ(schema, (TextView) aCListenerS8S0300000_7.l2, "a1.b8094.c86220.d09040", new Pair[0]);
            } else {
                strLIZJ = null;
            }
            C320660Car c320660Car2 = (C320660Car) aCListenerS8S0300000_7.l1;
            if (c320660Car2 != null && (commonFindSameElement2 = c320660Car2.LJIIZILJ) != null) {
                type2 = commonFindSameElement2.getType();
            } else {
                type2 = null;
            }
            interfaceC321340Cbx.LJ(strLIZJ, null, type2);
        }
        InterfaceC321340Cbx interfaceC321340Cbx2 = ((C321760Ccd) aCListenerS8S0300000_7.l0).b;
        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx2.LJIILJJIL()) != null) {
            C320660Car c320660Car3 = (C320660Car) aCListenerS8S0300000_7.l1;
            if (c320660Car3 != null && (commonFindSameElement = c320660Car3.LJIIZILJ) != null) {
                type = commonFindSameElement.getType();
            } else {
                type = null;
            }
            interfaceC321930CcuLJIILJJIL.LJJIIJZLJL(3, 1, type);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FindSameView$update$8$1", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FindSameView$update$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        String videoId;
        String str;
        String str2;
        String uri;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        String enterFrom;
        ProductFeedViewModel productFeedViewModel2;
        AnchorV3Param anchorV3ParamAl12;
        aCListenerS8S0300000_7.getClass();
        JsonObject jsonObject = new JsonObject();
        C0DE8 c0de8 = (C0DE8) aCListenerS8S0300000_7.l0;
        String str3 = "";
        if (c0de8 == null || (productFeedViewModel2 = c0de8.LJIJ) == null || (anchorV3ParamAl12 = productFeedViewModel2.al1()) == null || (videoId = anchorV3ParamAl12.getVideoId()) == null) {
            videoId = "";
        }
        jsonObject.addProperty("group_id", videoId);
        C0DE8 c0de82 = (C0DE8) aCListenerS8S0300000_7.l0;
        String simpleName = null;
        if (c0de82 != null) {
            str = c0de82.LJJI;
        } else {
            str = null;
        }
        jsonObject.addProperty("product_id", str);
        C0DE8 c0de83 = (C0DE8) aCListenerS8S0300000_7.l0;
        if (c0de83 == null || (str2 = c0de83.LJIJJ) == null) {
            str2 = "";
        }
        jsonObject.addProperty("request_id", str2);
        C0DE8 c0de84 = (C0DE8) aCListenerS8S0300000_7.l0;
        if (c0de84 != null && (productFeedViewModel = c0de84.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null && (enterFrom = logExtraData.getEnterFrom()) != null) {
            str3 = enterFrom;
        }
        jsonObject.addProperty("chnid", str3);
        ECUrlModel jumpUrl = ((SearchItem) aCListenerS8S0300000_7.l1).getJumpUrl();
        if (jumpUrl != null) {
            uri = jumpUrl.getUri();
        } else {
            uri = null;
        }
        Uri uri2 = Uri.parse(uri);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        Uri uriLIZJ = C5804027z.LIZJ(uri2, "search_passthrough_params", jsonObject.toString());
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) aCListenerS8S0300000_7.l2);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        ECRouterService.INSTANCE.openSchema(((C08N4) aCListenerS8S0300000_7.l2).getContext(), C0DA5.LIZ(uriLIZJ.toString(), btmSDK.createJumpSourceBtmToken("c295463.d0", pageFinderVia, null)));
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = ((C08N4) aCListenerS8S0300000_7.l2).getContext();
        C0DE8 c0de85 = (C0DE8) aCListenerS8S0300000_7.l0;
        SearchItem searchItem = (SearchItem) aCListenerS8S0300000_7.l1;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIII(context, c0de85, searchItem);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.SearchCardView$bindImageCard$1$3", "com_bytedance_android_shopping_feed_view_SearchCardView$bindImageCard$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS8S0300000_7 aCListenerS8S0300000_7, View view) {
        Object orNull;
        aCListenerS8S0300000_7.getClass();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = (AnchorV4VM) aCListenerS8S0300000_7.l0;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        String simpleName = null;
        if (anchorV4TrackerImplLIZIZ != null) {
            C0CYK c0cyk = (C0CYK) aCListenerS8S0300000_7.l1;
            List<String> list = c0cyk.g;
            if (list != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, c0cyk.c);
            } else {
                orNull = null;
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pic_type", orNull));
            anchorV4TrackerImplLIZIZ.LIZ("pd_picture_click", true, "", false, null);
        }
        C2148508Nc c2148508Nc = (C2148508Nc) aCListenerS8S0300000_7.l2;
        C0CYK c0cyk2 = (C0CYK) aCListenerS8S0300000_7.l1;
        List<ECUrlModel> list2 = c0cyk2.f;
        int i = c0cyk2.c;
        c2148508Nc.getClass();
        if (list2 != null) {
            Context context = c2148508Nc.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AnchorV4DetailImageGalleryViewer anchorV4DetailImageGalleryViewer = new AnchorV4DetailImageGalleryViewer(context);
            anchorV4DetailImageGalleryViewer.setOpenLocation(2);
            ArrayList arrayList = new ArrayList();
            for (ECUrlModel eCUrlModel : list2) {
                GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
                galleryMediaModel.setType(10);
                galleryMediaModel.setUrl(eCUrlModel.getFirstUrl());
                galleryMediaModel.setWidth(Integer.valueOf(eCUrlModel.getWidth()));
                galleryMediaModel.setHeight(Integer.valueOf(eCUrlModel.getHeight()));
                galleryMediaModel.setContentDescription(null);
                galleryMediaModel.setSkuDescTitle(null);
                arrayList.add(galleryMediaModel);
            }
            GalleryViewer.setMedias$default(anchorV4DetailImageGalleryViewer, arrayList, false, 2, null);
            anchorV4DetailImageGalleryViewer.showAnimated(i, c2148508Nc);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0300000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det11.AnchorV4DetailImageMoreInfoView$bindUI$5", "com_bytedance_android_shopping_anchorv4_voavhs_detailimages_AnchorV4DetailImageMoreInfoView$bindUI$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS8S0300000_7(Object obj, TopicItemInfo topicItemInfo, C0DEZ c0dez, List<TopicItemInfo> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = topicItemInfo;
        this.l2 = c0dez;
    }
}
