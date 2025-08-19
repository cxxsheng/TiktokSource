package X;

import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524470Kao {
    public static final String LIZ(EcTaskItem ecTaskItem) {
        Intrinsics.checkNotNullParameter(ecTaskItem, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ecTaskItem.getTaskKey());
        sb.append('-');
        sb.append(ecTaskItem.getAssetId());
        return StringBuilderCache.release(sb);
    }
}
