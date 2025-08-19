package com.bytedance.android.livesdk.interactivity.chatchannel.v2.view;

import X.C0BMW;
import X.C0XF0;
import X.C0XNL;
import X.C1579350r5m;
import X.C1580980r8P;
import X.C1581580r9N;
import X.C1586420rHB;
import X.C849740XEz;
import X.InterfaceC2151808Oj;
import X.RunnableC1580930r8K;
import Y.ASListenerS21S0100000_32;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelTrayListViewV2 extends ConstraintLayout {
    public final RecyclerView a;
    public final C849740XEz b;
    public Function1<? super C1579350r5m, Unit> c;
    public RunnableC1580930r8K d;

    public final Function1<C1579350r5m, Unit> getTrayClickCallback() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC1580930r8K runnableC1580930r8K = this.d;
        if (runnableC1580930r8K != null) {
            MainThreadPostUtils.LIZLLL(runnableC1580930r8K);
        }
    }

    public final void setTrayClickCallback(Function1<? super C1579350r5m, Unit> function1) {
        this.c = function1;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.v2.v.ChannelTrayListViewV2", "com_bytedance_android_livesdk_interactivity_chatchannel_v2_view_ChannelTrayListViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelTrayListViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0r8L] */
    public ChannelTrayListViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d38d9, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ajr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        C849740XEz c849740XEz = new C849740XEz();
        this.b = c849740XEz;
        final ?? r0 = new InterfaceC2151808Oj() { // from class: X.0r8L
            @Override // X.InterfaceC2151808Oj
            public final void LIZ(C1579350r5m channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                channel.LJIIIIZZ = System.currentTimeMillis();
                Function1<C1579350r5m, Unit> trayClickCallback = this.LIZ.getTrayClickCallback();
                if (trayClickCallback != null) {
                    trayClickCallback.invoke(channel);
                }
            }
        };
        c849740XEz.LLLLJI(C1579350r5m.class, new C0XF0<C1579350r5m, C1580980r8P>(r0) { // from class: X.0r8O
            public final InterfaceC2151808Oj b;

            {
                Intrinsics.checkNotNullParameter(r0, "clickListener");
                this.b = r0;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38d0, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1580980r8P(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, X.C1579350r5m r10) {
                /*
                    Method dump skipped, instructions count: 301
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1580970r8O.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
        SSLinearLayoutManager sSLinearLayoutManager = new SSLinearLayoutManager(getContext(), 0);
        if (!C1586420rHB.LIZ.getValue().booleanValue()) {
            sSLinearLayoutManager.setItemPrefetchEnabled(false);
        }
        recyclerView.setAdapter(c849740XEz);
        recyclerView.setLayoutManager(sSLinearLayoutManager);
        recyclerView.addItemDecoration(new C0BMW(UtilityKotlinExtentionsKt.LJIIJ(8)));
        c849740XEz.notifyDataSetChanged();
        if (!C1581580r9N.LIZ.getValue().booleanValue()) {
            recyclerView.setHorizontalFadingEdgeEnabled(false);
            recyclerView.setVerticalFadingEdgeEnabled(false);
        }
        recyclerView.addOnScrollListener(new ASListenerS21S0100000_32(this, 9));
    }
}
