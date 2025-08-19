package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121890fBw {
    public final Keva LIZ;
    public String LIZIZ;

    public C1121890fBw() {
        Keva repo = Keva.getRepo("tools_vq_score");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
        String string = repo.getString("vq_score_model_path", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LIZIZ = string;
    }

    public final String LIZ() {
        if (this.LIZIZ.length() > 0 && C1898770zOy.LIZ(this.LIZIZ, false).exists()) {
            return this.LIZIZ;
        }
        C756600TfL.LIZ("getVqScoreModelPath, no exists");
        return null;
    }
}
