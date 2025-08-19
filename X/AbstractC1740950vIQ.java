package X;

import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1740950vIQ {
    public final EmojiChooseParams LIZ;
    public InterfaceC1742070vKE LIZIZ;

    public abstract String LIZIZ();

    public void LIZLLL() {
        this.LIZIZ = null;
    }

    public Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        return null;
    }

    public void LJFF(C1742290vKa reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public abstract void LJI(AbstractC1741360vJ5 abstractC1741360vJ5);

    public List<Emoji> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public void LIZJ(InterfaceC1742070vKE observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZIZ = observer;
    }

    public AbstractC1740950vIQ(EmojiChooseParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }
}
