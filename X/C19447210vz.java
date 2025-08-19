package X;

import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19447210vz implements LifecycleEventObserver {
    public final String a;
    public final String b;
    public final Aweme c;
    public long d;

    public final void LIZIZ() {
        String aid;
        LIZ(true);
        JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
        String str = this.a;
        String str2 = this.b;
        Aweme aweme = this.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jXBrandExposeServiceLJ.LIZLLL(str, "midpage_label", "friend_recommend", str2, aid, C1080250e6m.LIZIZ(this.c, this.b));
    }

    public final void LIZ(boolean z) {
        String aid;
        if (z) {
            if (this.d == 0) {
                this.d = SystemClock.elapsedRealtime();
            }
        } else {
            if (this.d <= 0) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
            String str = this.a;
            String str2 = this.b;
            Aweme aweme = this.c;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jXBrandExposeServiceLJ.LIZIZ(jElapsedRealtime, str, "midpage_label", "friend_recommend", str2, aid, C1080250e6m.LIZIZ(this.c, this.b));
            this.d = 0L;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(source.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED));
    }

    public C19447210vz(Aweme aweme, String brandType, String enterFrom) {
        Intrinsics.checkNotNullParameter(brandType, "brandType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = brandType;
        this.b = enterFrom;
        this.c = aweme;
    }
}
