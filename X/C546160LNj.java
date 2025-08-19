package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0LNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546160LNj extends C0LOB implements InterfaceC551280Lcx, C0LO4 {
    public C1679380th7 b;
    public boolean c;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC546360LOd
    public final void hide() {
        C1679380th7 c1679380th7 = this.b;
        if (c1679380th7 != null) {
            c1679380th7.LIZ(8, "SeekBarComponent");
        }
    }

    @Override // X.InterfaceC546360LOd
    public final void show() {
        C1679380th7 c1679380th7 = this.b;
        if (c1679380th7 != null) {
            c1679380th7.LIZ(0, "SeekBarComponent");
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(LJIILL().getActivity()).get(C1679780thl.class);
        if (c1679780thl.q) {
            c1679780thl.r.setValue(Boolean.TRUE);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1679380th7 c1679380th7 = this.b;
        if (c1679380th7 != null) {
            c1679380th7.LIZIZ.onDestroy();
        }
    }

    @Subscribe
    public final void onSeekBarDragEvent(C545980LMr event) {
        IFeedViewHolder curFeedViewHolderExcludeLive;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIILL().R90() == event.LIZJ && (curFeedViewHolderExcludeLive = LJIILL().R90().getCurFeedViewHolderExcludeLive()) != null && event.LIZIZ != null && curFeedViewHolderExcludeLive.getAweme() != null) {
            Aweme aweme = event.LIZIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, curFeedViewHolderExcludeLive.getAweme().getAid())) {
                return;
            }
            if (curFeedViewHolderExcludeLive.getFeedVM() != null) {
                curFeedViewHolderExcludeLive.getFeedVM().R4.setValue(Boolean.valueOf(event.LIZ));
            }
            LJIILL().M70(new C546180LNl(event.LIZ), IDispatcher.EventType.NONE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    @Override // X.C0LOB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(final X.C1681590tkg r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C546160LNj.LJIJ(X.0tkg):void");
    }
}
