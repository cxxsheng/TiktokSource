package X;

import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.1BAO, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BAO extends C1BAA implements InterfaceC2204151B8g {
    public final String o = "playable_video";

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public String LJJIJIIJIL() {
        return this.o;
    }

    @Override // X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
        mutableList.add(new C1687880tup());
        return mutableList;
    }

    @Override // X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
        C1BAV.LIZIZ(mutableList, Reflection.getOrCreateKotlinClass(C1BA4.class), new C1BA5());
        C2204521B9r.LJIIIZ(this, Reflection.getOrCreateKotlinClass(C1BA5.class));
        mutableList.add(new C1BAM(new C1BAY()));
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

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
        if (C21629519e6.LJJLIIJ(aweme) && C1BCM.LJI(aweme)) {
            return true;
        }
        return false;
    }
}
