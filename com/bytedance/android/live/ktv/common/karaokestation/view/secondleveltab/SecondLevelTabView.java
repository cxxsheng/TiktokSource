package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C04DF;
import X.C0XF0;
import X.C0XNL;
import X.C1672106Zw;
import X.C270860Acj;
import X.C849740XEz;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SecondLevelTabView extends RecyclerView {
    public final Lazy a;
    public Function1<? super C270860Acj, Unit> b;
    public Function1<? super Context, C04DF> c;
    public final Lazy d;
    public final Lazy e;
    public RecyclerView.ItemDecoration f;

    private final C849740XEz getSecondLevelTabAdapter() {
        return (C849740XEz) this.d.getValue();
    }

    private final SSLinearLayoutManager getSecondLevelTabLayoutManager() {
        return (SSLinearLayoutManager) this.e.getValue();
    }

    private final List<C270860Acj> getSecondLevelTabList() {
        return (List) this.a.getValue();
    }

    public final void LJIJJLI() {
        final Function1<? super Context, C04DF> function1 = this.c;
        if (function1 != null) {
            C849740XEz secondLevelTabAdapter = getSecondLevelTabAdapter();
            final Function1<? super C270860Acj, Unit> function12 = this.b;
            secondLevelTabAdapter.LLLLJI(C270860Acj.class, new C0XF0<C270860Acj, C1672106Zw>(function1, function12) { // from class: X.06a1
                public final Function1<Context, C04DF> b;
                public final Function1<C270860Acj, Unit> c;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(function1, "createCustomViewTabAction");
                    this.b = function1;
                    this.c = function12;
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Function1<Context, C04DF> function13 = this.b;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return new C1672106Zw(function13.invoke(context), this.c);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C270860Acj c270860Acj) {
                    int i;
                    C1672106Zw viewHolder2 = (C1672106Zw) viewHolder;
                    C270860Acj data = c270860Acj;
                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                    Intrinsics.checkNotNullParameter(data, "data");
                    viewHolder2.getClass();
                    viewHolder2.b = data;
                    C04DF c04df = viewHolder2.a;
                    if (c04df != null) {
                        c04df.setTabName(data.LIZIZ);
                    }
                    C04DF c04df2 = viewHolder2.a;
                    if (c04df2 != null) {
                        if (data.LJIIL) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        c04df2.LLZZLLIL(i);
                    }
                    C04DF c04df3 = null;
                    if (data.LJII) {
                        C04DF c04df4 = viewHolder2.a;
                        if (c04df4 instanceof View) {
                            c04df3 = c04df4;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("已选中");
                        sb.append(data.LIZIZ);
                        LiveAccessibilityHelper.LIZ(c04df3, StringBuilderCache.release(sb));
                    } else {
                        C04DF c04df5 = viewHolder2.a;
                        if (c04df5 instanceof View) {
                            c04df3 = c04df5;
                        }
                        LiveAccessibilityHelper.LIZ(c04df3, String.valueOf(data.LIZIZ));
                    }
                    if (data.LJII) {
                        C04DF c04df6 = viewHolder2.a;
                        if (c04df6 != null) {
                            c04df6.onSelected(true);
                            return;
                        }
                        return;
                    }
                    C04DF c04df7 = viewHolder2.a;
                    if (c04df7 == null) {
                        return;
                    }
                    c04df7.LLL(true);
                }
            });
        }
        setLayoutManager(getSecondLevelTabLayoutManager());
        addItemDecoration(this.f);
        setNestedScrollingEnabled(false);
        setAdapter(getSecondLevelTabAdapter());
    }

    public final void setCreateCustomViewTabAction(Function1<? super Context, C04DF> function1) {
        this.c = function1;
    }

    public final void setTabSelectedAction(Function1<? super C270860Acj, Unit> function1) {
        this.b = function1;
    }

    public final void setSecondLevelTabItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        Intrinsics.checkNotNullParameter(itemDecoration, "itemDecoration");
        this.f = itemDecoration;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ka.v.secondleveltab.SecondLevelTabView", "com_bytedance_android_live_ktv_common_karaokestation_view_secondleveltab_SecondLevelTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDataAndNotify(List<C270860Acj> secondLevelTabDataList) {
        Intrinsics.checkNotNullParameter(secondLevelTabDataList, "secondLevelTabDataList");
        getSecondLevelTabList().clear();
        getSecondLevelTabList().addAll(secondLevelTabDataList);
        getSecondLevelTabAdapter().setItems(getSecondLevelTabList());
        getSecondLevelTabAdapter().notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecondLevelTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondLevelTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(58));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(57));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(context, 76));
        this.f = new RecyclerView.ItemDecoration() { // from class: X.05gn
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = 0;
                outRect.right = C652210PbM.LIZ(10.0f);
                outRect.top = 0;
                outRect.bottom = 10;
            }
        };
    }
}
