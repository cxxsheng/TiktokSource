package X;

import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardControl;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGB {
    public final String LIZ;
    public final Card LIZIZ;
    public final Long LIZJ;
    public final CardControl LIZLLL;
    public final CardScene LJ;
    public String LJFF;

    public C0FGB() {
        this(null, 63);
    }

    public final long LIZ() {
        Long l;
        CardControl cardControl = this.LIZLLL;
        if (cardControl != null && (l = cardControl.LIZ) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public /* synthetic */ C0FGB(CardScene cardScene, int i) {
        this(null, null, null, null, (i & 32) != 0 ? CardScene.NAN : cardScene);
    }

    public C0FGB(String str, Card card, Long l, CardControl cardControl, CardScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = str;
        this.LIZIZ = card;
        this.LIZJ = l;
        this.LIZLLL = cardControl;
        this.LJ = scene;
        this.LJFF = String.valueOf(hashCode());
    }
}
