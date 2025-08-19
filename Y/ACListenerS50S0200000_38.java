package Y;

import X.AbstractC19245310Au;
import X.AbstractC19301010Wf;
import X.AnonymousClass1042;
import X.AnonymousClass1044;
import X.AnonymousClass1106;
import X.AnonymousClass1108;
import X.AnonymousClass1117;
import X.AnonymousClass1164;
import X.C01BI;
import X.C041A;
import X.C09H8;
import X.C0BEF;
import X.C0MCA;
import X.C0VSS;
import X.C0XNL;
import X.C105D;
import X.C10CE;
import X.C10CJ;
import X.C10E0;
import X.C10E4;
import X.C10E7;
import X.C10E9;
import X.C10EA;
import X.C10EI;
import X.C10EW;
import X.C10EY;
import X.C10G5;
import X.C10GD;
import X.C10GE;
import X.C10GF;
import X.C10H8;
import X.C10ON;
import X.C10W6;
import X.C10WS;
import X.C10WY;
import X.C10X3;
import X.C140Q;
import X.C1758110vk6;
import X.C192188100p;
import X.C192285104i;
import X.C192426109t;
import X.C19244810Ap;
import X.C19245910Ba;
import X.C19246010Bb;
import X.C19248510Ca;
import X.C19252910Ds;
import X.C19253310Dw;
import X.C19254410Eh;
import X.C19264110Ia;
import X.C19269910Kg;
import X.C19270310Kk;
import X.C19284110Ps;
import X.C19284310Pu;
import X.C19284510Pw;
import X.C19284610Px;
import X.C19284710Py;
import X.C19301210Wh;
import X.C19315810an;
import X.C19345410fZ;
import X.C19348710g6;
import X.C19360610i1;
import X.C19363210iR;
import X.C19391710n2;
import X.C19405810pJ;
import X.C19444710va;
import X.C19453210wx;
import X.C19459010xt;
import X.C19460210y5;
import X.C19460310y6;
import X.C19460910yC;
import X.C19461010yD;
import X.C19461410yH;
import X.C19462610yT;
import X.C19463010yX;
import X.C19464810yp;
import X.C19468310zO;
import X.C1DCZ;
import X.C2253531D2e;
import X.C2253641D2p;
import X.C2264311DdC;
import X.C439301ga;
import X.C561800Ltv;
import X.C964380b5t;
import X.InterfaceC19284810Pz;
import X.InterfaceC19299710Vs;
import X.InterfaceC19375910kU;
import X.InterfaceC19405510pG;
import X.InterfaceC19443110vK;
import X.InterfaceC19443610vP;
import X.InterfaceC880290YYm;
import Y.ACListenerS50S0200000_38;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.comment.CommentDialogFragment;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFloatEntrancePresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailTitleBarPresenter;
import com.bytedance.ies.ugc.aweme.book.book.share.BookShareApi;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentFolderList;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.recommenduser.single.RecUserSingleCardViewModel;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateFeedParam;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedComponentExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadUIExtension;
import com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerMoreButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock;
import com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.following.ui.moreOptionV2.MoreOptionDialogV2;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedMobExtension;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListViewModel;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.experiment.BlockItSeeMeTextExperiment;
import com.ss.android.ugc.aweme.profile.model.CraftsmanRankStruct;
import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagsLayout;
import com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserTitleItemView;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ACListenerS50S0200000_38 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException, UnsupportedEncodingException {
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$0(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$1(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$1(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$10(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$9(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$11(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$10(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$12(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$11(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$15(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        AnonymousClass1117 anonymousClass1117 = (AnonymousClass1117) aCListenerS50S0200000_38.l0;
        SmartRouter.buildRoute(anonymousClass1117.a, ((C964380b5t) aCListenerS50S0200000_38.l1).LIZJ()).open();
        anonymousClass1117.l2("click_fans_entrance");
    }

    public static final void onClick$16(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$12(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$17(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$13(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$18(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$14(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$19(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$15(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$2(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$2(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$20(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$16(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$21(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$17(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$22(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$18(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$24(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$19(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$26(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$20(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$27(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$21(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$28(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$22(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$29(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$23(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$3(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$3(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$30(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        C10X3 c10x3 = (C10X3) aCListenerS50S0200000_38.l0;
        AlertDialog alertDialog = (AlertDialog) aCListenerS50S0200000_38.l1;
        DialogInterface.OnClickListener onClickListener = c10x3.LJIILIIL;
        if (onClickListener != null) {
            onClickListener.onClick(alertDialog, -2);
        }
        alertDialog.dismiss();
    }

    public static final void onClick$31(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        C10X3 c10x3 = (C10X3) aCListenerS50S0200000_38.l0;
        AlertDialog alertDialog = (AlertDialog) aCListenerS50S0200000_38.l1;
        DialogInterface.OnClickListener onClickListener = c10x3.LJIIL;
        if (onClickListener != null) {
            onClickListener.onClick(alertDialog, -1);
        }
        alertDialog.dismiss();
    }

    public static final void onClick$4(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$4(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$5(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$5(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$6(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$6(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$7(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$7(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$9(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS50S0200000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS50S0200000_38.class.getName());
            LIZ$8(aCListenerS50S0200000_38, view);
        }
    }

    public static final void onClick$13(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        Fragment fragment;
        AnonymousClass1108 anonymousClass1108 = (AnonymousClass1108) aCListenerS50S0200000_38.l0;
        User user = (User) aCListenerS50S0200000_38.l1;
        anonymousClass1108.getClass();
        if (C19315810an.LIZIZ(user)) {
            MoreOptionManager moreOptionManager = anonymousClass1108.q;
            if (moreOptionManager != null && (fragment = anonymousClass1108.p) != null) {
                ImageView imageView = anonymousClass1108.h;
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                anonymousClass1108.r.getClass();
                moreOptionManager.LIZ(user, imageView, childFragmentManager, "click_search_result", 0, false);
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast(anonymousClass1108.itemView.getContext(), R.string.__res_0x7f116edd).show();
    }

    public static final void onClick$14(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        AnonymousClass1117 anonymousClass1117 = (AnonymousClass1117) aCListenerS50S0200000_38.l0;
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aCListenerS50S0200000_38.l1;
        anonymousClass1117.l2("click_i");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(anonymousClass1117.a);
        duxAlertDialogBuilder.title("我的粉丝");
        duxAlertDialogBuilder.message(spannableStringBuilder);
        duxAlertDialogBuilder.positiveButton("我知道了", null, null);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        TextView messageView = duxAlertDialogBuild.getMessageView();
        Objects.requireNonNull(messageView);
        messageView.setGravity(8388611);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }

    public static final void onClick$23(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String str;
        User user = (User) aCListenerS50S0200000_38.l0;
        PersonalTagStruct personalTagStruct = (PersonalTagStruct) aCListenerS50S0200000_38.l1;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (AccountProxyService.userService().isMe(user.getUid())) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            eventMapBuilder.appendParam("enter_from", str);
            eventMapBuilder.appendParam("link_type", personalTagStruct.getLinkype());
            eventMapBuilder.appendParam("label_type", "personal_info_label");
            eventMapBuilder.appendParam("author_id", user.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.RecommendTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.RecommendTagLayoutManagerImpl", "lambda$addCommonTag$1", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/profile/model/PersonalTagStruct;Landroid/view/View;)V", ProfileManager.VERSION);
            SmartRouter.buildRoute(view.getContext(), personalTagStruct.getAction()).open();
        }
    }

    public static final void onClick$8(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        boolean z;
        C19405810pJ c19405810pJ = (C19405810pJ) aCListenerS50S0200000_38.l0;
        User user = (User) aCListenerS50S0200000_38.l1;
        c19405810pJ.e.d80(user);
        c19405810pJ.e.jL0(user);
        c19405810pJ.d.setUser(user);
        LifecycleOwner lifecycleOwner = c19405810pJ.a;
        boolean z2 = true;
        if (lifecycleOwner instanceof InterfaceC19405510pG) {
            InterfaceC19405510pG interfaceC19405510pG = (InterfaceC19405510pG) lifecycleOwner;
            View view2 = c19405810pJ.itemView;
            View view3 = c19405810pJ.f3953m;
            if (c19405810pJ.w == null) {
                z2 = false;
            }
            interfaceC19405510pG.jc(user, view2, view3, z2);
        } else {
            C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
            Context context = c19405810pJ.itemView.getContext();
            View view4 = c19405810pJ.f3953m;
            if (c19405810pJ.w != null) {
                z = true;
            } else {
                z = false;
            }
            c19391710n2.LJJI(user, lifecycleOwner, context, view4, z).show();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c19405810pJ.r);
        eventMapBuilderNewBuilder.appendParam("previous_page", c19405810pJ.q);
        eventMapBuilderNewBuilder.appendParam("to_user_id", c19405810pJ.c.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_friend_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FriendsSearchAdapter", "com.ss.android.ugc.aweme.following.FriendsSearchAdapter$ViewHolder", "mobClickMoreOptionBtn", "()V", "0");
    }

    public static void LIZ$1(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        C10EY value;
        String strLIZLLL;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS50S0200000_38.l0) && (value = ((LearningBookDetailTitleBarPresenter) aCListenerS50S0200000_38.l1).a0().u.getValue()) != null && (strLIZLLL = value.LIZLLL()) != null) {
            LearningBookDetailTitleBarPresenter learningBookDetailTitleBarPresenter = (LearningBookDetailTitleBarPresenter) aCListenerS50S0200000_38.l1;
            BookShareApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(BookShareApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            Disposable disposableSubscribe = CommonUtilsKt.LJIJ(CommonUtilsKt.LJJIFFI(((BookShareApi) objCreate).fetchBookImShare(strLIZLLL))).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS123S1200000_42((LearningBookDetailTitleBarPresenter) aCListenerS50S0200000_38.l1, strLIZLLL, value, 2), 12), new AConsumerS125S0100000_38((Function1) new ALambdaS888S0100000_4((LearningBookDetailTitleBarPresenter) aCListenerS50S0200000_38.l1, 91), 12));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            learningBookDetailTitleBarPresenter.T(disposableSubscribe);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.pre.LearningBookDetailTitleBarPresenter$initView$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_book_book_presenter_LearningBookDetailTitleBarPresenter$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        aCListenerS50S0200000_38.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 300L)) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), "网络不可用").show();
            } else if (AccountProxyService.userService().isMe(((C19444710va) aCListenerS50S0200000_38.l0).d.getUid()) && C01BI.LIZ()) {
                C19444710va c19444710va = (C19444710va) aCListenerS50S0200000_38.l0;
                c19444710va.getClass();
                C2253531D2e c2253531D2e = new C2253531D2e();
                c2253531D2e.LIZ = c19444710va.u;
                c2253531D2e.LIZIZ = c19444710va.c.getPreviousPage();
                c2253531D2e.LIZJ = "click";
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                String strLJJIJ = c2253641D2p.LJJIJ(c19444710va.u);
                if (strLJJIJ == null) {
                    strLJJIJ = "friends_like_list";
                }
                c2253531D2e.LIZLLL = strLJJIJ;
                c2253531D2e.LJFF = c19444710va.c.getTabName();
                c2253641D2p.LJJIJIIJIL(c2253531D2e);
                Function1<Object, Unit> function1 = c19444710va.L;
                if (function1 != null) {
                    function1.invoke(c2253531D2e);
                }
            } else {
                ((C19444710va) aCListenerS50S0200000_38.l0).LJIIJ((User) aCListenerS50S0200000_38.l1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.int3.FamiliarRecommendBlock$bind$1", "com_ss_android_ugc_aweme_interaction_interact_FamiliarRecommendBlock$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$16(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) throws UnsupportedEncodingException {
        Integer numLJIIIIZZ;
        AbstractC19245310Au abstractC19245310Au = (AbstractC19245310Au) aCListenerS50S0200000_38.l0;
        Function2<Object, ? super Integer, Unit> function2 = abstractC19245310Au.f;
        String simpleName = null;
        if (function2 != null) {
            function2.invoke(((C192426109t) aCListenerS50S0200000_38.l1).LIZ.LIZJ(), Integer.valueOf(((AbstractC19245310Au) aCListenerS50S0200000_38.l0).getAdapterPosition()));
        } else {
            Function1<? super C192426109t, Unit> function1 = abstractC19245310Au.d;
            if (function1 != null) {
                function1.invoke((C192426109t) aCListenerS50S0200000_38.l1);
            }
            Function2<Object, ? super Integer, Unit> function22 = ((AbstractC19245310Au) aCListenerS50S0200000_38.l0).e;
            if (function22 != null) {
                function22.invoke(((C192426109t) aCListenerS50S0200000_38.l1).LIZ.LIZJ(), Integer.valueOf(((AbstractC19245310Au) aCListenerS50S0200000_38.l0).getAdapterPosition()));
            }
            C10CE c10ce = C10CE.LIZ;
            Context context = ((AbstractC19245310Au) aCListenerS50S0200000_38.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C192426109t c192426109t = (C192426109t) aCListenerS50S0200000_38.l1;
            C19244810Ap c19244810Ap = c192426109t.LIZ;
            C10CJ c10cj = c192426109t.LJ;
            String str = c192426109t.LJFF;
            C10CJ c10cj2 = c192426109t.LJI;
            C19244810Ap c19244810Ap2 = (C19244810Ap) ((AbstractC19245310Au) aCListenerS50S0200000_38.l0).a;
            if (c19244810Ap2 != null) {
                numLJIIIIZZ = c19244810Ap2.LJIIIIZZ();
            } else {
                numLJIIIIZZ = null;
            }
            PadChannelSectionType padChannelSectionType = ((C192426109t) aCListenerS50S0200000_38.l1).LIZLLL;
            C09H8 c09h8 = ((AbstractC19245310Au) aCListenerS50S0200000_38.l0).h;
            c10ce.getClass();
            C10CE.LJIILIIL(context, c19244810Ap, c10cj, str, c10cj2, numLJIIIIZZ, padChannelSectionType, c09h8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.car.vie.ba.BaseCardViewHolder$setItemClickListener$1", "com_ss_android_ugc_aweme_pad_impl_channel_common_card_viewholder_base_BaseCardViewHolder$setItemClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String str;
        InterfaceC19375910kU interfaceC19375910kU;
        if (EventBusWrapper.isRegistered((RecUserTitleItemView) aCListenerS50S0200000_38.l0)) {
            EventBusWrapper.post(new C105D(((RecUserTitleItemView) aCListenerS50S0200000_38.l0).hashCode(), ((C192285104i) aCListenerS50S0200000_38.l1).b.LJFF.LJIIJ));
        } else {
            ((RecUserTitleItemView) aCListenerS50S0200000_38.l0).LIZLLL();
        }
        RelationItemViewMobParams mobParams = ((C192285104i) aCListenerS50S0200000_38.l1).b.LIZLLL;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (mobParams.LJJI == 1) {
            str = "rec_user_dislike";
        } else {
            str = "close_follow_card";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", mobParams.LIZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", mobParams.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper", "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper", "logRecommendCardDislikeEvent", "(Lcom/ss/android/ugc/aweme/recuser/config/RelationItemViewMobParams;)V", "0");
        if (((C192285104i) aCListenerS50S0200000_38.l1).b.LJI.LIZ) {
            RelationService.INSTANCE.recUserService().LJFF(((C192285104i) aCListenerS50S0200000_38.l1).b.LIZLLL.LJJ);
        }
        C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
        Object objLIZ = c2264311DdC.LJIILL().LIZ();
        String simpleName = null;
        if ((objLIZ instanceof InterfaceC19375910kU) && (interfaceC19375910kU = (InterfaceC19375910kU) objLIZ) != null) {
            interfaceC19375910kU.LJ();
            c2264311DdC.LJIILL().LIZJ(null, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.RecUserTitleItemView$2", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserTitleItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        aCListenerS50S0200000_38.getClass();
        C19269910Kg c19269910Kg = CollectionType.Companion;
        int iLIZIZ = ((C19284610Px) aCListenerS50S0200000_38.l0).LIZIZ();
        c19269910Kg.getClass();
        CollectionType collectionTypeLIZIZ = C19269910Kg.LIZIZ(iLIZIZ);
        if (collectionTypeLIZIZ != CollectionType.UnSupport) {
            InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService = ProfileServiceImpl.LIZ().collectionFolderService();
            if (interfaceC19284810PzCollectionFolderService != null) {
                interfaceC19284810PzCollectionFolderService.LIZJ();
            }
            EventBusWrapper.post(new C0MCA(collectionTypeLIZIZ));
        }
        C10ON.LIZ(2, "snackbar", ((C19284610Px) aCListenerS50S0200000_38.l0).LIZLLL());
        C19284310Pu.LIZ.getClass();
        C19284310Pu.LIZIZ.LIZ.storeBoolean("has_clicked_bottom_bar", true);
        DuxPopupNotice duxPopupNotice = ((C19284710Py) aCListenerS50S0200000_38.l1).LIZ;
        String simpleName = null;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        C19284710Py.LIZJ = false;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.groupbuy.BottomFloatBar$showIfNeed$1$4$1", "com_ss_android_ugc_aweme_commerce_sdk_collection_groupbuy_BottomFloatBar$showIfNeed$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String str;
        int i;
        String strLIZLLL;
        String strLJ;
        String str2;
        String strLIZLLL2;
        String strLJ2;
        String strLJFF;
        aCListenerS50S0200000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C19246010Bb c19246010Bb = (C19246010Bb) aCListenerS50S0200000_38.l0;
            if (c19246010Bb != null) {
                str = c19246010Bb.LIZIZ;
                i = c19246010Bb.LIZJ;
            } else {
                str = null;
                i = 0;
            }
            C19245910Ba c19245910Ba = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba != null) {
                strLIZLLL = c19245910Ba.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            C19245910Ba c19245910Ba2 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba2 != null) {
                strLJ = c19245910Ba2.LJ();
            } else {
                strLJ = null;
            }
            C19248510Ca.LIZ(i, str, "game_cover", strLIZLLL, strLJ);
            C19246010Bb c19246010Bb2 = (C19246010Bb) aCListenerS50S0200000_38.l0;
            if (c19246010Bb2 != null) {
                str2 = c19246010Bb2.LIZIZ;
            } else {
                str2 = null;
            }
            C19245910Ba c19245910Ba3 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba3 != null) {
                strLIZLLL2 = c19245910Ba3.LIZLLL();
            } else {
                strLIZLLL2 = null;
            }
            C19245910Ba c19245910Ba4 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba4 != null) {
                strLJ2 = c19245910Ba4.LJ();
            } else {
                strLJ2 = null;
            }
            C19248510Ca.LIZJ(str2, strLIZLLL2, strLJ2);
            C19245910Ba c19245910Ba5 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba5 != null && (strLJFF = c19245910Ba5.LJFF()) != null) {
                C19246010Bb c19246010Bb3 = (C19246010Bb) aCListenerS50S0200000_38.l0;
                boolean z = C561800Ltv.LIZ;
                String str3 = c19246010Bb3.LIZIZ;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C561800Ltv.LIZ(context, str3, strLJFF);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.vie.BaseGameViewHolder$setData$2", "com_ss_android_ugc_aweme_pad_impl_channel_game_viewholder_BaseGameViewHolder$setData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String str;
        int i;
        String strLIZLLL;
        String strLJ;
        String str2;
        String strLIZLLL2;
        String strLJ2;
        String strLJFF;
        aCListenerS50S0200000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C19246010Bb c19246010Bb = (C19246010Bb) aCListenerS50S0200000_38.l0;
            if (c19246010Bb != null) {
                str = c19246010Bb.LIZIZ;
                i = c19246010Bb.LIZJ;
            } else {
                str = null;
                i = 0;
            }
            C19245910Ba c19245910Ba = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba != null) {
                strLIZLLL = c19245910Ba.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            C19245910Ba c19245910Ba2 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba2 != null) {
                strLJ = c19245910Ba2.LJ();
            } else {
                strLJ = null;
            }
            C19248510Ca.LIZ(i, str, "play_icon", strLIZLLL, strLJ);
            C19246010Bb c19246010Bb2 = (C19246010Bb) aCListenerS50S0200000_38.l0;
            if (c19246010Bb2 != null) {
                str2 = c19246010Bb2.LIZIZ;
            } else {
                str2 = null;
            }
            C19245910Ba c19245910Ba3 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba3 != null) {
                strLIZLLL2 = c19245910Ba3.LIZLLL();
            } else {
                strLIZLLL2 = null;
            }
            C19245910Ba c19245910Ba4 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba4 != null) {
                strLJ2 = c19245910Ba4.LJ();
            } else {
                strLJ2 = null;
            }
            C19248510Ca.LIZJ(str2, strLIZLLL2, strLJ2);
            C19245910Ba c19245910Ba5 = (C19245910Ba) aCListenerS50S0200000_38.l1;
            if (c19245910Ba5 != null && (strLJFF = c19245910Ba5.LJFF()) != null) {
                C19246010Bb c19246010Bb3 = (C19246010Bb) aCListenerS50S0200000_38.l0;
                boolean z = C561800Ltv.LIZ;
                String str3 = c19246010Bb3.LIZIZ;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C561800Ltv.LIZ(context, str3, strLJFF);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.vie.MiniGameHorizontalVH$setData$1", "com_ss_android_ugc_aweme_pad_impl_channel_game_viewholder_MiniGameHorizontalVH$setData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        aCListenerS50S0200000_38.getClass();
        C19269910Kg c19269910Kg = CollectionType.Companion;
        int iLIZ = ((C19284510Pw) aCListenerS50S0200000_38.l0).LIZ();
        c19269910Kg.getClass();
        CollectionType collectionTypeLIZIZ = C19269910Kg.LIZIZ(iLIZ);
        if (collectionTypeLIZIZ != CollectionType.UnSupport) {
            InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService = ProfileServiceImpl.LIZ().collectionFolderService();
            if (interfaceC19284810PzCollectionFolderService != null) {
                interfaceC19284810PzCollectionFolderService.LIZJ();
            }
            EventBusWrapper.post(new C0MCA(collectionTypeLIZIZ));
        }
        C10ON.LIZ(1, "upper_banner", ((C19284510Pw) aCListenerS50S0200000_38.l0).LIZJ());
        C19284310Pu.LIZ.getClass();
        C19284310Pu.LIZIZ.LIZ.storeBoolean("has_clicked_top_tip", true);
        C041A c041a = (C041A) aCListenerS50S0200000_38.l1;
        c041a.getClass();
        CrashlyticsWrapper.log(3, "TopEmbeddedTip", "hide...");
        ViewGroup.LayoutParams layoutParams = c041a.getLayoutParams();
        String simpleName = null;
        if (layoutParams != null) {
            layoutParams.height = 0;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c041a, layoutParams);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.groupbuy.TopEmbeddedTip$showIfNeed$3", "com_ss_android_ugc_aweme_commerce_sdk_collection_groupbuy_TopEmbeddedTip$showIfNeed$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS50S0200000_38.l0)) {
            ((ChooseFavoritesFolderDialog) aCListenerS50S0200000_38.l1).getCallback().invoke((ChooseFavoritesFolderDialog) aCListenerS50S0200000_38.l1, 0, null);
            C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ChooseFavoritesFolderDialog$onCreate$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog$onCreate$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS50S0200000_38.l0)) {
            FavoritesSubFragmentFolderList favoritesSubFragmentFolderList = (FavoritesSubFragmentFolderList) aCListenerS50S0200000_38.l1;
            favoritesSubFragmentFolderList.getClass();
            C10GE c10ge = C19253310Dw.LIZ;
            C10GE c10geLIZ = C10GF.LIZ();
            c10geLIZ.LIZIZ = "favorite_page";
            c10geLIZ.LIZJ = "favorite_page";
            c10geLIZ.LJIILIIL = true;
            c10geLIZ.LIZ(CollectionsKt__CollectionsKt.emptyList());
            C10GD c10gd = C10GD.LJFF;
            FavoritesExternalKt.LIZ(c10gd, new ALambdaS563S0200000_38(favoritesSubFragmentFolderList, c10geLIZ, 23), new ALambdaS869S0100000_38(favoritesSubFragmentFolderList, 223), null, null);
            Intrinsics.checkNotNullParameter(c10gd, "<set-?>");
            c10geLIZ.LIZ = c10gd;
            C19253310Dw.LIZ = c10geLIZ;
            c10geLIZ.LIZ.LJ();
            C10H8.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentFolderList$updateTitleView$lambda$3$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_ui_video_sub_FavoritesSubFragmentFolderList$updateTitleView$lambda$3$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS50S0200000_38.l0)) {
            FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aCListenerS50S0200000_38.l1;
            List<String> listLJIILL = C10G5.LJIILL(favoritesSubFragmentVideoList.z);
            List<Aweme> listKV = favoritesSubFragmentVideoList.z.KV();
            StepChooseFavorites stepChooseFavorites = StepChooseFavorites.LJFF;
            FavoritesExternalKt.LIZ(stepChooseFavorites, new ALambdaS563S0200000_38(favoritesSubFragmentVideoList, (FavoritesSubFragmentVideoList) listLJIILL, (List<String>) 25), AFLambdaS336S0000000_38.get$arr$(269), new ALambdaS563S0200000_38(favoritesSubFragmentVideoList, (FavoritesSubFragmentVideoList) listLJIILL, (List<String>) 27), AFLambdaS336S0000000_38.get$arr$(271));
            C10GE c10ge = C19253310Dw.LIZ;
            C10GE c10geLIZ = C10GF.LIZ();
            c10geLIZ.LIZIZ = "favorite_page";
            c10geLIZ.LIZJ = "favorite_page";
            c10geLIZ.LIZ(listLJIILL);
            Intrinsics.checkNotNullParameter(listKV, "<set-?>");
            c10geLIZ.LJ = listKV;
            c10geLIZ.LJIILIIL = true;
            FavoritesFolderInfo favoritesFolderInfo = favoritesSubFragmentVideoList.Q;
            c10geLIZ.LJFF = favoritesFolderInfo;
            c10geLIZ.LJIIIZ = favoritesFolderInfo;
            Intrinsics.checkNotNullParameter(stepChooseFavorites, "<set-?>");
            c10geLIZ.LIZ = stepChooseFavorites;
            C19253310Dw.LIZ = c10geLIZ;
            c10geLIZ.LIZ.LJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$tryManageVideosAction$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_favorites_ui_video_sub_FavoritesSubFragmentVideoList$tryManageVideosAction$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        User userLIZIZ;
        C19360610i1 c19360610i1 = (C19360610i1) aCListenerS50S0200000_38.l0;
        C439301ga c439301ga = c19360610i1.d;
        if (c439301ga != null && (userLIZIZ = c439301ga.LIZIZ()) != null) {
            RecUserSingleCardViewModel recUserSingleCardViewModel = c19360610i1.a;
            recUserSingleCardViewModel.getClass();
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            String uid = userLIZIZ.getUid();
            if (uid == null) {
                uid = "";
            }
            c19363210iR.LIZJ(new C19345410fZ(uid, userLIZIZ.getSecUid(), (String) null, (String) null, 28));
            recUserSingleCardViewModel.e.setValue(Boolean.TRUE);
        }
        EventMapBuilder eventMapBuilder = ((C19360610i1) aCListenerS50S0200000_38.l0).s;
        if (eventMapBuilder != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_user_delete", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "mobCardDelete", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
        }
        ((RecUserSingleCardViewModel) aCListenerS50S0200000_38.l1).getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec18.sin.SingleGraphicCardViewHolder$3", "com_ss_android_ugc_aweme_feed_recommenduser_single_SingleGraphicCardViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        SelfFollowerMoreButtonCellBlock selfFollowerMoreButtonCellBlock;
        T t2;
        User user;
        C19459010xt c19459010xt;
        InterfaceC19299710Vs interfaceC19299710Vs;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS50S0200000_38.l0) && (t2 = (selfFollowerMoreButtonCellBlock = (SelfFollowerMoreButtonCellBlock) aCListenerS50S0200000_38.l1).LJII) != 0 && (user = t2.LIZ) != null && (c19459010xt = (C19459010xt) selfFollowerMoreButtonCellBlock.LIZIZ) != null && (interfaceC19299710Vs = c19459010xt.LIZ) != null) {
            interfaceC19299710Vs.setEnterMethod("click_fans_more");
            interfaceC19299710Vs.setUser(user);
            LifecycleOwner lifecycleOwner = selfFollowerMoreButtonCellBlock.LIZLLL;
            if (lifecycleOwner != null) {
                MoreOptionDialogV2 moreOptionDialogV2 = new MoreOptionDialogV2();
                ImageView mMoreOptionImageView = selfFollowerMoreButtonCellBlock.LJIIIZ;
                Intrinsics.checkNotNullExpressionValue(mMoreOptionImageView, "mMoreOptionImageView");
                moreOptionDialogV2.tryShow(lifecycleOwner, mMoreOptionImageView);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.SelfFollowerMoreButtonCellBlock$bind$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_following_refactor_blocks_SelfFollowerMoreButtonCellBlock$bind$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String str;
        Object obj;
        Boolean bool;
        FragmentManager supportFragmentManager;
        MoreOptionManager moreOptionManager;
        boolean zBooleanValue;
        String simpleName = null;
        if (!((C19463010yX) aCListenerS50S0200000_38.l0).LIZ.isCache) {
            C19460210y5 c19460210y5 = ((C19462610yT) aCListenerS50S0200000_38.l1).LJFF;
            if (c19460210y5 != null) {
                str = c19460210y5.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "following")) {
                Map<Integer, String> map = C19460310y6.LIZ;
                C19460310y6.LJJI("click");
            }
            Map<String, ? extends Object> map2 = ((C19463010yX) aCListenerS50S0200000_38.l0).LIZJ;
            if (map2 != null) {
                obj = map2.get("need_hide_top_option");
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            if (C19315810an.LIZIZ(((C19463010yX) aCListenerS50S0200000_38.l0).LIZ)) {
                LifecycleOwner lifecycleOwner = ((C19462610yT) aCListenerS50S0200000_38.l1).LIZLLL;
                if (lifecycleOwner instanceof Fragment) {
                    supportFragmentManager = ((Fragment) lifecycleOwner).getChildFragmentManager();
                } else if (lifecycleOwner instanceof FragmentActivity) {
                    supportFragmentManager = ((FragmentActivity) lifecycleOwner).getSupportFragmentManager();
                } else {
                    CrashlyticsWrapper.log("more_button_block", "can not get FragmentManager!");
                }
                if (supportFragmentManager != null) {
                    C19462610yT c19462610yT = (C19462610yT) aCListenerS50S0200000_38.l1;
                    C19463010yX c19463010yX = (C19463010yX) aCListenerS50S0200000_38.l0;
                    C19464810yp c19464810yp = (C19464810yp) c19462610yT.LIZIZ;
                    if (c19464810yp != null && (moreOptionManager = c19464810yp.LIZ) != null) {
                        User user = c19463010yX.LIZ;
                        ImageView imageView = c19462610yT.LJIIIZ;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        moreOptionManager.LIZ(user, imageView, supportFragmentManager, "", 0, zBooleanValue);
                    }
                }
            } else {
                DuxToast.showText(((C19462610yT) aCListenerS50S0200000_38.l1).LIZ.getContext(), R.string.__res_0x7f116edd);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.MoreButtonCellBlock$bind$1", "com_ss_android_ugc_aweme_following_refactor_blocks_MoreButtonCellBlock$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String str;
        String fromGroupId;
        String fromAuthorId;
        String enterMethod;
        String bookId;
        C10EI c10ei;
        String strLJ;
        String simpleName = null;
        Object[] objArr = 0;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS50S0200000_38.l0, 800L)) {
            LearningBookDetailFloatEntrancePresenter learningBookDetailFloatEntrancePresenter = (LearningBookDetailFloatEntrancePresenter) aCListenerS50S0200000_38.l1;
            AnonymousClass1042 value = learningBookDetailFloatEntrancePresenter.a0().l.getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "7169076292368304164")) {
                AnonymousClass1044 value2 = learningBookDetailFloatEntrancePresenter.a0().i.getValue();
                if (value2 != null) {
                    strLJ = value2.LJ();
                } else {
                    strLJ = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                    SmartRouter.buildRoute(learningBookDetailFloatEntrancePresenter.getQContext().context(), strLJ).open();
                }
            } else if (Intrinsics.areEqual(str, "7169043676357576718")) {
                BookDetailParams bookDetailParamsZk1 = learningBookDetailFloatEntrancePresenter.a0().Zk1();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_name", "book_detail");
                eventMapBuilderNewBuilder.appendParam("enter_from", C10EW.LJI(bookDetailParamsZk1));
                if (bookDetailParamsZk1 != null) {
                    fromGroupId = bookDetailParamsZk1.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
                if (bookDetailParamsZk1 != null) {
                    fromAuthorId = bookDetailParamsZk1.getFromAuthorId();
                } else {
                    fromAuthorId = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_author_id", fromAuthorId);
                if (bookDetailParamsZk1 != null) {
                    enterMethod = bookDetailParamsZk1.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                if (bookDetailParamsZk1 != null) {
                    bookId = bookDetailParamsZk1.getBookId();
                } else {
                    bookId = null;
                }
                eventMapBuilderNewBuilder.appendParam("book_id", bookId);
                C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailParamsZk1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("book_detail_page_click_comment", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "clickCommentBook", "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
                C19254410Eh c19254410Eh = CommentDialogFragment.Companion;
                Context context = learningBookDetailFloatEntrancePresenter.getQContext().context();
                BookDetailParams bookDetailParamsZk12 = learningBookDetailFloatEntrancePresenter.a0().Zk1();
                C10EY value3 = learningBookDetailFloatEntrancePresenter.a0().u.getValue();
                if (C10E0.LIZ(learningBookDetailFloatEntrancePresenter.a0().A.getValue())) {
                    c10ei = C10E9.LIZIZ;
                } else {
                    c10ei = C10E7.LIZIZ;
                }
                long j = learningBookDetailFloatEntrancePresenter.a0().y;
                C10EA c10ea = new C10EA(bookDetailParamsZk12, value3, objArr == true ? 1 : 0, c10ei, new C10E4(4, null, new ALambdaS922S0100000_38(learningBookDetailFloatEntrancePresenter, 35), new ALambdaS922S0100000_38(learningBookDetailFloatEntrancePresenter, 36)), Long.valueOf(j), 4);
                LearningBookDetailViewModel learningBookDetailViewModelA0 = learningBookDetailFloatEntrancePresenter.a0();
                c19254410Eh.getClass();
                C19254410Eh.LIZ(context, c10ea, learningBookDetailViewModelA0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.pre.LearningBookDetailFloatEntrancePresenter$initView$lambda$3$lambda$2$lambda$1$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_book_book_presenter_LearningBookDetailFloatEntrancePresenter$initView$lambda$3$lambda$2$lambda$1$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        Integer numValueOf;
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter;
        List<String> listLLLZIIL;
        SelfFollowerListAdapter selfFollowerListAdapter;
        aCListenerS50S0200000_38.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "fans");
        eventMapBuilderNewBuilder.appendParam("to_user_id", ((User) aCListenerS50S0200000_38.l0).getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", ((User) aCListenerS50S0200000_38.l0).getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("register_from", ((User) aCListenerS50S0200000_38.l0).getRegisterFrom());
        eventMapBuilderNewBuilder.appendParam("home_enter_page", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_remove_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock", "com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock$bindRemoveButton$1$1", "com_ss_android_ugc_aweme_following_refactor_blocks_SelfFollowerRemoveButtonCellBlock$bindRemoveButton$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        final SelfFollowerRemoveButtonCellBlock selfFollowerRemoveButtonCellBlock = (SelfFollowerRemoveButtonCellBlock) aCListenerS50S0200000_38.l1;
        Intrinsics.checkNotNull(view);
        User user = (User) aCListenerS50S0200000_38.l0;
        LifecycleOwner lifecycleOwner = selfFollowerRemoveButtonCellBlock.LIZLLL;
        String simpleName = null;
        if (lifecycleOwner != null) {
            RelationService relationService = RelationService.INSTANCE;
            ALambdaS511S0200000_38 aLambdaS511S0200000_38 = new ALambdaS511S0200000_38(user, selfFollowerRemoveButtonCellBlock, 45);
            Function4<Integer, String, Object, List<? extends String>, Unit> function4 = new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock$tryToShowRemoveFansSnackBar$2
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Object obj, List<? extends String> list) {
                    SelfFollowerListAdapter selfFollowerListAdapter2;
                    num.intValue();
                    String str2 = str;
                    List<? extends String> list2 = list;
                    C19461010yD c19461010yD = selfFollowerRemoveButtonCellBlock.LJ;
                    RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter2 = null;
                    if (c19461010yD != null) {
                        adapter2 = c19461010yD.LIZIZ;
                    }
                    if ((adapter2 instanceof SelfFollowerListAdapter) && (selfFollowerListAdapter2 = (SelfFollowerListAdapter) adapter2) != null) {
                        selfFollowerListAdapter2.LLLZL(obj, str2, list2);
                    }
                    return Unit.INSTANCE;
                }
            };
            ALambdaS312S0300000_38 aLambdaS312S0300000_38 = new ALambdaS312S0300000_38(selfFollowerRemoveButtonCellBlock, view, user, 1);
            AnonymousClass1106 anonymousClass1106 = new AnonymousClass1106(1, user);
            String uid = user.getUid();
            T t2 = selfFollowerRemoveButtonCellBlock.LJII;
            if (t2 != 0) {
                numValueOf = Integer.valueOf(t2.LIZIZ);
            } else {
                numValueOf = null;
            }
            C19461010yD c19461010yD = selfFollowerRemoveButtonCellBlock.LJ;
            if (c19461010yD != null) {
                adapter = c19461010yD.LIZIZ;
            } else {
                adapter = null;
            }
            if ((adapter instanceof SelfFollowerListAdapter) && (selfFollowerListAdapter = (SelfFollowerListAdapter) adapter) != null) {
                listLLLZIIL = selfFollowerListAdapter.LLLZIIL(selfFollowerListAdapter.LLLZIL().el1());
            } else {
                listLLLZIIL = null;
            }
            relationService.tryToShowRemoveFansSnackBar(user, "fans", lifecycleOwner, aLambdaS511S0200000_38, function4, aLambdaS312S0300000_38, anonymousClass1106, uid, numValueOf, listLLLZIIL, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.SelfFollowerRemoveButtonCellBlock$bindRemoveButton$1$1", "com_ss_android_ugc_aweme_following_refactor_blocks_SelfFollowerRemoveButtonCellBlock$bindRemoveButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static void LIZ$11(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        List<Object> listCl1;
        Pair<Boolean, String> pair;
        ?? EmptyList;
        String str;
        String str2;
        String str3;
        User user;
        AnonymousClass1106 anonymousClass1106;
        AnonymousClass1106 anonymousClass11062;
        User user2;
        String uid;
        AnonymousClass1106 anonymousClass11063;
        User user3;
        C19460910yC c19460910yCLIZ;
        aCListenerS50S0200000_38.getClass();
        SelfFollowingRelationViewModel selfFollowingRelationViewModel = ((C19461410yH) aCListenerS50S0200000_38.l0).LJIILIIL;
        String simpleName = null;
        if (selfFollowingRelationViewModel != null) {
            listCl1 = selfFollowingRelationViewModel.cl1();
        } else {
            listCl1 = null;
        }
        C19461010yD c19461010yD = ((C19461410yH) aCListenerS50S0200000_38.l0).LJ;
        if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
            pair = c19460910yCLIZ.LJ;
        } else {
            pair = null;
        }
        if (listCl1 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listCl1) {
                if ((obj instanceof AnonymousClass1106) && (anonymousClass11063 = (AnonymousClass1106) obj) != null && (user3 = anonymousClass11063.LIZIZ) != null) {
                    C1758110vk6 c1758110vk6LIZLLL = C19453210wx.LIZLLL(user3, pair, true);
                    List<Long> notSeenItemIdList = user3.getNotSeenItemIdList();
                    if (notSeenItemIdList != null && !notSeenItemIdList.isEmpty() && c1758110vk6LIZLLL.LIZ == 6) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof AnonymousClass1106) && (anonymousClass11062 = (AnonymousClass1106) next) != null && (user2 = anonymousClass11062.LIZIZ) != null && (uid = user2.getUid()) != null) {
                    C140Q c140q = C140Q.b;
                    c140q.getClass();
                    if (c140q.a.LJII(uid)) {
                        arrayList2.add(next);
                    }
                }
            }
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if ((next2 instanceof AnonymousClass1106) && (anonymousClass1106 = (AnonymousClass1106) next2) != null) {
                    user = anonymousClass1106.LIZIZ;
                } else {
                    user = null;
                }
                Intrinsics.checkNotNull(user, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                EmptyList.add(user);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (EmptyList == 0) {
                EmptyList = CollectionsKt__CollectionsJVMKt.listOf((User) aCListenerS50S0200000_38.l1);
            }
        }
        int iIndexOf = EmptyList.indexOf((User) aCListenerS50S0200000_38.l1);
        DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
        Context context = ((C19461410yH) aCListenerS50S0200000_38.l0).LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(RecentUpdateUnreadDataExtension.class, new C19468310zO(EmptyList, 27));
        detailFeedRouterBuildRoute.uiExtension(RecentUpdateUnreadUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(RecentUpdateUnreadFeedComponentExtension.class);
        detailFeedRouterBuildRoute.mobExtension(FollowingListUnreadFeedMobExtension.class);
        RecentUpdateFeedParam recentUpdateFeedParam = new RecentUpdateFeedParam();
        C19461410yH c19461410yH = (C19461410yH) aCListenerS50S0200000_38.l0;
        recentUpdateFeedParam.setFromScene(2);
        recentUpdateFeedParam.setEnterFrom("following_unread_feed");
        C19460210y5 c19460210y5 = c19461410yH.LJFF;
        if (c19460210y5 != null) {
            str = c19460210y5.LIZIZ;
        } else {
            str = null;
        }
        recentUpdateFeedParam.setPreviousPage(str);
        HashMap<String, String> extra = recentUpdateFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        extra.put("is_single_user", ProfileManager.VERSION);
        recentUpdateFeedParam.setFrom("following_list_unread_feed");
        recentUpdateFeedParam.setInitialIndex(iIndexOf);
        recentUpdateFeedParam.setUid(((User) EmptyList.get(iIndexOf)).getUid());
        recentUpdateFeedParam.setIgnoreUnfollowed(true);
        detailFeedRouterBuildRoute.feedParam(recentUpdateFeedParam);
        detailFeedRouterBuildRoute.open();
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460210y5 c19460210y52 = ((C19461410yH) aCListenerS50S0200000_38.l0).LJFF;
        if (c19460210y52 != null) {
            str2 = c19460210y52.LIZ;
        } else {
            str2 = null;
        }
        C19460310y6.LJJ((User) aCListenerS50S0200000_38.l1, str2, "click");
        C19460210y5 c19460210y53 = ((C19461410yH) aCListenerS50S0200000_38.l0).LJFF;
        if (c19460210y53 != null) {
            str3 = c19460210y53.LIZ;
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str3, "following")) {
            C19460310y6.LJJI("click");
        }
        C19461410yH c19461410yH2 = (C19461410yH) aCListenerS50S0200000_38.l0;
        c19461410yH2.LJIIJJI(c19461410yH2.LJIILL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.SelfFollowingUserTextLabelBlock$handleUnreadClickableLabel$2", "com_ss_android_ugc_aweme_following_refactor_blocks_SelfFollowingUserTextLabelBlock$handleUnreadClickableLabel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String uid;
        User user;
        ((RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0).s.d80(((FriendList) aCListenerS50S0200000_38.l1).getUser());
        ((RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0).s.jL0(((FriendList) aCListenerS50S0200000_38.l1).getUser());
        RawFriendListViewModel rawFriendListViewModel = ((RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0).o;
        User user2 = ((FriendList) aCListenerS50S0200000_38.l1).getUser();
        rawFriendListViewModel.getClass();
        boolean z = false;
        if (user2 != null) {
            if (user2.isFamiliar()) {
                user2.newFriendType = 1;
            }
            if (user2.getFollowStatus() == 2) {
                user2.setFollowerStatus(1);
            } else {
                user2.setFollowerStatus(0);
            }
        }
        ((RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0).f10257t.setUser(((FriendList) aCListenerS50S0200000_38.l1).getUser());
        ((RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0).f10257t.setEnterMethod("click_friend_more");
        RawFriendListItemViewHolder rawFriendListItemViewHolder = (RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0;
        rawFriendListItemViewHolder.f10257t.setPreviousPage(rawFriendListItemViewHolder.c.LJI());
        User user3 = ((FriendList) aCListenerS50S0200000_38.l1).getUser();
        if (user3 != null) {
            RawFriendListItemViewHolder rawFriendListItemViewHolder2 = (RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0;
            LifecycleOwner lifecycleOwner = rawFriendListItemViewHolder2.a;
            if (lifecycleOwner instanceof RawFamiliarFriendsFragment) {
                RawFamiliarFriendsFragment rawFamiliarFriendsFragment = (RawFamiliarFriendsFragment) lifecycleOwner;
                View itemView = rawFriendListItemViewHolder2.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ImageView imageView = rawFriendListItemViewHolder2.l;
                if (rawFriendListItemViewHolder2.w != null) {
                    z = true;
                }
                rawFamiliarFriendsFragment.jc(user3, itemView, imageView, z);
            }
        }
        RawFriendListItemViewHolder rawFriendListItemViewHolder3 = (RawFriendListItemViewHolder) aCListenerS50S0200000_38.l0;
        rawFriendListItemViewHolder3.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "friends_list");
        eventMapBuilderNewBuilder.appendParam("previous_page", rawFriendListItemViewHolder3.c.LJI());
        FriendList friendList = rawFriendListItemViewHolder3.n;
        String simpleName = null;
        if (friendList != null && (user = friendList.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_friend_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "mobClickMoreOptionBtn", "()V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.fri3.RawFriendListItemViewHolder$bind$5", "com_ss_android_ugc_aweme_friends_friendlist_RawFriendListItemViewHolder$bind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(final ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) throws Resources.NotFoundException {
        String simpleName;
        aCListenerS50S0200000_38.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 300L)) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
            } else {
                InterfaceC19443610vP interfaceC19443610vP = ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).k;
                if (interfaceC19443610vP == null || !interfaceC19443610vP.LIZ(((User) aCListenerS50S0200000_38.l0).getFollowStatus())) {
                    if (!AccountProxyService.userService().isLogin()) {
                        String string = ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).b.getResources().getString(R.string.__res_0x7f113151);
                        FollowAndMessageBlock followAndMessageBlock = (FollowAndMessageBlock) aCListenerS50S0200000_38.l1;
                        FragmentActivity fragmentActivity = followAndMessageBlock.b;
                        String enterFrom = followAndMessageBlock.c.getEnterFrom();
                        String enterMethod = ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).c.getEnterMethod();
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("login_title", string);
                        Bundle bundle = c0vss.LIZ;
                        final User user = (User) aCListenerS50S0200000_38.l0;
                        AccountProxyService.showLogin(fragmentActivity, enterFrom, enterMethod, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.10vH
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                ACListenerS50S0200000_38 aCListenerS50S0200000_382 = this.a;
                                User user2 = user;
                                aCListenerS50S0200000_382.getClass();
                                if (AccountProxyService.userService().isLogin()) {
                                    ((FollowAndMessageBlock) aCListenerS50S0200000_382.l1).LJIIJ(user2);
                                }
                            }
                        });
                    } else {
                        InterfaceC19443110vK interfaceC19443110vK = ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).f;
                        if (interfaceC19443110vK != null) {
                            interfaceC19443110vK.LIZ();
                        }
                        ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).LJIIJ((User) aCListenerS50S0200000_38.l0);
                    }
                    InterfaceC880290YYm interfaceC880290YYm = ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).g;
                    if (interfaceC880290YYm != null) {
                        interfaceC880290YYm.LIZ();
                    }
                    C0BEF c0bef = ((FollowAndMessageBlock) aCListenerS50S0200000_38.l1).h;
                    if (c0bef != null) {
                        c0bef.onClick(view);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.int3.FollowAndMessageBlock$1", "com_ss_android_ugc_aweme_interaction_interact_FollowAndMessageBlock$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$15(Y.ACListenerS50S0200000_38 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS50S0200000_38.LIZ$15(Y.ACListenerS50S0200000_38, android.view.View):void");
    }

    public static void LIZ$17(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String simpleName;
        int iDp2px;
        ((DuxImageView) aCListenerS50S0200000_38.l0).setVisibility(8);
        FlexboxLayout flexboxLayout = ((IdentityTagsLayout) aCListenerS50S0200000_38.l1).b;
        if (flexboxLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(flexboxLayout, view);
        }
        boolean z = C19284110Ps.LIZ;
        String enterFrom = ((IdentityTagsLayout) aCListenerS50S0200000_38.l1).getEnterFrom();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("button_name", "more");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_tag_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "mobMoreButtonClick", "(Ljava/lang/String;)V", "0");
        IdentityTagsLayout identityTagsLayout = (IdentityTagsLayout) aCListenerS50S0200000_38.l1;
        int size = ((ArrayList) identityTagsLayout.a).size();
        for (int i = 0; i < size; i++) {
            C19264110Ia c19264110Ia = (C19264110Ia) ((ArrayList) identityTagsLayout.a).get(i);
            FlexboxLayout flexboxLayout2 = identityTagsLayout.b;
            if (flexboxLayout2 == null || flexboxLayout2.indexOfChild(c19264110Ia) == -1) {
                if (identityTagsLayout.LJ(c19264110Ia, false)) {
                    FlexboxLayout flexboxLayout3 = identityTagsLayout.b;
                    if (flexboxLayout3 != null) {
                        flexboxLayout3.addView(c19264110Ia);
                    }
                    ViewGroup.LayoutParams layoutParams = c19264110Ia.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.flexbox.FlexboxLayout.LayoutParams");
                    FlexboxLayout.LayoutParams layoutParams2 = (FlexboxLayout.LayoutParams) layoutParams;
                    layoutParams2.j = true;
                    layoutParams2.setMargins(0, UnitUtils.dp2px(6.0d), 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c19264110Ia, layoutParams2);
                } else {
                    if (identityTagsLayout.LIZLLL(c19264110Ia, false)) {
                        iDp2px = 0;
                    } else {
                        iDp2px = UnitUtils.dp2px(6.0d);
                    }
                    FlexboxLayout flexboxLayout4 = identityTagsLayout.b;
                    if (flexboxLayout4 != null) {
                        flexboxLayout4.addView(c19264110Ia);
                    }
                    UnitExtensionKt.setMargins(c19264110Ia, identityTagsLayout.j, iDp2px, 0, 0);
                }
                boolean z2 = C19284110Ps.LIZ;
                C19284110Ps.LIZJ(identityTagsLayout.getEnterFrom(), c19264110Ia.getTagInfo(), true);
            }
        }
        boolean z3 = C19284110Ps.LIZ;
        String enterFrom2 = identityTagsLayout.getEnterFrom();
        List<C19264110Ia> list = identityTagsLayout.a;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C19264110Ia) it.next()).getTagInfo());
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (((IdentityTagInfo) next).isFolded()) {
                    arrayList2.add(next);
                }
            }
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                IdentityTagInfo identityTagInfo = (IdentityTagInfo) arrayList2.get(i2);
                sb.append(C19284110Ps.LIZ(identityTagInfo));
                sb2.append(identityTagInfo.getText());
                sb3.append(identityTagInfo.getTagInfoType());
                if (i2 != arrayList2.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom2);
            eventMapBuilderNewBuilder2.appendParam("tag_type", sb.toString());
            eventMapBuilderNewBuilder2.appendParam("tag_name", sb2.toString());
            eventMapBuilderNewBuilder2.appendParam("tag_id", sb3.toString());
            eventMapBuilderNewBuilder2.appendParam("tag_num", arrayList2.size());
            eventMapBuilderNewBuilder2.appendParam("is_more", ProfileManager.VERSION);
            eventMapBuilderNewBuilder2.appendParam("is_more_click", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_tag_list_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "mobMoreTagListShow", "(Ljava/lang/String;Ljava/util/List;ZZ)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS50S0200000_38.toString());
                sb4.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb4.append(simpleName);
                sb4.append(',');
                sb4.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb4.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.identityTags.IdentityTagsLayout$initMoreArrow$1$2", "com_ss_android_ugc_aweme_profile_panda_identityTags_IdentityTagsLayout$initMoreArrow$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        String schema;
        CraftsmanRankStruct craftsmanRankStruct;
        CraftsmanRankStruct craftsmanRankStruct2;
        String str;
        String str2;
        String str3;
        String uid;
        PandaBillBordNewLine pandaBillBordNewLine = (PandaBillBordNewLine) aCListenerS50S0200000_38.l0;
        User user = pandaBillBordNewLine.d;
        String simpleName = null;
        if (user != null && (craftsmanRankStruct2 = user.getCraftsmanRankStruct()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C19348710g6 c19348710g6LJJJJLL = pandaBillBordNewLine.LJJJJLL();
            if (c19348710g6LJJJJLL == null || (str = c19348710g6LJJJJLL.LJIJ) == null) {
                C19348710g6 c19348710g6LJJJJLL2 = pandaBillBordNewLine.LJJJJLL();
                if (c19348710g6LJJJJLL2 != null) {
                    str = c19348710g6LJJJJLL2.LJFF;
                } else {
                    str = null;
                }
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            C19348710g6 c19348710g6LJJJJLL3 = pandaBillBordNewLine.LJJJJLL();
            if (c19348710g6LJJJJLL3 == null || (str2 = c19348710g6LJJJJLL3.LJJIJIIJIL) == null) {
                C19348710g6 c19348710g6LJJJJLL4 = pandaBillBordNewLine.LJJJJLL();
                if (c19348710g6LJJJJLL4 != null) {
                    str2 = c19348710g6LJJJJLL4.LJIL;
                } else {
                    str2 = null;
                }
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            if (C10W6.LJIL(pandaBillBordNewLine.d)) {
                str3 = "personal_homepage";
            } else {
                str3 = "others_homepage";
            }
            eventMapBuilderNewBuilder.appendParam("page_name", str3);
            User user2 = pandaBillBordNewLine.d;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("city_info", craftsmanRankStruct2.getCityCode());
            eventMapBuilderNewBuilder.appendParam("city_name", craftsmanRankStruct2.getCityName());
            eventMapBuilderNewBuilder.appendParam("tab", craftsmanRankStruct2.getCareer());
            eventMapBuilderNewBuilder.appendParam("detail_rank", craftsmanRankStruct2.getRankType());
            eventMapBuilderNewBuilder.appendParam("list_cnt", craftsmanRankStruct2.getRankIndex());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("craftsman_leadboard_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine", "com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine", "mobCraftsmanClick", "()V", "0");
        }
        FragmentActivity fragmentActivityLJJIJIIJI = ((PandaBillBordNewLine) aCListenerS50S0200000_38.l0).LJJIJIIJI();
        User user3 = (User) aCListenerS50S0200000_38.l1;
        if (user3 == null || (craftsmanRankStruct = user3.getCraftsmanRankStruct()) == null || (schema = craftsmanRankStruct.getSchema()) == null) {
            schema = "";
        }
        SmartRouter.buildRoute(fragmentActivityLJJIJIIJI, schema).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS50S0200000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ran8.PandaBillBordNewLine$displayRankInfo$1", "com_ss_android_ugc_aweme_profile_panda_rankinfo_PandaBillBordNewLine$displayRankInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$23(Y.ACListenerS50S0200000_38 r17, android.view.View r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS50S0200000_38.LIZ$23(Y.ACListenerS50S0200000_38, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.10WV] */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.10WW] */
    public static final void onClick$25(ACListenerS50S0200000_38 aCListenerS50S0200000_38, View view) {
        final String uid;
        C19301210Wh c19301210Wh = (C19301210Wh) aCListenerS50S0200000_38.l0;
        AbstractC19301010Wf abstractC19301010Wf = (AbstractC19301010Wf) aCListenerS50S0200000_38.l1;
        C10WY c10wy = c19301210Wh.E;
        int layoutPosition = abstractC19301010Wf.getLayoutPosition();
        final BlackListActivity blackListActivity = (BlackListActivity) c10wy;
        blackListActivity.getClass();
        int id = view.getId();
        final User user = (User) blackListActivity.g.mItems.get(layoutPosition);
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = "";
        }
        if (id != R.id.b0h && id != R.id.b0i) {
            if (id == R.id.b0m) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(blackListActivity, "aweme://user/profile/");
                smartRouteBuildRoute.withParam("uid", user.getUid());
                smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
                smartRouteBuildRoute.open();
                return;
            }
            return;
        }
        int i = blackListActivity.e;
        if (i == 1) {
            if (((HashMap) blackListActivity.n).containsKey(uid)) {
                return;
            }
            WeakHandler.IHandler iHandler = new WeakHandler.IHandler() { // from class: X.10WT
                /* JADX WARN: Removed duplicated region for block: B:64:0x015f  */
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleMsg(android.os.Message r16) {
                    /*
                        Method dump skipped, instructions count: 359
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C10WT.handleMsg(android.os.Message):void");
                }
            };
            WeakHandler weakHandler = new WeakHandler(Looper.myLooper(), iHandler);
            QmiHandler.setName2(weakHandler, "BlackListActivity_createHandler_weakHandler");
            WeakHandler weakHandler2 = weakHandler;
            ((HashMap) blackListActivity.n).put(uid, iHandler);
            ((HashMap) blackListActivity.o).put(uid, weakHandler2);
            if (user.getUserNotShow() == 1) {
                C10WS c10ws = new C10WS();
                c10ws.LIZIZ = blackListActivity.q;
                c10ws.LJ = 31;
                C19270310Kk.LIZIZ.LJIIJJI(blackListActivity, user, weakHandler2, new DialogInterface.OnClickListener() { // from class: X.10WV
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        BlackListActivity blackListActivity2 = blackListActivity;
                        String str = uid;
                        ((HashMap) blackListActivity2.o).remove(str);
                        ((HashMap) blackListActivity2.n).remove(str);
                    }
                }, new DialogInterface.OnCancelListener() { // from class: X.10WW
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        BlackListActivity blackListActivity2 = blackListActivity;
                        String str = uid;
                        ((HashMap) blackListActivity2.o).remove(str);
                        ((HashMap) blackListActivity2.n).remove(str);
                    }
                }, c10ws);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", blackListActivity.q);
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("is_friend", C1DCZ.LIZIZ.LIZ().LJI(user, "click_exclude") ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_exclude", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "doBlock", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/bytedance/common/utility/collection/WeakHandler;Ljava/lang/String;)V", "0");
                PrivacyPermissionService.LIZIZ.LJJIJIIJI(1, "隐私设置页", "点击按钮:不让Ta看", BlackListActivity.X3(user));
                return;
            }
            BlockApi.LIZIZ(weakHandler2, new BlockApi.BlockRequestBean(user.getUid(), user.getSecUid(), 1, 0, 31));
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", blackListActivity.q);
            eventMapBuilderNewBuilder2.appendParam("to_user_id", user.getUid());
            eventMapBuilderNewBuilder2.appendParam("is_friend", C1DCZ.LIZIZ.LIZ().LJI(user, "click_exclude") ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unexclude", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "unBlock", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/bytedance/common/utility/collection/WeakHandler;)V", "0");
            PrivacyPermissionService.LIZIZ.LJJIJIIJI(2, "隐私设置页", "点击按钮:解除", BlackListActivity.X3(user));
            return;
        }
        int i2 = 0;
        if (i == 2) {
            if (user.getUserNotSee() == 0) {
                if (blackListActivity.isFinishing()) {
                    return;
                }
                blackListActivity.a4(user, "click_mute");
                String str = String.format(BlockItSeeMeTextExperiment.LIZ().LIZJ(), new Object[0]);
                DmtDialog.Builder builder = new DmtDialog.Builder(blackListActivity);
                AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                builder.setTitle(blackListActivity.getString(R.string.__res_0x7f116e38, anonymousClass1164.LJIJI().LJFF(user)));
                builder.setMessage(str);
                builder.setPositiveButton(anonymousClass1164.LJIJI().LJFF(user), new ACListenerS259S0200000_38(blackListActivity, user, 9));
                builder.setNegativeButton(R.string.__res_0x7f117b35, new ACListenerS259S0200000_38(blackListActivity, user, 10));
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.10WX
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                    }
                });
                builder.create().showDmtDialog();
                PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "隐私设置页", "点击按钮:不看Ta", BlackListActivity.X3(user));
                return;
            }
            blackListActivity.a4(user, "click_unmute");
            PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "隐私设置页", "点击按钮:解除", BlackListActivity.X3(user));
            blackListActivity.p.LJ(0, user);
            return;
        }
        String str2 = "on";
        if (i == 4) {
            if (C192188100p.LIZ(2, user) == 0) {
                i2 = 1;
            }
            if (user == null) {
                return;
            }
            blackListActivity.p.LJ(i2, user);
            if (i2 != 1) {
                str2 = "off";
            }
            blackListActivity.Z3(user, "hide_their_story", str2);
            return;
        }
        if (i != 3) {
            return;
        }
        if (C192188100p.LIZ(1, user) == 0) {
            i2 = 1;
        }
        if (user == null) {
            return;
        }
        blackListActivity.p.LJ(i2, user);
        if (i2 != 1) {
            str2 = "off";
        }
        blackListActivity.Z3(user, "hide_my_story", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS50S0200000_38 r24, android.view.View r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS50S0200000_38.LIZ$18(Y.ACListenerS50S0200000_38, android.view.View):void");
    }

    public ACListenerS50S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ACListenerS50S0200000_38(C19284510Pw c19284510Pw, C041A c041a, FragmentActivity fragmentActivity, int i) {
        this.$t = i;
        this.l0 = c19284510Pw;
        this.l1 = c041a;
    }
}
