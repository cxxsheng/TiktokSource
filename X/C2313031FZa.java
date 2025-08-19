package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313031FZa {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("aigc_sticker");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static String LJFF() {
        return C2268221DjV.LIZ().getAccountService().getCurrentUserID();
    }

    public static String LJ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_id_");
        sb.append(LJFF());
        String string = keva.getString(StringBuilderCache.release(sb), null);
        if (string != null && string.length() == 0) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigc_sticker_task_id_");
        sb2.append(LJFF());
        return keva.getString(StringBuilderCache.release(sb2), null);
    }

    public static String LIZIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_draft_");
        sb.append(taskId);
        sb.append('_');
        sb.append(LJFF());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static int LIZJ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_status_");
        sb.append(taskId);
        sb.append('_');
        sb.append(LJFF());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static String LIZLLL(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_user_id_");
        sb.append(taskId);
        sb.append('_');
        sb.append(LJFF());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_status_");
        sb.append(taskId);
        sb.append('_');
        sb.append(LJFF());
        keva.erase(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigc_sticker_task_progress_");
        sb2.append(taskId);
        sb2.append('_');
        sb2.append(LJFF());
        keva.erase(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("aigc_sticker_task_draft_");
        sb3.append(taskId);
        sb3.append('_');
        sb3.append(LJFF());
        keva.erase(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("aigc_sticker_task_user_id_");
        sb4.append(taskId);
        sb4.append('_');
        sb4.append(LJFF());
        keva.erase(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("aigc_sticker_task_id_");
        sb5.append(LJFF());
        keva.erase(StringBuilderCache.release(sb5));
    }

    public static void LJI(int i, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_progress_");
        sb.append(taskId);
        sb.append('_');
        sb.append(LJFF());
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public static void LJII(String taskId, int i) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set taskId: ");
        sb.append(taskId);
        sb.append(", status: ");
        sb.append(i);
        C1G59.LJIILIIL(c0ge0, StringBuilderCache.release(sb));
        Keva keva = LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigc_sticker_task_status_");
        sb2.append(taskId);
        sb2.append('_');
        sb2.append(LJFF());
        keva.storeInt(StringBuilderCache.release(sb2), i);
    }
}
