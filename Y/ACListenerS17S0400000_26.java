package Y;

import X.C0KOO;
import X.C0XNL;
import X.C1200500hEj;
import X.C1200900hFN;
import X.C1206030hNe;
import X.C1208870hSE;
import X.C1231180i2D;
import X.C1231190i2E;
import X.C20139813kP;
import X.C20140813kZ;
import X.C2226908hE;
import X.C778990UaM;
import X.C961430b18;
import X.InterfaceC1208200hR9;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationHandlePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.gallery.SearchAiImageGalleryDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryImagePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchDislikeCancelEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchDislikeEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchFeedBackModuleClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultClickEvent;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ACListenerS17S0400000_26 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$0(ACListenerS17S0400000_26 aCListenerS17S0400000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS17S0400000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0400000_26.class.getName());
            LIZ$0(aCListenerS17S0400000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS17S0400000_26 aCListenerS17S0400000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS17S0400000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0400000_26.class.getName());
            LIZ$1(aCListenerS17S0400000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS17S0400000_26 aCListenerS17S0400000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS17S0400000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0400000_26.class.getName());
            LIZ$2(aCListenerS17S0400000_26, view);
        }
    }

    public static void LIZ$2(ACListenerS17S0400000_26 aCListenerS17S0400000_26, View view) {
        AiQueryBoundingBox boundingBox;
        aCListenerS17S0400000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ()) {
            AiQueryBubbleInfo bubbleInfo = ((SearchAiQueryData) aCListenerS17S0400000_26.l0).getBubbleInfo();
            if (bubbleInfo != null && (boundingBox = bubbleInfo.getBoundingBox()) != null) {
                C1206030hNe c1206030hNeZ = ((QueryImagePresenter) aCListenerS17S0400000_26.l1).Z();
                if (c1206030hNeZ != null) {
                    c1206030hNeZ.LIZ((C2226908hE) aCListenerS17S0400000_26.l2, boundingBox, (Bitmap) aCListenerS17S0400000_26.l3);
                }
            } else {
                C1200900hFN c1200900hFN = SearchAiImageGalleryDialog.Companion;
                Context context = ((QueryImagePresenter) aCListenerS17S0400000_26.l1).getContext();
                C2226908hE c2226908hE = (C2226908hE) aCListenerS17S0400000_26.l2;
                Bitmap bitmap = (Bitmap) aCListenerS17S0400000_26.l3;
                c1200900hFN.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SearchAiImageGalleryDialog(context, c2226908hE, null, bitmap));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0400000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.v2.pre.QueryImagePresenter$updateImage$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_query_v2_presenter_QueryImagePresenter$updateImage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS17S0400000_26 aCListenerS17S0400000_26, View view) {
        boolean zAreEqual;
        String queryParameter;
        final Aweme aweme;
        String aid;
        String authorUid;
        MutableLiveData<Boolean> mutableLiveData = ((ListenAwemeFragmentVM) aCListenerS17S0400000_26.l0).j;
        if (mutableLiveData != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String simpleName = null;
        if (zAreEqual) {
            ListenAwemeFragmentVM vm = (ListenAwemeFragmentVM) aCListenerS17S0400000_26.l0;
            String strLIZIZ = ((C1231190i2E) aCListenerS17S0400000_26.l1).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            int adapterPosition = ((C1231180i2D) aCListenerS17S0400000_26.l2).getAdapterPosition() + 1;
            Intrinsics.checkNotNullParameter(vm, "vm");
            EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(vm, null);
            eventMapBuilderLJIIIZ.appendParam("model_name", strLIZIZ);
            eventMapBuilderLJIIIZ.appendParam("model_rank", adapterPosition);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_model_click", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "skylightItemClick", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;I)V", ProfileManager.VERSION);
            ((ListenAwemeFragmentVM) aCListenerS17S0400000_26.l0).p.setValue(Boolean.TRUE);
            final String strLIZJ = ((C1231190i2E) aCListenerS17S0400000_26.l1).LIZJ();
            if (strLIZJ != null && strLIZJ.length() > 0) {
                final ListenAwemeFragmentVM listenAwemeFragmentVM = (ListenAwemeFragmentVM) aCListenerS17S0400000_26.l0;
                C1231180i2D c1231180i2D = (C1231180i2D) aCListenerS17S0400000_26.l2;
                final View view2 = (View) aCListenerS17S0400000_26.l3;
                Uri uriLIZ = C778990UaM.LIZ(strLIZJ);
                if (uriLIZ != null) {
                    queryParameter = uriLIZ.getQueryParameter(Scene.SCENE_SERVICE);
                } else {
                    queryParameter = null;
                }
                C20140813kZ c20140813kZYk1 = listenAwemeFragmentVM.Yk1();
                if (c20140813kZYk1 != null) {
                    aweme = c20140813kZYk1.getAweme();
                } else {
                    aweme = null;
                }
                if (Intrinsics.areEqual(queryParameter, "favorite") && !AccountProxyService.userService().isLogin()) {
                    FragmentActivity activity = c1231180i2D.a.getActivity();
                    if (activity != null) {
                        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                        loginParamBuilder.setActivity(activity);
                        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0i25
                            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                            public final void onResult(int i, int i2, Object obj) {
                                String aid2;
                                if (i == 1 && i2 == 1) {
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view2.getContext(), strLIZJ);
                                    Aweme aweme2 = aweme;
                                    String authorUid2 = null;
                                    if (aweme2 != null) {
                                        aid2 = aweme2.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    smartRouteBuildRoute.withParam("aid", aid2);
                                    Aweme aweme3 = aweme;
                                    if (aweme3 != null) {
                                        authorUid2 = aweme3.getAuthorUid();
                                    }
                                    smartRouteBuildRoute.withParam("author_id", authorUid2);
                                    smartRouteBuildRoute.withParam("enter_from", listenAwemeFragmentVM.a.a);
                                    smartRouteBuildRoute.withParam("enter_method", listenAwemeFragmentVM.a.b);
                                    smartRouteBuildRoute.open();
                                }
                            }
                        });
                        iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                    }
                } else {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view2.getContext(), strLIZJ);
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    smartRouteBuildRoute.withParam("aid", aid);
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    smartRouteBuildRoute.withParam("author_id", authorUid);
                    smartRouteBuildRoute.withParam("enter_from", listenAwemeFragmentVM.a.a);
                    smartRouteBuildRoute.withParam("enter_method", listenAwemeFragmentVM.a.b);
                    smartRouteBuildRoute.open();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0400000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.vie.LASkylightItemVH$bind$3$1", "com_ss_android_ugc_aweme_listen_v2_viewholder_LASkylightItemVH$bind$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS17S0400000_26 aCListenerS17S0400000_26, View view) {
        Map<String, Object> map;
        Map<String, Object> map2;
        Map<String, Object> map3;
        Map<String, Object> map4;
        Map<String, Object> map5;
        Map<String, Object> map6;
        Map<String, Object> map7;
        Map<String, Object> map8;
        Map<String, Object> map9;
        Map<String, Object> map10;
        aCListenerS17S0400000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onDislikeClick, identity=");
        sb.append((String) ((Ref.ObjectRef) aCListenerS17S0400000_26.l0).element);
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        C1208870hSE c1208870hSE = (C1208870hSE) aCListenerS17S0400000_26.l1;
        InterfaceC1208200hR9 interfaceC1208200hR9 = c1208870hSE.c;
        String simpleName = null;
        if (interfaceC1208200hR9 != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS17S0400000_26.l2;
            AiOperationHandlePresenter aiOperationHandlePresenter = (AiOperationHandlePresenter) aCListenerS17S0400000_26.l3;
            if (interfaceC1208200hR9.LJFF((String) objectRef.element) != OperationLikeState.DISLIKE) {
                AiSearchDislikeEvent aiSearchDislikeEvent = new AiSearchDislikeEvent();
                C1208870hSE c1208870hSE2 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE2 != null) {
                    map5 = c1208870hSE2.h;
                } else {
                    map5 = null;
                }
                aiSearchDislikeEvent.LJJ(map5, false);
                C1208870hSE c1208870hSE3 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE3 != null) {
                    map6 = c1208870hSE3.i;
                } else {
                    map6 = null;
                }
                aiSearchDislikeEvent.LJJIIZ(map6);
                aiSearchDislikeEvent.post();
                SearchFeedBackModuleClickEvent searchFeedBackModuleClickEvent = new SearchFeedBackModuleClickEvent();
                C1208870hSE c1208870hSE4 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE4 != null) {
                    map7 = c1208870hSE4.h;
                } else {
                    map7 = null;
                }
                searchFeedBackModuleClickEvent.LJJ(map7, false);
                C1208870hSE c1208870hSE5 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE5 != null) {
                    map8 = c1208870hSE5.i;
                } else {
                    map8 = null;
                }
                searchFeedBackModuleClickEvent.LJJIIZ(map8);
                searchFeedBackModuleClickEvent.post();
                SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
                searchResultClickEvent.LJLJL("click_dislike");
                C1208870hSE c1208870hSE6 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE6 != null) {
                    map9 = c1208870hSE6.i;
                } else {
                    map9 = null;
                }
                searchResultClickEvent.LJJIIZ(map9);
                C1208870hSE c1208870hSE7 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE7 != null) {
                    map10 = c1208870hSE7.h;
                } else {
                    map10 = null;
                }
                searchResultClickEvent.LJJ(map10, false);
                searchResultClickEvent.post();
            } else {
                AiSearchDislikeCancelEvent aiSearchDislikeCancelEvent = new AiSearchDislikeCancelEvent();
                C1208870hSE c1208870hSE8 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE8 != null) {
                    map = c1208870hSE8.h;
                } else {
                    map = null;
                }
                aiSearchDislikeCancelEvent.LJJ(map, false);
                C1208870hSE c1208870hSE9 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE9 != null) {
                    map2 = c1208870hSE9.i;
                } else {
                    map2 = null;
                }
                aiSearchDislikeCancelEvent.LJJIIZ(map2);
                aiSearchDislikeCancelEvent.post();
                SearchResultClickEvent searchResultClickEvent2 = new SearchResultClickEvent();
                searchResultClickEvent2.LJLJL("click_dislike_cancel");
                C1208870hSE c1208870hSE10 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE10 != null) {
                    map3 = c1208870hSE10.i;
                } else {
                    map3 = null;
                }
                searchResultClickEvent2.LJJIIZ(map3);
                C1208870hSE c1208870hSE11 = (C1208870hSE) aiOperationHandlePresenter.b;
                if (c1208870hSE11 != null) {
                    map4 = c1208870hSE11.h;
                } else {
                    map4 = null;
                }
                searchResultClickEvent2.LJJ(map4, false);
                searchResultClickEvent2.post();
            }
            interfaceC1208200hR9.LJIIJ((String) objectRef.element, OperationType.DISLIKE, new C961430b18(c1208870hSE.b, false));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS17S0400000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS17S0400000_26(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
