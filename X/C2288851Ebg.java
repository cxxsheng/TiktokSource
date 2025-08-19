package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.XSearchStackList;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288851Ebg extends C2288831Ebe<XSearchStackList> implements InterfaceC889180Ynh {
    public final XSearchStackList c;
    public float d;
    public float e;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.c.getSearchStackPlayManager();
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        SearchStackPlayManager searchStackPlayManager = this.c.getSearchStackPlayManager();
        if (searchStackPlayManager != null) {
            return (ScrollStateObserver) searchStackPlayManager.g.getValue();
        }
        return null;
    }

    @Override // X.C2288831Ebe, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.sea362.XSearchStackList$PrivateRecyclerView", "com_ss_android_ugc_aweme_xsearch_searchstacklist_XSearchStackList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        float x = e.getX();
        float y = e.getY();
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
        int action = e.getAction();
        if (action != 0) {
            if (action == 2 && getScrollState() != 1) {
                float fAbs = Math.abs(x - this.d);
                float fAbs2 = Math.abs(y - this.e);
                if (fAbs > 5.0f && fAbs * 0.5d > fAbs2) {
                    zOnInterceptTouchEvent = true;
                }
            }
        } else {
            this.d = x;
            this.e = y;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.sea362.XSearchStackList$PrivateRecyclerView", "com_ss_android_ugc_aweme_xsearch_searchstacklist_XSearchStackList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288851Ebg(Context context, XSearchStackList ui) {
        super(context, ui);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.c = ui;
    }
}
