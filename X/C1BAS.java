package X;

import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.photo.playable.PlayablePhotoPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1BAS, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BAS extends C1BAW implements InterfaceC2204151B8g {
    public final String p = "playable_photos";

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public String LJJIJIIJIL() {
        return this.p;
    }

    @Override // X.C1BAW, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
        mutableList.add(new PlayablePhotoPresenter());
        return mutableList;
    }

    @Override // X.C1BAW, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
        mutableList.add(new C1BAM(new C1BAZ()));
        C2204521B9r.LIZIZ(mutableList, this);
        return mutableList;
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
        if (aweme.getAwemeType() == 68 && !C1975207hj.LIZ(aweme) && C1BCM.LJI(aweme)) {
            return true;
        }
        return false;
    }
}
