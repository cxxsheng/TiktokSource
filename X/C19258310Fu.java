package X;

import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19258310Fu {
    public final LearningScene.ID LIZ;
    public final HashMap<String, String> LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;

    public final LearningScene LIZ() {
        return new LearningScene(this.LIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LIZIZ);
    }

    public C19258310Fu(LearningScene.ID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = "";
    }
}
