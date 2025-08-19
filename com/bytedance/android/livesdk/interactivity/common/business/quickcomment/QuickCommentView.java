package com.bytedance.android.livesdk.interactivity.common.business.quickcomment;

import X.C0XNL;
import X.C1581840r9n;
import X.C1581850r9o;
import X.InterfaceC1576870r1m;
import Y.ACListenerS69S0100000_32;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes27.dex */
public class QuickCommentView extends FrameLayout {
    public RecyclerView a;
    public C1581840r9n b;
    public InterfaceC1576870r1m c;
    public boolean d;

    public void setListener(InterfaceC1576870r1m interfaceC1576870r1m) {
        this.c = interfaceC1576870r1m;
    }

    public void setQuickComment(List<IQuickCommentShowWord> list) {
        C1581840r9n c1581840r9n = this.b;
        if (c1581840r9n != null) {
            ((ArrayList) c1581840r9n.a).clear();
            ((ArrayList) c1581840r9n.a).addAll(list);
            c1581840r9n.notifyDataSetChanged();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.a != null && motionEvent.getAction() == 0) {
            if (this.a.canScrollHorizontally(-1) || this.a.canScrollHorizontally(1)) {
                z = true;
            }
            this.d = z;
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || this.a == null) {
            this.d = false;
        }
        return super.dispatchTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.bu.qui1.QuickCommentView", "com_bytedance_android_livesdk_interactivity_common_business_quickcomment_QuickCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public QuickCommentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d42d0, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        C1581840r9n c1581840r9n = new C1581840r9n();
        this.b = c1581840r9n;
        this.a.setAdapter(c1581840r9n);
        this.b.b = new C1581850r9o(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS69S0100000_32(this, 24));
    }
}
