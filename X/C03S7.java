package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.03S7, reason: invalid class name */
/* loaded from: classes12.dex */
public interface C03S7 {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
        sb.append("_preferences");
        LIZ = StringBuilderCache.release(sb);
    }
}
