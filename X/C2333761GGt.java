package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeManagerABV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.1GGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333761GGt {
    public Aweme LIZ;
    public String LIZIZ;
    public InterfaceC2333771GGu LIZJ;

    public final void finalize() throws Throwable {
        if (this.LIZ != null && this.LIZJ != null) {
            Lazy lazy = AwemeManagerABV2.LIZIZ;
            if (((C15C6) lazy.getValue()).LIZIZ()) {
                InterfaceC2333771GGu interfaceC2333771GGu = this.LIZJ;
                final String str = this.LIZIZ;
                final Aweme aweme = this.LIZ;
                final C2333691GGm c2333691GGm = (C2333691GGm) interfaceC2333771GGu;
                c2333691GGm.getClass();
                if (((C15C6) lazy.getValue()).LIZIZ()) {
                    c2333691GGm.LIZJ.submit(new Runnable(str, aweme) { // from class: X.1GGq
                        public CallbackRunnable _d_p;
                        public final String a;
                        public final Aweme b;
                        public final String c = "finalize";

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("WriteAwemeToDiskRunnable run  ref= ");
                            sb.append(this.b.geRefKey());
                            sb.append(" key : ");
                            sb.append(this.a);
                            sb.append(" ");
                            sb.append(this.c);
                            ALog.i("AwemeLruMemory", StringBuilderCache.release(sb));
                            this.d.getClass();
                            this.d.LIZ.invalidate(this.a);
                        }

                        {
                            this.a = str;
                            this.b = aweme;
                        }
                    });
                }
            }
        }
        super.finalize();
    }

    public C2333761GGt(String str, Aweme aweme, InterfaceC2333771GGu interfaceC2333771GGu) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = interfaceC2333771GGu;
    }
}
