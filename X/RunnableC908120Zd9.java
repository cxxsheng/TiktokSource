package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Zd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class RunnableC908120Zd9 implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final StringBuilder b;

    @Override // java.lang.Runnable
    public void run() {
        String str = this.a;
        StringBuilder sb = this.b;
        sb.append("}");
        SimRadar.keyScan("VideoView", str, sb.toString());
    }

    public RunnableC908120Zd9(String str, String str2, String str3) {
        this.a = str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str3);
        sb.append("{");
        this.b = new StringBuilder(StringBuilderCache.release(sb));
    }
}
