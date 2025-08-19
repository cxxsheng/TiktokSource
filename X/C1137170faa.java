package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0faa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137170faa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str, String str2) {
        InterfaceC1137180fab interfaceC1137180fab;
        C1137220faf c1137220faf = C1137260faj.LIZ;
        if (c1137220faf != null && (interfaceC1137180fab = c1137220faf.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TASK_LOG_");
            sb.append(str);
            interfaceC1137180fab.LJFF(StringBuilderCache.release(sb), str2);
        }
    }
}
