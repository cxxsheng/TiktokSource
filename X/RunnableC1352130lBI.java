package X;

import android.net.Uri;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0lBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final /* synthetic */ class RunnableC1352130lBI implements Runnable {
    public final /* synthetic */ Uri a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ RunnableC1352130lBI(Uri uri, String str, Throwable th) {
        this.a = uri;
        this.b = str;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri = this.a;
        String str = this.b;
        Throwable th = this.c;
        Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
        if (pairLIZIZ == null) {
            pairLIZIZ = TuplesKt.to("", "");
        }
        String first = pairLIZIZ.getFirst();
        String second = pairLIZIZ.getSecond();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(first);
        sb.append(second);
        C1352140lBJ.LIZ.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("  channel : ");
        sb2.append(first);
        sb2.append("  bundle : ");
        sb2.append(second);
        EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb2));
    }
}
