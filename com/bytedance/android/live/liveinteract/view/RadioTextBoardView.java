package com.bytedance.android.live.liveinteract.view;

import O.O;
import X.C0XNL;
import X.C260000A0t;
import X.C260010A0u;
import X.C621050OHk;
import X.C668920Q5n;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RadioTextBoardView extends ConstraintLayout {
    public TextView a;
    public RecyclerView b;
    public C668920Q5n c;
    public C621050OHk d;
    public C260010A0u e;
    public int f;
    public String g;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final void E1() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = this.b;
        LinearLayoutManager linearLayoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.scrollToPosition(0);
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.stopScroll();
        }
        this.f = -1;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.v.rad4", "com_bytedance_android_live_liveinteract_view_RadioTextBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[PHI: r2 r4
      0x0028: PHI (r2v12 java.lang.String) = (r2v0 java.lang.String), (r2v13 java.lang.String) binds: [B:9:0x0026, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r4v4 int) = (r4v1 int), (r4v5 int) binds: [B:9:0x0026, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020 A[PHI: r2 r4
      0x0020: PHI (r2v0 java.lang.String) = (r2v13 java.lang.String), (r2v14 java.lang.String) binds: [B:7:0x001e, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r4v1 int) = (r4v5 int), (r4v6 int) binds: [B:7:0x001e, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(org.json.JSONObject r7) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.view.RadioTextBoardView.D1(org.json.JSONObject):void");
    }

    public final void H1(C260000A0t data) {
        long j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = data.LJ;
        String str = data.LIZ;
        C260010A0u c260010A0u = data.LIZJ;
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(str);
        }
        if (c260010A0u != null) {
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setGravity(c260010A0u.LIZ);
            }
            try {
                TextView textView3 = this.a;
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c260010A0u.LIZJ));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.v.rad4", "utitcon2", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("RadioTextBoardView", O.C("set title text color exception, color: ", c260010A0u.LIZJ));
            }
        }
        C260010A0u c260010A0u2 = data.LIZLLL;
        this.e = c260010A0u2;
        C668920Q5n c668920Q5n = this.c;
        if (c668920Q5n != null) {
            List<String> textContentList = data.LIZIZ;
            Intrinsics.checkNotNullParameter(textContentList, "textContentList");
            c668920Q5n.a = textContentList;
            c668920Q5n.b = c260010A0u2;
        }
        C668920Q5n c668920Q5n2 = this.c;
        if (c668920Q5n2 != null) {
            c668920Q5n2.notifyDataSetChanged();
        }
        C260010A0u c260010A0u3 = this.e;
        if (c260010A0u3 != null && c260010A0u3.LIZLLL) {
            if (c260010A0u3 != null) {
                j = c260010A0u3.LJ;
            } else {
                j = 2000;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.d = new C621050OHk(j, context);
        }
        E1();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadioTextBoardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioTextBoardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new C260010A0u(0L, 31);
        this.f = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3790, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vcb);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vb__res_0x7f0a8c28);
        this.b = recyclerView;
        if (recyclerView != null) {
            final Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerView.setLayoutManager(new LinearLayoutManager(context2) { // from class: X.0Q5p
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, 1, false);
                    Intrinsics.checkNotNullParameter(context2, "context");
                }
            });
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        C668920Q5n c668920Q5n = new C668920Q5n(CollectionsKt__CollectionsKt.emptyList(), this.e);
        this.c = c668920Q5n;
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c668920Q5n);
        }
    }
}
