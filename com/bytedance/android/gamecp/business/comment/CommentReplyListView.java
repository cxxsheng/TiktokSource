package com.bytedance.android.gamecp.business.comment;

import X.AnonymousClass1208;
import X.C0XNL;
import X.C12CK;
import X.C19759412Cn;
import X.C826900WPd;
import Y.AActionS599S0100000_39;
import Y.AConsumerS126S0100000_39;
import Y.ASListenerS27S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.data.ReplyListResponseData;
import com.bytedance.android.gamecp.business.view.CommonTitleView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS51S0301000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentReplyListView extends LinearLayout {
    public final CompositeDisposable a;
    public final View b;
    public final RecyclerView c;
    public final CommentReplyListAdapter d;
    public final View e;
    public GamePromoteCommentViewModel f;
    public String g;
    public String h;
    public String i;
    public String j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5376m;
    public final int n;
    public long o;
    public boolean p;
    public boolean q;
    public long r;
    public Function0<Unit> s;

    /* JADX WARN: Removed duplicated region for block: B:23:0x002d A[PHI: r11
      0x002d: PHI (r11v4 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:22:0x002b, B:20:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b A[PHI: r11
      0x006b: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String), (r11v4 java.lang.String) binds: [B:22:0x002b, B:24:0x002f, B:26:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r17 = this;
            r0 = r17
            java.lang.String r3 = r0.h
            java.lang.String r12 = ""
            if (r3 != 0) goto L9
            r3 = r12
        L9:
            java.lang.String r6 = r0.i
            if (r6 != 0) goto Le
            r6 = r12
        Le:
            com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel r2 = r0.f
            if (r2 == 0) goto L16
            java.lang.String r7 = r2.l
            if (r7 != 0) goto L17
        L16:
            r7 = r12
        L17:
            java.lang.String r8 = "first_level"
            r9 = 0
            if (r2 == 0) goto L6e
            int r10 = r2.e
            boolean r9 = r2.f
        L20:
            if (r2 == 0) goto L2a
            X.09rj r1 = r2.r
            if (r1 == 0) goto L2a
            java.lang.String r11 = r1.b
            if (r11 != 0) goto L2d
        L2a:
            r11 = r12
            if (r2 == 0) goto L6b
        L2d:
            X.09rj r1 = r2.r
            if (r1 == 0) goto L6b
            java.lang.Long r1 = r1.c
            if (r1 == 0) goto L6b
            long r4 = r1.longValue()
        L39:
            X.C19688311tm.LJ(r3, r4, r6, r7, r8, r9, r10, r11)
            com.bytedance.android.gamecp.business.comment.ReplyInputDialog r10 = new com.bytedance.android.gamecp.business.comment.ReplyInputDialog
            android.content.Context r2 = r0.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            r10.<init>(r2)
            java.lang.String r1 = r0.j
            if (r1 == 0) goto L4f
            r12 = r1
        L4f:
            int r13 = r0.k
            java.lang.String r14 = r0.g
            java.lang.String r15 = "first_level"
            com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel r1 = r0.f
            java.lang.String r11 = ""
            r16 = r1
            r10.bindData(r11, r12, r13, r14, r15, r16)
            kotlin.jvm.internal.ALambdaS512S0200000_39 r2 = new kotlin.jvm.internal.ALambdaS512S0200000_39
            r1 = 2
            r2.<init>(r0, r10, r1)
            r10.setOnSendClickListener(r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r10)
            return
        L6b:
            r4 = 0
            goto L39
        L6e:
            r10 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.CommentReplyListView.LIZLLL():void");
    }

    public final void setOnGoBackClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.s = action;
        ((CommonTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0n3_res_0x7f0aad9b)).setOnBackClickListener(action);
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentReplyListView", "com_bytedance_android_gamecp_business_comment_CommentReplyListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZJ(View view, Long l) {
        if (l != null) {
            long jLongValue = l.longValue();
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LIZ.LJIIL(view, GPTrackAction.CLICK, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("evaluation_id", String.valueOf(jLongValue))), new HashMap(), false, 0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentReplyListView(final Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new CompositeDisposable();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1438, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.g = "";
        this.j = "";
        this.l = 10;
        this.n = 3;
        this.p = true;
        this.s = AFLambdaS337S0000000_39.get$arr$(20);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dn2);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.dn4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(C826900WPd.LIZIZ(0.0f), C826900WPd.LIZIZ(15.0f), C826900WPd.LIZIZ(0.0f), C826900WPd.LIZIZ(12.0f));
        }
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060ce8));
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wmw);
        this.c = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(1);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        CommentReplyListAdapter commentReplyListAdapter = new CommentReplyListAdapter(context);
        this.d = commentReplyListAdapter;
        commentReplyListAdapter.e = new Function8<Integer, String, Integer, Integer, String, Long, String, String, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.CommentReplyListView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(8);
            }

            @Override // kotlin.jvm.functions.Function8
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Integer num2, Integer num3, String str2, Long l, String str3, String str4) {
                int iIntValue = num.intValue();
                String str5 = str;
                Integer num4 = num2;
                Integer num5 = num3;
                Long l2 = l;
                String str6 = str3;
                String str7 = str4;
                CommentReplyListView commentReplyListView = CommentReplyListView.this;
                GamePromoteCommentViewModel gamePromoteCommentViewModel = commentReplyListView.f;
                if (gamePromoteCommentViewModel != null) {
                    gamePromoteCommentViewModel.fl1(context, iIntValue, str5, num4, num5, l2, str6, str7, new ALambdaS976S0100000_39(commentReplyListView, 2));
                }
                return Unit.INSTANCE;
            }
        };
        commentReplyListAdapter.f = new ALambdaS512S0200000_39(this, context, 1);
        commentReplyListAdapter.i = new Function3<Integer, String, Boolean, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.CommentReplyListView.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Boolean bool) {
                CommentReplyDetail commentReplyDetailLLLLIL;
                ArrayList<CommentReplyDetail> arrayList;
                int iIntValue = num.intValue();
                String str2 = str;
                boolean zBooleanValue = bool.booleanValue();
                CommentReplyListView commentReplyListView = CommentReplyListView.this;
                commentReplyListView.getClass();
                ArrayList arrayList2 = new ArrayList();
                CommentReplyListAdapter commentReplyListAdapter2 = commentReplyListView.d;
                if (commentReplyListAdapter2 != null && (arrayList = commentReplyListAdapter2.c) != null && (!arrayList.isEmpty())) {
                    arrayList2.addAll(arrayList);
                }
                CommentReplyListAdapter commentReplyListAdapter3 = commentReplyListView.d;
                if (commentReplyListAdapter3 != null && (commentReplyDetailLLLLIL = commentReplyListAdapter3.LLLLIL(iIntValue)) != null) {
                    arrayList2.remove(iIntValue);
                    arrayList2.add(iIntValue, commentReplyDetailLLLLIL);
                }
                if (zBooleanValue) {
                    ((CommentReplyDetail) arrayList2.get(iIntValue)).h = true;
                    CommentReplyListAdapter commentReplyListAdapter4 = commentReplyListView.d;
                    if (commentReplyListAdapter4 != null) {
                        commentReplyListAdapter4.LLLLLJIL(arrayList2);
                    }
                    commentReplyListView.LIZ(iIntValue, commentReplyListView.h, commentReplyListView.g, str2, 2L);
                } else {
                    Object obj = arrayList2.get(iIntValue);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    CommentReplyDetail commentReplyDetail = (CommentReplyDetail) obj;
                    arrayList2.subList((iIntValue + 1) - commentReplyDetail.f, iIntValue).clear();
                    commentReplyDetail.e = true;
                    commentReplyDetail.f = commentReplyDetail.g;
                    CommentReplyListAdapter commentReplyListAdapter5 = commentReplyListView.d;
                    if (commentReplyListAdapter5 != null) {
                        commentReplyListAdapter5.LLLLLJIL(arrayList2);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        commentReplyListAdapter.h = new ALambdaS923S0100000_39(this, 15);
        if (recyclerView != null) {
            recyclerView.setAdapter(commentReplyListAdapter);
            recyclerView.addOnScrollListener(new ASListenerS27S0100000_39(this, 1));
        }
        commentReplyListAdapter.LLLLLJIL(new ArrayList());
        ((ReplyInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lxa)).setOnInputClickListener(new ALambdaS870S0100000_39(this, 24));
    }

    public static void LIZIZ(View view, String str, String str2) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIIZILJ(view, "comment_report", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11tv
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 0;
            }
        }, false, 48);
        GamecpTracker.LIZ.LJIIL(view, GPTrackAction.CLICK, MapsKt__MapsKt.mapOf(TuplesKt.to("button", str), TuplesKt.to("evaluation_id", str2)), new HashMap(), false, 0.0f);
    }

    public final void LIZ(int i, String str, String str2, String str3, Long l) {
        int i2;
        int i3;
        Observable<C19759412Cn<ReplyListResponseData>> observableObserveOn;
        Observable<C19759412Cn<ReplyListResponseData>> observableDoFinally;
        Disposable disposableSubscribe;
        CommentReplyDetail commentReplyDetailLLLLIL;
        ArrayList<CommentReplyDetail> arrayList;
        if (this.q) {
            return;
        }
        this.q = true;
        if ((l == null || ((int) l.longValue()) == 1) && !this.p) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        CommentReplyListAdapter commentReplyListAdapter = this.d;
        if (commentReplyListAdapter != null && (arrayList = commentReplyListAdapter.c) != null && (!arrayList.isEmpty())) {
            arrayList2.addAll(arrayList);
        }
        GamePromoteApi gamePromoteApi = (GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class);
        if (l != null && ((int) l.longValue()) != 1) {
            i2 = this.n;
            CommentReplyListAdapter commentReplyListAdapter2 = this.d;
            if (commentReplyListAdapter2 != null && (commentReplyDetailLLLLIL = commentReplyListAdapter2.LLLLIL(i)) != null) {
                arrayList2.remove(i);
                arrayList2.add(i, commentReplyDetailLLLLIL);
            }
            if (((CommentReplyDetail) arrayList2.get(i)).j) {
                i2++;
                if (((CommentReplyDetail) arrayList2.get(i)).f == ((CommentReplyDetail) arrayList2.get(i)).g) {
                    ((CommentReplyDetail) arrayList2.get(i)).f = 0;
                }
            }
            i3 = ((CommentReplyDetail) arrayList2.get(i)).f;
        } else {
            i2 = this.l;
            i3 = this.f5376m;
        }
        HashMap map = new HashMap();
        map.put("game_id", String.valueOf(str));
        map.put("layer", String.valueOf(l));
        map.put("count", String.valueOf(i2));
        map.put("offset", String.valueOf(i3));
        map.put("eval_id", String.valueOf(str2));
        if (!TextUtils.isEmpty(str3)) {
            map.put("reply_to_comment_id", String.valueOf(str3));
        }
        Observable<C19759412Cn<ReplyListResponseData>> observableFetchReplyList = gamePromoteApi.fetchReplyList(map);
        if (observableFetchReplyList != null && (observableObserveOn = observableFetchReplyList.observeOn(AndroidSchedulers.mainThread())) != null && (observableDoFinally = observableObserveOn.doFinally(new AActionS599S0100000_39(this, 4))) != null && (disposableSubscribe = observableDoFinally.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS51S0301000_39(l, (Long) this, (CommentReplyListView) arrayList2, (ArrayList<CommentReplyDetail>) i, 0), 7), new AConsumerS126S0100000_39((Function1) new ALambdaS262S0300000_39(l, (Long) this, (CommentReplyListView) arrayList2, (ArrayList<CommentReplyDetail>) 2), 7))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.a);
        }
    }
}
