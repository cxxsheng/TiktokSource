package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p4U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501670p4U {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static void LIZ(int i, String message, String tag, String level, String file, String function) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(function, "function");
        StringBuilder sb = new StringBuilder(message.length() + 100);
        sb.append("[");
        sb.append(file);
        sb.append(", ");
        sb.append(function);
        sb.append(", ");
        sb.append(i);
        sb.append("]");
        sb.append(message);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("web_");
        sb2.append(tag);
        String strRelease = StringBuilderCache.release(sb2);
        switch (level.hashCode()) {
            case 3237038:
                if (level.equals("info")) {
                    UGLogger.INSTANCE.getClass();
                    UGLogger.LIZ.i(strRelease, string);
                    return;
                }
                break;
            case 3641990:
                if (level.equals("warn")) {
                    UGLogger.INSTANCE.getClass();
                    UGLogger.LIZ.w(strRelease, string);
                    return;
                }
                break;
            case 95458899:
                if (level.equals("debug")) {
                    UGLogger.INSTANCE.getClass();
                    UGLogger.LIZ.d(strRelease, string);
                    return;
                }
                break;
            case 96784904:
                if (level.equals("error")) {
                    UGLogger.INSTANCE.getClass();
                    UGLogger.LIZ.e(strRelease, string);
                    return;
                }
                break;
            case 351107458:
                if (level.equals("verbose")) {
                    UGLogger.INSTANCE.getClass();
                    UGLogger.LIZ.v(strRelease, string);
                    return;
                }
                break;
        }
        throw new IllegalArgumentException("Illegal level!");
    }
}
