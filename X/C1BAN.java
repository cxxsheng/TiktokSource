package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.live.LivePlayerPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.live.LiveRadiusPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.live.genre.LiveDynamicGenrePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1BAN, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BAN extends C1BAA implements InterfaceC2204151B8g {
    public final String o = "playable_live";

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
        mutableList.add(new C1BB8());
        return mutableList;
    }

    @Override // X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
        C1BAV.LIZIZ(mutableList, Reflection.getOrCreateKotlinClass(C1BA4.class), new C2Section() { // from class: X.1BA8
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new LivePlayerPresenter(), new LiveRadiusPresenter()});
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d111a);
            }
        });
        C2204521B9r.LJIIIZ(this, Reflection.getOrCreateKotlinClass(C1BA8.class));
        mutableList.add(new C1BAM(new LiveDynamicGenrePresenter()));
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
        return C2204521B9r.LJ(aweme);
    }
}
