package X;

import X.C1390260mAn;
import X.C1846840y3D;
import X.C1846860y3F;
import X.C398290Fcm;
import X.C793240UxL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.api.def.PlatformEnum$IMBizScene;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareInsideItemAdapter$doClick$shareCallBack$1;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.feedguide.BeSharedPromoteFeedImShareGuideModule;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModule;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModuleV2;
import com.ss.android.ugc.aweme.im.feedguide.ForceFeedImShareGuideModule;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedIMInteractionGuideModule;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.IMFeedBottomBtnMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedLightInteractionExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.service.ImShareService;
import com.ss.android.ugc.aweme.im.sdk.share.ShareStyle;
import com.ss.android.ugc.aweme.im.sdk.share.model.XPlanChannel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ImShareLandscapePanelController;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.sdk.share.publish.AwemeEditPageSharePackage;
import com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.sdk.share.videopublish.ImVideoPublishShareDialog;
import com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImShareDialog;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImBeSharedFeedShareBtnLocalSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareRemoveAnimatorSetting;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelComponentRefactorV2Exp;
import com.ss.android.ugc.aweme.im.share.api.abtest.NewSharePanelRefactorExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.SharePanelComponentScene;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelFragment;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.ImSharePanelController;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846680y2x extends ImShareService implements IExternalShareService {
    public static final C1846680y2x LIZ = new C1846680y2x();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.service.ImShareService, com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final ImSharePanelPopoverHelper LJIIL() {
        return ImSharePanelPopoverHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final SystemSearchShareFragment LJLJL() {
        return new SystemSearchShareFragment();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean LJJLI() {
        Lazy lazy = IMSharePanelComponentRefactorV2Exp.LIZ;
        return IMSharePanelComponentRefactorV2Exp.LIZ(SharePanelComponentScene.LONG_PRESS_COMMENT_PANEL.getSecne());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final QUIModule LJJJJJL() {
        if (OutsideShareRecomIMExperiment.LIZLLL()) {
            return (QUIModule) NunkiKt.LJ(new ForceFeedImShareGuideModule(), "ForceFeedImShareGuideModule");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final int LJJJJJ() {
        Lazy lazy = IMAbSharePanelVerticalExp.LIZIZ;
        if (((C1089980eMT) lazy.getValue()).LIZIZ() == 1 && NewSharePanelRefactorExp.LIZ() == 1) {
            if (((C1089980eMT) lazy.getValue()).LIZ() == 4) {
                return R.layout.__res_0x7f0d1c22;
            }
            return R.layout.__res_0x7f0d1c21;
        }
        return R.layout.__res_0x7f0d1c20;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJLL(String str) {
        C1089900eML.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final String LIZIZ(SharePackage sharePackage) {
        return C1846690y2y.LIZIZ.LIZIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final Float LJJIJIL(IMContact iMContact) {
        return C1743730vMu.LIZIZ(iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final String LJLILLLLZI(String str) {
        return IMShareUtils.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final String LLIIIL(IMContact iMContact) {
        return C1743730vMu.LIZ(iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean isFlowContact(IMContact iMContact) {
        return C1841960xvL.LIZJ(iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final InterfaceC1066480dkZ LIZLLL(C1849180y6z params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1846690y2y.LIZIZ.LIZLLL(params);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final InterfaceC1082490eAO LJFF(C1082370eAC config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C1846690y2y.LIZIZ.LJFF(config);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final InterfaceC1090110eMg LJII(C1846430y2Y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C1846690y2y.LIZIZ.LJII(config);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean LJIILJJIL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return NewSharePanelRefactorExp.LIZIZ(scene);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final C1844530xzU LJJII(C1844300xz7 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new C1844530xzU(payload);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final SharePackage LJJIJL(C1401530mSy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1750830vYM.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final XPlanChannel LJJIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new XPlanChannel(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final ITipParams LJLJLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1845850y1c.LIZ(context, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.service.ImShareService, com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final C1364250lUq LJZ(boolean z) {
        if (ImShareRemoveAnimatorSetting.LIZ()) {
            return new C1364250lUq(z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final int LLFFF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return IMAbSharePanelVerticalExp.LIZIZ(0, scene);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void addExternalDataSource(List<? extends AbstractC391050FEu> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        C1846690y2y.LIZIZ.addExternalDataSource(sourceList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void removeExternalDataSource(List<String> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        C1846690y2y.LIZIZ.removeExternalDataSource(sourceList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean LJZI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (ConversationExtKt.LLILZ(conversation) && ConversationExtKt.LLILL(conversation)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final BeSharedPromoteFeedImShareGuideModule LJIJJLI(String str) {
        if (((Boolean) ImBeSharedFeedShareBtnLocalSetting.LIZ.getValue()).booleanValue() || !TextUtils.equals(str, "homepage_hot") || !IMFeedShareGuideBarExperiment.LIZ()) {
            return null;
        }
        return new BeSharedPromoteFeedImShareGuideModule();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final FeedImShareGuideModuleV2 LJJJIL(String str) {
        if ((TextUtils.equals(str, "homepage_hot") || TextUtils.equals(str, "homepage_follow") || CollectionsKt___CollectionsKt.contains(C801602xv.LIZ, str)) && IMFeedShareGuideBarExperiment.LIZ() && C968710bCs.LIZ()) {
            return new FeedImShareGuideModuleV2();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final QUIModule LJJLIIIJJI(String str) {
        if ((TextUtils.equals(str, "homepage_hot") || TextUtils.equals(str, "homepage_follow") || CollectionsKt___CollectionsKt.contains(C801602xv.LIZ, str)) && IMFeedShareGuideBarExperiment.LIZ()) {
            return (QUIModule) NunkiKt.LJ(new FeedImShareGuideModule(), "FeedImShareGuideModule");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final QUIModule LJJLIIJ(String str) {
        if (ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "like_im") || FriendFeedLightInteractionExp.LIZ().getStyle() == 0 || !FriendFeedLightInteractionExp.LIZIZ(str)) {
            return null;
        }
        return (QUIModule) NunkiKt.LJ(new FriendFeedIMInteractionGuideModule(), "FriendFeedIMInteractionGuideModule");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean isContactListContainFlow(List<? extends IMContact> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (PlatformAbility.LIZIZ.getShare().isFlowContact((IMContact) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final ViewGroup.LayoutParams LJLLJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = IMAbSharePanelVerticalExp.LIZIZ;
        if (((C1089980eMT) lazy.getValue()).LIZIZ() == 1 && NewSharePanelRefactorExp.LIZ() == 1) {
            if (((C1089980eMT) lazy.getValue()).LIZ() == 4) {
                return new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context, 77.0f), -2);
            }
            int iDip2Px = (int) UIUtils.dip2Px(context, 108.0f);
            UIUtils.dip2Px(context, 128.0f);
            return new ViewGroup.LayoutParams(iDip2Px, -2);
        }
        return new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context, 68.0f), (int) UIUtils.dip2Px(context, 95.0f));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJJJL(C1846860y3F param) {
        Aweme aweme;
        AwemeStatus status;
        AwemeControl awemeControl;
        Intrinsics.checkNotNullParameter(param, "param");
        final C1846840y3D c1846840y3D = new C1846840y3D(param);
        DefaultFlavorService.LIZIZ().isImReduction();
        if (c1846840y3D.LIZ.LJII && (aweme = c1846840y3D.LIZIZ.b) != null && ((AccountProxyService.userService().isLogin() && (status = aweme.getStatus()) != null && status.isAllowShare() && !C21602919Zo.LIZIZ(aweme) && !C1086910eHW.LIZJ(aweme) && !C10W6.LJIJJLI(aweme.getAuthor()) && (awemeControl = aweme.getAwemeControl()) != null && awemeControl.canShare() && PrivacyPermissionService.LIZIZ.LJFF(aweme)) || C1390260mAn.LJII(C1390260mAn.LJI(aweme), 16))) {
            c1846840y3D.LIZ.LIZ.setVisibility(8);
            IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.helper.AddIMItemHelper$showIMItem$callBack$1
                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadError(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    c1846840y3D.LIZ.LIZ.setVisibility(0);
                    c1846840y3D.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadSuccess(List<IMContact> list) {
                    IUserActiveViewModel iUserActiveViewModelLIZJ;
                    Intrinsics.checkNotNullParameter(list, "list");
                    c1846840y3D.LIZ.LIZ.setVisibility(0);
                    if (list.isEmpty()) {
                        c1846840y3D.LIZ();
                        return;
                    }
                    c1846840y3D.LIZ.getClass();
                    IImUserActiveService userActiveStatusService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUserActiveStatusService();
                    if (userActiveStatusService != null) {
                        iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(c1846840y3D.LIZ.LIZ.getContext(), UserActiveFetchScene.LONG_PRESS_PULL_IMITEM);
                        if (iUserActiveViewModelLIZJ != null) {
                            iUserActiveViewModelLIZJ.l80(list, UserActiveFetchScene.LONG_PRESS_PULL_IMITEM, 0);
                        }
                    } else {
                        iUserActiveViewModelLIZJ = null;
                    }
                    C1846840y3D c1846840y3D2 = c1846840y3D;
                    c1846840y3D2.LIZ.LJIILIIL = new ALambdaS561S0200000_36(iUserActiveViewModelLIZJ, c1846840y3D2, 151);
                    C1846840y3D c1846840y3D3 = c1846840y3D;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (IMContact iMContact : list) {
                        Context context = c1846840y3D3.LIZ.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        arrayList.add(new ShareIMItemView(context, iMContact, c1846840y3D3.LIZIZ, c1846840y3D3.LIZ));
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    C1846860y3F c1846860y3F = c1846840y3D.LIZ;
                    if (c1846860y3F.LJIIIIZZ) {
                        Context context2 = c1846860y3F.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String strLJ = C1390260mAn.LJ(context2, c1846840y3D.LIZ.LJIIJ);
                        if (strLJ != null) {
                            Context context3 = c1846840y3D.LIZ.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            mutableList.add(0, new LinearLayout(context3, strLJ) { // from class: X.03wX
                                public Map<Integer, View> a;

                                @Override // android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.ShareTitleItemView", "com_ss_android_ugc_aweme_im_sdk_share_helper_ShareTitleItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context3, null, 0);
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                    View view = null;
                                    this.a = new LinkedHashMap();
                                    View.inflate(context3, R.layout.__res_0x7f0d1794, this);
                                    if (this.a == null) {
                                        this.a = new LinkedHashMap();
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.x6c));
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x6c);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                            this.a.put(Integer.valueOf(R.id.x6c), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        }
                                    } else {
                                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    }
                                    ((TextView) view).setText(strLJ);
                                }
                            });
                        }
                    }
                    if (c1846840y3D.LIZ.LJIIL) {
                        Context context4 = c1846840y3D.LIZ.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C1846860y3F c1846860y3F2 = c1846840y3D.LIZ;
                        mutableList.add(0, new C398290Fcm(context4, c1846860y3F2.LJIIIZ, c1846860y3F2.LJFF));
                    }
                    Context context5 = c1846840y3D.LIZ.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    C1846840y3D c1846840y3D4 = c1846840y3D;
                    mutableList.add(new C793240UxL(context5, c1846840y3D4.LIZIZ, c1846840y3D4.LIZ));
                    LinearLayout linearLayout = c1846840y3D.LIZ.LIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                    Iterator it = mutableList.iterator();
                    while (it.hasNext()) {
                        linearLayout.addView((View) it.next());
                    }
                    c1846840y3D.LIZ();
                }
            });
        } else {
            c1846840y3D.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJIIIIZZ(Activity activity, LongPressDialogConfig longPressDialogConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(longPressDialogConfig, "longPressDialogConfig");
        AwemeEditPageSharePackage.Companion.LIZ(activity, longPressDialogConfig);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJI(SharePackage sharePackage, List<IMContact> contactList) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        C1845760y1T.LJ(contactList, null, sharePackage, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJIFFI(Aweme aweme, QContext qContext) {
        if (aweme != null && qContext != null) {
            qContext.vmOfManager(C1846800y39.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final ImShareLandscapePanelController LJLI(C1087620eIf sharePanelProvider, C1069070dok c1069070dok) {
        Intrinsics.checkNotNullParameter(sharePanelProvider, "sharePanelProvider");
        return new ImShareLandscapePanelController(sharePanelProvider, c1069070dok);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJLLLLLL(SharePackage sharePackage, ArrayList<IMContact> list) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        C580120MiN.LIZIZ(sharePackage, null, list);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LL(SimpleDraweeView imageView, Callback callback) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        C1838810xqG c1838810xqG = C1838810xqG.LIZIZ;
        C1838820xqH.LIZIZ(new C1833640xhv(imageView, callback));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LLIIIJ(SharePackage sharePackage, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IMShareUtils.LJII(sharePackage, scene);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eSz, X.0xyj] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final C1844060xyj LJIILLIIL(C1087610eIe payloadPanelPayload, IImShareLandscapePanelCallback callback) {
        Intrinsics.checkNotNullParameter(payloadPanelPayload, "payloadPanelPayload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r0 = new InterfaceC1094020eSz(payloadPanelPayload, callback) { // from class: X.0xyj
            public final IImShareLandscapePanelCallback LIZ;

            @Override // X.InterfaceC1089280eLL
            public final void LJII(RemoteImageView ivIcon, boolean z) {
                Intrinsics.checkNotNullParameter(ivIcon, "ivIcon");
            }

            @Override // X.InterfaceC1089280eLL
            public final void updateShareConfig(SharePanelConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.InterfaceC1089280eLL
            public final int getShareStyle() {
                return ShareStyle.LIZIZ();
            }

            {
                Intrinsics.checkNotNullParameter(payloadPanelPayload, "payload");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ = callback;
                if (C568800MCl.LJ() && !C1082800eAt.LIZ(payloadPanelPayload.LIZIZ)) {
                    new C1844050xyi(payloadPanelPayload, callback);
                } else {
                    payloadPanelPayload.LIZLLL.setVisibility(8);
                }
            }
        };
        callback.bindShareChannel(r0);
        return r0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final SharePanelDialog openSharePanel(FragmentActivity activity, C1089860eMH sharePanelConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePanelConfig, "sharePanelConfig");
        SharePanelFragment.Companion.getClass();
        return C1089870eMI.LIZ(activity, sharePanelConfig);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean LJJIJLIJ(Aweme aweme, String str) {
        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter;
        WeakReference<FriendFeedImInteractionPresenter> weakReference = FriendFeedImInteractionPresenter.n;
        if (!FriendFeedLightInteractionExp.LIZIZ(str) || aweme == null) {
            return false;
        }
        WeakReference<FriendFeedImInteractionPresenter> weakReference2 = FriendFeedImInteractionPresenter.n;
        if ((weakReference2 == null || (friendFeedImInteractionPresenter = weakReference2.get()) == null || friendFeedImInteractionPresenter.e <= 0) && !C1079870e6A.LIZJ(aweme, str, CollectionsKt__CollectionsKt.arrayListOf("like_im", "quick_comment_guidance"), true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1.get(r4), java.lang.Boolean.FALSE) != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJIIJI(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            r6 = this;
            X.1D94 r0 = com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter.Companion
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment.LIZ()
            r5 = 0
            if (r0 == 0) goto L20
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter> r0 = com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter.currentP
            r2 = 0
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter r0 = (com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter) r0
            if (r0 == 0) goto L21
            int r0 = r0.getUiState()
            if (r0 <= 0) goto L21
        L1f:
            r5 = 1
        L20:
            return r5
        L21:
            int r0 = X.C3262018f.LIZ
            if (r0 <= 0) goto L8b
            r0 = 1
        L26:
            java.lang.String r3 = "FeedImShareGuidePresentcanShowOrShowed called return true"
            java.lang.String r4 = ""
            if (r0 == 0) goto La8
            java.lang.String r0 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r8, r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r8, r0)
            if (r0 != 0) goto L44
            java.util.List<java.lang.String> r0 = X.C801602xv.LIZ
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r8)
            if (r0 == 0) goto L20
        L44:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment.LIZ()
            if (r0 == 0) goto L61
            java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Boolean> r1 = com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter.canModuleShowMap
            if (r7 == 0) goto L54
            java.lang.String r0 = r7.getAid()
            if (r0 != 0) goto L55
        L54:
            r0 = r4
        L55:
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8d
        L61:
            boolean r0 = X.C968710bCs.LIZ()
            if (r0 == 0) goto L83
            X.0y7L r0 = com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2.Companion
            r0.getClass()
            java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Boolean> r1 = com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2.canModuleShowMapV2
            if (r7 == 0) goto L77
            java.lang.String r0 = r7.getAid()
            if (r0 == 0) goto L77
            r4 = r0
        L77:
            java.lang.Object r1 = r1.get(r4)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8d
        L83:
            com.ss.android.ugc.aweme.im.service.utils.IMLog r1 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            java.lang.String r0 = "FeedImShareGuidePresentcanShowOrShowed called return false"
            X.C21643019gH.LIZ(r1, r0)
            return r5
        L8b:
            r0 = 0
            goto L26
        L8d:
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            X.C21643019gH.LIZ(r0, r3)
            boolean r0 = X.C1D94.LIZLLL(r7)
            if (r0 == 0) goto L20
            X.0Uic r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig.LIZ
            r0 = 17
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig.LIZIZ(r7, r0, r8, r2)
            if (r0 != 0) goto L20
            goto L1f
        La8:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Boolean> r1 = com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter.canModuleShowMap
            if (r7 == 0) goto Lb3
            java.lang.String r0 = r7.getAid()
            if (r0 == 0) goto Lb3
            r4 = r0
        Lb3:
            java.lang.Object r1 = r1.get(r4)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L20
            boolean r0 = X.C1D94.LJI(r2, r7, r8)
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            X.C21643019gH.LIZ(r0, r3)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1846680y2x.LJJIJIIJI(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final boolean LJLIL(SharePackage sharePackage, IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        IMUser iMUserLIZJ = C397360FbH.LIZJ(contact, "checkCanShareMsg");
        if (C1754970vf2.LIZ()) {
            return true;
        }
        if (iMUserLIZJ == null) {
            if (C1750770vYG.LIZJ(sharePackage, contact)) {
                return true;
            }
            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1149eb);
            return false;
        }
        if (Intrinsics.areEqual(iMUserLIZJ.getUid(), C0FQE.LIZ()) || iMUserLIZJ.getFollowStatus() == 2) {
            return true;
        }
        int i = sharePackage.getExtras().getInt("aweme_type");
        if (Intrinsics.areEqual(sharePackage.getItemType(), "pic")) {
            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1145d4);
            return false;
        }
        if (Intrinsics.areEqual(sharePackage.getItemType(), "gif") && (i == 501 || i == 502)) {
            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113ead);
            return false;
        }
        if (!Intrinsics.areEqual(sharePackage.getItemType(), "story_video")) {
            return true;
        }
        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1145d7);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LLFF(IMContact iMContact, SharePackage sharePackage, ScreenshotShareInsideItemAdapter$doClick$shareCallBack$1 screenshotShareInsideItemAdapter$doClick$shareCallBack$1) {
        if (iMContact == null) {
            return;
        }
        C1069590dpa.LIZ(iMContact, sharePackage, screenshotShareInsideItemAdapter$doClick$shareCallBack$1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJIIJZLJL(SharePackage sharePackage, IMContact iMContact, String platform) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(platform, "platform");
        new C1854550yFe();
        C1854550yFe.LLILZIL(sharePackage, iMContact, false, false, platform, "");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final Dialog showPublishShareDialog(Activity activity, SharePackage sharePackage, List<IMContact> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        return LJJJJI(activity, sharePackage, list, new ArrayList());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final C1846510y2g LLIIIILZ(C1846530y2i payload, ImSharePanelController callback, boolean z) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((C20433714qi) C1730050v0q.LIZ()).LIZJ(PlatformEnum$IMBizScene.ENTER_SHARE_PANEL);
        C1846510y2g c1846510y2g = new C1846510y2g(payload, callback, z);
        callback.bindShareChannel(c1846510y2g);
        C1846530y2i c1846530y2i = c1846510y2g.LIZIZ;
        if (C568800MCl.LJ() && c1846530y2i != null) {
            c1846510y2g.LJ = new SharePanelWidget(c1846510y2g.LIZIZ, c1846510y2g.LIZJ, c1846510y2g.LIZLLL);
            return c1846510y2g;
        }
        c1846510y2g.LIZIZ.LIZLLL.setVisibility(8);
        return c1846510y2g;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final String LIZ(DmtTextView view, String str, String str2, Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1846690y2y.LIZIZ.LIZ(view, str, str2, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final IMPublishTopAvatarShareDialog LJJJJI(Activity activity, SharePackage sharePackage, List list, List channelList) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        IMPublishTopAvatarShareDialog.Companion.getClass();
        return new IMPublishTopAvatarShareDialog(activity, sharePackage, list, channelList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJLJLI(final Aweme aweme, final String str, final String str2, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImTask.callInBackground("ImShareService_getIMMsgSharePackage", new Callable() { // from class: X.0vOP
            /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00da  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 367
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1744660vOP.call():java.lang.Object");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJIJ(IMContact imContract, SharePackage sharePackage, FragmentActivity fragmentActivity, ITipParams iTipParams) {
        Intrinsics.checkNotNullParameter(imContract, "imContract");
        if (sharePackage != null) {
            C1744080vNT.LIZ(sharePackage, C1748520vUd.LIZLLL(imContract), LinkScene.FAST_CHAT);
        }
        C1752360vap.LIZ(C1752360vap.LIZ, null, imContract, sharePackage, fragmentActivity, null, null, null, iTipParams, null, null, 864);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJIIJ(Context context, final List<? extends IMContact> list, final SharePackage sharePackage, final Callback<Boolean> callback) {
        if (sharePackage != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share callback:");
            sb.append(callback.getClass().getName());
            IMLog.i(StringBuilderCache.release(sb));
            new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0xzy
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    SharePackage sharePackage2 = sharePackage;
                    List list2 = list;
                    Callback callback2 = callback;
                    if (sharePackage2 != null && sharePackage2.getExtras() != null) {
                        sharePackage2.getExtras().getString("process_id", null);
                    }
                    C1845760y1T.LJ(list2, null, sharePackage2, null);
                    if (callback2 != null) {
                        callback2.run(Boolean.TRUE);
                    }
                }
            }).sendMsg();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJJLIIL(Context context, final IMContact iMContact, final SharePackage sharePackage, final Callback<Boolean> callback) {
        if (sharePackage != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share callback:");
            sb.append(callback.getClass().getName());
            IMLog.i(StringBuilderCache.release(sb));
            new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0y2z
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    SharePackage sharePackage2 = sharePackage;
                    final Callback callback2 = callback;
                    IMContact iMContact2 = iMContact;
                    if (sharePackage2 != null && sharePackage2.getExtras() != null) {
                        sharePackage2.getExtras().getString("process_id", null);
                    }
                    C1845760y1T.LJFF(Collections.singletonList(iMContact2), null, sharePackage2, null, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.helper.ShareHelper$4
                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareFailed(SharePackage sharePackage3) {
                            Callback callback3 = callback2;
                            if (callback3 != null) {
                                callback3.run(Boolean.FALSE);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareSuccess(SharePackage sharePackage3, boolean z) {
                            Callback callback3 = callback2;
                            if (callback3 != null) {
                                callback3.run(Boolean.TRUE);
                            }
                        }
                    }, null);
                }
            }).sendMsg();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJLIIIJLLLLLLLZ(final Activity activity, final SharePackage sharePackage, final IMUser iMUser, final Callback<Boolean> callback) {
        InterfaceC579580MhV interfaceC579580MhV = new InterfaceC579580MhV() { // from class: X.0MhH
            @Override // X.InterfaceC579580MhV
            public final void LIZ(final String str) {
                Activity activity2 = activity;
                final SharePackage sharePackage2 = sharePackage;
                final IMUser iMUser2 = iMUser;
                final Callback<Boolean> callback2 = callback;
                new C2348771Gq8(activity2, new InterfaceC2348781Gq9() { // from class: X.0MhG
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:171:0x0361, code lost:
                    
                        if (r11.equals("personal_karaoke") == false) goto L11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:174:0x0369, code lost:
                    
                        if (r11.equals("game_share_invite") == false) goto L11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:177:0x0371, code lost:
                    
                        if (r11.equals("poi") == false) goto L11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:180:0x0379, code lost:
                    
                        if (r11.equals("web") == false) goto L11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:196:0x03c9, code lost:
                    
                        if (r11.equals("live") == false) goto L11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:199:0x03d1, code lost:
                    
                        if (r11.equals("aweme") == false) goto L11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:201:0x03d5, code lost:
                    
                        r11 = X.C1845760y1T.LIZIZ(r9);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:188:0x038d  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
                    /* JADX WARN: Type inference failed for: r0v122, types: [X.0MhI] */
                    @Override // X.InterfaceC2348781Gq9
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void sendMsg() {
                        /*
                            Method dump skipped, instructions count: 1028
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C579430MhG.sendMsg():void");
                    }
                }).sendMsg();
            }
        };
        InterfaceC579580MhV interfaceC579580MhV2 = new InterfaceC579580MhV() { // from class: X.0y34
            @Override // X.InterfaceC579580MhV
            public final void LIZ(String str) {
                Callback<Boolean> callback2 = callback;
                if (callback2 != null) {
                    callback2.run(Boolean.FALSE);
                }
            }
        };
        C1845780y1V c1845780y1V = new C1845780y1V(activity);
        c1845780y1V.LIZJ = new IMUser[]{iMUser};
        c1845780y1V.LIZIZ = null;
        c1845780y1V.LIZLLL = sharePackage;
        c1845780y1V.LJ = interfaceC579580MhV2;
        c1845780y1V.LJFF = interfaceC579580MhV;
        C1102804Cx.LIZIZ(activity, 416);
        C1102804Cx.LIZIZ(activity, 335);
        c1845780y1V.LJI = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ImShareDialog(c1845780y1V, null));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJIL(Dialog dialog, String btm, int i, SharePackage sharePackage, String str) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(btm, "btm");
        C2304011F0i.LIZ(dialog, btm, i, sharePackage, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LJJLL(SharePackage sharePackage, String enterMethod, Set contactList, Set selectContactList, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(selectContactList, "selectContactList");
        C1848800y6N.LJLJLJ(sharePackage, enterMethod, contactList, selectContactList, z, true, null, 64);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final ImVideoPublishShareDialog LJLIIL(FragmentActivity activity, String str, Intent intent, Runnable runnable, C20716315vC c20716315vC) {
        Fragment fragmentFindFragmentByTag;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ImVideoPublishShareDialog.Companion.getClass();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (supportFragmentManager != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ImVideoPublishShareDialog")) != null && fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        ImVideoPublishShareDialog imVideoPublishShareDialog = new ImVideoPublishShareDialog(activity, str, intent, runnable, c20716315vC);
        imVideoPublishShareDialog.show(activity.getSupportFragmentManager(), "ImVideoPublishShareDialog");
        return imVideoPublishShareDialog;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalShareService
    public final void LLI(Context context, final Callback callback, final IImShareCallback iImShareCallback, final ITipParams iTipParams, final SharePackage sharePackage, final String str, final List list) {
        if (sharePackage == null) {
            C1847680y4Z.LIZIZ.LIZ(false, null, null, "share_package_null", null, list);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share callback:");
        sb.append(callback.getClass().getName());
        IMLog.i(StringBuilderCache.release(sb));
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0y08
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                SharePackage sharePackage2 = sharePackage;
                List<? extends IMContact> list2 = list;
                String str2 = str;
                IImShareCallback iImShareCallback2 = iImShareCallback;
                ITipParams iTipParams2 = iTipParams;
                Callback callback2 = callback;
                if (sharePackage2 != null && sharePackage2.getExtras() != null) {
                    sharePackage2.getExtras().getString("process_id", null);
                }
                C1744080vNT.LIZIZ(sharePackage2, C1748520vUd.LJ(list2), LinkScene.OUT_SHARE);
                if (!C1845760y1T.LJFF(list2, str2, sharePackage2, null, iImShareCallback2, iTipParams2)) {
                    C1847680y4Z.LIZIZ.LIZ(false, null, sharePackage2, "call_sendShareMsg_fail", null, list2);
                }
                if (callback2 != null) {
                    callback2.run(Boolean.TRUE);
                }
            }
        }).sendMsg();
    }
}
