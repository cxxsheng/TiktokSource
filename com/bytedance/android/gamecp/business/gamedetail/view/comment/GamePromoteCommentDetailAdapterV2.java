package com.bytedance.android.gamecp.business.gamedetail.view.comment;

import X.AnonymousClass1208;
import X.C0O3J;
import X.C1358605Dh;
import X.C1618880s7X;
import X.C1627510sLS;
import X.C183P;
import X.C19615711i4;
import X.C19616211i9;
import X.C19617511iM;
import X.C19679011sH;
import X.C19687411td;
import X.C19688011tj;
import X.C19688111tk;
import X.C19688911ts;
import X.C19697811vJ;
import X.C19781112Kw;
import X.C2512709mE;
import X.C2541509qs;
import X.C2543109r8;
import X.C2546809rj;
import X.C407130Fr2;
import X.C783140Uh3;
import X.C783150Uh4;
import X.C784500UjF;
import X.C826900WPd;
import X.C918470Ztq;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702506eq;
import Y.ACListenerS12S0201000_20;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS51S0200000_39;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS76S0100000_39;
import Y.AConsumerS106S0100000_19;
import Y.ADListenerS720S0100000_39;
import Y.ATListenerS632S0100000_26;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.comment.CommentExpandableTextView;
import com.bytedance.android.gamecp.business.comment.CommentImageSummaryAdapter;
import com.bytedance.android.gamecp.business.comment.CommentReplyListDialog;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailBarViewHolder;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentGradeInfo;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.BaseGamePromoteDetailViewModel;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS1024S0100000_39;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS596S0200000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteCommentDetailAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int x = 0;
    public final Context a;
    public final boolean b;
    public final ArrayList<CommentDetail> c;
    public final Boolean d;
    public final String e;
    public final long f;
    public final Boolean g;
    public final Function2<String, String, Unit> h;
    public int i;
    public final String j;
    public Integer k;
    public final C19617511iM l;

    /* renamed from: m, reason: collision with root package name */
    public GamePromoteCommentViewModel f5481m;
    public CompositeDisposable n;
    public int o;
    public Function1<? super Boolean, Unit> p;
    public Function1<? super Boolean, Unit> q;
    public Function0<Unit> r;
    public Function5<? super Integer, ? super String, ? super Integer, ? super Integer, ? super String, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Integer, Unit> f5482t;
    public Function1<? super Integer, Unit> u;
    public Function1<? super String, Unit> v;
    public int w;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList<CommentDetail> arrayList = this.c;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final int LLLLLL() {
        ArrayList<CommentDetail> arrayList = this.c;
        if (arrayList == null) {
            return 0;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<CommentDetail> it = arrayList.iterator();
        while (it.hasNext()) {
            CommentDetail next = it.next();
            int i = next.a;
            if (i == 2 || i == 8) {
                arrayList2.add(next);
            }
        }
        return arrayList2.size();
    }

    public final ArrayList<CommentDetail> LLLLLILLIL() {
        long j;
        long j2;
        long j3;
        String str;
        long j4;
        long j5;
        long j6;
        double d;
        String str2;
        ArrayList<CommentDetail> arrayList = this.c;
        if (arrayList != null) {
            ArrayList<CommentDetail> arrayList2 = new ArrayList<>();
            Iterator<CommentDetail> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                CommentDetail next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                CommentDetail commentDetail = next;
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
                    j5 = evaluationInfo7.l;
                } else {
                    j5 = 0;
                }
                evaluationInfo.l = j5;
                EvaluationInfo evaluationInfo8 = commentDetail.h;
                if (evaluationInfo8 != null) {
                    j6 = evaluationInfo8.d;
                } else {
                    j6 = 0;
                }
                evaluationInfo.d = j6;
                EvaluationInfo evaluationInfo9 = commentDetail.h;
                if (evaluationInfo9 != null && (str2 = evaluationInfo9.c) != null) {
                    str3 = str2;
                }
                evaluationInfo.c = str3;
                EvaluationInfo evaluationInfo10 = commentDetail.h;
                if (evaluationInfo10 != null) {
                    d = evaluationInfo10.e;
                } else {
                    d = 0.0d;
                }
                evaluationInfo.e = d;
                EvaluationInfo evaluationInfo11 = commentDetail.h;
                if (evaluationInfo11 != null) {
                    j7 = evaluationInfo11.h;
                }
                evaluationInfo.h = j7;
                commentDetail2.LIZIZ(commentDetail.LIZ());
                commentDetail2.d = commentDetail.d;
                List<ReplyInfo> list = commentDetail.j;
                if (list != null) {
                    ArrayList arrayList3 = new ArrayList();
                    commentDetail2.j = arrayList3;
                    Intrinsics.checkNotNull(arrayList3);
                    arrayList3.addAll(list);
                }
                arrayList2.add(commentDetail2);
            }
            return arrayList2;
        }
        return null;
    }

    public static void LLLLLLJ(View view) {
        view.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = 0;
        marginLayoutParams.width = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }

    public final void LLLLLLLLLL(final List<? extends CommentDetail> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        final ArrayList<CommentDetail> arrayList = this.c;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, newList) { // from class: X.11ti
            public final List<? extends CommentDetail> a;
            public final List<? extends CommentDetail> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<? extends CommentDetail> list = this.b;
                if (list != null) {
                    return list.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<? extends CommentDetail> list = this.a;
                if (list != null) {
                    return list.size();
                }
                return 0;
            }

            public static String LIZ(CommentDetail commentDetail) {
                List<ReplyInfo> list;
                String str;
                if (commentDetail == null || (list = commentDetail.j) == null || list.size() <= 0 || (str = list.get(0).a) == null) {
                    return "";
                }
                return str;
            }

            {
                this.a = arrayList;
                this.b = newList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                long j;
                CommentDetail commentDetail;
                EvaluationInfo evaluationInfo;
                CommentDetail commentDetail2;
                EvaluationInfo evaluationInfo2;
                CommentDetail commentDetail3;
                List<? extends CommentDetail> list = this.b;
                if (list != null && (commentDetail3 = list.get(i2)) != null && commentDetail3.a == 1) {
                    return false;
                }
                List<? extends CommentDetail> list2 = this.a;
                long j2 = 0;
                if (list2 != null && (commentDetail2 = list2.get(i)) != null && (evaluationInfo2 = commentDetail2.h) != null) {
                    j = evaluationInfo2.a;
                } else {
                    j = 0;
                }
                List<? extends CommentDetail> list3 = this.b;
                if (list3 != null && (commentDetail = list3.get(i2)) != null && (evaluationInfo = commentDetail.h) != null) {
                    j2 = evaluationInfo.a;
                }
                if (j == j2) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:153:0x01da  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x01e9  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x01fe  */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean areContentsTheSame(int r15, int r16) {
                /*
                    Method dump skipped, instructions count: 527
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19687911ti.areContentsTheSame(int, int):boolean");
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                CommentDetail commentDetail;
                CommentDetail commentDetail2;
                String nickName;
                String nickName2;
                String uri;
                String uri2;
                Long lValueOf;
                Long lValueOf2;
                String str;
                String str2;
                List<C2543109r8> list;
                List<C2543109r8> list2;
                Long lValueOf3;
                Long lValueOf4;
                Long lValueOf5;
                Long lValueOf6;
                Long lValueOf7;
                Long lValueOf8;
                Long lValueOf9;
                Long lValueOf10;
                Long lValueOf11;
                Long lValueOf12;
                EvaluationInfo evaluationInfo;
                EvaluationInfo evaluationInfo2;
                EvaluationInfo evaluationInfo3;
                long j;
                EvaluationInfo evaluationInfo4;
                EvaluationInfo evaluationInfo5;
                EvaluationInfo evaluationInfo6;
                Long lValueOf13;
                long j2;
                EvaluationInfo evaluationInfo7;
                EvaluationInfo evaluationInfo8;
                EvaluationInfo evaluationInfo9;
                EvaluationInfo evaluationInfo10;
                long j3;
                EvaluationInfo evaluationInfo11;
                EvaluationInfo evaluationInfo12;
                EvaluationInfo evaluationInfo13;
                long j4;
                EvaluationInfo evaluationInfo14;
                EvaluationInfo evaluationInfo15;
                EvaluationInfo evaluationInfo16;
                String str3;
                List<C2543109r8> list3;
                long jLongValue;
                long jLongValue2;
                EvaluationInfo evaluationInfo17;
                String str4;
                EvaluationInfo evaluationInfo18;
                EvaluationInfo evaluationInfo19;
                EvaluationInfo evaluationInfo20;
                long j5;
                EvaluationInfo evaluationInfo21;
                EvaluationInfo evaluationInfo22;
                EvaluationInfo evaluationInfo23;
                ImageModel avatarMedium;
                User userLIZ;
                User userLIZ2;
                ImageModel avatarMedium2;
                User userLIZ3;
                ImageModel avatarMedium3;
                String nickName3;
                User userLIZ4;
                User userLIZ5;
                User userLIZ6;
                List<? extends CommentDetail> list4 = this.a;
                if (list4 != null) {
                    commentDetail = list4.get(i);
                } else {
                    commentDetail = null;
                }
                List<? extends CommentDetail> list5 = this.b;
                if (list5 != null) {
                    commentDetail2 = list5.get(i2);
                } else {
                    commentDetail2 = null;
                }
                Bundle bundle = new Bundle();
                if (commentDetail != null && (userLIZ6 = commentDetail.LIZ()) != null) {
                    nickName = userLIZ6.getNickName();
                } else {
                    nickName = null;
                }
                if (commentDetail2 != null && (userLIZ5 = commentDetail2.LIZ()) != null) {
                    nickName2 = userLIZ5.getNickName();
                } else {
                    nickName2 = null;
                }
                if (!TextUtils.equals(nickName, nickName2)) {
                    if (commentDetail2 != null && (userLIZ4 = commentDetail2.LIZ()) != null) {
                        nickName3 = userLIZ4.getNickName();
                    } else {
                        nickName3 = null;
                    }
                    bundle.putString("user_nick_name", nickName3);
                }
                if (commentDetail != null && (userLIZ3 = commentDetail.LIZ()) != null && (avatarMedium3 = userLIZ3.getAvatarMedium()) != null) {
                    uri = avatarMedium3.getUri();
                } else {
                    uri = null;
                }
                if (commentDetail2 != null && (userLIZ2 = commentDetail2.LIZ()) != null && (avatarMedium2 = userLIZ2.getAvatarMedium()) != null) {
                    uri2 = avatarMedium2.getUri();
                } else {
                    uri2 = null;
                }
                if (!TextUtils.equals(uri, uri2)) {
                    if (commentDetail2 != null && (userLIZ = commentDetail2.LIZ()) != null) {
                        avatarMedium = userLIZ.getAvatarMedium();
                    } else {
                        avatarMedium = null;
                    }
                    bundle.putParcelable("user_avatar", avatarMedium);
                }
                if (commentDetail != null && (evaluationInfo23 = commentDetail.h) != null) {
                    lValueOf = Long.valueOf(evaluationInfo23.h);
                } else {
                    lValueOf = null;
                }
                if (commentDetail2 != null && (evaluationInfo22 = commentDetail2.h) != null) {
                    lValueOf2 = Long.valueOf(evaluationInfo22.h);
                } else {
                    lValueOf2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(lValueOf, lValueOf2);
                long j6 = 0;
                if (!zAreEqual) {
                    if (commentDetail2 != null && (evaluationInfo21 = commentDetail2.h) != null) {
                        j5 = evaluationInfo21.h;
                    } else {
                        j5 = 0;
                    }
                    bundle.putLong("comment_sub_time", j5);
                }
                if (commentDetail != null && (evaluationInfo20 = commentDetail.h) != null) {
                    str = evaluationInfo20.f;
                } else {
                    str = null;
                }
                if (commentDetail2 != null && (evaluationInfo19 = commentDetail2.h) != null) {
                    str2 = evaluationInfo19.f;
                } else {
                    str2 = null;
                }
                if (!TextUtils.equals(str, str2)) {
                    if (commentDetail2 != null && (evaluationInfo18 = commentDetail2.h) != null) {
                        str4 = evaluationInfo18.f;
                    } else {
                        str4 = null;
                    }
                    bundle.putString("comment_content", str4);
                }
                if (commentDetail != null) {
                    list = commentDetail.k;
                } else {
                    list = null;
                }
                if (commentDetail2 != null) {
                    list2 = commentDetail2.k;
                } else {
                    list2 = null;
                }
                if (!Intrinsics.areEqual(list, list2)) {
                    if (commentDetail2 != null && (evaluationInfo17 = commentDetail2.h) != null) {
                        str3 = evaluationInfo17.f;
                    } else {
                        str3 = null;
                    }
                    bundle.putString("comment_content", str3);
                    ArrayList arrayList2 = new ArrayList();
                    if (commentDetail2 != null && (list3 = commentDetail2.k) != null) {
                        for (C2543109r8 c2543109r8 : list3) {
                            Long l = c2543109r8.a;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList2.add(Long.valueOf(jLongValue));
                            Long l2 = c2543109r8.b;
                            if (l2 != null) {
                                jLongValue2 = l2.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            arrayList2.add(Long.valueOf(jLongValue2));
                        }
                    }
                    bundle.putLongArray("comment_content_highlight", CollectionsKt___CollectionsKt.toLongArray(arrayList2));
                }
                if (commentDetail != null && (evaluationInfo16 = commentDetail.h) != null) {
                    lValueOf3 = Long.valueOf(evaluationInfo16.i);
                } else {
                    lValueOf3 = null;
                }
                if (commentDetail2 != null && (evaluationInfo15 = commentDetail2.h) != null) {
                    lValueOf4 = Long.valueOf(evaluationInfo15.i);
                } else {
                    lValueOf4 = null;
                }
                if (!Intrinsics.areEqual(lValueOf3, lValueOf4)) {
                    if (commentDetail2 != null && (evaluationInfo14 = commentDetail2.h) != null) {
                        j4 = evaluationInfo14.i;
                    } else {
                        j4 = 0;
                    }
                    bundle.putLong("comment_like_count", j4);
                }
                String strLIZ = LIZ(commentDetail);
                String strLIZ2 = LIZ(commentDetail2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" getChange old = ");
                sb.append(strLIZ);
                sb.append("  new = ");
                sb.append(strLIZ2);
                GameCPLogger.LIZ("CommentDetailDiffCallback", StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(strLIZ, strLIZ2)) {
                    bundle.putBoolean("comment_reply_invisible", true);
                }
                if (commentDetail != null && (evaluationInfo13 = commentDetail.h) != null) {
                    lValueOf5 = Long.valueOf(evaluationInfo13.j);
                } else {
                    lValueOf5 = null;
                }
                if (commentDetail2 != null && (evaluationInfo12 = commentDetail2.h) != null) {
                    lValueOf6 = Long.valueOf(evaluationInfo12.j);
                } else {
                    lValueOf6 = null;
                }
                if (!Intrinsics.areEqual(lValueOf5, lValueOf6)) {
                    if (commentDetail2 != null && (evaluationInfo11 = commentDetail2.h) != null) {
                        j3 = evaluationInfo11.j;
                    } else {
                        j3 = 0;
                    }
                    bundle.putLong("comment_dislike_count", j3);
                }
                if (commentDetail != null && (evaluationInfo10 = commentDetail.h) != null) {
                    lValueOf7 = Long.valueOf(evaluationInfo10.l);
                } else {
                    lValueOf7 = null;
                }
                if (commentDetail2 != null && (evaluationInfo9 = commentDetail2.h) != null) {
                    lValueOf8 = Long.valueOf(evaluationInfo9.l);
                } else {
                    lValueOf8 = null;
                }
                if (!Intrinsics.areEqual(lValueOf7, lValueOf8)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" getChange commentCount = ");
                    if (commentDetail2 != null && (evaluationInfo8 = commentDetail2.h) != null) {
                        lValueOf13 = Long.valueOf(evaluationInfo8.l);
                    } else {
                        lValueOf13 = null;
                    }
                    sb2.append(lValueOf13);
                    GameCPLogger.LIZ("CommentDetailDiffCallback", StringBuilderCache.release(sb2));
                    if (commentDetail2 != null && (evaluationInfo7 = commentDetail2.h) != null) {
                        j2 = evaluationInfo7.l;
                    } else {
                        j2 = 0;
                    }
                    bundle.putLong("comment_reply_count", j2);
                }
                if (commentDetail != null && (evaluationInfo6 = commentDetail.h) != null) {
                    lValueOf9 = Long.valueOf(evaluationInfo6.i);
                } else {
                    lValueOf9 = null;
                }
                if (commentDetail2 != null && (evaluationInfo5 = commentDetail2.h) != null) {
                    lValueOf10 = Long.valueOf(evaluationInfo5.i);
                } else {
                    lValueOf10 = null;
                }
                if (!Intrinsics.areEqual(lValueOf9, lValueOf10)) {
                    if (commentDetail2 != null && (evaluationInfo4 = commentDetail2.h) != null) {
                        j = evaluationInfo4.i;
                    } else {
                        j = 0;
                    }
                    bundle.putLong("comment_like_count", j);
                }
                if (commentDetail != null && (evaluationInfo3 = commentDetail.h) != null) {
                    lValueOf11 = Long.valueOf(evaluationInfo3.k);
                } else {
                    lValueOf11 = null;
                }
                if (commentDetail2 != null && (evaluationInfo2 = commentDetail2.h) != null) {
                    lValueOf12 = Long.valueOf(evaluationInfo2.k);
                } else {
                    lValueOf12 = null;
                }
                if (!Intrinsics.areEqual(lValueOf11, lValueOf12)) {
                    if (commentDetail2 != null && (evaluationInfo = commentDetail2.h) != null) {
                        j6 = evaluationInfo.k;
                    }
                    bundle.putLong("comment_like_status", j6);
                }
                if (bundle.size() == 0) {
                    return null;
                }
                return bundle;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        LLLLLZIL(newList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        CommentDetail commentDetail;
        ArrayList<CommentDetail> arrayList = this.c;
        if (arrayList != null && (commentDetail = arrayList.get(i)) != null) {
            return commentDetail.a;
        }
        return 2;
    }

    /* loaded from: classes14.dex */
    public static final class GamePromoteCommentLabelViewHolderV2 extends RecyclerView.ViewHolder {
        public final FlowLayout a;
        public final List<C19697811vJ> b;
        public int c;
        public Function3<? super String, ? super String, ? super Long, Unit> d;
        public Function2<? super String, ? super Long, Unit> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GamePromoteCommentLabelViewHolderV2(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k7k);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (FlowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.b = new ArrayList();
            this.c = -1;
            this.d = (GamePromoteCommentDetailAdapterV2$GamePromoteCommentLabelViewHolderV2$labelSelectedListener$1) new Function3<String, String, Long, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2$GamePromoteCommentLabelViewHolderV2$labelSelectedListener$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Long l) {
                    l.longValue();
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    Intrinsics.checkNotNullParameter(str2, "<unused var>");
                    return Unit.INSTANCE;
                }
            };
            this.e = (GamePromoteCommentDetailAdapterV2$GamePromoteCommentLabelViewHolderV2$labelShowListener$1) new Function2<String, Long, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2$GamePromoteCommentLabelViewHolderV2$labelShowListener$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Long l) {
                    l.longValue();
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public final void LLLLLZIL(List<? extends CommentDetail> list) {
        CommentDetail commentDetail;
        CommentDetail commentDetail2;
        this.o = 0;
        ArrayList<CommentDetail> arrayList = this.c;
        if (arrayList != null && (commentDetail = (CommentDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0)) != null && commentDetail.a == 3 && (commentDetail2 = (CommentDetail) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && commentDetail2.a == 3) {
            ArrayList<CommentDetail> arrayList2 = this.c;
            if (arrayList2 != null) {
                CommentDetail commentDetail3 = arrayList2.get(0);
                Intrinsics.checkNotNullExpressionValue(commentDetail3, "get(...)");
                arrayList2.clear();
                arrayList2.add(commentDetail3);
                if (list.size() > 1) {
                    arrayList2.addAll(list.subList(1, list.size()));
                }
            }
        } else {
            ArrayList<CommentDetail> arrayList3 = this.c;
            if (arrayList3 != null) {
                arrayList3.clear();
            }
            ArrayList<CommentDetail> arrayList4 = this.c;
            if (arrayList4 != null) {
                arrayList4.addAll(list);
            }
        }
        ArrayList<CommentDetail> arrayList5 = this.c;
        if (arrayList5 != null) {
            Iterator<CommentDetail> it = arrayList5.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                CommentDetail next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (next.a != 2) {
                    this.o++;
                } else {
                    return;
                }
            }
        }
    }

    public final void LLLLLLL(long j) {
        CommentDetail commentDetail;
        boolean z;
        boolean z2;
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        boolean z3;
        EvaluationInfo evaluationInfo;
        ArrayList<CommentDetail> arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList<CommentDetail> arrayList3 = this.c;
        if (arrayList3 != null) {
            arrayList2.addAll(arrayList3);
        }
        ArrayList<CommentDetail> arrayList4 = new ArrayList<>();
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = this.f5481m;
        if (gamePromoteCommentViewModel2 != null && (arrayList = gamePromoteCommentViewModel2.o) != null) {
            arrayList4.addAll(arrayList);
        }
        LLLLLLLZIL(arrayList4, j);
        GamePromoteCommentViewModel gamePromoteCommentViewModel3 = this.f5481m;
        if (gamePromoteCommentViewModel3 != null) {
            gamePromoteCommentViewModel3.o = arrayList4;
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel4 = this.f5481m;
        if (gamePromoteCommentViewModel4 != null) {
            commentDetail = gamePromoteCommentViewModel4.n;
        } else {
            commentDetail = null;
        }
        if (commentDetail != null && (evaluationInfo = commentDetail.h) != null && j == evaluationInfo.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (gamePromoteCommentViewModel4 != null) {
                gamePromoteCommentViewModel4.n = null;
            }
            if (arrayList4.size() <= 0) {
                LLLLLLZ(7, arrayList2);
                LLLLLLZ(8, arrayList2);
            } else {
                CommentDetail commentDetail2 = arrayList4.get(0);
                Intrinsics.checkNotNullExpressionValue(commentDetail2, "get(...)");
                CommentDetail commentDetail3 = commentDetail2;
                GamePromoteCommentViewModel gamePromoteCommentViewModel5 = this.f5481m;
                if (gamePromoteCommentViewModel5 != null) {
                    gamePromoteCommentViewModel5.n = commentDetail3;
                }
                commentDetail3.a = 8;
                int iLLLLLJLJLL = LLLLLJLJLL(8, arrayList2);
                if (iLLLLLJLJLL >= 0) {
                    arrayList2.set(iLLLLLJLJLL, commentDetail3);
                    z3 = true;
                }
                z2 = !z3;
            }
            z3 = false;
            z2 = !z3;
        } else if (arrayList4.size() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LLLLLLLZIL(arrayList2, j);
        GamePromoteCommentViewModel gamePromoteCommentViewModel6 = this.f5481m;
        if (gamePromoteCommentViewModel6 != null && !gamePromoteCommentViewModel6.isCleared() && (gamePromoteCommentViewModel = this.f5481m) != null && (interfaceC1162204ZtEl1 = gamePromoteCommentViewModel.el1()) != null) {
            interfaceC1162204ZtEl1.setValue(Boolean.valueOf(z2));
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i = ((CommentDetail) next).a;
            if (i == 2 || i == 8) {
                if (next == null) {
                    arrayList2.clear();
                    CommentDetail commentDetail4 = new CommentDetail();
                    commentDetail4.a = 10;
                    commentDetail4.c = false;
                    arrayList2.add(commentDetail4);
                }
                LLLLLLLLLL(arrayList2);
            }
        }
        arrayList2.clear();
        CommentDetail commentDetail42 = new CommentDetail();
        commentDetail42.a = 10;
        commentDetail42.c = false;
        arrayList2.add(commentDetail42);
        LLLLLLLLLL(arrayList2);
    }

    public final GamePromoteCommentDetailViewHolder LLLLLJIL(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13be, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder = new GamePromoteCommentDetailViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        gamePromoteCommentDetailViewHolder.B = C826900WPd.LIZJ(R.color.__res_0x7f060cbb);
        gamePromoteCommentDetailViewHolder.C = C826900WPd.LIZJ(R.color.__res_0x7f060cbc);
        Drawable drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f08222c);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF, "getDrawable(...)");
        gamePromoteCommentDetailViewHolder.D = drawableLJFF;
        Drawable drawableLJFF2 = C826900WPd.LJFF(R.drawable.__res_0x7f08222b);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF2, "getDrawable(...)");
        gamePromoteCommentDetailViewHolder.E = drawableLJFF2;
        if (TextUtils.equals(this.e, "comment_page")) {
            gamePromoteCommentDetailViewHolder.y = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gamePromoteCommentDetailViewHolder.n, new ACListenerS51S0200000_39(this, gamePromoteCommentDetailViewHolder, 6));
        if (Intrinsics.areEqual(this.g, Boolean.TRUE) && C407130Fr2.LIZ.getValue().booleanValue()) {
            ConstraintLayout constraintLayout = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new ACListenerS16S0200000_2(this, gamePromoteCommentDetailViewHolder, 33));
            }
        } else {
            ConstraintLayout constraintLayout3 = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gamePromoteCommentDetailViewHolder.itemView, new ACListenerS16S0200000_2(this, gamePromoteCommentDetailViewHolder, 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gamePromoteCommentDetailViewHolder.q, new ACListenerS16S0200000_2(this, gamePromoteCommentDetailViewHolder, 35));
        gamePromoteCommentDetailViewHolder.d.setTextExpandedClickListenerListener(new ALambdaS527S0200000_2(this, gamePromoteCommentDetailViewHolder, 0));
        gamePromoteCommentDetailViewHolder.d.setOnExpandClickListener(new ALambdaS564S0200000_39(this, gamePromoteCommentDetailViewHolder, 32));
        final RecyclerView recyclerView = gamePromoteCommentDetailViewHolder.f5380t;
        final ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, gamePromoteCommentDetailViewHolder, 36);
        if (recyclerView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS632S0100000_26(new GestureDetector(recyclerView.getContext(), new GestureDetector.OnGestureListener() { // from class: X.0xaE
                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onDown(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onShowPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    aCListenerS16S0200000_2.onClick(recyclerView);
                    return false;
                }
            }), 0));
        }
        CommentImageSummaryAdapter commentImageSummaryAdapter = gamePromoteCommentDetailViewHolder.z;
        ALambdaS956S0100000_19 aLambdaS956S0100000_19 = new ALambdaS956S0100000_19(this, 0);
        commentImageSummaryAdapter.getClass();
        commentImageSummaryAdapter.f = aLambdaS956S0100000_19;
        gamePromoteCommentDetailViewHolder.I = true;
        gamePromoteCommentDetailViewHolder.q2(gamePromoteCommentDetailViewHolder.l, new ALambdaS564S0200000_39(this, gamePromoteCommentDetailViewHolder, 33));
        gamePromoteCommentDetailViewHolder.p2(new ALambdaS564S0200000_39(gamePromoteCommentDetailViewHolder, this, 31));
        if (this.w == getItemCount() - 1) {
            UtilityKotlinExtentionsKt.LJIIIZ(gamePromoteCommentDetailViewHolder.w);
            this.w = Integer.MIN_VALUE;
        }
        return gamePromoteCommentDetailViewHolder;
    }

    public static int LLLLLJLJLL(int i, ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((CommentDetail) arrayList.get(i2)).a == i) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public static void LLLLLLZ(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((CommentDetail) arrayList.get(i2)).a == i) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    public static void LLLLJI(int i, ArrayList arrayList) {
        long j;
        EvaluationInfo evaluationInfo = ((CommentDetail) arrayList.get(i)).h;
        if (evaluationInfo != null) {
            EvaluationInfo evaluationInfo2 = ((CommentDetail) arrayList.get(i)).h;
            if (evaluationInfo2 != null) {
                j = evaluationInfo2.j - 1;
            } else {
                j = 0;
            }
            evaluationInfo.j = j;
        }
        EvaluationInfo evaluationInfo3 = ((CommentDetail) arrayList.get(i)).h;
        if (evaluationInfo3 != null) {
            evaluationInfo3.k = 0L;
        }
    }

    public static void LLLLL(int i, ArrayList arrayList) {
        long j;
        EvaluationInfo evaluationInfo = ((CommentDetail) arrayList.get(i)).h;
        if (evaluationInfo != null) {
            EvaluationInfo evaluationInfo2 = ((CommentDetail) arrayList.get(i)).h;
            if (evaluationInfo2 != null) {
                j = evaluationInfo2.i - 1;
            } else {
                j = 0;
            }
            evaluationInfo.i = j;
        }
        EvaluationInfo evaluationInfo3 = ((CommentDetail) arrayList.get(i)).h;
        if (evaluationInfo3 != null) {
            evaluationInfo3.k = 0L;
        }
    }

    public static void LLLLLLLZIL(ArrayList arrayList, long j) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            EvaluationInfo evaluationInfo = ((CommentDetail) arrayList.get(i)).h;
            if (evaluationInfo != null && evaluationInfo.a == j) {
                arrayList.remove(i);
                return;
            }
        }
    }

    public final void LLLLIL(GamePromoteCommentViewModel gamePromoteCommentViewModel, CompositeDisposable compositeDisposable) {
        CompositeDisposable compositeDisposable2;
        GamePromoteCommentViewModel gamePromoteCommentViewModel2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        this.f5481m = gamePromoteCommentViewModel;
        this.n = compositeDisposable;
        if (Intrinsics.areEqual(this.e, "comment_page") && (compositeDisposable2 = this.n) != null && (gamePromoteCommentViewModel2 = this.f5481m) != null && (interfaceC1162204ZtBl1 = gamePromoteCommentViewModel2.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS923S0100000_39(this, 284), 0))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable2);
        }
    }

    public final void LLLLLLLLL(int i, Integer num) {
        ArrayList<CommentDetail> arrayListLLLLLILLIL;
        if (this.c != null && (arrayListLLLLLILLIL = LLLLLILLIL()) != null) {
            long j = 0;
            if (num != null) {
                if (num.intValue() == 1) {
                    EvaluationInfo evaluationInfo = arrayListLLLLLILLIL.get(i).h;
                    if (evaluationInfo != null && (evaluationInfo.k & 2) == 2) {
                        LLLLJI(i, arrayListLLLLLILLIL);
                    }
                    EvaluationInfo evaluationInfo2 = arrayListLLLLLILLIL.get(i).h;
                    if (evaluationInfo2 != null) {
                        EvaluationInfo evaluationInfo3 = arrayListLLLLLILLIL.get(i).h;
                        if (evaluationInfo3 != null) {
                            j = evaluationInfo3.i + 1;
                        }
                        evaluationInfo2.i = j;
                    }
                    EvaluationInfo evaluationInfo4 = arrayListLLLLLILLIL.get(i).h;
                    if (evaluationInfo4 != null) {
                        evaluationInfo4.k = 1L;
                    }
                } else if (num.intValue() == 2) {
                    LLLLL(i, arrayListLLLLLILLIL);
                } else if (num.intValue() == 3) {
                    EvaluationInfo evaluationInfo5 = arrayListLLLLLILLIL.get(i).h;
                    if (evaluationInfo5 != null && (evaluationInfo5.k & 1) == 1) {
                        LLLLL(i, arrayListLLLLLILLIL);
                    }
                    EvaluationInfo evaluationInfo6 = arrayListLLLLLILLIL.get(i).h;
                    if (evaluationInfo6 != null) {
                        EvaluationInfo evaluationInfo7 = arrayListLLLLLILLIL.get(i).h;
                        if (evaluationInfo7 != null) {
                            j = evaluationInfo7.j + 1;
                        }
                        evaluationInfo6.j = j;
                    }
                    EvaluationInfo evaluationInfo8 = arrayListLLLLLILLIL.get(i).h;
                    if (evaluationInfo8 != null) {
                        evaluationInfo8.k = 2L;
                    }
                } else if (num.intValue() == 4) {
                    LLLLJI(i, arrayListLLLLLILLIL);
                }
            }
            LLLLLLLLLL(arrayListLLLLLILLIL);
        }
    }

    public final void LLLLLZ(int i, View view) {
        int size;
        CommentDetail commentDetail;
        Long lValueOf;
        Long lValueOf2;
        EvaluationInfo evaluationInfo;
        EvaluationInfo evaluationInfo2;
        EvaluationInfo evaluationInfo3;
        ArrayList<CommentDetail> arrayList = this.c;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (size <= i) {
            return;
        }
        ArrayList<CommentDetail> arrayList2 = this.c;
        Long lValueOf3 = null;
        if (arrayList2 != null) {
            commentDetail = arrayList2.get(i);
        } else {
            commentDetail = null;
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GPTrackAction gPTrackAction = GPTrackAction.CLICK;
        Pair[] pairArr = new Pair[3];
        if (commentDetail != null && (evaluationInfo3 = commentDetail.h) != null) {
            lValueOf = Long.valueOf(evaluationInfo3.a);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("evaluation_id", String.valueOf(lValueOf));
        if (commentDetail != null && (evaluationInfo2 = commentDetail.h) != null) {
            lValueOf2 = Long.valueOf(evaluationInfo2.i);
        } else {
            lValueOf2 = null;
        }
        pairArr[1] = TuplesKt.to("like_count", String.valueOf(lValueOf2));
        if (commentDetail != null && (evaluationInfo = commentDetail.h) != null) {
            lValueOf3 = Long.valueOf(evaluationInfo.l);
        }
        pairArr[2] = TuplesKt.to("reply_count", String.valueOf(lValueOf3));
        GamecpTracker.LIZ.LJIIL(view, gPTrackAction, MapsKt__MapsKt.mapOf(pairArr), new HashMap(), false, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.w++;
        switch (i) {
            case 0:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1460, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                C1358605Dh c1358605Dh = new C1358605Dh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1358605Dh.b, new ACListenerS16S0200000_2(this, c1358605Dh, 32));
                return c1358605Dh;
            case 1:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1364, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                C19688111tk c19688111tk = new C19688111tk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                if (TextUtils.equals(this.e, "comment_page")) {
                    c19688111tk.a.setMessageTextColor(R.color.__res_0x7f060cd9);
                }
                return c19688111tk;
            case 2:
            default:
                return LLLLLJIL(parent);
            case 3:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13c1, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new C19688011tj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            case 4:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13ef, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                C783150Uh4 c783150Uh4 = new C783150Uh4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJIIZILJ(c783150Uh4.b, "see_more", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_location", "sign")), new TrackRegisterStrategy() { // from class: X.11tz
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 4;
                    }
                }, false, 48);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c783150Uh4.b, new ACListenerS57S0100000_20(this, 19));
                if (C19687411td.LIZ()) {
                    c783150Uh4.c.setTypeface(Typeface.DEFAULT_BOLD);
                }
                return c783150Uh4;
            case 5:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13ee, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
                C783140Uh3 c783140Uh3 = new C783140Uh3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
                GamecpTracker.LJIIZILJ(c783140Uh3.a, "see_more", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_location", "check_all")), new TrackRegisterStrategy() { // from class: X.11u0
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 4;
                    }
                }, false, 48);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c783140Uh3.a, new ACListenerS57S0100000_20(this, 20));
                return c783140Uh3;
            case 6:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13ed, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
                GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder = new GamePromoteCommentDetailBarViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.h);
                GamePromoteCommentViewModel gamePromoteCommentViewModel = this.f5481m;
                if (gamePromoteCommentViewModel != null && (interfaceC1162204ZtEl1 = gamePromoteCommentViewModel.el1()) != null && interfaceC1162204ZtEl1.getValue().booleanValue()) {
                    gamePromoteCommentDetailBarViewHolder.i2();
                } else {
                    gamePromoteCommentDetailBarViewHolder.h2();
                }
                String str = this.e;
                if (str == null) {
                    str = "";
                }
                gamePromoteCommentDetailBarViewHolder.g = str;
                gamePromoteCommentDetailBarViewHolder.j2(this.n);
                return gamePromoteCommentDetailBarViewHolder;
            case 7:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13d8, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "inflate(...)");
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7) { // from class: X.0Uh2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "itemView");
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id._2qt_res_0x7f0abab1), "findViewById(...)");
                    }
                };
            case 8:
                return LLLLLJIL(parent);
            case 9:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13c0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflate(...)");
                return new GamePromoteCommentLabelViewHolderV2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
            case 10:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13ba, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9, "inflate(...)");
                return new C784500UjF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9);
            case 11:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13bf, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, "inflate(...)");
                return new C19688911ts(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        String str;
        CommentDetail commentDetail;
        String str2;
        CommentDetail commentDetail2;
        ArrayList<CommentDetail> arrayList;
        CommentDetail commentDetail3;
        List<C2546809rj> list;
        long jLongValue;
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Double> interfaceC1162204ZtDl1;
        Observable<Double> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        String value;
        CommentDetail commentDetail4;
        boolean z;
        int i2;
        String strValueOf;
        String strLJIIJ;
        CompositeDisposable compositeDisposable;
        GamePromoteCommentViewModel gamePromoteCommentViewModel2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl13;
        Observable<Integer> observableOnValueChanged4;
        Disposable disposableSubscribe4;
        int i3;
        int iIntValue;
        CommentDetail commentDetail5;
        int i4;
        Long lValueOf;
        String str3;
        int size;
        Object obj;
        Long lValueOf2;
        Long lValueOf3;
        Double dValueOf;
        Long lValueOf4;
        Double dValueOf2;
        Long lValueOf5;
        String str4;
        Double dValueOf3;
        Long lValueOf6;
        List<ReplyInfo> list2;
        ReplyInfo replyInfo;
        String str5;
        EvaluationInfo evaluationInfo;
        EvaluationInfo evaluationInfo2;
        List<ReplyInfo> list3;
        ReplyInfo replyInfo2;
        EvaluationInfo evaluationInfo3;
        EvaluationInfo evaluationInfo4;
        Long lValueOf7;
        EvaluationInfo evaluationInfo5;
        EvaluationInfo evaluationInfo6;
        Long lValueOf8;
        EvaluationInfo evaluationInfo7;
        EvaluationInfo evaluationInfo8;
        EvaluationInfo evaluationInfo9;
        EvaluationInfo evaluationInfo10;
        EvaluationInfo evaluationInfo11;
        EvaluationInfo evaluationInfo12;
        List<ImageModelLive> list4;
        C2512709mE c2512709mE;
        EvaluationInfo evaluationInfo13;
        Long l;
        CommentDetail commentDetail6;
        CommentDetail commentDetail7;
        CommentDetail commentDetail8;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i5 = 0;
        if (holder instanceof C1358605Dh) {
            GamePromoteCommentViewModel gamePromoteCommentViewModel3 = this.f5481m;
            if (gamePromoteCommentViewModel3 != null && !gamePromoteCommentViewModel3.f && Intrinsics.areEqual(this.e, "comment_page") && holder.getAdapterPosition() == 0) {
                holder.itemView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082282));
            } else {
                holder.itemView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082281));
            }
            ((C1358605Dh) holder).h2(this.i);
            return;
        }
        if (holder instanceof C19688111tk) {
            C19688111tk c19688111tk = (C19688111tk) holder;
            c19688111tk.a.LIZ();
            ArrayList<CommentDetail> arrayList2 = this.c;
            if (arrayList2 != null && (commentDetail8 = arrayList2.get(i)) != null && commentDetail8.c) {
                c19688111tk.a.LIZJ();
                return;
            } else {
                c19688111tk.a.LIZIZ();
                return;
            }
        }
        if (holder instanceof C783150Uh4) {
            C783150Uh4 c783150Uh4 = (C783150Uh4) holder;
            TextView textView = c783150Uh4.a;
            ArrayList<CommentDetail> arrayList3 = this.c;
            if (arrayList3 != null && (commentDetail7 = arrayList3.get(i)) != null) {
                l = commentDetail7.b;
            } else {
                l = null;
            }
            textView.setText(C19781112Kw.LIZ(l, false));
            View view = c783150Uh4.b;
            ArrayList<CommentDetail> arrayList4 = this.c;
            if (arrayList4 != null && (commentDetail6 = arrayList4.get(i)) != null && !commentDetail6.c) {
                i5 = 8;
            }
            view.setVisibility(i5);
            return;
        }
        String str6 = "";
        if (holder instanceof GamePromoteCommentDetailViewHolder) {
            GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder = (GamePromoteCommentDetailViewHolder) holder;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gamePromoteCommentDetailViewHolder.x, new ACListenerS16S0200000_2(this, holder, 31));
            ArrayList<CommentDetail> arrayList5 = this.c;
            if (arrayList5 != null) {
                commentDetail5 = arrayList5.get(i);
            } else {
                commentDetail5 = null;
            }
            gamePromoteCommentDetailViewHolder.h2(commentDetail5);
            Integer num = this.k;
            if (num != null && i == num.intValue() - 1) {
                gamePromoteCommentDetailViewHolder.w.setVisibility(8);
            }
            int i6 = i - this.o;
            Integer num2 = this.k;
            if (num2 != null && i > num2.intValue()) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            int i7 = i6 - i4;
            Pair[] pairArr = new Pair[8];
            if (commentDetail5 != null && (evaluationInfo13 = commentDetail5.h) != null) {
                lValueOf = Long.valueOf(evaluationInfo13.a);
            } else {
                lValueOf = null;
            }
            pairArr[0] = TuplesKt.to("comment_id", String.valueOf(lValueOf));
            if (commentDetail5 == null || (c2512709mE = commentDetail5.i) == null || (str3 = c2512709mE.a) == null) {
                str3 = "";
            }
            pairArr[1] = TuplesKt.to(MiPushMessage.KEY_TITLE, str3);
            if (commentDetail5 != null && (evaluationInfo12 = commentDetail5.h) != null && (list4 = evaluationInfo12.g) != null) {
                size = list4.size();
            } else {
                size = 0;
            }
            String str7 = ProfileManager.VERSION;
            if (size <= 0) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[2] = TuplesKt.to("if_with_picture", obj);
            if (commentDetail5 == null || (evaluationInfo11 = commentDetail5.h) == null || !evaluationInfo11.n) {
                str7 = "0";
            }
            pairArr[3] = TuplesKt.to("if_selected", str7);
            if (commentDetail5 != null && (evaluationInfo10 = commentDetail5.h) != null) {
                lValueOf2 = Long.valueOf(evaluationInfo10.i);
            } else {
                lValueOf2 = null;
            }
            pairArr[4] = TuplesKt.to("like_count", String.valueOf(lValueOf2));
            if (commentDetail5 != null && (evaluationInfo9 = commentDetail5.h) != null) {
                lValueOf3 = Long.valueOf(evaluationInfo9.l);
            } else {
                lValueOf3 = null;
            }
            pairArr[5] = TuplesKt.to("reply_count", String.valueOf(lValueOf3));
            pairArr[6] = TuplesKt.to("comment_order", String.valueOf(i7));
            if (commentDetail5 != null && (evaluationInfo8 = commentDetail5.h) != null) {
                dValueOf = Double.valueOf(evaluationInfo8.e);
            } else {
                dValueOf = null;
            }
            pairArr[7] = TuplesKt.to("rating", String.valueOf(dValueOf));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (C407130Fr2.LIZ.getValue().booleanValue()) {
                if (commentDetail5 != null && (evaluationInfo7 = commentDetail5.h) != null) {
                    lValueOf8 = Long.valueOf(evaluationInfo7.j);
                } else {
                    lValueOf8 = null;
                }
                mapMutableMapOf.put("dislike_count", String.valueOf(lValueOf8));
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View itemView = gamePromoteCommentDetailViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GamecpTracker.LJIIZILJ(itemView, UGCMonitor.EVENT_COMMENT, mapMutableMapOf, new TrackRegisterStrategy() { // from class: X.11u3
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }
            }, false, 48);
            ConstraintLayout constraintLayout = gamePromoteCommentDetailViewHolder.n;
            if (commentDetail5 != null && (evaluationInfo6 = commentDetail5.h) != null) {
                lValueOf4 = Long.valueOf(evaluationInfo6.a);
            } else {
                lValueOf4 = null;
            }
            GamecpTracker.LJIIZILJ(constraintLayout, "comment_like", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comment_id", String.valueOf(lValueOf4))), new TrackRegisterStrategy() { // from class: X.0547
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getClickTempExtraAttrs() {
                    int size2;
                    String str8;
                    CommentDetail commentDetail9;
                    EvaluationInfo evaluationInfo14;
                    HashMap map = new HashMap();
                    ArrayList<CommentDetail> arrayList6 = this.LIZ.c;
                    if (arrayList6 != null) {
                        size2 = arrayList6.size();
                    } else {
                        size2 = 0;
                    }
                    int i8 = i;
                    if (size2 <= i8) {
                        return map;
                    }
                    ArrayList<CommentDetail> arrayList7 = this.LIZ.c;
                    if (arrayList7 != null && (commentDetail9 = arrayList7.get(i8)) != null && (evaluationInfo14 = commentDetail9.h) != null && (evaluationInfo14.k & 1) == 1) {
                        str8 = "unlike";
                    } else {
                        str8 = "like";
                    }
                    map.put("action", str8);
                    return map;
                }
            }, false, 48);
            ConstraintLayout constraintLayout2 = gamePromoteCommentDetailViewHolder.o;
            if (constraintLayout2 != null) {
                if (commentDetail5 != null && (evaluationInfo5 = commentDetail5.h) != null) {
                    lValueOf7 = Long.valueOf(evaluationInfo5.a);
                } else {
                    lValueOf7 = null;
                }
                GamecpTracker.LJIIZILJ(constraintLayout2, "comment_dislike", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("evaluation_id", String.valueOf(lValueOf7))), new TrackRegisterStrategy() { // from class: X.053Z
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 4;
                    }

                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final Map<String, String> getClickTempExtraAttrs() {
                        int size2;
                        String str8;
                        CommentDetail commentDetail9;
                        EvaluationInfo evaluationInfo14;
                        HashMap map = new HashMap();
                        ArrayList<CommentDetail> arrayList6 = this.LIZ.c;
                        if (arrayList6 != null) {
                            size2 = arrayList6.size();
                        } else {
                            size2 = 0;
                        }
                        int i8 = i;
                        if (size2 <= i8) {
                            return map;
                        }
                        ArrayList<CommentDetail> arrayList7 = this.LIZ.c;
                        if (arrayList7 != null && (commentDetail9 = arrayList7.get(i8)) != null && (evaluationInfo14 = commentDetail9.h) != null && (evaluationInfo14.k & 2) == 2) {
                            str8 = "unclick";
                        } else {
                            str8 = "click";
                        }
                        map.put("action", str8);
                        return map;
                    }
                }, false, 48);
            }
            ConstraintLayout constraintLayout3 = gamePromoteCommentDetailViewHolder.l;
            Pair[] pairArr2 = new Pair[3];
            if (commentDetail5 != null && (evaluationInfo4 = commentDetail5.h) != null) {
                dValueOf2 = Double.valueOf(evaluationInfo4.e);
            } else {
                dValueOf2 = null;
            }
            pairArr2[0] = TuplesKt.to("rating", String.valueOf(dValueOf2));
            if (commentDetail5 != null && (evaluationInfo3 = commentDetail5.h) != null) {
                lValueOf5 = Long.valueOf(evaluationInfo3.a);
            } else {
                lValueOf5 = null;
            }
            pairArr2[1] = TuplesKt.to("comment_id", String.valueOf(lValueOf5));
            if (commentDetail5 == null || (list3 = commentDetail5.j) == null || list3.size() <= 0 || (replyInfo2 = list3.get(0)) == null || (str4 = replyInfo2.a) == null) {
                str4 = "";
            }
            pairArr2[2] = TuplesKt.to("reply_id", str4);
            GamecpTracker.LJIIZILJ(constraintLayout3, "comment_reply", MapsKt__MapsKt.mapOf(pairArr2), new TrackRegisterStrategy() { // from class: X.11u4
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }
            }, false, 48);
            CommentExpandableTextView commentExpandableTextView = gamePromoteCommentDetailViewHolder.d;
            Pair[] pairArr3 = new Pair[3];
            if (commentDetail5 != null && (evaluationInfo2 = commentDetail5.h) != null) {
                dValueOf3 = Double.valueOf(evaluationInfo2.e);
            } else {
                dValueOf3 = null;
            }
            pairArr3[0] = TuplesKt.to("rating", String.valueOf(dValueOf3));
            if (commentDetail5 != null && (evaluationInfo = commentDetail5.h) != null) {
                lValueOf6 = Long.valueOf(evaluationInfo.a);
            } else {
                lValueOf6 = null;
            }
            pairArr3[1] = TuplesKt.to("comment_id", String.valueOf(lValueOf6));
            if (commentDetail5 != null && (list2 = commentDetail5.j) != null && list2.size() > 0 && (replyInfo = list2.get(0)) != null && (str5 = replyInfo.a) != null) {
                str6 = str5;
            }
            pairArr3[2] = TuplesKt.to("reply_id", str6);
            GamecpTracker.LJIIZILJ(commentExpandableTextView, "comment_explore", MapsKt__MapsKt.mapOf(pairArr3), new TrackRegisterStrategy() { // from class: X.11u5
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 0;
                }
            }, false, 48);
            return;
        }
        long jLongValue2 = 0;
        if (holder instanceof C19688011tj) {
            ArrayList<CommentDetail> arrayList6 = this.c;
            if (arrayList6 != null && (commentDetail4 = arrayList6.get(i)) != null) {
                CommentGradeInfo commentGradeInfo = commentDetail4.d;
                Long l2 = commentDetail4.b;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                if (commentGradeInfo != null) {
                    C19688011tj c19688011tj = (C19688011tj) holder;
                    c19688011tj.getClass();
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ProgressBar[]{c19688011tj.h, c19688011tj.g, c19688011tj.f, c19688011tj.e, c19688011tj.d});
                    if (Double.compare(commentGradeInfo.a, 0.0d) < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    List<C2541509qs> listEmptyList = commentGradeInfo.c;
                    if (listEmptyList != null) {
                        Iterator<T> it = listEmptyList.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            i2 += ((C2541509qs) it.next()).b;
                        }
                    } else {
                        i2 = 0;
                    }
                    TextView textView2 = c19688011tj.a;
                    textView2.setTypeface(C0O3J.LIZ(c19688011tj.itemView.getContext()));
                    if (!z && i2 != 0) {
                        strValueOf = String.valueOf(C19781112Kw.LIZIZ(commentGradeInfo.a, 1));
                        c19688011tj.a.setText(strValueOf);
                        ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.leftMargin = C826900WPd.LIZIZ(25.0f);
                        if (Double.compare(commentGradeInfo.b, 0.0d) < 0) {
                            marginLayoutParams.topMargin = C826900WPd.LIZIZ(18.0f);
                        } else {
                            marginLayoutParams.topMargin = C826900WPd.LIZIZ(12.0f);
                        }
                    } else {
                        c19688011tj.a.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119871));
                        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.leftMargin = C826900WPd.LIZIZ(37.0f);
                        marginLayoutParams2.topMargin = C826900WPd.LIZIZ(18.0f);
                        strValueOf = "0.0";
                    }
                    TextView textView3 = c19688011tj.b;
                    if (!z && i2 != 0) {
                        strLJIIJ = C826900WPd.LJIIJJI(R.string.__res_0x7f11981e, C19781112Kw.LIZ(Long.valueOf(jLongValue2), true));
                    } else {
                        strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f119892);
                    }
                    textView3.setText(strLJIIJ);
                    TextView textView4 = c19688011tj.c;
                    if (!z && i2 != 0 && Double.compare(commentGradeInfo.b, 0.0d) >= 0) {
                        textView4.setVisibility(0);
                        textView4.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f119858, String.valueOf(C19781112Kw.LIZIZ(commentGradeInfo.b, 1))));
                    } else {
                        textView4.setVisibility(8);
                        if (z) {
                            Iterator it2 = listListOf.iterator();
                            while (it2.hasNext()) {
                                ((ProgressBar) it2.next()).setProgress(0);
                            }
                        }
                        GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
                        GamecpTracker.LJIIZILJ(c19688011tj.a, "rating", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("rating", strValueOf)), new TrackRegisterStrategy() { // from class: X.11u1
                            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                            public final int getAutoReportStrategy() {
                                return 1;
                            }
                        }, false, 48);
                        compositeDisposable = this.n;
                        if (compositeDisposable != null || (gamePromoteCommentViewModel2 = this.f5481m) == null || (interfaceC1162204ZtBl13 = gamePromoteCommentViewModel2.bl1()) == null || (observableOnValueChanged4 = interfaceC1162204ZtBl13.onValueChanged()) == null || (disposableSubscribe4 = observableOnValueChanged4.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS923S0100000_39(this, 282), 0))) == null) {
                            return;
                        }
                        AnonymousClass1208.LIZ(disposableSubscribe4, compositeDisposable);
                        return;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (C2541509qs c2541509qs : listEmptyList) {
                        linkedHashMap.put(Integer.valueOf(c2541509qs.a), Integer.valueOf(c2541509qs.b));
                    }
                    int size2 = listListOf.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        ProgressBar progressBar = (ProgressBar) listListOf.get(i8);
                        if (i2 > 0) {
                            Integer num3 = (Integer) linkedHashMap.get(Integer.valueOf(i8 + 1));
                            if (num3 != null) {
                                iIntValue = num3.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            i3 = (iIntValue * 100) / i2;
                        } else {
                            i3 = 0;
                        }
                        progressBar.setProgress(i3);
                    }
                    GamecpTracker gamecpTracker22 = GamecpTracker.LIZ;
                    GamecpTracker.LJIIZILJ(c19688011tj.a, "rating", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("rating", strValueOf)), new TrackRegisterStrategy() { // from class: X.11u1
                        @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                        public final int getAutoReportStrategy() {
                            return 1;
                        }
                    }, false, 48);
                    compositeDisposable = this.n;
                    if (compositeDisposable != null) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            LLLLLLJ(itemView2);
            return;
        }
        if (holder instanceof GamePromoteCommentDetailBarViewHolder) {
            final GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder = (GamePromoteCommentDetailBarViewHolder) holder;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gamePromoteCommentDetailBarViewHolder.c, new ACListenerS76S0100000_39(gamePromoteCommentDetailBarViewHolder, 0));
            GamecpTracker gamecpTracker3 = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(gamePromoteCommentDetailBarViewHolder.c, "comment_gowrite", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11tx
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 0;
                }
            }, false, 48);
            gamePromoteCommentDetailBarViewHolder.d.setNeedNetworkRequest(true);
            gamePromoteCommentDetailBarViewHolder.d.setOnCommonRatingBarScoreListener(new C19679011sH() { // from class: com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailBarViewHolder$enableRatingBar$1
                @Override // X.C19679011sH, X.InterfaceC773870UHe
                public final void LIZ(float f, int i9) {
                    GamecpTracker gamecpTracker4 = GamecpTracker.LIZ;
                    GamecpTracker.LIZ.LJIIL(gamePromoteCommentDetailBarViewHolder.d, GPTrackAction.CLICK, MapsKt__MapsKt.mapOf(TuplesKt.to("score", String.valueOf(f * 2.0d)), TuplesKt.to("button", "click_star"), TuplesKt.to("entry", "promote_detail_main")), new HashMap(), false, 0.0f);
                    Function2<String, String, Unit> function2 = gamePromoteCommentDetailBarViewHolder.a;
                    if (function2 != null) {
                        function2.invoke("otherclick", "landing_page_new_comment_detail_rating");
                    }
                    if (f <= 0.0f) {
                        return;
                    }
                    GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder2 = gamePromoteCommentDetailBarViewHolder;
                    gamePromoteCommentDetailBarViewHolder2.getClass();
                    CommentRouterHelper.LIZLLL(gamePromoteCommentDetailBarViewHolder2.itemView.getContext());
                }

                @Override // X.C19679011sH, X.InterfaceC773870UHe
                public final boolean LIZIZ(float f, int i9) {
                    FragmentManager fragmentManager;
                    GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder2 = gamePromoteCommentDetailBarViewHolder;
                    GamePromoteCommentViewModel gamePromoteCommentViewModel4 = gamePromoteCommentDetailBarViewHolder2.f;
                    String str8 = null;
                    if (gamePromoteCommentViewModel4 != null) {
                        fragmentManager = gamePromoteCommentViewModel4.k;
                    } else {
                        fragmentManager = null;
                    }
                    ALambdaS183S0101000_39 aLambdaS183S0101000_39 = new ALambdaS183S0101000_39(gamePromoteCommentDetailBarViewHolder2, i9, 0);
                    C19616211i9 c19616211i9 = new C19616211i9();
                    c19616211i9.LIZ = gamePromoteCommentDetailBarViewHolder2.itemView.getContext();
                    GamePromoteCommentViewModel gamePromoteCommentViewModel5 = gamePromoteCommentDetailBarViewHolder2.f;
                    if (gamePromoteCommentViewModel5 != null) {
                        str8 = gamePromoteCommentViewModel5.h;
                    }
                    c19616211i9.LIZIZ = str8;
                    c19616211i9.LIZJ = fragmentManager;
                    c19616211i9.LIZLLL = gamePromoteCommentViewModel5;
                    c19616211i9.LJ = i9;
                    c19616211i9.LJFF = "click_star";
                    Disposable disposableLIZIZ = C19615711i4.LIZIZ(c19616211i9.LIZ(), (int) f, aLambdaS183S0101000_39);
                    GamePromoteCommentViewModel gamePromoteCommentViewModel6 = gamePromoteCommentDetailBarViewHolder2.f;
                    if (gamePromoteCommentViewModel6 != null && disposableLIZIZ != null) {
                        ((CompositeDisposable) ((InterfaceC1702506eq) gamePromoteCommentViewModel6.b.LIZ(gamePromoteCommentViewModel6, BaseGamePromoteDetailViewModel.d[0])).getValue()).add(disposableLIZIZ);
                        return true;
                    }
                    return true;
                }
            });
            GamecpTracker.LJIIZILJ(gamePromoteCommentDetailBarViewHolder.d, "comment_gowrite", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11ty
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 0;
                }
            }, false, 48);
            GamePromoteCommentViewModel gamePromoteCommentViewModel4 = this.f5481m;
            if (gamePromoteCommentViewModel4 != null && (interfaceC1162204ZtCl1 = gamePromoteCommentViewModel4.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && value.length() > 0) {
                gamePromoteCommentDetailBarViewHolder.b.setText(value);
            }
            if (LLLLLL() > 0) {
                gamePromoteCommentDetailBarViewHolder.e.setVisibility(0);
            } else {
                gamePromoteCommentDetailBarViewHolder.e.setVisibility(8);
            }
            gamePromoteCommentDetailBarViewHolder.k2();
            CompositeDisposable compositeDisposable2 = this.n;
            if (compositeDisposable2 == null) {
                return;
            }
            GamePromoteCommentViewModel gamePromoteCommentViewModel5 = this.f5481m;
            if (gamePromoteCommentViewModel5 != null && (interfaceC1162204ZtBl12 = gamePromoteCommentViewModel5.bl1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtBl12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS475S0200000_2(this, holder, 2), 0))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe3, compositeDisposable2);
            }
            GamePromoteCommentViewModel gamePromoteCommentViewModel6 = this.f5481m;
            if (gamePromoteCommentViewModel6 == null || (interfaceC1162204ZtDl1 = gamePromoteCommentViewModel6.dl1()) == null || (observableOnValueChanged2 = interfaceC1162204ZtDl1.onValueChanged()) == null || (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS923S0100000_39(holder, 283), 0))) == null) {
                return;
            }
            AnonymousClass1208.LIZ(disposableSubscribe2, compositeDisposable2);
            return;
        }
        if (holder instanceof C784500UjF) {
            C784500UjF c784500UjF = (C784500UjF) holder;
            int iLIZJ = C826900WPd.LIZJ(R.color.__res_0x7f060cd9);
            TextView textView5 = c784500UjF.a;
            if (textView5 != null) {
                textView5.setTextColor(iLIZJ);
            }
            String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f119821);
            TextView textView6 = c784500UjF.a;
            if (textView6 != null) {
                textView6.setText(strLJIIJ2);
            }
            LinearLayout linearLayout = c784500UjF.b;
            if (linearLayout != null) {
                linearLayout.setPadding(0, C826900WPd.LIZIZ(16.0f), 0, 0);
            }
            CompositeDisposable compositeDisposable3 = this.n;
            if (compositeDisposable3 == null || (gamePromoteCommentViewModel = this.f5481m) == null || (interfaceC1162204ZtBl1 = gamePromoteCommentViewModel.bl1()) == null || (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS475S0200000_2(this, holder, 3), 0))) == null) {
                return;
            }
            AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable3);
            return;
        }
        if (holder instanceof GamePromoteCommentLabelViewHolderV2) {
            GamePromoteCommentLabelViewHolderV2 gamePromoteCommentLabelViewHolderV2 = (GamePromoteCommentLabelViewHolderV2) holder;
            ALambdaS1024S0100000_39 aLambdaS1024S0100000_39 = new ALambdaS1024S0100000_39(this, 0);
            gamePromoteCommentLabelViewHolderV2.getClass();
            gamePromoteCommentLabelViewHolderV2.d = aLambdaS1024S0100000_39;
            GamePromoteCommentViewModel gamePromoteCommentViewModel7 = this.f5481m;
            if ((gamePromoteCommentViewModel7 == null || gamePromoteCommentViewModel7.r == null) && (arrayList = this.c) != null && (commentDetail3 = arrayList.get(i)) != null && (list = commentDetail3.e) != null) {
                Iterator it3 = ((ArrayList) gamePromoteCommentLabelViewHolderV2.b).iterator();
                while (it3.hasNext()) {
                    ((C19697811vJ) it3.next()).LIZ();
                }
                ((ArrayList) gamePromoteCommentLabelViewHolderV2.b).clear();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(gamePromoteCommentLabelViewHolderV2.a);
                gamePromoteCommentLabelViewHolderV2.a.setLineSpacing(C826900WPd.LIZIZ(12.0f));
                gamePromoteCommentLabelViewHolderV2.a.setItemSpacing(C826900WPd.LIZIZ(10.0f));
                FlowLayout flowLayout = gamePromoteCommentLabelViewHolderV2.a;
                int size3 = list.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    C2546809rj c2546809rj = list.get(i9);
                    TextView textView7 = new TextView(new ContextThemeWrapper(flowLayout.getContext(), R.style.__res_0x7f12080d));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c2546809rj.b);
                    sb.append('(');
                    sb.append(C19781112Kw.LIZ(c2546809rj.c, true));
                    sb.append(')');
                    textView7.setText(StringBuilderCache.release(sb));
                    if (c2546809rj.d) {
                        textView7.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060ce7));
                        textView7.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821ba));
                    }
                    textView7.setTag(c2546809rj);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS12S0201000_20(gamePromoteCommentLabelViewHolderV2, flowLayout, i9, 0));
                    C19697811vJ c19697811vJ = new C19697811vJ(0L, false, 0.0f, false, null, 63);
                    c19697811vJ.LIZIZ(textView7, new ALambdaS596S0200000_20(gamePromoteCommentLabelViewHolderV2, c2546809rj, 0));
                    GamecpTracker gamecpTracker4 = GamecpTracker.LIZ;
                    Pair[] pairArr4 = new Pair[2];
                    String str8 = c2546809rj.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    pairArr4[0] = TuplesKt.to("comment_keyword", str8);
                    Long l3 = c2546809rj.c;
                    if (l3 != null) {
                        jLongValue = l3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    pairArr4[1] = TuplesKt.to("comment_count", String.valueOf(jLongValue));
                    GamecpTracker.LJIIZILJ(textView7, "comment_keyword", MapsKt__MapsKt.mapOf(pairArr4), new TrackRegisterStrategy() { // from class: X.11u2
                        @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                        public final int getAutoReportStrategy() {
                            return 5;
                        }
                    }, false, 48);
                    ((ArrayList) gamePromoteCommentLabelViewHolderV2.b).add(c19697811vJ);
                    flowLayout.addView(textView7, new ViewGroup.LayoutParams(-2, -2));
                }
            }
            gamePromoteCommentLabelViewHolderV2.e = new ALambdaS976S0100000_39(this, 16);
            return;
        }
        if (!(holder instanceof C19688911ts)) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("feedbackUrl: ");
        ArrayList<CommentDetail> arrayList7 = this.c;
        if (arrayList7 != null && (commentDetail2 = arrayList7.get(i)) != null) {
            str = commentDetail2.f;
        } else {
            str = null;
        }
        sb2.append(str);
        GameCPLogger.LIZJ("game-promote", StringBuilderCache.release(sb2));
        ArrayList<CommentDetail> arrayList8 = this.c;
        if (arrayList8 != null) {
            commentDetail = arrayList8.get(i);
        } else {
            commentDetail = null;
        }
        C19688911ts c19688911ts = (C19688911ts) holder;
        if (commentDetail != null) {
            str2 = commentDetail.f;
            if (str2 != null) {
                GameDetailLynxCard.LIZJ(c19688911ts.b, str2, new LinkedHashMap());
                return;
            }
        } else {
            str2 = null;
        }
        String str9 = c19688911ts.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init failed: url: ");
        sb3.append(str2);
        GameCPLogger.LIZJ(str9, StringBuilderCache.release(sb3));
    }

    public final void LLLLLIL(int i, int i2, boolean z) {
        CommentDetail commentDetail;
        GameCpInfo gameCpInfo;
        ArrayList<CommentDetail> arrayList = this.c;
        String str = null;
        if (arrayList != null && (commentDetail = (CommentDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null) {
            Context context = this.a;
            boolean z2 = this.b;
            GamePromoteCommentViewModel gamePromoteCommentViewModel = this.f5481m;
            if (gamePromoteCommentViewModel != null && (gameCpInfo = gamePromoteCommentViewModel.g) != null) {
                str = gameCpInfo.b;
            }
            String str2 = this.j;
            int i3 = i2 - this.o;
            Boolean bool = this.g;
            Boolean bool2 = Boolean.TRUE;
            CommentReplyListDialog commentReplyListDialog = new CommentReplyListDialog(context, z2, str, commentDetail, gamePromoteCommentViewModel, str2, i3, Intrinsics.areEqual(bool, bool2), z);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(commentReplyListDialog, new ADListenerS720S0100000_39(this, 0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commentReplyListDialog);
            this.q.invoke(bool2);
        }
    }

    public final void LLLLLLZZ(int i, String str, View view) {
        ArrayList<CommentDetail> arrayList;
        CommentDetail commentDetail;
        Long lValueOf;
        Long lValueOf2;
        EvaluationInfo evaluationInfo;
        EvaluationInfo evaluationInfo2;
        EvaluationInfo evaluationInfo3;
        if (i >= 0 && (arrayList = this.c) != null && arrayList.size() > i) {
            ArrayList<CommentDetail> arrayList2 = this.c;
            Long lValueOf3 = null;
            if (arrayList2 != null) {
                commentDetail = arrayList2.get(i);
            } else {
                commentDetail = null;
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view, "comment_report", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11u6
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 0;
                }
            }, false, 48);
            GPTrackAction gPTrackAction = GPTrackAction.CLICK;
            Pair[] pairArr = new Pair[4];
            if (commentDetail != null && (evaluationInfo3 = commentDetail.h) != null) {
                lValueOf = Long.valueOf(evaluationInfo3.a);
            } else {
                lValueOf = null;
            }
            pairArr[0] = TuplesKt.to("evaluation_id", String.valueOf(lValueOf));
            if (commentDetail != null && (evaluationInfo2 = commentDetail.h) != null) {
                lValueOf2 = Long.valueOf(evaluationInfo2.i);
            } else {
                lValueOf2 = null;
            }
            pairArr[1] = TuplesKt.to("like_count", String.valueOf(lValueOf2));
            if (commentDetail != null && (evaluationInfo = commentDetail.h) != null) {
                lValueOf3 = Long.valueOf(evaluationInfo.l);
            }
            pairArr[2] = TuplesKt.to("reply_count", String.valueOf(lValueOf3));
            pairArr[3] = TuplesKt.to("button", str);
            GamecpTracker.LIZ.LJIIL(view, gPTrackAction, MapsKt__MapsKt.mapOf(pairArr), new HashMap(), false, 0.0f);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Bundle bundle;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (!(holder instanceof GamePromoteCommentDetailViewHolder)) {
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Bundle) && (bundle = (Bundle) obj) != null) {
            for (String str : bundle.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                switch (str2.hashCode()) {
                    case -1626135142:
                        if (str2.equals("comment_reply_count")) {
                            GameCPLogger.LIZ("GamePromoteCommentDetailAdapterV2", "diff COMMENT_REPLY_COUNT");
                            ((GamePromoteCommentDetailViewHolder) holder).o2(Long.valueOf(bundle.getLong("comment_reply_count")));
                            break;
                        } else {
                            break;
                        }
                    case -664008627:
                        if (str2.equals("user_avatar")) {
                            C1618880s7X.LIZIZ(((GamePromoteCommentDetailViewHolder) holder).a, (ImageModel) bundle.getParcelable("user_avatar"));
                            break;
                        } else {
                            break;
                        }
                    case -549935501:
                        if (str2.equals("user_nick_name")) {
                            ((GamePromoteCommentDetailViewHolder) holder).b.setText(bundle.getString("user_nick_name"));
                            break;
                        } else {
                            break;
                        }
                    case -520917099:
                        if (str2.equals("comment_dislike_count")) {
                            ((GamePromoteCommentDetailViewHolder) holder).j2(Long.valueOf(bundle.getLong("comment_dislike_count")));
                            break;
                        } else {
                            break;
                        }
                    case -100242502:
                        if (str2.equals("comment_like_status")) {
                            ((GamePromoteCommentDetailViewHolder) holder).k2(Long.valueOf(bundle.getLong("comment_like_status")));
                            break;
                        } else {
                            break;
                        }
                    case 685257548:
                        if (str2.equals("comment_sub_time")) {
                            ((GamePromoteCommentDetailViewHolder) holder).c.setText(C918470Ztq.LIZ(bundle.getLong("comment_sub_time") * 1000));
                            break;
                        } else {
                            break;
                        }
                    case 763624089:
                        if (str2.equals("comment_content")) {
                            String string = bundle.getString("comment_content");
                            int i2 = GamePromoteCommentDetailViewHolder.f5377O;
                            ((GamePromoteCommentDetailViewHolder) holder).i2(string, null);
                            break;
                        } else {
                            break;
                        }
                    case 766334648:
                        if (str2.equals("comment_reply_invisible")) {
                            GameCPLogger.LIZ("GamePromoteCommentDetailAdapterV2", "diff COMMENT_REPLY_INVISIBLE");
                            ((GamePromoteCommentDetailViewHolder) holder).m2(null);
                            break;
                        } else {
                            break;
                        }
                    case 933811854:
                        if (str2.equals("comment_content_highlight")) {
                            String string2 = bundle.getString("comment_content");
                            long[] longArray = bundle.getLongArray("comment_content_highlight");
                            if (longArray == null) {
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList();
                                C2543109r8 c2543109r8 = new C2543109r8();
                                int length = longArray.length;
                                for (int i3 = 0; i3 < length; i3++) {
                                    if ((i3 & 1) == 0) {
                                        c2543109r8 = new C2543109r8();
                                        c2543109r8.a = Long.valueOf(longArray[i3]);
                                    } else {
                                        c2543109r8.b = Long.valueOf(longArray[i3]);
                                        arrayList.add(c2543109r8);
                                    }
                                }
                            }
                            ((GamePromoteCommentDetailViewHolder) holder).i2(string2, arrayList);
                            break;
                        } else {
                            break;
                        }
                    case 1921522759:
                        if (str2.equals("comment_like_count")) {
                            ((GamePromoteCommentDetailViewHolder) holder).l2(Long.valueOf(bundle.getLong("comment_like_count")));
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public GamePromoteCommentDetailAdapterV2(Context mContext, boolean z, ArrayList arrayList, Boolean bool, String str, long j, Boolean bool2, Function2 function2, int i) {
        z = (i & 2) != 0 ? true : z;
        arrayList = (i & 4) != 0 ? null : arrayList;
        bool = (i & 8) != 0 ? Boolean.FALSE : bool;
        j = (i & 32) != 0 ? 0L : j;
        bool2 = (i & 64) != 0 ? Boolean.TRUE : bool2;
        function2 = (i & 128) != 0 ? null : function2;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = z;
        this.c = arrayList;
        this.d = bool;
        this.e = str;
        this.f = j;
        this.g = bool2;
        this.h = function2;
        this.j = Intrinsics.areEqual(str, "promote_detail") ? "promote_detail" : "comment_detail";
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        this.l = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        this.p = AFLambdaS397S0000000_39.get$arr$(134);
        AFLambdaS397S0000000_39.get$arr$(135);
        this.q = AFLambdaS397S0000000_39.get$arr$(133);
        this.r = AFLambdaS337S0000000_39.get$arr$(123);
        this.s = (GamePromoteCommentDetailAdapterV2$likeClickListener$1) new Function5<Integer, String, Integer, Integer, String, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2$likeClickListener$1
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, Integer num2, Integer num3, String str3) {
                num.intValue();
                return Unit.INSTANCE;
            }
        };
        this.f5482t = AFLambdaS365S0000000_12.get$arr$(17);
        this.u = AFLambdaS365S0000000_12.get$arr$(18);
        this.v = AFLambdaS397S0000000_39.get$arr$(136);
    }
}
