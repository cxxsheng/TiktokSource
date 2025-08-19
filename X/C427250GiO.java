package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;

/* renamed from: X.0GiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427250GiO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str) {
        if (i == 0) {
            RuntimeBehaviorManager.LJIIIIZZ("draft_save_success");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(i);
        sb.append(" msg: ");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        RuntimeBehaviorManager.LJ("draft_save_error", StringBuilderCache.release(sb), null, 12);
    }
}
