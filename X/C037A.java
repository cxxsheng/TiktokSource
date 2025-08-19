package X;

import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.037A, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037A implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function1<List<? extends Emoji>, Unit> a;
    public final /* synthetic */ List<Emoji> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C037A(Function1<? super List<? extends Emoji>, Unit> function1, List<? extends Emoji> list) {
        this.a = function1;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invoke(this.b);
    }
}
