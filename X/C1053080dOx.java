package X;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.log.CommentScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.IVideoCommentPageParamHandler;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.monitor.Business;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053080dOx extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Lazy a;

    public C1053080dOx(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24((Activity) activity, 396));
        this.a = lazy;
        ((C2244551CmQ) lazy.getValue()).bindModel(new C0G0V());
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dOy
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                ((C2244551CmQ) this.a.a.getValue()).unBindModel();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18, types: [kotlin.Pair] */
    public final InterfaceC1056080dTn Yk1(Activity activity, VideoCommentPageParam param, final CommentRoot group) {
        boolean z;
        boolean z2;
        Pair pair;
        Aweme awemeLIZIZ;
        Fragment fragmentFindFragmentByTag;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager2;
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        Integer withStingType = param.getWithStingType();
        if (withStingType != null && withStingType.intValue() == 111) {
            z = true;
        } else {
            z = false;
        }
        C1045880dDL.LIZ = z;
        if (TextUtils.equals(param.getEventType(), "comment_board") && C1038580d1Z.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1045880dDL.LIZIZ = z2;
        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(group);
        String str = "";
        if (awemeLIZIZ2 != null) {
            CommentService.LIZ.getClass();
            if (!CommentServiceImpl.LLLL().LJJLIIIIJ(activity)) {
                InterfaceC20123613hn interfaceC20123613hnLIZLLL2 = C19353610gt.LIZLLL(C985403mT.LIZ("comment_list"), "comment_list");
                if (interfaceC20123613hnLIZLLL2 != null) {
                    interfaceC20123613hnLIZLLL2.LIZJ(1, "is_first");
                    String eventType = param.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    interfaceC20123613hnLIZLLL2.LIZJ(eventType, "sub_scene");
                }
            } else if (!CommentServiceImpl.LLLL().LJJJJJ(activity, awemeLIZIZ2.getAid()) && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ("comment_list"), "comment_list")) != null) {
                String eventType2 = param.getEventType();
                if (eventType2 == null) {
                    eventType2 = "";
                }
                interfaceC20123613hnLIZLLL.LIZJ(eventType2, "sub_scene");
            }
            if (C21629519e6.LJJJJJL(awemeLIZIZ2)) {
                if (param.getLocatePageType() != 2 && param.getLocatePageType() != 3) {
                    DmtToast.makeNegativeToast(activity, R.string.__res_0x7f110f8b).show();
                    return null;
                }
                DmtToast.makeNegativeToast(activity, R.string.__res_0x7f111c7c).show();
                return null;
            }
        }
        Set services = ServiceManager.get().getServices(IVideoCommentPageParamHandler.class);
        if (services != null) {
            Iterator it = services.iterator();
            while (it.hasNext()) {
                try {
                    ((IVideoCommentPageParamHandler) it.next()).LIZ(C1052020dNF.LIZIZ(group), activity, param);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.uti.com277", "scom1di", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (!CommentControlUtil.LJ(group) && Intrinsics.areEqual(param.getEnterFrom(), "message") && (param.getLocatePageType() == 1 || param.getLocatePageType() == 0)) {
            DuxToast.showText(UGFileUtilsKt.getContext(), CommentHelper.LIZ(Integer.valueOf(CommentControlUtil.LIZJ(C1052020dNF.LIZIZ(group)))));
        }
        if (param.getNotLoginParam().isCommentPanelDisable()) {
            C1052960dOl.LJIIIIZZ(activity, "click_comment_button", param, null);
            C1052960dOl.LJI("comment panel disable, show login guide");
            C1052590dOA.LIZ(new C1052540dO5(Business.COMMENT_LIST, "notLogin", "CommentDialogController", "showCommentDialog"), false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", group.LIZ), TuplesKt.to("enter_from", param.getEventType())));
            return null;
        }
        if (C1289380jY5.LIZIZ.LIZ().booleanValue() && C1053110dP0.LIZ && param.isEnableComment() && !C1047100dFJ.LIZIZ(group) && !param.isCommentClose()) {
            C1289380jY5.LJIIJJI(1, 1, UGCMonitor.EVENT_COMMENT, "info");
        }
        InterfaceC2238708j8 interfaceC2238708j8 = new InterfaceC2238708j8() { // from class: X.0dOz
            @Override // X.InterfaceC2238708j8
            public final void onInternalEvent(C21629419e5 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                int i = event.LIZ;
                if (i != 20) {
                    if (i != 57) {
                        if (i == 67) {
                            C662702bW.LIZJ();
                            C1288260jWH.LIZ(true);
                            return;
                        }
                        return;
                    }
                    C662702bW.LIZLLL();
                    C1288260jWH.LIZ(false);
                    return;
                }
                Aweme awemeLIZIZ3 = C1052020dNF.LIZIZ(group);
                if (awemeLIZIZ3 == null) {
                    return;
                }
                ((C2255381D9h) this.a.getValue()).LJJJJL(0, awemeLIZIZ3);
            }
        };
        CommentScene.LIZJ().report("DialogController show comment list ", C1053000dOp.LIZIZ(param.getEventType(), group.LIZ));
        String str2 = group.LIZ;
        HashMap map = new HashMap();
        map.put("enter_from", param.getEventType());
        C2304211F1c.LIZ("SHOW_COMMENT_LIST", str2, map);
        String str3 = group.LIZ;
        HashMap map2 = new HashMap();
        map2.put("enter_from", param.getEventType());
        C2304211F1c.LIZ("MOB_COMMENT_LIST", str3, map2);
        Lazy lazy = CommentListPageRouter.LIZIZ;
        String strLIZ = "comment_panel_show_error";
        if (!activity.isFinishing()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - CommentListPageRouter.LIZ <= 300) {
                C1046610dEW c1046610dEW = new C1046610dEW("CommentListPageFragment open again too fast", null);
                Map<String, String> map3 = c1046610dEW.LIZ;
                String enterFrom = param.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "";
                }
                map3.put("enter_from", enterFrom);
                Map<String, String> map4 = c1046610dEW.LIZ;
                String groupId = param.getGroupId();
                if (groupId == null) {
                    groupId = "";
                }
                map4.put("group_id", groupId);
                c1046610dEW.LIZ.put("current_time", String.valueOf(jElapsedRealtime));
                c1046610dEW.LIZ.put("last_show_time", String.valueOf(CommentListPageRouter.LIZ));
                C1064340dh7.LIZIZ.LIZ("commentlog_panel_show", c1046610dEW);
                C1052590dOA.LIZ(new C1052540dO5(Business.COMMENT_LIST, "open_again_fast", "CommentListPageRouter", "showCommentList"), true, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", group.LIZ), TuplesKt.to("enter_from", param.getEventType())));
                pair = new Pair(null, "open again too fast");
            } else {
                CommentListPageRouter.LIZ = jElapsedRealtime;
                C1046610dEW c1046610dEW2 = new C1046610dEW("CommentListPageFragment showCommentList ", null);
                Map<String, String> map5 = c1046610dEW2.LIZ;
                String enterFrom2 = param.getEnterFrom();
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                map5.put("enter_from", enterFrom2);
                Map<String, String> map6 = c1046610dEW2.LIZ;
                String groupId2 = param.getGroupId();
                if (groupId2 == null) {
                    groupId2 = "";
                }
                map6.put("group_id", groupId2);
                C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show", c1046610dEW2, ReportType.NORMAL);
                try {
                    strLIZ = CommentListPageRouter.LIZ((FragmentActivity) activity, group, interfaceC2238708j8, param, false);
                    pair = strLIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.com350", "scom1li", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentListFragment.showCommentList() error in try catch. isFragment Activity ");
                    boolean z3 = activity instanceof FragmentActivity;
                    sb.append(z3);
                    sb.append(". ErrorMessage: ");
                    sb.append(e.getMessage());
                    sb.append(". Stack: ");
                    sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                    String strRelease = StringBuilderCache.release(sb);
                    if (z3 && (fragmentActivity2 = (FragmentActivity) activity) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null) {
                        fragmentFindFragmentByTag = supportFragmentManager2.findFragmentByTag("comment_page");
                    } else {
                        fragmentFindFragmentByTag = null;
                    }
                    if ((fragmentFindFragmentByTag instanceof CommentListPageFragment) && fragmentFindFragmentByTag != null) {
                        C1053000dOp.LJI("removeFragment fragment crash when show ");
                        if (z3 && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        }
                    }
                    C1046810dEq.LIZ(strRelease);
                    CommentScene.LIZJ().LIZIZ(strRelease, C1053000dOp.LIZIZ(param.getEnterFrom(), group.LIZ));
                    Ensure.ensureNotReachHere(new IllegalStateException(strRelease), "click comment exception");
                    C1052590dOA.LIZ(new C1052540dO5(Business.COMMENT_LIST, "catch_error", "CommentListPageRouter", "showCommentList"), true, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", group.LIZ), TuplesKt.to("enter_from", param.getEventType())));
                    C1048140dGz.LIZ(strLIZ, "CommentListPageRouter-showCommentList-catch_error");
                    pair = new Pair(null, "back up");
                }
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" groupData == null ");
            sb2.append(false);
            sb2.append("  pageParam == null ");
            sb2.append(false);
            sb2.append(' ');
            sb2.append(C1053000dOp.LIZJ(activity));
            String strRelease2 = StringBuilderCache.release(sb2);
            C1046610dEW c1046610dEW3 = new C1046610dEW(" some illegal param  ", null);
            c1046610dEW3.LIZ.put("error_info", strRelease2);
            C1064340dh7.LIZIZ.LIZ("commentlog_panel_show", c1046610dEW3);
            C1052590dOA.LIZ(new C1052540dO5(Business.COMMENT_LIST, "arg_has_null", "CommentListPageRouter", "showCommentList"), true, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", group.LIZ), TuplesKt.to("enter_from", param.getEventType())));
            C1048140dGz.LIZ("comment_panel_show_error", "CommentListPageRouter-showCommentList-arg_has_null");
            pair = new Pair(null, strRelease2);
        }
        if (pair.getFirst() == null) {
            Ensure.ensureNotReachHere(new IllegalStateException((String) pair.getSecond()), "click comment error");
            C1046610dEW c1046610dEW4 = new C1046610dEW(" DialogController show comment dialog : showCommentList() is null ", null);
            Map<String, String> map7 = c1046610dEW4.LIZ;
            String eventType3 = param.getEventType();
            if (eventType3 != null) {
                str = eventType3;
            }
            map7.put("enter_from", str);
            c1046610dEW4.LIZ.put("error_info", pair.getSecond());
            C1064340dh7.LIZIZ.LIZ("commentlog_panel_show", c1046610dEW4);
            return null;
        }
        Fragment fragment = (Fragment) pair.getFirst();
        if (fragment != null && (awemeLIZIZ = C1052020dNF.LIZIZ(group)) != null && !fragment.isAdded() && awemeLIZIZ.getAuthor() != null && awemeLIZIZ.isCmtSwt()) {
            User author = awemeLIZIZ.getAuthor();
            Intrinsics.checkNotNull(author);
            if (!author.isAdFake() && !awemeLIZIZ.isAd()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" aweme id = ");
                sb3.append(awemeLIZIZ.getAid());
                sb3.append(" author id = ");
                sb3.append(awemeLIZIZ.getAuthorUid());
                sb3.append(" current uid = ");
                sb3.append(AccountProxyService.userService().getCurUserId());
                CrashlyticsWrapper.log("CommentForbidError", StringBuilderCache.release(sb3));
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" aweme id = ");
                sb4.append(awemeLIZIZ.getAid());
                sb4.append(" author id = ");
                sb4.append(awemeLIZIZ.getAuthorUid());
                sb4.append(" current uid = ");
                sb4.append(AccountProxyService.userService().getCurUserId());
                CrashlyticsWrapper.log("CommentForbidRight", StringBuilderCache.release(sb4));
            }
        }
        return (InterfaceC1056080dTn) pair.getFirst();
    }
}
