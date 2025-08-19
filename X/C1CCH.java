package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CCH, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CCH implements Runnable {
    public CallbackRunnable _d_p;
    public final Function1<String, Unit> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public String e;
    public String f;

    @Override // java.lang.Runnable
    public final void run() {
        if ((!this.b) & (!this.c) & (!this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("binding time out, id: ");
            sb.append(this.e);
            sb.append(", type: ");
            sb.append(this.f);
            BdpLogger.e("TTWebPluginHolderMap", StringBuilderCache.release(sb));
            this.a.invoke(this.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1CCH(Function1<? super String, Unit> onTimeOut) {
        Intrinsics.checkNotNullParameter(onTimeOut, "onTimeOut");
        this.a = onTimeOut;
        this.e = "";
        this.f = "";
    }

    public final void LIZ(String id, String type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.e = id;
        this.f = type;
        if (!this.b && ((!this.c) & (!this.d))) {
            BdpPool.postMain(4000L, this);
        }
    }
}
