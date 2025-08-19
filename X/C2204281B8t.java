package X;

import android.util.Range;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204281B8t implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ OScrollStateHelper a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C2204281B8t(OScrollStateHelper oScrollStateHelper) {
        this.a = oScrollStateHelper;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a.LJ(CardContextState.TriggerReason.LIFECYCLE);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        OScrollStateHelper oScrollStateHelper = this.a;
        Iterator it = ((ArrayList) oScrollStateHelper.C).iterator();
        while (it.hasNext()) {
            C2204291B8u c2204291B8u = (C2204291B8u) it.next();
            if (c2204291B8u.LIZIZ()) {
                c2204291B8u.LJJZZI(new CardContextState(oScrollStateHelper.g, CardContextState.TriggerReason.LIFECYCLE, oScrollStateHelper.v, oScrollStateHelper.h));
            }
        }
        OScrollStateHelper oScrollStateHelper2 = this.a;
        Iterator it2 = ((ArrayList) oScrollStateHelper2.D).iterator();
        while (it2.hasNext()) {
            C2204221B8n c2204221B8n = (C2204221B8n) it2.next();
            CardContextState cardContextState = new CardContextState(oScrollStateHelper2.g, CardContextState.TriggerReason.LIFECYCLE, oScrollStateHelper2.v, oScrollStateHelper2.h);
            if (c2204221B8n.LIZIZ()) {
                c2204221B8n.onCardGone(cardContextState);
                c2204221B8n.onCardDisplayRange(cardContextState, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
                C20133213jL c20133213jL = oScrollStateHelper2.c;
                String displayItemKey = c2204221B8n.getDisplayItemKey();
                c20133213jL.getClass();
                Intrinsics.checkNotNullParameter(displayItemKey, "displayItemKey");
                c20133213jL.LIZ.remove(displayItemKey);
            }
            c2204221B8n.onCardInvisiblePercent(cardContextState, 0.0f);
        }
    }
}
