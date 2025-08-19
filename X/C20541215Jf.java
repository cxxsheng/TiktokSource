package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20541215Jf {
    public final String LIZ = "sky_eye_dialog_handle_history_repo";
    public final String LIZIZ = "sky_eye_dialog_last_handle_time";
    public final String LIZJ = "sky_eye_dialog_handle_result";
    public final String LIZLLL = "sky_eye_dialog_handle_biz_scene";
    public final String LJ = "sky_eye_dialog_handle_conversation_id";
    public final String LJFF = "sky_eye_dialog_handle_oppo_user_id";
    public final String LJI = "sky_eye_dialog_handle_content";
    public final String LJII = "sky_eye_dialog_handle_intervention_data";
    public final long LJIIIIZZ;

    public final Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public C20541215Jf(long j) {
        this.LJIIIIZZ = j;
    }

    public final String LIZIZ(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append('-');
        sb.append(j);
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
