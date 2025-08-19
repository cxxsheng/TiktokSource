package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12EG, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LogUtil.LIZIZ("UnityStateResolver", "handleUnityState: state invalid");
            return;
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleUnityState: ");
        sb.append(str);
        LogUtil.LIZ("UnityStateResolver", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(str, "NONE")) {
            C19794512Qa.LIZ();
        } else {
            if (!Intrinsics.areEqual(str, "INITIALIZED")) {
                return;
            }
            C12R8.LJFF();
        }
    }
}
