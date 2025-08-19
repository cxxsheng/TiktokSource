package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19T6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19T6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ MensaContext b;
    public final /* synthetic */ int c;
    public final /* synthetic */ MensaContext d;
    public final /* synthetic */ Function0<Unit> e;

    public C19T6(String str, MensaContext mensaContext, int i, MensaContext mensaContext2, Function0<Unit> function0) {
        this.a = str;
        this.b = mensaContext;
        this.c = i;
        this.d = mensaContext2;
        this.e = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String aid;
        String str = this.a;
        Aweme aweme = this.b.getMParams().LIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && this.b.getRenderCounter() == this.c) {
            this.e.invoke();
            return;
        }
        MensaContext mensaContext = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postWithCheck, verify failed: ");
        sb.append(this.a);
        sb.append(" -> ");
        Aweme awemeLIZIZ = C19RT.LIZIZ(this.b);
        if (awemeLIZIZ != null) {
            aid2 = awemeLIZIZ.getAid();
        }
        sb.append(aid2);
        sb.append(", counter: ");
        sb.append(this.c);
        sb.append(" -> ");
        sb.append(this.b.getRenderCounter());
        C1241470iIo.LIZJ(mensaContext, 6, StringBuilderCache.release(sb));
    }
}
