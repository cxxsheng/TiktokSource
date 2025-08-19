package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1553840qQd {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb.append(appContextManager.getAppId());
        sb.append("://adx");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("snssdk");
        sb2.append(appContextManager.getAppId());
        sb2.append("://mini_app");
        LIZIZ = StringBuilderCache.release(sb2);
    }
}
