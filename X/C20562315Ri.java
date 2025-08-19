package X;

import Y.AUListenerS201S0100000_16;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.animation.PathInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECDetailParamsCheckHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.view.MeaningLessCommentActivity;
import com.bytedance.android.shopping.commentv3.CommentFragment;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import com.bytedance.android.shopping.commentv3.action.handler.CommentReplyHandler;
import com.bytedance.android.shopping.commentv3.action.handler.EnterBigPicHandler;
import com.bytedance.android.shopping.commentv3.action.handler.FetchActionHandler;
import com.bytedance.android.shopping.commentv3.action.handler.SliceUpdateHandler;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import com.bytedance.android.shopping.commentv3.data.ComponentType;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.data.InteractionTypeEnum;
import com.bytedance.android.shopping.commentv3.data.SortType;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent;
import com.bytedance.android.shopping.commentv3.utils.InteractionPerfMonitor;
import com.bytedance.android.shopping.commentv3.view.CommonAlertDialog;
import com.bytedance.android.shopping.commentv3.view.SheetPanelDialog;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.15Ri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20562315Ri {
    public final C20559615Qh LIZ;
    public final String LIZIZ;
    public final List<AbstractC20562515Rk<?>> LIZJ;

    public C20562315Ri(C20559615Qh actionCtxParams) {
        final C15S0 c15s0;
        Intrinsics.checkNotNullParameter(actionCtxParams, "actionCtxParams");
        this.LIZ = actionCtxParams;
        this.LIZIZ = "ActionContext";
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        CommentParams commentParams = actionCtxParams.LIZIZ;
        if (commentParams != null) {
            c15s0 = new C15S0(commentParams, actionCtxParams.LIZJ);
        } else {
            c15s0 = null;
        }
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15Rj
            public static final /* synthetic */ int LJI = 0;
            public final String LJFF = ActionType.GROUP.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                List<IAction> actions = handleActionParams.LIZ.getActions();
                if (actions != null && !actions.isEmpty()) {
                    List<IAction> actions2 = handleActionParams.LIZ.getActions();
                    if (actions2 != null) {
                        Iterator<T> it = actions2.iterator();
                        while (it.hasNext()) {
                            LIZ().LIZ(C20562215Rh.LIZ(handleActionParams, (IAction) it.next()));
                        }
                        return;
                    }
                    return;
                }
                ECLogService.INSTANCE.tag("BaseActionHandler").i("actions is empty");
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15Re
            public final String LJFF = ActionType.ALERT.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ != null && (!mapLIZ.isEmpty()) && mapLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonAlertDialog(LIZJ(), LIZ(), mapLIZ, this.LJ, LIZ().LIZ.LJ, LIZ().LIZ.LJFF));
                }
            }
        });
        arrayList.add(new FetchActionHandler());
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15Rn
            public final String LJFF = ActionType.OPEN_SCHEMA.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                String str;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ != null && (!mapLIZ.isEmpty())) {
                    Object obj = mapLIZ.get("schema");
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        ECRouterService.INSTANCE.openSchema(LIZJ(), str);
                    }
                }
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15Rm
            public final String LJFF = ActionType.TOAST.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                String str;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ != null && (!mapLIZ.isEmpty())) {
                    Object obj = mapLIZ.get("text");
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        ECToast.INSTANCE.showToast(LIZJ(), str, null);
                    }
                }
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15RX
            public final String LJFF = ActionType.REFRESH.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                LIZLLL().LJFF.LJ(null);
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15RU
            public static final /* synthetic */ int LJI = 0;
            public final String LJFF = ActionType.FETCH_COMMENT.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                int from;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                boolean z = false;
                if (mapLIZ != null) {
                    from = C621002Np.LIZIZ(mapLIZ, "from", 0);
                } else {
                    from = FetchFrom.OTHER.getFrom();
                }
                if (LIZLLL().LIZJ.LIZJ.LIZ() == SortType.LATEST) {
                    z = true;
                }
                FetchFrom.Companion.getClass();
                C15RS.LIZ(from).monitorInteractionStart(z);
                LIZLLL().LJ(C15RS.LIZ(from));
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>(c15s0) { // from class: X.15S1
            public static final /* synthetic */ int LJII = 0;
            public final C15S0 LJFF;
            public final String LJI = ActionType.TRACKER.getType();

            static {
                new C15S3();
            }

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJI;
            }

            {
                this.LJFF = c15s0;
            }

            /* JADX WARN: Removed duplicated region for block: B:119:0x0263  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00ff  */
            @Override // X.AbstractC20562515Rk
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.C20562215Rh r19) {
                /*
                    Method dump skipped, instructions count: 671
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C15S1.LJ(X.15Rh):void");
            }
        });
        arrayList.add(new SliceUpdateHandler());
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15RV
            public static final /* synthetic */ int LJI = 0;
            public final String LJFF = ActionType.STORE_UPDATE.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZIZ = C20563315Rs.LIZIZ(handleActionParams.LIZ);
                if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
                    LIZLLL().LIZJ.LIZ(mapLIZIZ);
                }
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15RW
            public static final /* synthetic */ int LJI = 0;
            public final String LJFF = ActionType.CACHE_UPDATE.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Map<?, ?> mapLIZIZ;
                long jLIZJ;
                boolean zBooleanValue;
                String sliceId;
                List<ICommentComponent> list;
                Boolean bool;
                List<CommentNodeVO> list2;
                C15RT value;
                FetchFrom fetchFrom;
                List arrayList2;
                Map<String, Object> data;
                Map mutableMap;
                Map<String, Object> data2;
                Map<String, ? extends Object> mutableMap2;
                Boolean boolLIZ;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                String strLIZJ = C20563315Rs.LIZJ(handleActionParams.LIZ);
                if (strLIZJ == null || (mapLIZIZ = C20563315Rs.LIZIZ(handleActionParams.LIZ)) == null) {
                    return;
                }
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ != null) {
                    jLIZJ = C621002Np.LIZJ(0L, "comment_id", mapLIZ);
                } else {
                    jLIZJ = 0;
                }
                Map<?, ?> mapLIZ2 = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ2 != null && (boolLIZ = C621002Np.LIZ("notify_observer", Boolean.TRUE, mapLIZ2)) != null) {
                    zBooleanValue = boolLIZ.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                CommentSliceComponent commentSliceComponent = handleActionParams.LIZLLL;
                Object obj = null;
                if (commentSliceComponent != null) {
                    sliceId = commentSliceComponent.getSliceId();
                } else {
                    sliceId = null;
                }
                if (Intrinsics.areEqual(sliceId, strLIZJ) && (data2 = commentSliceComponent.getData()) != null && (mutableMap2 = MapsKt__MapsKt.toMutableMap(data2)) != null && !mutableMap2.isEmpty()) {
                    for (Map.Entry<?, ?> entry : mapLIZIZ.entrySet()) {
                        mutableMap2.put(String.valueOf(entry.getKey()), entry.getValue());
                    }
                    commentSliceComponent.setData(mutableMap2);
                }
                C15RP c15rpLIZLLL = LIZLLL();
                c15rpLIZLLL.getClass();
                CommentDataCenter commentDataCenter = c15rpLIZLLL.LJFF;
                commentDataCenter.getClass();
                C15R8 c15r8LIZLLL = commentDataCenter.LJIIZILJ.LIZLLL();
                if (c15r8LIZLLL != null && (list = c15r8LIZLLL.LIZ) != null) {
                    boolean z = false;
                    for (ICommentComponent iCommentComponent : list) {
                        if (iCommentComponent instanceof CommentSliceComponent) {
                            CommentSliceComponent commentSliceComponent2 = (CommentSliceComponent) iCommentComponent;
                            if (Intrinsics.areEqual(commentSliceComponent2.getSliceId(), strLIZJ) && (data = commentSliceComponent2.getData()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(data)) != null && !mutableMap.isEmpty()) {
                                for (Map.Entry<?, ?> entry2 : mapLIZIZ.entrySet()) {
                                    mutableMap.put(String.valueOf(entry2.getKey()), entry2.getValue());
                                }
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        C15R8 c15r8LIZLLL2 = commentDataCenter.LJIIZILJ.LIZLLL();
                        if (c15r8LIZLLL2 == null || (arrayList2 = c15r8LIZLLL2.LIZIZ) == null) {
                            arrayList2 = new ArrayList();
                        }
                        commentDataCenter.LJIIZILJ.LJFF(new C15R8(list, arrayList2, 12), zBooleanValue);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(strLIZJ, ComponentType.COMMENT_BROWSE.getType(), false, 2, null) && mapLIZIZ.containsKey("liked") && jLIZJ > 0) {
                        Object obj2 = mapLIZIZ.get("liked");
                        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                            boolean zBooleanValue2 = bool.booleanValue();
                            C15RT value2 = commentDataCenter.LJIIL.getValue();
                            if (value2 != null && (list2 = value2.LIZ) != null && (value = commentDataCenter.LJIIL.getValue()) != null && (fetchFrom = value.LIZIZ) != null) {
                                Iterator<T> it = list2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (((CommentNodeVO) next).getId() == jLIZJ) {
                                        obj = next;
                                        break;
                                    }
                                }
                                CommentNodeVO commentNodeVO = (CommentNodeVO) obj;
                                if (commentNodeVO != null) {
                                    if (commentNodeVO.getLiked() && !zBooleanValue2) {
                                        commentNodeVO.setLiked(false);
                                        commentNodeVO.setLikes(commentNodeVO.getLikes() - 1);
                                        commentDataCenter.LJIIL.postValue(new C15RT(list2, fetchFrom));
                                    } else if (!commentNodeVO.getLiked() && zBooleanValue2) {
                                        commentNodeVO.setLiked(true);
                                        commentNodeVO.setLikes(commentNodeVO.getLikes() + 1);
                                        commentDataCenter.LJIIL.postValue(new C15RT(list2, fetchFrom));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
        arrayList.add(new AbstractC20562515Rk<C20563015Rp>() { // from class: X.15Ro
            public final String LJFF = ActionType.FILTER_EXPAND.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                final C20563015Rp c20563015Rp;
                int i;
                int i2;
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<String, ? extends C15SU> map = handleActionParams.LIZJ;
                C15SU c15su = null;
                if (map != null) {
                    c15su = map.get(this.LJFF);
                }
                if ((c15su instanceof C20563015Rp) && (c20563015Rp = (C20563015Rp) c15su) != null && c20563015Rp.LIZ > 0 && (i = c20563015Rp.LIZIZ) > 0 && (i2 = c20563015Rp.LIZJ) > 0 && i < i2) {
                    final C20563615Rv c20563615Rv = c20563015Rp.LIZLLL;
                    final boolean z = c20563615Rv.LIZ;
                    if (z) {
                        i3 = c20563015Rp.LIZIZ;
                        i4 = c20563015Rp.LIZJ;
                    } else {
                        i3 = c20563015Rp.LIZJ;
                        i4 = c20563015Rp.LIZIZ;
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i4);
                    valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.4f, 1.0f));
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS201S0100000_16(c20563015Rp, 4));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.15Ru
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (z) {
                                c20563615Rv.LIZ = false;
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (!z) {
                                c20563615Rv.LIZ = true;
                            }
                            c20563015Rp.LJ.invoke();
                        }
                    });
                    valueAnimatorOfInt.setDuration(c20563015Rp.LIZ);
                    valueAnimatorOfInt.start();
                    return;
                }
                ECLogService.INSTANCE.tag("BaseActionHandler").i("don't have FilterExpandParams");
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15RU
            public static final /* synthetic */ int LJI = 0;
            public final String LJFF = ActionType.FETCH_COMMENT.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                int from;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                boolean z = false;
                if (mapLIZ != null) {
                    from = C621002Np.LIZIZ(mapLIZ, "from", 0);
                } else {
                    from = FetchFrom.OTHER.getFrom();
                }
                if (LIZLLL().LIZJ.LIZJ.LIZ() == SortType.LATEST) {
                    z = true;
                }
                FetchFrom.Companion.getClass();
                C15RS.LIZ(from).monitorInteractionStart(z);
                LIZLLL().LJ(C15RS.LIZ(from));
            }
        });
        arrayList.add(new EnterBigPicHandler());
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15S2
            public final String LJFF = ActionType.ENTER_PRODUCT_DETAIL.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJI(java.lang.String r17) throws org.json.JSONException {
                /*
                    r16 = this;
                    org.json.JSONObject r1 = X.C337620D5h.LJIJI(r17)
                    r2 = 1
                    r9 = 0
                    java.lang.String r4 = "ecom_scene_id"
                    if (r1 == 0) goto L12
                    boolean r0 = r1.has(r4)     // Catch: org.json.JSONException -> L51
                    if (r0 != r2) goto L12
                    r0 = 1
                    goto L13
                L12:
                    r0 = 0
                L13:
                    java.lang.String r3 = "1071"
                    if (r0 == 0) goto L4b
                    java.lang.Object r10 = r1.opt(r4)     // Catch: org.json.JSONException -> L51
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)     // Catch: org.json.JSONException -> L51
                    java.lang.String r10 = (java.lang.String) r10     // Catch: org.json.JSONException -> L51
                    java.lang.String r0 = ","
                    java.lang.String[] r11 = new java.lang.String[]{r0}     // Catch: org.json.JSONException -> L51
                    r14 = 6
                    r7 = 0
                    r12 = r9
                    r13 = r9
                    r15 = r7
                    java.util.List r0 = kotlin.text.StringsKt.split$default(r10, r11, r12, r13, r14, r15)     // Catch: org.json.JSONException -> L51
                    java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r0)     // Catch: org.json.JSONException -> L51
                    r5.remove(r3)     // Catch: org.json.JSONException -> L51
                    r5.add(r3)     // Catch: org.json.JSONException -> L51
                    java.lang.String r6 = ","
                    r12 = 62
                    r8 = r7
                    r10 = r7
                    r11 = r7
                    r13 = r7
                    java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: org.json.JSONException -> L51
                    r1.put(r4, r0)     // Catch: org.json.JSONException -> L51
                    goto La8
                L4b:
                    if (r1 == 0) goto La8
                    r1.put(r4, r3)     // Catch: org.json.JSONException -> L51
                    goto La8
                L51:
                    r5 = move-exception
                    java.lang.String r4 = "c.b.a.sh.commentv3.act1.ha.EnterProductDetailHandler"
                    java.lang.String r6 = "updateSceneId"
                    java.lang.String r3 = "org/json/JSONException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r6, r3, r0)
                    com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r5)
                    com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
                    java.lang.String r4 = "BaseActionHandler"
                    com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r0.tag(r4)
                    r0.e(r6, r5)
                    X.15Ri r6 = r16.LIZ()
                    com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName r0 = com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName.ERROR
                    java.lang.String r7 = r0.getEvent()
                    java.lang.String r8 = ""
                    kotlin.Pair[] r3 = new kotlin.Pair[r2]
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "class: "
                    r2.append(r0)
                    r2.append(r4)
                    java.lang.String r0 = ", method: updateSceneId, exception: "
                    r2.append(r0)
                    java.lang.String r0 = r5.getMessage()
                    r2.append(r0)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    java.lang.String r0 = "message"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
                    r3[r9] = r0
                    java.util.Map r9 = kotlin.collections.MapsKt.mutableMapOf(r3)
                    r10 = 0
                    r12 = 240(0xf0, float:3.36E-43)
                    r11 = r10
                    X.C15S3.LIZ(r6, r7, r8, r9, r10, r11, r12)
                La8:
                    java.lang.String r0 = java.lang.String.valueOf(r1)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C15S2.LJI(java.lang.String):java.lang.String");
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) throws JSONException {
                Object obj;
                Map map;
                String strLJ;
                JSONObject jSONObject;
                CommentLogParams logParams;
                String entranceInfo;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ != null) {
                    obj = mapLIZ.get("params");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map = (Map) obj) != null && (strLJ = C621002Np.LJ(map, "product_id", null)) != null && strLJ.length() != 0) {
                    String strLJ2 = C621002Np.LJ(map, "btm_id", null);
                    if (strLJ2 == null) {
                        strLJ2 = "";
                    }
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via(this);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strLJ2, pageFinderVia, new BcmParams());
                    Uri.Builder builder = new Uri.Builder();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "btm_id")) {
                            builder.appendQueryParameter(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                        }
                    }
                    if (strCreateJumpSourceBtmToken != null) {
                        builder.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                    }
                    try {
                        CommentParams commentParams2 = LIZLLL().LIZ;
                        if (commentParams2 == null || (logParams = commentParams2.getLogParams()) == null || (entranceInfo = logParams.getEntranceInfo()) == null || (jSONObject = C337620D5h.LJIJI(entranceInfo)) == null) {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.put("source_page", "shop_comment_card");
                        jSONObject.put("ecom_entrance_form", "product_card");
                        jSONObject.put("ecom_group_type", "product_card");
                        jSONObject.remove("group_id");
                        jSONObject.remove("promotion_id");
                        jSONObject.remove("anchor_id");
                        jSONObject.remove("author_id");
                        jSONObject.remove("room_id");
                        jSONObject.remove("flash_type");
                        jSONObject.remove("apt_path_id");
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("entrance_info", LJI(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        builder.appendQueryParameter("meta_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.act1.ha.EnterProductDetailHandler", "handleInner", "org/json/JSONException", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                        ECLogService.INSTANCE.tag("BaseActionHandler").e("handleInner", e);
                        C20562315Ri c20562315RiLIZ = LIZ();
                        String event = EventName.ERROR.getEvent();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("class: ");
                        sb.append("BaseActionHandler");
                        sb.append(", method: handleInner, exception: ");
                        sb.append(e.getMessage());
                        C15S3.LIZ(c20562315RiLIZ, event, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb))), null, null, ReportExperiment.MASK_REPORT);
                    }
                    ECAnchorV3Helper eCAnchorV3Helper = ECAnchorV3Helper.LIZ;
                    Context contextLIZJ = LIZJ();
                    String string = builder.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    eCAnchorV3Helper.getClass();
                    ECAnchorV3Helper.LJI(contextLIZJ, string, false);
                    ECDetailParamsCheckHelper eCDetailParamsCheckHelper = ECDetailParamsCheckHelper.INSTANCE;
                    Uri uriBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    eCDetailParamsCheckHelper.checkDetailParams(uriBuild, "enter_product_detail");
                }
            }
        });
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15Rw
            public final String LJFF = ActionType.ENTER_MEANINGLESS.getType();

            @Override // X.AbstractC20562515Rk
            public final String LJFF() {
                return "EnterMeaninglessHandler";
            }

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Object obj;
                Map map;
                String str;
                long jLongValue;
                long j;
                long jLongValue2;
                Map<?, ?> passedAbParams;
                Map<?, ?> passedCommentCommonAb;
                String extraStr;
                String shopId;
                Long longOrNull;
                String productId;
                Long longOrNull2;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ != null) {
                    obj = mapLIZ.get("params");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map = (Map) obj) != null && !map.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("meaningless-");
                    sb.append(System.currentTimeMillis());
                    String strRelease = StringBuilderCache.release(sb);
                    Lazy<Map<String, InteractionPerfMonitor>> lazy = InteractionPerfMonitor.LJIIIIZZ;
                    InteractionPerfMonitor interactionPerfMonitorLIZ = C15RL.LIZ(strRelease);
                    String interactionType = InteractionTypeEnum.CLICK_MEANINGLESS.getType();
                    Intrinsics.checkNotNullParameter(interactionType, "interactionType");
                    String jSONString = "";
                    interactionPerfMonitorLIZ.LIZJ = System.currentTimeMillis();
                    interactionPerfMonitorLIZ.LIZ = interactionType;
                    interactionPerfMonitorLIZ.LIZIZ = "";
                    Object obj2 = map.get("sku_spec_name");
                    ArrayList arrayList2 = new ArrayList();
                    if (obj2 instanceof List) {
                        for (Object obj3 : (Iterable) obj2) {
                            if (obj3 instanceof String) {
                                arrayList2.add(obj3);
                            }
                        }
                    }
                    long jLIZLLL = LIZLLL().LIZJ.LIZIZ.LIZLLL();
                    boolean zLIZIZ = LIZLLL().LIZJ.LIZIZ.LIZIZ();
                    C0DMN.LIZ.getClass();
                    if (C0DMN.LIZIZ()) {
                        str = "goods";
                    } else {
                        str = "shop";
                    }
                    Intent intent = new Intent(LIZJ(), (Class<?>) MeaningLessCommentActivity.class);
                    Bundle bundle = new Bundle();
                    CommentParams commentParams2 = LIZLLL().LIZ;
                    if (commentParams2 != null && (productId = commentParams2.getProductId()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(productId)) != null) {
                        jLongValue = longOrNull2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    bundle.putLong("product_id", jLongValue);
                    if (zLIZIZ) {
                        j = jLIZLLL;
                    } else {
                        j = -1;
                    }
                    bundle.putLong("stat_id", j);
                    if (zLIZIZ) {
                        jLIZLLL = -1;
                    }
                    bundle.putLong("tag_id", jLIZLLL);
                    bundle.putString("sku_request_param", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "/", null, null, 0, null, null, 62, null));
                    bundle.putBoolean("is_shop", !C0DMN.LIZIZ());
                    CommentParams commentParams3 = LIZLLL().LIZ;
                    if (commentParams3 != null && (shopId = commentParams3.getShopId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
                        jLongValue2 = longOrNull.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    bundle.putLong("shop_id", jLongValue2);
                    bundle.putBoolean("need_adapt_addr", true);
                    intent.putExtras(bundle);
                    intent.putExtra("perf_mob_key", strRelease);
                    intent.putExtra("from_bff", true);
                    intent.putExtra("data_type", LIZLLL().LIZ());
                    intent.putExtra("type", str);
                    intent.putExtra("sku_spec_name", arrayList2);
                    intent.putExtra("use_new_interface", true);
                    CommentParams commentParams4 = LIZLLL().LIZ;
                    if (commentParams4 != null) {
                        passedAbParams = commentParams4.getPassedAbParams();
                    } else {
                        passedAbParams = null;
                    }
                    CommentParams commentParams5 = LIZLLL().LIZ;
                    if (commentParams5 != null) {
                        passedCommentCommonAb = commentParams5.getPassedCommentCommonAb();
                    } else {
                        passedCommentCommonAb = null;
                    }
                    CommentParams commentParams6 = LIZLLL().LIZ;
                    if (commentParams6 == null || (extraStr = commentParams6.getExtraStr(null)) == null) {
                        extraStr = "";
                    }
                    if (passedAbParams != null && !passedAbParams.isEmpty() && passedCommentCommonAb != null && !passedCommentCommonAb.isEmpty()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<?, ?> entry : passedCommentCommonAb.entrySet()) {
                            if (!Intrinsics.areEqual(entry.getKey(), "bff_ab_value")) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                        try {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.putAll(passedAbParams);
                            if (mutableMap.isEmpty()) {
                                linkedHashMap2.remove("comment_common_ab");
                            } else {
                                linkedHashMap2.put("comment_common_ab", mutableMap);
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("data_type", Integer.valueOf(LIZLLL().LIZ()));
                            linkedHashMap3.put("ab_params", ECHybridGsonUtilKt.toJSONString(linkedHashMap2));
                            jSONString = ECHybridGsonUtilKt.toJSONString(linkedHashMap3);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.act1.ha.EnterMeaninglessHandler", "getExtraStr", "org/json/JSONException", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                            ECLogService.INSTANCE.tag("EnterMeaninglessHandler").e("getExtraStr", e);
                            C15S3.LIZ(LIZ(), EventName.ERROR.getEvent(), "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", "class: EnterMeaninglessHandler, method: getExtraStr, exception: " + e.getMessage())), null, null, ReportExperiment.MASK_REPORT);
                        }
                    } else {
                        jSONString = extraStr;
                    }
                    intent.putExtra(MiPushMessage.KEY_EXTRA, jSONString);
                    intent.putExtra("tag_version", C621002Np.LIZJ(0L, "tag_version", map));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(LIZJ(), intent);
                }
            }
        });
        arrayList.add(new CommentReplyHandler());
        arrayList.add(new AbstractC20562515Rk<C15SU>() { // from class: X.15Rl
            public final String LJFF = ActionType.OPEN_SHEET_PANEL.getType();

            @Override // X.AbstractC20562515Rk
            public final String LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC20562515Rk
            public final void LJ(C20562215Rh handleActionParams) {
                Object obj;
                Map map;
                Object obj2;
                Map map2;
                List list;
                Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
                Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
                Object obj3 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("panel_show_action");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                Map<?, ?> mapLIZ2 = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ2 != null) {
                    obj2 = mapLIZ2.get("panel_close_action");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Map) {
                    map2 = (Map) obj2;
                } else {
                    map2 = null;
                }
                Map<?, ?> mapLIZ3 = C20563315Rs.LIZ(handleActionParams.LIZ);
                if (mapLIZ3 != null) {
                    obj3 = mapLIZ3.get("panel_cell_list");
                }
                if ((obj3 instanceof List) && (list = (List) obj3) != null && !list.isEmpty()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SheetPanelDialog(LIZJ(), R.style.__res_0x7f1206af, LIZ(), map, map2, list));
                }
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC20562515Rk abstractC20562515Rk = (AbstractC20562515Rk) it.next();
            C20559615Qh c20559615Qh = this.LIZ;
            Context ctx = c20559615Qh.LIZ;
            C15RP vm = c20559615Qh.LIZJ;
            CommentFragment lco = c20559615Qh.LIZLLL;
            abstractC20562515Rk.getClass();
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(vm, "vm");
            Intrinsics.checkNotNullParameter(lco, "lco");
            abstractC20562515Rk.LIZIZ = this;
            abstractC20562515Rk.LIZ = ctx;
            abstractC20562515Rk.LIZJ = vm;
            abstractC20562515Rk.LIZLLL = lco;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C20562215Rh handleActionParams) {
        AbstractC20562515Rk<?> next;
        Map map;
        Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
        Iterator<AbstractC20562515Rk<?>> it = this.LIZJ.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(next.LIZIZ(), handleActionParams.LIZ.getType()));
        AbstractC20562515Rk<?> abstractC20562515Rk = next;
        if (abstractC20562515Rk == null) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handler is null, type: ");
            sb.append(handleActionParams.LIZ.getType());
            eCLoggerTag.i(StringBuilderCache.release(sb));
            return;
        }
        IAction iAction = handleActionParams.LIZ;
        Intrinsics.checkNotNullParameter(iAction, "<this>");
        if (iAction instanceof SlcCommonAction) {
            Object obj = ((SlcCommonAction) iAction).getData().get("next");
            if ((obj instanceof Map) && (map = (Map) obj) != null && (!map.isEmpty())) {
                ((LinkedHashMap) abstractC20562515Rk.LJ).clear();
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (key instanceof String) {
                        Object value = entry.getValue();
                        if ((value instanceof Map) && !((Map) value).isEmpty()) {
                            try {
                                abstractC20562515Rk.LJ.put(key, GsonUtil.fromJson(GsonUtil.toJson(value), SlcCommonAction.class));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.act1.ha.BaseActionHandler", "parseNext", "org/json/JSONException", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                                ECLogService.INSTANCE.tag(abstractC20562515Rk.LJFF()).e("parseNext", e);
                                C20562315Ri c20562315RiLIZ = abstractC20562515Rk.LIZ();
                                String event = EventName.ERROR.getEvent();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("class: ");
                                sb2.append(abstractC20562515Rk.LJFF());
                                sb2.append(", method: parseNext, exception: ");
                                sb2.append(e.getMessage());
                                C15S3.LIZ(c20562315RiLIZ, event, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb2))), null, null, ReportExperiment.MASK_REPORT);
                            }
                        }
                    }
                }
            }
        }
        abstractC20562515Rk.LJ(handleActionParams);
    }
}
