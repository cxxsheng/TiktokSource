package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297990jly extends AbstractC1298010jm0 {
    public final Application LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppState(app: ");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1297990jly(Application app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.LIZ = app2;
    }
}
