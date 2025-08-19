package X;

import android.app.ActivityManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246490iQu {
    public static String LIZ(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (runningAppProcessInfo == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processName:");
        sb.append(runningAppProcessInfo.processName);
        sb.append(",pkgList:");
        String[] strArr = runningAppProcessInfo.pkgList;
        Intrinsics.checkExpressionValueIsNotNull(strArr, "info.pkgList");
        sb.append(ArraysKt___ArraysKt.joinToString$default(strArr, "｜", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        sb.append(",importance:");
        sb.append(runningAppProcessInfo.importance);
        sb.append(",importanceReasonCode:");
        sb.append(runningAppProcessInfo.importanceReasonCode);
        sb.append(",pid:");
        sb.append(runningAppProcessInfo.pid);
        sb.append(",uid:");
        sb.append(runningAppProcessInfo.uid);
        sb.append(",lru:");
        sb.append(runningAppProcessInfo.lru);
        sb.append(",lastTrimLevel:");
        sb.append(runningAppProcessInfo.lastTrimLevel);
        return StringBuilderCache.release(sb);
    }
}
