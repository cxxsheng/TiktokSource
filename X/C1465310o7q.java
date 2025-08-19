package X;

import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465310o7q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(String str, Object... messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        LIZLLL(6, str, messages);
    }

    public static void LJFF(String str, Object... messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        LIZLLL(4, str, messages);
    }

    public static void LJIIJ(String str, Object... messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        LIZLLL(5, str, messages);
    }

    public static void LIZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("是否可以显示调试悬浮球: ");
        sb.append(z);
        sb.append("，原因: ");
        sb.append(reason);
        ALogger.d("OpenPlatformLog", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("是否可调试当前小插件: ");
        sb.append(z);
        sb.append("，原因: ");
        sb.append(reason);
        ALogger.d("OpenPlatformLog", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String target, String url) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(target);
        sb.append(" 刷新: ");
        sb.append(url);
        ALogger.d("OpenPlatformLog", StringBuilderCache.release(sb));
    }

    public static void LJI(String log, String subTag) {
        String strRelease;
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (subTag.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OpenPlatformLog/");
            sb.append(subTag);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "OpenPlatformLog";
        }
        ALogger.d(strRelease, log);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r10, java.lang.String r11, java.lang.Object[] r12) {
        /*
            r2 = 0
            r5 = 1
            if (r11 == 0) goto L9d
            int r0 = r11.length()
            if (r0 == 0) goto L9d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "OpenPlatformLog/"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L1a:
            int r0 = r12.length
            if (r0 != 0) goto L9b
            r0 = 1
        L1e:
            java.lang.String r6 = ""
            if (r0 != 0) goto L30
            int r0 = r12.length
            if (r0 != r5) goto L3d
            r0 = r12[r2]
            if (r0 == 0) goto L30
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L30
            r6 = r0
        L30:
            r0 = 4
            if (r10 == r0) goto La5
            r0 = 5
            if (r10 == r0) goto La1
            r0 = 6
            if (r10 != r0) goto L3c
            com.bytedance.android.live.core.log.ALogger.e(r7, r6)
        L3c:
            return
        L3d:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.Object r1 = kotlin.collections.ArraysKt.lastOrNull(r12)
            if (r1 == 0) goto L54
            boolean r0 = r1 instanceof com.bytedance.android.live.broadcastgame.opengame.Delimiter
            if (r0 == 0) goto L8e
            com.bytedance.android.live.broadcastgame.opengame.Delimiter r1 = (com.bytedance.android.live.broadcastgame.opengame.Delimiter) r1
            java.lang.String r0 = r1.getValue()
            if (r0 != 0) goto L8f
        L54:
            int r4 = r12.length
            r3 = 0
            r9 = 0
        L57:
            if (r3 >= r4) goto L91
            r1 = r12[r3]
            int r2 = r9 + 1
            int r0 = r6.length()
            if (r0 <= 0) goto L6c
            int r0 = r12.length
            int r0 = r0 - r5
            if (r9 == r0) goto L80
            if (r9 == 0) goto L6c
            r8.append(r6)
        L6c:
            if (r1 == 0) goto L88
            boolean r0 = r1 instanceof java.lang.Throwable
            if (r0 == 0) goto L84
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            java.lang.String r0 = "getStackTraceString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r8.append(r1)
        L80:
            int r3 = r3 + 1
            r9 = r2
            goto L57
        L84:
            r8.append(r1)
            goto L80
        L88:
            java.lang.String r0 = "null"
            r8.append(r0)
            goto L80
        L8e:
            r0 = r6
        L8f:
            r6 = r0
            goto L54
        L91:
            java.lang.String r6 = r8.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            goto L30
        L9b:
            r0 = 0
            goto L1e
        L9d:
            java.lang.String r7 = "OpenPlatformLog"
            goto L1a
        La1:
            com.bytedance.android.live.core.log.ALogger.w(r7, r6)
            return
        La5:
            com.bytedance.android.live.core.log.ALogger.i(r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1465310o7q.LIZLLL(int, java.lang.String, java.lang.Object[]):void");
    }

    public static void LJIIIIZZ(String subTag, String info, Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(info, "info");
        if (t2 instanceof CustomApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(info);
            sb.append(" Api Error. LogId: ");
            CustomApiServerException customApiServerException = (CustomApiServerException) t2;
            sb.append(customApiServerException.getXTtLogId());
            sb.append(" Msg: ");
            sb.append(customApiServerException.getMessage());
            sb.append(" StatusCode: ");
            sb.append(t2);
            sb.append('.');
            LJI(StringBuilderCache.release(sb), subTag);
            return;
        }
        if (t2 instanceof NetworkErrorException) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(info);
            sb2.append(' ');
            sb2.append(t2);
            sb2.append(", statusCode: ");
            NetworkErrorException networkErrorException = (NetworkErrorException) t2;
            sb2.append(networkErrorException.statusCode);
            sb2.append(" msg: ");
            sb2.append(networkErrorException.getMessage());
            LJI(StringBuilderCache.release(sb2), subTag);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(info);
        sb3.append(' ');
        sb3.append(t2);
        sb3.append(" msg: ");
        sb3.append(t2.getMessage());
        LJI(StringBuilderCache.release(sb3), subTag);
    }
}
