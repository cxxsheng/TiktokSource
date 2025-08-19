package com.bytedance.android.gamecp.business.comment;

import X.AnonymousClass1208;
import X.C0WPS;
import X.C0XNL;
import X.C12CK;
import X.C19759412Cn;
import X.C2458509dU;
import X.C2546809rj;
import X.C826900WPd;
import X.InterfaceC1162204Zt;
import Y.AConsumerS126S0100000_39;
import Y.ASListenerS27S0100000_39;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentDetailData;
import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.android.gamecp.business.comment.data.CommentGradeInfo;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentDetailListView extends FrameLayout {
    public RecyclerView a;
    public GamePromoteCommentDetailAdapterV2 b;
    public final CompositeDisposable c;
    public int d;
    public String e;
    public final int f;
    public int g;
    public boolean h;
    public final boolean i;
    public GamePromoteCommentViewModel j;
    public Function1<? super Boolean, Unit> k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f5373m;
    public Function0<Unit> n;
    public Function0<Unit> o;
    public boolean p;
    public boolean q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5374t;
    public long u;

    public final String getEnterWay() {
        return this.s;
    }

    public final int getFEEDBACK_POSOSITION() {
        return this.f5374t;
    }

    public final boolean getUpdateCommentEntranceInfoHere() {
        return this.r;
    }

    public final GamePromoteCommentViewModel getViewModel() {
        return this.j;
    }

    public final void setShowReplyDeleteOrDislike(boolean z) {
        this.q = z;
    }

    public final void setUpdateCommentEntranceInfoHere(boolean z) {
        this.r = z;
    }

    public final void setViewModel(GamePromoteCommentViewModel gamePromoteCommentViewModel) {
        this.j = gamePromoteCommentViewModel;
    }

    public final void setEnterWay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.s = str;
    }

    public final void setHideLoadingListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.o = callback;
    }

    public final void setOcclusionListener(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    public final void setShowEmptyListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n = callback;
    }

    public final void setShowErrorListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f5373m = callback;
    }

    public final void setShowLoadingListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.l = callback;
    }

    public static boolean LIZJ(CommentDetail commentDetail) {
        if (commentDetail != null) {
            if (commentDetail.a == 8 || commentDetail.a == 2) {
                return true;
            }
            return false;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentDetailListView", "com_bytedance_android_gamecp_business_comment_CommentDetailListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(final int i) {
        ArrayList<CommentDetail> arrayList;
        String str;
        Observable<C19759412Cn<CommentDetailData>> observableObserveOn;
        Disposable disposableSubscribe;
        GameCpInfo gameCpInfo;
        if (!this.h) {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119827), 0);
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        if (this.g == 0) {
            this.l.invoke();
        } else {
            GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = this.b;
            if (gamePromoteCommentDetailAdapterV2 != null && (arrayList = gamePromoteCommentDetailAdapterV2.c) != null) {
                arrayList2.addAll(arrayList);
            }
        }
        final String str2 = this.e;
        final int i2 = this.g;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class);
        GamePromoteCommentViewModel gamePromoteCommentViewModel = this.j;
        if (gamePromoteCommentViewModel != null && (gameCpInfo = gamePromoteCommentViewModel.g) != null) {
            str = gameCpInfo.a;
        } else {
            str = null;
        }
        Observable<C19759412Cn<CommentDetailData>> commentDetailList = gamePromoteApi.getCommentDetailList(str, i, this.f, i2, str2);
        if (commentDetailList != null && (observableObserveOn = commentDetailList.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<CommentDetailData>, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.CommentDetailListView$requestCommentList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<CommentDetailData> c19759412Cn) {
                boolean zBooleanValue;
                int i3;
                GamePromoteCommentViewModel viewModel;
                GamePromoteCommentViewModel viewModel2;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
                boolean zBooleanValue2;
                Boolean bool;
                GamePromoteCommentViewModel viewModel3;
                GamePromoteCommentViewModel viewModel4;
                C19759412Cn<CommentDetailData> c19759412Cn2 = c19759412Cn;
                if (Intrinsics.areEqual(this.this$0.e, str2)) {
                    CommentDetailListView commentDetailListView = this.this$0;
                    if (commentDetailListView.g == i2) {
                        commentDetailListView.o.invoke();
                        CommentDetailData commentDetailData = c19759412Cn2.LIZIZ;
                        new ArrayList();
                        CommentDetailListView commentDetailListView2 = this.this$0;
                        ArrayList<CommentDetail> arrayList3 = arrayList2;
                        List<? extends CommentDetail> list = commentDetailData.c;
                        commentDetailListView2.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        if (list != null) {
                            for (CommentDetail commentDetail : list) {
                                if (!CommentDetailListView.LIZ(arrayList4, commentDetail)) {
                                    arrayList4.add(commentDetail);
                                }
                            }
                        }
                        Iterator it = arrayList4.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            if (CommentDetailListView.LIZ(arrayList3, (CommentDetail) it.next())) {
                                it.remove();
                            }
                        }
                        if (this.this$0.getUpdateCommentEntranceInfoHere() && (viewModel4 = this.this$0.getViewModel()) != null) {
                            viewModel4.jl1(commentDetailData.e);
                        }
                        CommentDetailListView commentDetailListView3 = this.this$0;
                        Boolean bool2 = commentDetailData.b;
                        int size = 0;
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        commentDetailListView3.h = zBooleanValue;
                        List<C2546809rj> list2 = null;
                        if (this.this$0.g == 0) {
                            CommentGradeInfo commentGradeInfo = commentDetailData.f;
                            if (commentGradeInfo != null) {
                                CommentDetail commentDetail2 = new CommentDetail();
                                commentDetail2.a = 3;
                                commentDetail2.d = commentGradeInfo;
                                commentDetail2.b = commentDetailData.a;
                                arrayList2.add(commentDetail2);
                                if (this.this$0.getUpdateCommentEntranceInfoHere() && commentGradeInfo.a > 0.0d && (viewModel3 = this.this$0.getViewModel()) != null) {
                                    viewModel3.F = Double.valueOf(commentGradeInfo.a);
                                }
                            }
                            GamePromoteCommentViewModel viewModel5 = this.this$0.getViewModel();
                            if (viewModel5 != null && Intrinsics.areEqual(viewModel5.H, Boolean.TRUE)) {
                                CommentDetail commentDetail3 = new CommentDetail();
                                commentDetail3.a = 6;
                                arrayList2.add(commentDetail3);
                            }
                            GamePromoteCommentViewModel viewModel6 = this.this$0.getViewModel();
                            if (viewModel6 != null) {
                                viewModel6.n = null;
                            }
                            GamePromoteCommentViewModel viewModel7 = this.this$0.getViewModel();
                            if (viewModel7 != null) {
                                viewModel7.o = new ArrayList<>();
                            }
                            List<? extends CommentDetail> list3 = commentDetailData.d;
                            if (list3 != null && list3.size() > 0) {
                                ArrayList<CommentDetail> arrayList5 = arrayList2;
                                CommentDetailListView commentDetailListView4 = this.this$0;
                                CommentDetail commentDetail4 = new CommentDetail();
                                commentDetail4.a = 7;
                                arrayList5.add(commentDetail4);
                                CommentDetail commentDetail5 = list3.get(0);
                                commentDetail5.a = 8;
                                arrayList5.add(commentDetail5);
                                GamePromoteCommentViewModel viewModel8 = commentDetailListView4.getViewModel();
                                if (viewModel8 != null) {
                                    viewModel8.n = commentDetail5;
                                }
                                GamePromoteCommentViewModel viewModel9 = commentDetailListView4.getViewModel();
                                if (viewModel9 != null) {
                                    ArrayList<CommentDetail> arrayList6 = (ArrayList) list3;
                                    Intrinsics.checkNotNullParameter(arrayList6, "<set-?>");
                                    viewModel9.o = arrayList6;
                                }
                            }
                            GamePromoteCommentViewModel viewModel10 = this.this$0.getViewModel();
                            if (viewModel10 != null && !viewModel10.isCleared() && (viewModel2 = this.this$0.getViewModel()) != null && (interfaceC1162204ZtEl1 = viewModel2.el1()) != null) {
                                CommentEntranceInfo commentEntranceInfo = commentDetailData.e;
                                if (commentEntranceInfo != null && (bool = commentEntranceInfo.c) != null) {
                                    zBooleanValue2 = bool.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                interfaceC1162204ZtEl1.setValue(Boolean.valueOf(zBooleanValue2));
                            }
                            if (!arrayList4.isEmpty()) {
                                CommentDetail commentDetail6 = new CommentDetail();
                                commentDetail6.a = 0;
                                commentDetail6.b = commentDetailData.a;
                                arrayList2.add(commentDetail6);
                            }
                            if (commentDetailData.g != null) {
                                CommentDetailListView commentDetailListView5 = this.this$0;
                                ArrayList<CommentDetail> arrayList7 = arrayList2;
                                CommentDetail commentDetail7 = new CommentDetail();
                                commentDetail7.a = 9;
                                if (commentDetailListView5.e.length() == 0 && (viewModel = commentDetailListView5.getViewModel()) != null) {
                                    viewModel.q = commentDetailData.g;
                                }
                                GamePromoteCommentViewModel viewModel11 = commentDetailListView5.getViewModel();
                                if (viewModel11 != null) {
                                    list2 = viewModel11.q;
                                }
                                commentDetail7.e = list2;
                                arrayList7.add(commentDetail7);
                            }
                            if (!arrayList4.isEmpty()) {
                                CommentDetail commentDetail8 = new CommentDetail();
                                commentDetail8.a = 1;
                                commentDetail8.c = this.this$0.h;
                                arrayList2.add(commentDetail8);
                            }
                        }
                        ArrayList<CommentDetail> arrayList8 = arrayList2;
                        CommentDetailListView commentDetailListView6 = this.this$0;
                        int i4 = i;
                        if (!arrayList4.isEmpty()) {
                            arrayList8.addAll(arrayList8.size() - 1, arrayList4);
                            arrayList8.get(arrayList8.size() - 1).c = commentDetailListView6.h;
                            C2458509dU c2458509dU = commentDetailData.h;
                            if (c2458509dU != null) {
                                boolean z = c2458509dU.a;
                                String str3 = c2458509dU.b;
                                if (z && str3 != null && arrayList8.size() >= (i3 = commentDetailListView6.f5374t)) {
                                    Iterator<CommentDetail> it2 = arrayList8.iterator();
                                    int i5 = 0;
                                    int i6 = 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        CommentDetail next = it2.next();
                                        int i7 = i5 + 1;
                                        if (i5 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        int i8 = next.a;
                                        if (i8 == 11) {
                                            break;
                                        }
                                        if (i8 == 2) {
                                            i6++;
                                        }
                                        if (i6 == i3) {
                                            Integer numValueOf = Integer.valueOf(i5);
                                            if (numValueOf != null && numValueOf.intValue() < arrayList8.size() - 1) {
                                                CommentDetail commentDetail9 = new CommentDetail();
                                                commentDetail9.a = 11;
                                                commentDetail9.f = str3;
                                                arrayList8.add(numValueOf.intValue(), commentDetail9);
                                                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV22 = commentDetailListView6.b;
                                                if (gamePromoteCommentDetailAdapterV22 != null) {
                                                    gamePromoteCommentDetailAdapterV22.k = numValueOf;
                                                }
                                            }
                                        } else {
                                            i5 = i7;
                                        }
                                    }
                                }
                            }
                            if (commentDetailListView6.g == 0) {
                                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV23 = commentDetailListView6.b;
                                if (gamePromoteCommentDetailAdapterV23 != null) {
                                    gamePromoteCommentDetailAdapterV23.LLLLLZIL(arrayList8);
                                    gamePromoteCommentDetailAdapterV23.notifyDataSetChanged();
                                }
                            } else {
                                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV24 = commentDetailListView6.b;
                                if (gamePromoteCommentDetailAdapterV24 != null) {
                                    gamePromoteCommentDetailAdapterV24.LLLLLLLLLL(arrayList8);
                                }
                            }
                            int i9 = commentDetailListView6.g;
                            List<? extends CommentDetail> list4 = commentDetailData.c;
                            if (list4 != null) {
                                size = list4.size();
                            }
                            commentDetailListView6.g = i9 + size;
                            commentDetailListView6.d = i4;
                            GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV25 = commentDetailListView6.b;
                            if (gamePromoteCommentDetailAdapterV25 != null) {
                                gamePromoteCommentDetailAdapterV25.i = i4;
                            }
                        } else if (commentDetailListView6.g == 0) {
                            GamePromoteCommentViewModel viewModel12 = commentDetailListView6.getViewModel();
                            if (viewModel12 != null && Intrinsics.areEqual(viewModel12.H, Boolean.TRUE)) {
                                CommentDetail commentDetail10 = new CommentDetail();
                                commentDetail10.a = 10;
                                commentDetail10.c = false;
                                arrayList8.add(commentDetail10);
                                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV26 = commentDetailListView6.b;
                                if (gamePromoteCommentDetailAdapterV26 != null) {
                                    gamePromoteCommentDetailAdapterV26.LLLLLLLLLL(arrayList8);
                                }
                            } else {
                                commentDetailListView6.n.invoke();
                            }
                        } else {
                            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119827), 0);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 6), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (CommentDetailListView) arrayList2, (ArrayList<CommentDetail>) 0), 6))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.c);
        }
    }

    public final void LIZIZ(GamePromoteCommentViewModel gamePromoteCommentViewModel) {
        boolean z;
        Float fValueOf;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt interfaceC1162204Zt2;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        RecyclerView recyclerView;
        this.j = gamePromoteCommentViewModel;
        if (gamePromoteCommentViewModel != null) {
            z = gamePromoteCommentViewModel.f;
        } else {
            z = false;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = new GamePromoteCommentDetailAdapterV2(context, !C0WPS.LIZ(), new ArrayList(), Boolean.valueOf(z), "comment_page", 0L, Boolean.valueOf(this.q), null, BalanceExecutionNormalLow.ID);
        this.b = gamePromoteCommentDetailAdapterV2;
        gamePromoteCommentDetailAdapterV2.LLLLIL(this.j, this.c);
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV22 = this.b;
        if (gamePromoteCommentDetailAdapterV22 != null) {
            gamePromoteCommentDetailAdapterV22.s = new Function5<Integer, String, Integer, Integer, String, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.CommentDetailListView$initAdapter$1
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Integer num2, Integer num3, String str2) {
                    int iIntValue = num.intValue();
                    String str3 = str;
                    Integer num4 = num2;
                    Integer num5 = num3;
                    GamePromoteCommentViewModel viewModel = this.this$0.getViewModel();
                    if (viewModel != null) {
                        Context context2 = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        viewModel.fl1(context2, iIntValue, str3, num4, num5, 0L, "", "", AFLambdaS415S0000000_2.get$arr$(0));
                    }
                    return Unit.INSTANCE;
                }
            };
        }
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV23 = this.b;
        if (gamePromoteCommentDetailAdapterV23 != null) {
            gamePromoteCommentDetailAdapterV23.f5482t = new ALambdaS923S0100000_39(this, 7);
        }
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV24 = this.b;
        if (gamePromoteCommentDetailAdapterV24 != null) {
            gamePromoteCommentDetailAdapterV24.p = new ALambdaS923S0100000_39(this, 8);
        }
        if (this.b != null) {
            new ALambdaS923S0100000_39(this, 9);
        }
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV25 = this.b;
        if (gamePromoteCommentDetailAdapterV25 != null) {
            gamePromoteCommentDetailAdapterV25.q = new ALambdaS923S0100000_39(this, 10);
        }
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV26 = this.b;
        if (gamePromoteCommentDetailAdapterV26 != null) {
            gamePromoteCommentDetailAdapterV26.u = new ALambdaS923S0100000_39(this, 11);
        }
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV27 = this.b;
        if (gamePromoteCommentDetailAdapterV27 != null) {
            gamePromoteCommentDetailAdapterV27.v = new ALambdaS923S0100000_39(this, 12);
        }
        this.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wmv);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView3 = this.a;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.b);
        }
        RecyclerView recyclerView4 = this.a;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS27S0100000_39(this, 0));
        }
        if (this.i && (recyclerView = this.a) != null) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.07cW
                public final boolean a = C19687411td.LIZ();
                public final Paint b;

                {
                    Paint paint = new Paint();
                    this.b = paint;
                    paint.setAntiAlias(true);
                    paint.setColor(C826900WPd.LIZJ(R.color.__res_0x7f060ce5));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (!this.a && parent.getChildCount() > 0) {
                        View childAt = parent.getChildAt(0);
                        c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(8.0f), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.b);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) == 0) {
                        outRect.top = C826900WPd.LIZIZ(8.0f);
                    } else {
                        outRect.top = C826900WPd.LIZIZ(0.0f);
                    }
                }
            });
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = this.j;
        if (gamePromoteCommentViewModel2 != null && (interfaceC1162204Zt2 = (InterfaceC1162204Zt) gamePromoteCommentViewModel2.s.LIZ(gamePromoteCommentViewModel2, GamePromoteCommentViewModel.N[3])) != null && (observableOnValueChanged2 = interfaceC1162204Zt2.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 14), 6))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe2, this.c);
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel3 = this.j;
        if (gamePromoteCommentViewModel3 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) gamePromoteCommentViewModel3.u.LIZ(gamePromoteCommentViewModel3, GamePromoteCommentViewModel.N[5])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 13), 6))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.c);
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        if (this.j != null) {
            fValueOf = Float.valueOf(0.0f);
        } else {
            fValueOf = null;
        }
        GamecpTracker.LJIIZILJ(this, "comment_detail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("rating", String.valueOf(fValueOf))), new TrackRegisterStrategy() { // from class: X.11nn
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getDurationTempExtraAttrs() {
                Double d;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("enter_way", this.LIZ.getEnterWay());
                GamePromoteCommentViewModel viewModel = this.LIZ.getViewModel();
                if (viewModel != null) {
                    d = viewModel.F;
                } else {
                    d = null;
                }
                pairArr[1] = TuplesKt.to("rating", String.valueOf(d));
                return MapsKt__MapsKt.mapOf(pairArr);
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getShowExtraAttrs() {
                Double d;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("enter_way", this.LIZ.getEnterWay());
                GamePromoteCommentViewModel viewModel = this.LIZ.getViewModel();
                if (viewModel != null) {
                    d = viewModel.F;
                } else {
                    d = null;
                }
                pairArr[1] = TuplesKt.to("rating", String.valueOf(d));
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        }, false, 48);
    }

    public static boolean LIZ(List list, CommentDetail commentDetail) {
        Long lValueOf;
        EvaluationInfo evaluationInfo;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CommentDetail commentDetail2 = (CommentDetail) it.next();
                if (LIZJ(commentDetail2) && LIZJ(commentDetail)) {
                    EvaluationInfo evaluationInfo2 = commentDetail2.h;
                    Long lValueOf2 = null;
                    if (evaluationInfo2 != null) {
                        lValueOf = Long.valueOf(evaluationInfo2.a);
                    } else {
                        lValueOf = null;
                    }
                    if (commentDetail != null && (evaluationInfo = commentDetail.h) != null) {
                        lValueOf2 = Long.valueOf(evaluationInfo.a);
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentDetailListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new CompositeDisposable();
        this.e = "";
        this.f = 10;
        this.h = true;
        this.k = AFLambdaS397S0000000_39.get$arr$(76);
        this.l = AFLambdaS337S0000000_39.get$arr$(19);
        this.f5373m = AFLambdaS337S0000000_39.get$arr$(18);
        this.n = AFLambdaS337S0000000_39.get$arr$(17);
        this.o = AFLambdaS337S0000000_39.get$arr$(16);
        this.q = true;
        this.r = true;
        this.s = "";
        this.f5374t = 5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040944});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.i = z;
        if (z) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d13a7, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d13a6, this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
