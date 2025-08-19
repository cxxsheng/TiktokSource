package X;

import com.bytedance.ies.ugc.aweme.book.book.base.LearningScene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19257110Fi {
    public final HashMap<String, String> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public C19257110Fi(LearningScene.ID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = new HashMap<>();
        this.LIZIZ = "";
        this.LIZJ = "";
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
