package X;

import android.app.Activity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1345310l0I implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DuetWithMovieComposerHelper a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LIZJ() != null) {
            this.a.LIZIZ();
            if (this.a.LJJIFFI.containsKey(Long.valueOf(this.b))) {
                Boolean bool = this.a.LJJIFFI.get(Long.valueOf(this.b));
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    return;
                }
            }
            Activity activityLIZJ = this.a.LIZJ();
            Intrinsics.checkNotNull(activityLIZJ);
            DmtToast.makeNegativeToast(activityLIZJ.getApplicationContext(), this.c).show();
        }
    }

    public RunnableC1345310l0I(long j, DuetWithMovieComposerHelper duetWithMovieComposerHelper, String str) {
        this.a = duetWithMovieComposerHelper;
        this.b = j;
        this.c = str;
    }
}
