package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchListOverrideCanScrollHorizontally;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288861Ebh extends C2288831Ebe<XSearchList> implements InterfaceC889180Ynh {
    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        XSearchList xSearchList;
        WeakReference<XSearchList> mWeakLynxUI = getMWeakLynxUI();
        if (mWeakLynxUI != null && (xSearchList = mWeakLynxUI.get()) != null) {
            return xSearchList.getSearchListPlayManager();
        }
        return null;
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        XSearchList xSearchList;
        SearchListPlayManager searchListPlayManager;
        WeakReference<XSearchList> mWeakLynxUI = getMWeakLynxUI();
        if (mWeakLynxUI != null && (xSearchList = mWeakLynxUI.get()) != null && (searchListPlayManager = xSearchList.getSearchListPlayManager()) != null) {
            return (ScrollStateObserver) searchListPlayManager.g.getValue();
        }
        return null;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        C1363440lTX c1363440lTX;
        boolean zCanScrollHorizontally = super.canScrollHorizontally(i);
        Lazy lazy = XSearchListOverrideCanScrollHorizontally.LIZ;
        if (((Boolean) XSearchListOverrideCanScrollHorizontally.LIZ.getValue()).booleanValue() && !zCanScrollHorizontally && i == 1) {
            RecyclerView.EdgeEffectFactory edgeEffectFactory = getEdgeEffectFactory();
            if ((edgeEffectFactory instanceof C1363440lTX) && (c1363440lTX = (C1363440lTX) edgeEffectFactory) != null && c1363440lTX.LIZ) {
                return true;
            }
            return zCanScrollHorizontally;
        }
        return zCanScrollHorizontally;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent e) {
        C1363440lTX c1363440lTX;
        XSearchList xSearchList;
        InterfaceC2288871Ebi interfaceC2288871Ebi;
        Intrinsics.checkNotNullParameter(e, "e");
        WeakReference<XSearchList> mWeakLynxUI = getMWeakLynxUI();
        if (mWeakLynxUI != null && (xSearchList = mWeakLynxUI.get()) != null && (interfaceC2288871Ebi = xSearchList.getSearchListManager().LIZIZ().LJJIII) != null) {
            interfaceC2288871Ebi.onTouch(e);
        }
        if (AnonymousClass0135.LIZ == 1) {
            RecyclerView.EdgeEffectFactory edgeEffectFactory = getEdgeEffectFactory();
            if ((edgeEffectFactory instanceof C1363440lTX) && (c1363440lTX = (C1363440lTX) edgeEffectFactory) != null) {
                c1363440lTX.onTouchEvent(this, e);
            }
        }
        return super.dispatchTouchEvent(e);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.sea87.XSearchList$PrivateRecyclerView", "com_ss_android_ugc_aweme_xsearch_searchlist_XSearchList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288861Ebh(Context context, XSearchList ui) {
        super(context, ui);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ui, "ui");
    }
}
