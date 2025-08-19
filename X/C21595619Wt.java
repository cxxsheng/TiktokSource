package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21595619Wt extends C19X0 implements C19X2 {
    public final C21595519Ws a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C21595419Wr.LJFF.decrementAndGet();
        C21595519Ws c21595519Ws = this.a;
        if (c21595519Ws != null && c21595519Ws.d) {
            return;
        }
        C21594919Wm.LIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C21595419Wr.LJFF.incrementAndGet();
        C21595519Ws c21595519Ws = this.a;
        if (c21595519Ws != null && c21595519Ws.d) {
            return;
        }
        C21594919Wm.LIZJ();
    }

    @Override // X.C19X2
    public void onDispatchTouchEvent(C19X1 ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C21595519Ws c21595519Ws = this.a;
        if (c21595519Ws != null) {
            c21595519Ws.onDispatchTouchEvent(ev);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21595619Wt(final String pageType, final String businessId) {
        int iIntValue;
        new ByteXGenericLifecycleObserver(pageType, businessId) { // from class: X.19X0
            {
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                Intrinsics.checkNotNullParameter(businessId, "businessId");
            }
        };
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Integer num = C21595419Wr.LIZLLL;
        C21595519Ws c21595519Ws = null;
        if (num != null && (iIntValue = num.intValue()) > 0) {
            if (C21595419Wr.LJ == null) {
                C21595419Wr.LJ = new C21595519Ws(iIntValue);
            }
            c21595519Ws = C21595419Wr.LJ;
        }
        this.a = c21595519Ws;
    }
}
