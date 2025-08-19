package com.bytedance.android.live.liveinteract.interactivesong.panel;

import X.C0XNL;
import X.C2161708Se;
import X.C2161908Sg;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectTabView;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MvSelectTabView extends RecyclerView {
    public final List<IMVTab> a;
    public String b;
    public final C2161908Sg c;
    public Function1<? super IMVTab, Unit> d;

    public final Function1<IMVTab, Unit> getTabSelectedListener() {
        return this.d;
    }

    public final String getTabViewSelectedTab() {
        String str = this.b;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setTabSelectedListener(Function1<? super IMVTab, Unit> function1) {
        this.d = function1;
    }

    public final void setDataAndNotify(List<? extends IMVTab> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(list);
        notifyDataSetChanged();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.interactivesong.pa.MvSelectTabView", "com_bytedance_android_live_liveinteract_interactivesong_panel_MvSelectTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJLI(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (((ArrayList) this.a).size() == 0) {
            return;
        }
        int size = ((ArrayList) this.a).size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (Intrinsics.areEqual(((IMVTab) ((ArrayList) this.a).get(i2)).getName(), tabName)) {
                i = i2;
            }
        }
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            this.b = tabName;
            scrollToPosition(i);
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MvSelectTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.08Sg, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public MvSelectTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        ?? r2 = new RecyclerView.Adapter<C2161708Se>() { // from class: X.08Sg
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a.a).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup container, int i2) throws Throwable {
                Intrinsics.checkNotNullParameter(container, "container");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d42aa, container, false);
                MvSelectTabView mvSelectTabView = this.a;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2161708Se(mvSelectTabView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
                String name;
                C2161708Se holder = (C2161708Se) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                IMVTab iMVTab = (IMVTab) ((ArrayList) this.a.a).get(i2);
                holder.a = iMVTab;
                TextView textView = holder.b;
                String name2 = null;
                if (textView != null) {
                    if (iMVTab != null) {
                        name = iMVTab.getName();
                    } else {
                        name = null;
                    }
                    textView.setText(name);
                }
                String str = holder.d.b;
                if (iMVTab != null) {
                    name2 = iMVTab.getName();
                }
                if (Intrinsics.areEqual(str, name2)) {
                    TextView textView2 = holder.b;
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(C1621630sBy.LJI(), R.color.__res_0x7f0620f8));
                    }
                    TextView textView3 = holder.b;
                    if (textView3 != null) {
                        textView3.setTypeface(Typeface.defaultFromStyle(1));
                    }
                    View view = holder.c;
                    if (view != null) {
                        view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863c0));
                        return;
                    }
                    return;
                }
                TextView textView4 = holder.b;
                if (textView4 != null) {
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(C1621630sBy.LJI(), R.color.__res_0x7f0620f9));
                }
                TextView textView5 = holder.b;
                if (textView5 != null) {
                    textView5.setTypeface(Typeface.defaultFromStyle(0));
                }
                View view2 = holder.c;
                if (view2 == null) {
                    return;
                }
                view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863bf));
            }
        };
        this.c = r2;
        setLayoutManager(new SSLinearLayoutManager(context, 0));
        setAdapter(r2);
        setNestedScrollingEnabled(false);
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05go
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
                outRect.bottom = 0;
            }
        });
    }
}
