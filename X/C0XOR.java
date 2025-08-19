package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public C0XOR(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Keva repo = C0XOP.LIZIZ;
        if (repo == null) {
            repo = Keva.getRepo("home_sidebar_bubble_after_anim");
            C0XOP.LIZIZ = repo;
            Intrinsics.checkNotNullExpressionValue(repo, "also(...)");
        }
        repo.storeBoolean(this.a, true);
    }
}
