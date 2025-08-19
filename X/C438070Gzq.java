package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Gzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438070Gzq {
    public static final List<InterfaceC437820GzR> LIZ = new CopyOnWriteArrayList();

    public static String LIZ(Application application) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(application.getPackageName());
        sb.append(".kill.");
        sb.append("push");
        return StringBuilderCache.release(sb);
    }
}
