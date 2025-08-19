package X;

import com.lynx.animax.ability.BaseAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0feM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1139510feM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ BaseAbility c;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.onEvent(this.a, this.b);
    }

    public RunnableC1139510feM(BaseAbility baseAbility, int i, Map map) {
        this.c = baseAbility;
        this.a = i;
        this.b = map;
    }
}
