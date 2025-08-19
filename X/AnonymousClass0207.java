package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0207, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0207 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0<Unit> a;
    public final /* synthetic */ Function0<Unit> b;

    public AnonymousClass0207(Function0<Unit> function0, Function0<Unit> function02) {
        this.a = function0;
        this.b = function02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function0<Unit> function0 = this.a;
        this.b.invoke();
        Lazy lazy = MusicKVUtils.LIZ;
        if (!((Boolean) MusicKVUtils.LIZLLL("collect_song", Boolean.FALSE)).booleanValue()) {
            MusicKVUtils.LJI(Boolean.TRUE, "collect_song");
            function0.invoke();
        }
    }
}
