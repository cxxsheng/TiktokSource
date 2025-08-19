package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttapkdiffpatch.applier.ApplyPatchFailException;

/* renamed from: X.19wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21744019wZ {
    public static InterfaceC21744219wb LIZ;

    public static void LIZ(String str, String str2) throws ApplyPatchFailException {
        if (!C19586911dQ.LIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("require not empty: ");
        sb.append(str2);
        throw new ApplyPatchFailException(2009, StringBuilderCache.release(sb));
    }
}
