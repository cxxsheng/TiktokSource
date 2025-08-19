package Y;

import X.C0XNL;
import X.C1042290d7Y;
import X.C1052240dNb;
import X.C1053000dOp;
import X.C1053160dP5;
import X.C1061020dbl;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1069070dok;
import X.C1092190eQ2;
import X.C1428205bh;
import X.C747280TCx;
import X.InterfaceC1052400dNr;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentPermissionApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionPanelParam;
import com.ss.android.ugc.aweme.comment.util.CommentPermissionManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.SettingControlItemDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CommentPermissionInfo;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S0401000_24;
import kotlin.jvm.internal.ALambdaS34S0500000_24;
import kotlin.jvm.internal.ALambdaS43S0301000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ACListenerS6S0500000_24 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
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
        }
    }

    public static final void onClick$0(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S0500000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0500000_24.class.getName());
            LIZ$0(aCListenerS6S0500000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S0500000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0500000_24.class.getName());
            LIZ$1(aCListenerS6S0500000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS6S0500000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0500000_24.class.getName());
            LIZ$2(aCListenerS6S0500000_24, view);
        }
    }

    public static final void onClick$3(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS6S0500000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0500000_24.class.getName());
            LIZ$3(aCListenerS6S0500000_24, view);
        }
    }

    public static final void onClick$4(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS6S0500000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0500000_24.class.getName());
            LIZ$4(aCListenerS6S0500000_24, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) throws Throwable {
        final int i;
        Integer numValueOf;
        String second;
        CommentPermissionInfo commentPermissionInfo;
        String first;
        FragmentActivity fragmentActivity;
        aCListenerS6S0500000_24.getClass();
        CommentPermissionManager commentPermissionManager = CommentPermissionManager.LIZ;
        Intrinsics.checkNotNull(view);
        commentPermissionManager.getClass();
        int id = view.getId();
        if (id == R.id.bhp) {
            i = 0;
        } else if (id == R.id.bhq) {
            i = 1;
        } else if (id == R.id.bhr) {
            i = 2;
        } else if (id == R.id.bhs) {
            i = 3;
        } else {
            i = -1;
        }
        int i2 = C747280TCx.LIZ[((CommentPermissionParam) aCListenerS6S0500000_24.l0).LJI().ordinal()];
        String second2 = null;
        if (i2 != 1) {
            if (i2 == 2) {
                numValueOf = Integer.valueOf(((CommentPermissionParam) aCListenerS6S0500000_24.l0).LJ());
                Function1<Integer, Unit> function1LIZJ = ((CommentPermissionParam) aCListenerS6S0500000_24.l0).LIZJ();
                if (function1LIZJ != null) {
                    function1LIZJ.invoke(Integer.valueOf(i));
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            final CommentPermissionParam commentPermissionParam = (CommentPermissionParam) aCListenerS6S0500000_24.l0;
            final Aweme aweme = (Aweme) aCListenerS6S0500000_24.l1;
            if (aweme != null && (commentPermissionInfo = aweme.commentPermissionInfo) != null) {
                numValueOf = Integer.valueOf(commentPermissionInfo.commentPermissionStatus);
            } else {
                numValueOf = null;
            }
            if (i != -1 && commentPermissionParam.LIZ() != null) {
                CommentPermissionApi.LIZ.getClass();
                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CommentPermissionApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                CommentPermissionApi commentPermissionApi = (CommentPermissionApi) objCreate;
                String strLIZ = commentPermissionParam.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                Single.fromObservable(commentPermissionApi.updatePermission(strLIZ, i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0dPD
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C819590Vyk.LJFF(commentPermissionParam.LIZLLL(), e, R.string.__res_0x7f110945);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(BaseResponse t2) {
                        CommentPermissionInfo commentPermissionInfo2;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        DmtToast.makeNeutralToast(commentPermissionParam.LIZLLL(), R.string.__res_0x7f110a3a).show();
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && (commentPermissionInfo2 = aweme2.commentPermissionInfo) != null) {
                            commentPermissionInfo2.commentPermissionStatus = i;
                        }
                        Function1<Integer, Unit> function1LIZJ2 = commentPermissionParam.LIZJ();
                        if (function1LIZJ2 != null) {
                            function1LIZJ2.invoke(Integer.valueOf(i));
                        }
                    }
                });
            }
            Pair<String, String> pairLJFF = ((CommentPermissionParam) aCListenerS6S0500000_24.l2).LJFF();
            if (pairLJFF != null) {
                second = pairLJFF.getSecond();
            } else {
                second = null;
            }
            if (Intrinsics.areEqual(second, "comment_user_guide")) {
                C1061020dbl.LIZJ("comment_delete_tips");
            }
        }
        Pair<String, String> pairLJFF2 = ((CommentPermissionParam) aCListenerS6S0500000_24.l0).LJFF();
        if (pairLJFF2 != null) {
            first = pairLJFF2.getFirst();
        } else {
            first = null;
        }
        String strLIZ2 = ((CommentPermissionParam) aCListenerS6S0500000_24.l0).LIZ();
        Pair<String, String> pairLJFF3 = ((CommentPermissionParam) aCListenerS6S0500000_24.l0).LJFF();
        if (pairLJFF3 != null) {
            second2 = pairLJFF3.getSecond();
        }
        String str = (String) ((Map) aCListenerS6S0500000_24.l3).get(numValueOf);
        String str2 = (String) ((Map) aCListenerS6S0500000_24.l3).get(Integer.valueOf(i));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", first);
        eventMapBuilderNewBuilder.appendParam("group_id", strLIZ2);
        eventMapBuilderNewBuilder.appendParam("enter_method", second2);
        eventMapBuilderNewBuilder.appendParam("from_status", str);
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_comment_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "sendSetCommentPrivacy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) ((Ref.ObjectRef) aCListenerS6S0500000_24.l4).element;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        Context contextLIZLLL = ((CommentPermissionParam) aCListenerS6S0500000_24.l0).LIZLLL();
        if ((contextLIZLLL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZLLL) != null) {
            C1063530dfo.LJ(fragmentActivity, new C1063660dg1(C1053160dP5.LIZJ(((CommentPermissionParam) aCListenerS6S0500000_24.l0).LIZLLL()), "jump_other_page"));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS6S0500000_24.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentPermissionManager$show$1$listener$1", "com_ss_android_ugc_aweme_comment_util_CommentPermissionManager$show$1$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) {
        Integer numValueOf;
        String aid;
        Integer numValueOf2;
        FragmentActivity fragmentActivity;
        aCListenerS6S0500000_24.getClass();
        int id = view.getId() - 4368;
        Aweme awemeLIZ = ((CommentProtectionPanelParam) aCListenerS6S0500000_24.l0).LIZ();
        String aid2 = null;
        if (awemeLIZ != null) {
            numValueOf = Integer.valueOf(awemeLIZ.commentProtectionMode);
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentProtection => onItemClick: aid(");
        Aweme awemeLIZ2 = ((CommentProtectionPanelParam) aCListenerS6S0500000_24.l0).LIZ();
        if (awemeLIZ2 != null) {
            aid = awemeLIZ2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("), fromMode(");
        sb.append(numValueOf);
        sb.append("), toMode(");
        sb.append(id);
        sb.append(')');
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1052240dNb c1052240dNb = C1052240dNb.LIZ;
        Context context = (Context) aCListenerS6S0500000_24.l1;
        Aweme awemeLIZ3 = ((CommentProtectionPanelParam) aCListenerS6S0500000_24.l0).LIZ();
        InterfaceC1052400dNr interfaceC1052400dNr = (InterfaceC1052400dNr) aCListenerS6S0500000_24.l2;
        c1052240dNb.getClass();
        if (awemeLIZ3 != null) {
            numValueOf2 = Integer.valueOf(awemeLIZ3.commentProtectionMode);
        } else {
            numValueOf2 = null;
        }
        if (id != -1 && awemeLIZ3 != null && awemeLIZ3.getAid() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentProtection => begin api request: aid(");
            if (awemeLIZ3 != null) {
                aid2 = awemeLIZ3.getAid();
            }
            sb2.append(aid2);
            sb2.append("), fromMode(");
            sb2.append(numValueOf2);
            sb2.append("), toMode(");
            sb2.append(id);
            sb2.append(')');
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
            IRetrofit iRetrofit = CommentApi.LIZ;
            String aid3 = awemeLIZ3.getAid();
            if (aid3 == null) {
                aid3 = "";
            }
            ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).postCommentProtectionMode(aid3, id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS14S0401000_24(context, awemeLIZ3, id, numValueOf2, interfaceC1052400dNr, 0), 21), new AConsumerS111S0100000_24(new ALambdaS43S0301000_24(context, awemeLIZ3, numValueOf2, id, 0), 21));
        }
        C1052240dNb.LIZIZ((CommentProtectionPanelParam) aCListenerS6S0500000_24.l3, true, numValueOf, Integer.valueOf(id));
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) ((Ref.ObjectRef) aCListenerS6S0500000_24.l4).element;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        Context context2 = (Context) aCListenerS6S0500000_24.l1;
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            C1063530dfo.LJ(fragmentActivity, new C1063660dg1(C1053160dP5.LIZJ(context2), "jump_other_page"));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS6S0500000_24.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentProtectionManager$show$1$onClickListener$1", "com_ss_android_ugc_aweme_comment_util_CommentProtectionManager$show$1$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS6S0500000_24 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS6S0500000_24.LIZ$3(Y.ACListenerS6S0500000_24, android.view.View):void");
    }

    public static void LIZ$4(ACListenerS6S0500000_24 aCListenerS6S0500000_24, View view) {
        ShareQrCodeParams shareQrCodeParams;
        aCListenerS6S0500000_24.getClass();
        String simpleName = null;
        if (!C1428205bh.LIZ(view, 1200L) && (shareQrCodeParams = (ShareQrCodeParams) aCListenerS6S0500000_24.l0) != null) {
            LiveSharePackage sharePackage = (LiveSharePackage) aCListenerS6S0500000_24.l1;
            ShareQrcodeConfig config = (ShareQrcodeConfig) aCListenerS6S0500000_24.l2;
            C1069070dok model = (C1069070dok) aCListenerS6S0500000_24.l3;
            C1092190eQ2 stateMachine = (C1092190eQ2) aCListenerS6S0500000_24.l4;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qrIconClick status ");
            sb.append(stateMachine.LIZ);
            CrashlyticsWrapper.log("LoopHelper", StringBuilderCache.release(sb));
            sharePackage.getExtras().putString("qr_enter_method", "preview");
            sharePackage.getExtras().putString("panel_type", "one_level");
            sharePackage.getExtras().putString("click_button", "save_local");
            shareQrCodeParams.LJ(sharePackage, null);
            shareQrCodeParams.LJIIZILJ(sharePackage, "image_icon");
            ALambdaS34S0500000_24 aLambdaS34S0500000_24 = new ALambdaS34S0500000_24(stateMachine, shareQrCodeParams, sharePackage, config, model, 4);
            if (stateMachine.LIZ == 4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("qrIconClick status ");
                sb2.append(stateMachine.LIZ);
                CrashlyticsWrapper.log("LoopHelper", StringBuilderCache.release(sb2));
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                DuxToast.showToast(config.getContext(), "图片正在保存中，请勿重复操作～", (Drawable) null);
            } else {
                stateMachine.LIZ = 4;
                ShareQrCodeManager.LJFF(new ALambdaS497S0200000_24((Function1) aLambdaS34S0500000_24, (Function1<? super Boolean, Unit>) config, (ShareQrcodeConfig) 156), config);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS6S0500000_24.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.loop.LoopItemPresenter$initLoopItemView$1$5", "com_ss_android_ugc_aweme_share_qrcode_loop_LoopItemPresenter$initLoopItemView$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS6S0500000_24 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS6S0500000_24.LIZ$2(Y.ACListenerS6S0500000_24, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS6S0500000_24(Object obj, CommentPermissionParam commentPermissionParam, Aweme aweme, CommentPermissionParam commentPermissionParam2, Map<Integer, String> map, Ref.ObjectRef<SettingControlItemDialog> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = commentPermissionParam;
        this.l2 = aweme;
        this.l3 = commentPermissionParam2;
        this.l4 = map;
    }

    public ACListenerS6S0500000_24(View view, C1042290d7Y c1042290d7Y, HotSearchCommentParam hotSearchCommentParam, Aweme aweme, Comment comment, int i, int i2) {
        this.$t = i2;
        this.l0 = view;
        this.l1 = c1042290d7Y;
        this.l2 = hotSearchCommentParam;
        this.l3 = aweme;
        this.l4 = comment;
    }
}
