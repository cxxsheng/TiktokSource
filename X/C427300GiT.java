package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427300GiT {
    @JvmStatic
    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "disk is full", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "No space left on device", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static void LIZ(String retCode) {
        Intrinsics.checkNotNullParameter(retCode, "retCode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[checkCopyRetCode]: retCode = ");
        sb.append(retCode);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(retCode, "success")) {
        } else {
            throw new DraftCopyException(retCode);
        }
    }
}
