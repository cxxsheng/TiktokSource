package com.bytedance.android.gamecp.business.comment.adapter;

import X.C053M;
import X.C053O;
import X.C053P;
import X.C0IQF;
import X.C1358605Dh;
import X.C1618880s7X;
import X.C19604711gI;
import X.C19688111tk;
import X.C19688511to;
import X.C19688611tp;
import X.C19688811tr;
import X.C19689011tt;
import X.C19712811xj;
import X.C19781112Kw;
import X.C407130Fr2;
import X.C826900WPd;
import Y.ACListenerS15S1200000_39;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS2S2300000_2;
import Y.ACListenerS51S0200000_39;
import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentDeleteConfirmDialog;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.ui.UserAvatarImageView;
import com.bytedance.android.gamecp.common.ui.actionsheet.ActionSheetBuilder;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS40S1101000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CommentReplyListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public String b;
    public final ArrayList<CommentReplyDetail> c;
    public GamePromoteCommentViewModel d;
    public Function8<? super Integer, ? super String, ? super Integer, ? super Integer, ? super String, ? super Long, ? super String, ? super String, Unit> e;
    public Function1<? super Integer, Unit> f;
    public boolean g;
    public Function1<? super Long, Unit> h;
    public Function3<? super Integer, ? super String, ? super Boolean, Unit> i;
    public int j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList<CommentReplyDetail> arrayList = this.c;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        CommentReplyDetail commentReplyDetail;
        ArrayList<CommentReplyDetail> arrayList = this.c;
        if (arrayList != null && (commentReplyDetail = arrayList.get(i)) != null) {
            return commentReplyDetail.a;
        }
        return 1;
    }

    public CommentReplyListAdapter(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.c = new ArrayList<>();
        this.e = (CommentReplyListAdapter$listener$1) new Function8<Integer, String, Integer, Integer, String, Long, String, String, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter$listener$1
            @Override // kotlin.jvm.functions.Function8
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Integer num2, Integer num3, String str2, Long l, String str3, String str4) {
                num.intValue();
                return Unit.INSTANCE;
            }
        };
        this.f = AFLambdaS365S0000000_12.get$arr$(16);
        this.g = true;
        this.h = AFLambdaS377S0000000_19.get$arr$(30);
        this.i = (CommentReplyListAdapter$loadMoreChildReply$1) new Function3<Integer, String, Boolean, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter$loadMoreChildReply$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Boolean bool) {
                num.intValue();
                bool.booleanValue();
                return Unit.INSTANCE;
            }
        };
        this.j = -1;
    }

    public final C19688611tp LLLLL(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d142d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C19688611tp c19688611tp = new C19688611tp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688611tp.itemView, new ACListenerS16S0200000_2(this, c19688611tp, 17));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688611tp.h, new ACListenerS16S0200000_2(this, c19688611tp, 18));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688611tp.g, new ACListenerS16S0200000_2(this, c19688611tp, 19));
        return c19688611tp;
    }

    public final void LLLLLJIL(final List<CommentReplyDetail> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        int size = newList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (newList.get(i).a == 1) {
                this.j = i;
                break;
            }
            i++;
        }
        final ArrayList<CommentReplyDetail> arrayList = this.c;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, newList) { // from class: X.11tl
            public final List<CommentReplyDetail> a;
            public final List<CommentReplyDetail> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<CommentReplyDetail> list = this.b;
                if (list != null) {
                    return list.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<CommentReplyDetail> list = this.a;
                if (list != null) {
                    return list.size();
                }
                return 0;
            }

            {
                this.a = arrayList;
                this.b = newList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i2, int i3) {
                Integer numValueOf;
                Integer numValueOf2;
                String str;
                CommentReplyDetail commentReplyDetail;
                ReplyInfo replyInfo;
                CommentReplyDetail commentReplyDetail2;
                ReplyInfo replyInfo2;
                long j;
                CommentReplyDetail commentReplyDetail3;
                CommentDetail commentDetail;
                EvaluationInfo evaluationInfo;
                CommentReplyDetail commentReplyDetail4;
                CommentDetail commentDetail2;
                EvaluationInfo evaluationInfo2;
                CommentReplyDetail commentReplyDetail5;
                CommentReplyDetail commentReplyDetail6;
                List<CommentReplyDetail> list = this.b;
                String str2 = null;
                if (list != null && (commentReplyDetail6 = list.get(i3)) != null) {
                    numValueOf = Integer.valueOf(commentReplyDetail6.a);
                } else {
                    numValueOf = null;
                }
                List<CommentReplyDetail> list2 = this.a;
                if (list2 != null && (commentReplyDetail5 = list2.get(i2)) != null) {
                    numValueOf2 = Integer.valueOf(commentReplyDetail5.a);
                } else {
                    numValueOf2 = null;
                }
                if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    return false;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 4 || numValueOf.intValue() == 3 || numValueOf.intValue() == 5) {
                        return true;
                    }
                    if (numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 0) {
                        List<CommentReplyDetail> list3 = this.a;
                        long j2 = 0;
                        if (list3 != null && (commentReplyDetail4 = list3.get(i2)) != null && (commentDetail2 = commentReplyDetail4.b) != null && (evaluationInfo2 = commentDetail2.h) != null) {
                            j = evaluationInfo2.a;
                        } else {
                            j = 0;
                        }
                        List<CommentReplyDetail> list4 = this.b;
                        if (list4 != null && (commentReplyDetail3 = list4.get(i3)) != null && (commentDetail = commentReplyDetail3.b) != null && (evaluationInfo = commentDetail.h) != null) {
                            j2 = evaluationInfo.a;
                        }
                        if (j == j2) {
                            return true;
                        }
                    }
                }
                List<CommentReplyDetail> list5 = this.a;
                if (list5 != null && (commentReplyDetail2 = list5.get(i2)) != null && (replyInfo2 = commentReplyDetail2.k) != null) {
                    str = replyInfo2.a;
                } else {
                    str = null;
                }
                List<CommentReplyDetail> list6 = this.b;
                if (list6 != null && (commentReplyDetail = list6.get(i3)) != null && (replyInfo = commentReplyDetail.k) != null) {
                    str2 = replyInfo.a;
                }
                if (!TextUtils.equals(str, str2)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:106:0x010e  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x0148  */
            /* JADX WARN: Removed duplicated region for block: B:126:0x014b  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x014f  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0090  */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean areContentsTheSame(int r10, int r11) {
                /*
                    Method dump skipped, instructions count: 340
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19688211tl.areContentsTheSame(int, int):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:153:0x0197  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object getChangePayload(int r12, int r13) {
                /*
                    Method dump skipped, instructions count: 417
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19688211tl.getChangePayload(int, int):java.lang.Object");
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        ArrayList<CommentReplyDetail> arrayList2 = this.c;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        ArrayList<CommentReplyDetail> arrayList3 = this.c;
        if (arrayList3 != null) {
            arrayList3.addAll(newList);
        }
    }

    public final void LLLLLILLIL(final int i) {
        final String str;
        CommentReplyDetail commentReplyDetail;
        ReplyInfo replyInfo;
        CommentReplyDetail commentReplyDetail2;
        ReplyInfo replyInfo2;
        ArrayList arrayList = new ArrayList();
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113573);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        arrayList.add(new C053O(strLJIIJ));
        ArrayList<CommentReplyDetail> arrayList2 = this.c;
        final String str2 = null;
        if (arrayList2 != null && (commentReplyDetail2 = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i)) != null && (replyInfo2 = commentReplyDetail2.k) != null) {
            str = replyInfo2.a;
        } else {
            str = null;
        }
        ArrayList<CommentReplyDetail> arrayList3 = this.c;
        if (arrayList3 != null && (commentReplyDetail = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList3, i)) != null && (replyInfo = commentReplyDetail.k) != null) {
            str2 = replyInfo.b;
        }
        if (str != null) {
            ActionSheetBuilder actionSheetBuilder = new ActionSheetBuilder();
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            actionSheetBuilder.LIZ = context;
            actionSheetBuilder.LIZLLL = arrayList;
            actionSheetBuilder.LJ = new Function2<Dialog, View, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter$optionsClick$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Dialog dialog, View view) {
                    Dialog dialog2 = dialog;
                    View view2 = view;
                    Intrinsics.checkNotNullParameter(dialog2, "dialog");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                    String str3 = str;
                    str3.toString();
                    GamecpTracker.LJIJJLI(dialog2, view2, "comment_reply_delete", MapsKt__MapsKt.mapOf(TuplesKt.to("evaluation_id", String.valueOf(str2)), TuplesKt.to("reply_id", str3)), MapsKt__MapsKt.emptyMap(), true, false);
                    return Unit.INSTANCE;
                }
            };
            actionSheetBuilder.LIZIZ = new C053M() { // from class: X.053H
                @Override // X.C053M
                public final void LIZ(final Dialog actionSheet, View view, C053O item) {
                    Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(item, "item");
                    CommentReplyListAdapter commentReplyListAdapter = this.LIZ;
                    String strValueOf = String.valueOf(str2);
                    String str3 = str;
                    str3.toString();
                    commentReplyListAdapter.getClass();
                    CommentReplyListAdapter.LLLLLLLZIL(view, "delete", strValueOf, str3);
                    final CommentDeleteConfirmDialog commentDeleteConfirmDialog = new CommentDeleteConfirmDialog(this.LIZ.a, "reply_report_delete", "comment_reply_delete_confirm");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentDeleteConfirmDialog.getLeftButton(), new ACListenerS2S2300000_2(this.LIZ, str2, str, commentDeleteConfirmDialog, actionSheet, 0));
                    Button rightButton = commentDeleteConfirmDialog.getRightButton();
                    final CommentReplyListAdapter commentReplyListAdapter2 = this.LIZ;
                    final String str4 = str2;
                    final String str5 = str;
                    final int i2 = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightButton, new View.OnClickListener() { // from class: X.050J
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, C050J.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(C050J c050j, View view2) {
                            String simpleName;
                            commentDeleteConfirmDialog.dismiss();
                            CommentReplyListAdapter commentReplyListAdapter3 = commentReplyListAdapter2;
                            Intrinsics.checkNotNull(view2);
                            String str6 = str4;
                            String str7 = str5;
                            commentReplyListAdapter3.getClass();
                            CommentReplyListAdapter.LLLLLLZ(view2, str6, str7);
                            CommentReplyListAdapter commentReplyListAdapter4 = commentReplyListAdapter2;
                            String str8 = str5;
                            int i3 = i2;
                            GamePromoteCommentViewModel gamePromoteCommentViewModel = commentReplyListAdapter4.d;
                            if (gamePromoteCommentViewModel != null) {
                                gamePromoteCommentViewModel.al1(str8, new ALambdaS40S1101000_39(commentReplyListAdapter4, str8, i3, 0));
                            }
                            actionSheet.dismiss();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c050j.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.CommentReplyListAdapter$optionsClick$1$2$onItemSelected$2", "com_bytedance_android_gamecp_business_comment_adapter_CommentReplyListAdapter$optionsClick$1$2$onItemSelected$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commentDeleteConfirmDialog);
                }
            };
            actionSheetBuilder.LIZJ = new C053P() { // from class: X.053S
                @Override // X.C053P
                public final void LIZ(View view, boolean z) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (z) {
                        CommentReplyListAdapter commentReplyListAdapter = this.LIZ;
                        String strValueOf = String.valueOf(str2);
                        String str3 = str;
                        str3.toString();
                        commentReplyListAdapter.getClass();
                        CommentReplyListAdapter.LLLLLLLZIL(view, "cancel", strValueOf, str3);
                    }
                }
            };
            actionSheetBuilder.LIZ().LIZ();
        }
    }

    public final CommentReplyDetail LLLLIL(int i) {
        ArrayList<CommentReplyDetail> arrayList;
        CommentReplyDetail commentReplyDetail;
        long j;
        long j2;
        long j3;
        String str;
        long j4;
        long j5;
        Boolean bool;
        double d;
        long j6;
        String str2;
        if (i >= 0 && (arrayList = this.c) != null && i < arrayList.size()) {
            ArrayList<CommentReplyDetail> arrayList2 = this.c;
            if (arrayList2 != null && (commentReplyDetail = arrayList2.get(i)) != null) {
                CommentReplyDetail commentReplyDetail2 = new CommentReplyDetail();
                commentReplyDetail2.a = commentReplyDetail.a;
                commentReplyDetail2.f = commentReplyDetail.f;
                commentReplyDetail2.e = commentReplyDetail.e;
                commentReplyDetail2.d = commentReplyDetail.d;
                commentReplyDetail2.c = commentReplyDetail.c;
                commentReplyDetail2.h = commentReplyDetail.h;
                commentReplyDetail2.g = commentReplyDetail.g;
                commentReplyDetail2.j = commentReplyDetail.j;
                commentReplyDetail2.i = commentReplyDetail.i;
                CommentDetail commentDetail = commentReplyDetail.b;
                if (commentDetail != null) {
                    CommentDetail commentDetail2 = new CommentDetail();
                    EvaluationInfo evaluationInfo = new EvaluationInfo();
                    commentDetail2.h = evaluationInfo;
                    commentDetail2.b = commentDetail.b;
                    commentDetail2.c = commentDetail.c;
                    commentDetail2.a = commentDetail.a;
                    EvaluationInfo evaluationInfo2 = commentDetail.h;
                    long j7 = 0;
                    if (evaluationInfo2 != null) {
                        j = evaluationInfo2.i;
                    } else {
                        j = 0;
                    }
                    evaluationInfo.i = j;
                    EvaluationInfo evaluationInfo3 = commentDetail.h;
                    if (evaluationInfo3 != null) {
                        j2 = evaluationInfo3.j;
                    } else {
                        j2 = 0;
                    }
                    evaluationInfo.j = j2;
                    EvaluationInfo evaluationInfo4 = commentDetail.h;
                    if (evaluationInfo4 != null) {
                        j3 = evaluationInfo4.k;
                    } else {
                        j3 = 0;
                    }
                    evaluationInfo.k = j3;
                    EvaluationInfo evaluationInfo5 = commentDetail.h;
                    String str3 = "";
                    if (evaluationInfo5 == null || (str = evaluationInfo5.f) == null) {
                        str = "";
                    }
                    evaluationInfo.f = str;
                    EvaluationInfo evaluationInfo6 = commentDetail.h;
                    if (evaluationInfo6 != null) {
                        j4 = evaluationInfo6.a;
                    } else {
                        j4 = 0;
                    }
                    evaluationInfo.a = j4;
                    EvaluationInfo evaluationInfo7 = commentDetail.h;
                    if (evaluationInfo7 != null) {
                        j5 = evaluationInfo7.d;
                    } else {
                        j5 = 0;
                    }
                    evaluationInfo.d = j5;
                    EvaluationInfo evaluationInfo8 = commentDetail.h;
                    if (evaluationInfo8 != null && (str2 = evaluationInfo8.c) != null) {
                        str3 = str2;
                    }
                    evaluationInfo.c = str3;
                    EvaluationInfo evaluationInfo9 = commentDetail.h;
                    if (evaluationInfo9 != null) {
                        bool = evaluationInfo9.o;
                    } else {
                        bool = null;
                    }
                    evaluationInfo.o = bool;
                    EvaluationInfo evaluationInfo10 = commentDetail.h;
                    if (evaluationInfo10 != null) {
                        d = evaluationInfo10.e;
                    } else {
                        d = 0.0d;
                    }
                    evaluationInfo.e = d;
                    EvaluationInfo evaluationInfo11 = commentDetail.h;
                    if (evaluationInfo11 != null) {
                        j6 = evaluationInfo11.h;
                    } else {
                        j6 = 0;
                    }
                    evaluationInfo.h = j6;
                    commentDetail2.LIZIZ(commentDetail.LIZ());
                    commentReplyDetail2.b = commentDetail2;
                    EvaluationInfo evaluationInfo12 = commentDetail2.h;
                    if (evaluationInfo12 != null) {
                        EvaluationInfo evaluationInfo13 = commentDetail.h;
                        if (evaluationInfo13 != null) {
                            j7 = evaluationInfo13.k;
                        }
                        evaluationInfo12.k = j7;
                    }
                }
                ReplyInfo replyInfo = commentReplyDetail.k;
                if (replyInfo != null) {
                    ReplyInfo replyInfo2 = new ReplyInfo();
                    replyInfo2.a = replyInfo.a;
                    replyInfo2.b = replyInfo.b;
                    replyInfo2.c = replyInfo.c;
                    replyInfo2.d = replyInfo.d;
                    replyInfo2.e = replyInfo.e;
                    replyInfo2.f = replyInfo.f;
                    replyInfo2.g = replyInfo.g;
                    replyInfo2.h = replyInfo.h;
                    replyInfo2.i = replyInfo.i;
                    replyInfo2.j = replyInfo.j;
                    replyInfo2.k = replyInfo.k;
                    replyInfo2.l = replyInfo.l;
                    replyInfo2.f5387m = replyInfo.f5387m;
                    replyInfo2.p = replyInfo.p;
                    commentReplyDetail2.k = replyInfo2;
                    replyInfo2.f5387m = replyInfo.f5387m;
                }
                return commentReplyDetail2;
            }
            return new CommentReplyDetail();
        }
        return new CommentReplyDetail();
    }

    public static void LLLLLLJ(TextView textView, String str) {
        if (str != null) {
            String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
            if (string.length() == 0) {
                textView.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119842));
            } else {
                textView.setText(string);
            }
        }
    }

    public static void LLLLLL(C19688811tr c19688811tr, boolean z) {
        c19688811tr.h2(true);
        c19688811tr.c.LIZIZ();
        UtilityKotlinExtentionsKt.LJIIIIZZ(c19688811tr.c);
        if (z) {
            c19688811tr.a.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119824));
            c19688811tr.b.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f082219));
        } else {
            c19688811tr.a.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119825));
            c19688811tr.b.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f08221a));
        }
    }

    public final void LLLLLLL(C19688111tk c19688111tk, boolean z) {
        int size;
        c19688111tk.a.LIZ();
        if (z) {
            c19688111tk.a.LIZJ();
            return;
        }
        ArrayList<CommentReplyDetail> arrayList = this.c;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (3 <= size && size < 14) {
            c19688111tk.a.LIZ();
            return;
        }
        ArrayList<CommentReplyDetail> arrayList2 = this.c;
        if (arrayList2 != null && arrayList2.size() >= 3) {
            c19688111tk.a.setMessage(C826900WPd.LJIIJ(R.string.__res_0x7f119827));
        } else {
            c19688111tk.a.setMessage(C826900WPd.LJIIJ(R.string.__res_0x7f119828));
        }
        c19688111tk.a.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0165 A[PHI: r8
      0x0165: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:113:0x0163, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0199 A[PHI: r3 r11 r12
      0x0199: PHI (r3v2 com.bytedance.android.gamecp.business.comment.data.ReplyInfo) = 
      (r3v1 com.bytedance.android.gamecp.business.comment.data.ReplyInfo)
      (r3v5 com.bytedance.android.gamecp.business.comment.data.ReplyInfo)
     binds: [B:127:0x0195, B:63:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r11v1 boolean) = (r11v0 boolean), (r11v5 boolean) binds: [B:127:0x0195, B:63:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r12v2 int) = (r12v1 int), (r12v6 int) binds: [B:127:0x0195, B:63:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f A[PHI: r1 r5 r22
      0x008f: PHI (r1v31 int) = (r1v29 int), (r1v32 int) binds: [B:46:0x00a8, B:37:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r5v8 boolean) = (r5v6 boolean), (r5v9 boolean) binds: [B:46:0x00a8, B:37:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r22v8 java.lang.String) = (r22v0 java.lang.String), (r22v9 java.lang.String) binds: [B:46:0x00a8, B:37:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100 A[PHI: r8
      0x0100: PHI (r8v7 java.lang.String) = (r8v5 java.lang.String), (r8v8 java.lang.String) binds: [B:83:0x00fe, B:81:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLJI(int r28, java.lang.Boolean r29) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter.LLLLJI(int, java.lang.Boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return LLLLL(parent);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1364, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            return new C19688111tk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d142e, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                        C19688811tr c19688811tr = new C19688811tr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688811tr.itemView, new ACListenerS29S0200000_16(this, c19688811tr, 1));
                        return c19688811tr;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1460, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                    C1358605Dh c1358605Dh = new C1358605Dh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    UtilityKotlinExtentionsKt.LJIIIIZZ(c1358605Dh.b);
                    return c1358605Dh;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d142c, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                C19688511to c19688511to = new C19688511to(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688511to.itemView, new ACListenerS16S0200000_2(this, c19688511to, 20));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688511to.j, new ACListenerS16S0200000_2(this, c19688511to, 21));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19688511to.i, new ACListenerS29S0200000_16(this, c19688511to, 0));
                return c19688511to;
            }
            return LLLLL(parent);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13be, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
        GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder = new GamePromoteCommentDetailViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        ViewGroup.LayoutParams layoutParams = gamePromoteCommentDetailViewHolder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams2.bottomMargin = C826900WPd.LIZIZ(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gamePromoteCommentDetailViewHolder.itemView, marginLayoutParams2);
        gamePromoteCommentDetailViewHolder.itemView.setPadding(C826900WPd.LIZIZ(16.0f), C826900WPd.LIZIZ(12.0f), C826900WPd.LIZIZ(16.0f), 0);
        UtilityKotlinExtentionsKt.LJIIIIZZ(gamePromoteCommentDetailViewHolder.q);
        UtilityKotlinExtentionsKt.LJIIIIZZ(gamePromoteCommentDetailViewHolder.x);
        if (this.g && C407130Fr2.LIZ.getValue().booleanValue()) {
            ConstraintLayout constraintLayout = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout != null) {
                UtilityKotlinExtentionsKt.LJIIJ(constraintLayout);
            }
            ConstraintLayout constraintLayout2 = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new ACListenerS51S0200000_39(this, gamePromoteCommentDetailViewHolder, 0));
            }
        } else {
            ConstraintLayout constraintLayout3 = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout3 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(constraintLayout3);
            }
        }
        UtilityKotlinExtentionsKt.LJIIJ(gamePromoteCommentDetailViewHolder.w);
        ViewGroup.LayoutParams layoutParams2 = gamePromoteCommentDetailViewHolder.n.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.rightMargin = C826900WPd.LIZIZ(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gamePromoteCommentDetailViewHolder.n, marginLayoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gamePromoteCommentDetailViewHolder.n, new ACListenerS16S0200000_2(this, gamePromoteCommentDetailViewHolder, 22));
        gamePromoteCommentDetailViewHolder.H = true;
        gamePromoteCommentDetailViewHolder.I = false;
        gamePromoteCommentDetailViewHolder.f5378J = false;
        return gamePromoteCommentDetailViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017f  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, final int r13) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public static void LLLLLLLLL(Long l, TextView textView, boolean z) {
        if (l != null && ((int) l.longValue()) > 0) {
            textView.setVisibility(0);
            textView.setText(StringsKt__StringsKt.trim((CharSequence) C19781112Kw.LIZ(l, true)).toString());
        } else if (z) {
            textView.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11983e));
        } else {
            textView.setVisibility(8);
        }
    }

    public static void LLLLLLLLLL(long j, ImageView imageView, TextView textView) {
        if ((j & 1) == 1) {
            textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cbb));
            imageView.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f08222c));
        } else {
            textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            imageView.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f08222b));
        }
    }

    public static void LLLLLLZ(View view, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZ.LJIIL(view, GPTrackAction.CLICK, MapsKt__MapsKt.mapOf(TuplesKt.to("evaluation_id", str), TuplesKt.to("reply_id", str2)), new HashMap(), false, 0.0f);
    }

    public final void LLLLLIL(ConstraintLayout constraintLayout, final int i, String str) {
        ReplyInfo replyInfo;
        String str2;
        String str3;
        CommentReplyDetail commentReplyDetail;
        ArrayList<CommentReplyDetail> arrayList = this.c;
        if (arrayList != null && (commentReplyDetail = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null) {
            replyInfo = commentReplyDetail.k;
        } else {
            replyInfo = null;
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        Pair[] pairArr = new Pair[3];
        String str4 = "";
        if (replyInfo == null || (str2 = replyInfo.b) == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("comment_id", str2);
        if (replyInfo != null && (str3 = replyInfo.a) != null) {
            str4 = str3;
        }
        pairArr[1] = TuplesKt.to("reply_id", str4);
        pairArr[2] = TuplesKt.to("reply_level", str);
        GamecpTracker.LJIIZILJ(constraintLayout, "comment_reply_like", MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.11tq
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 4;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getClickTempExtraAttrs() {
                int size;
                String str5;
                CommentReplyDetail commentReplyDetail2;
                ReplyInfo replyInfo2;
                HashMap map = new HashMap();
                ArrayList<CommentReplyDetail> arrayList2 = this.LIZ.c;
                if (arrayList2 != null) {
                    size = arrayList2.size();
                } else {
                    size = 0;
                }
                int i2 = i;
                if (size <= i2) {
                    return map;
                }
                ArrayList<CommentReplyDetail> arrayList3 = this.LIZ.c;
                if (arrayList3 != null && (commentReplyDetail2 = arrayList3.get(i2)) != null && (replyInfo2 = commentReplyDetail2.k) != null && (replyInfo2.f5387m & 1) == 1) {
                    str5 = "unlike";
                } else {
                    str5 = "like";
                }
                map.put("action", str5);
                return map;
            }
        }, false, 48);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        BaseBundle baseBundle;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Bundle) && (baseBundle = (BaseBundle) obj) != null) {
            for (String str : baseBundle.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                switch (str2.hashCode()) {
                    case -1389498438:
                        if (!str2.equals("comment_has_more") || !(holder instanceof C19688111tk)) {
                            break;
                        } else {
                            LLLLLLL((C19688111tk) holder, baseBundle.getBoolean("comment_has_more"));
                            break;
                        }
                        break;
                    case -905513795:
                        if (!str2.equals("comment_title_total") || !(holder instanceof C1358605Dh)) {
                            break;
                        } else {
                            ((C1358605Dh) holder).a.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f11984b, Long.valueOf(baseBundle.getLong("comment_title_total"))));
                            break;
                        }
                    case -520917099:
                        if (str2.equals("comment_dislike_count")) {
                            long j = baseBundle.getLong("comment_dislike_count");
                            if (!(holder instanceof GamePromoteCommentDetailViewHolder) || (textView2 = ((GamePromoteCommentDetailViewHolder) holder).f) == null) {
                                break;
                            } else {
                                Long lValueOf = Long.valueOf(j);
                                if (lValueOf != null && ((int) lValueOf.longValue()) > 0) {
                                    textView2.setText(StringsKt__StringsKt.trim((CharSequence) C19781112Kw.LIZ(lValueOf, true)).toString());
                                    break;
                                } else {
                                    textView2.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11982c));
                                    break;
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case -480030919:
                        if (!str2.equals("comment_child_loading") || !(holder instanceof C19688811tr)) {
                            break;
                        } else {
                            C19688811tr c19688811tr = (C19688811tr) holder;
                            if (baseBundle.getBoolean("comment_child_loading")) {
                                UtilityKotlinExtentionsKt.LJIIJ(c19688811tr.c);
                                c19688811tr.c.LIZ();
                                c19688811tr.h2(false);
                                break;
                            } else {
                                c19688811tr.h2(true);
                                c19688811tr.c.LIZIZ();
                                UtilityKotlinExtentionsKt.LJIIIIZZ(c19688811tr.c);
                                break;
                            }
                        }
                        break;
                    case -100242502:
                        if (str2.equals("comment_like_status")) {
                            long j2 = baseBundle.getLong("comment_like_status");
                            if (holder instanceof C19688511to) {
                                C19688511to c19688511to = (C19688511to) holder;
                                LLLLLLLLLL(j2, c19688511to.h, c19688511to.g);
                                break;
                            } else if (holder instanceof GamePromoteCommentDetailViewHolder) {
                                GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder = (GamePromoteCommentDetailViewHolder) holder;
                                LLLLLLLLLL(j2, gamePromoteCommentDetailViewHolder.i, gamePromoteCommentDetailViewHolder.e);
                                ImageView imageView = gamePromoteCommentDetailViewHolder.j;
                                if (imageView != null && (textView = gamePromoteCommentDetailViewHolder.f) != null) {
                                    if ((j2 & 2) == 2) {
                                        textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cbb));
                                        imageView.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f08222a));
                                        break;
                                    } else {
                                        textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
                                        imageView.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f082229));
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else if (holder instanceof C19688611tp) {
                                C19688611tp c19688611tp = (C19688611tp) holder;
                                LLLLLLLLLL(j2, c19688611tp.f, c19688611tp.e);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 593314685:
                        if (!str2.equals("comment_child_has_more") || !(holder instanceof C19688811tr)) {
                            break;
                        } else {
                            LLLLLL((C19688811tr) holder, baseBundle.getBoolean("comment_child_has_more"));
                            break;
                        }
                        break;
                    case 1921522759:
                        if (str2.equals("comment_like_count")) {
                            long j3 = baseBundle.getLong("comment_like_count");
                            if (holder instanceof C19688511to) {
                                LLLLLLLLL(Long.valueOf(j3), ((C19688511to) holder).g, false);
                                break;
                            } else if (holder instanceof GamePromoteCommentDetailViewHolder) {
                                LLLLLLLLL(Long.valueOf(j3), ((GamePromoteCommentDetailViewHolder) holder).e, true);
                                break;
                            } else if (holder instanceof C19688611tp) {
                                LLLLLLLLL(Long.valueOf(j3), ((C19688611tp) holder).e, false);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public static void LLLLLJLJLL(UserAvatarImageView userAvatarImageView, Context context, ImageModel imageModel, ReplyInfo replyInfo) {
        String idStr;
        String str;
        String str2;
        C19604711gI c19604711gI;
        User user;
        String str3 = null;
        if (replyInfo != null && (user = replyInfo.e) != null) {
            idStr = user.getIdStr();
        } else {
            idStr = null;
        }
        userAvatarImageView.getClass();
        C1618880s7X.LIZIZ(userAvatarImageView, imageModel);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(userAvatarImageView, new ACListenerS15S1200000_39(userAvatarImageView, context, idStr, 0));
        C19689011tt c19689011tt = new C19689011tt();
        c19689011tt.LIZ = "reply";
        String strLJFF = "";
        if (replyInfo == null || (str = replyInfo.b) == null) {
            str = "";
        }
        c19689011tt.LIZIZ = str;
        if (replyInfo == null || (str2 = replyInfo.c) == null) {
            str2 = "";
        }
        c19689011tt.LIZLLL = str2;
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(C19712811xj.class);
        if ((c0iqfLJIIIIZZ instanceof C19604711gI) && (c19604711gI = (C19604711gI) c0iqfLJIIIIZZ) != null) {
            strLJFF = c19604711gI.LJFF();
        }
        Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
        c19689011tt.LJ = strLJFF;
        if (Intrinsics.areEqual("reply", "reply")) {
            if (replyInfo != null) {
                str3 = replyInfo.a;
            }
            c19689011tt.LIZJ = str3;
        }
        userAvatarImageView.setTrackData(c19689011tt);
    }

    public static void LLLLLLLZIL(View view, String str, String str2, String str3) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIIZILJ(view, "comment_reply_delete", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11tw
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 0;
            }
        }, false, 48);
        GamecpTracker.LIZ.LJIIL(view, GPTrackAction.CLICK, MapsKt__MapsKt.mapOf(TuplesKt.to("button", str), TuplesKt.to("evaluation_id", str2), TuplesKt.to("reply_id", str3)), new HashMap(), false, 0.0f);
    }
}
