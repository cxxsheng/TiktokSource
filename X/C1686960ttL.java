package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardDiggInteractExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardSectionLocationExp;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686960ttL extends C2Section {
    public final InterfaceC1686980ttN i;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        ArrayList arrayList = new ArrayList();
        if (CardSectionLocationExp.LIZ().LIZ() == 5) {
            arrayList.add(new C1686930ttI(new C1686940ttJ(null, R.color.TextSecondary, CardDiggInteractExp.LIZIZ, 11)));
            return arrayList;
        }
        if (CardSectionLocationExp.LIZ().LIZJ() == 5) {
            arrayList.add(new C1686820tt7());
            return arrayList;
        }
        if (CardSectionLocationExp.LIZ().LIZIZ() == 5) {
            arrayList.add(new C1686970ttM(this.i));
        }
        return arrayList;
    }

    public C1686960ttL(InterfaceC1686980ttN durationConfig) {
        Intrinsics.checkNotNullParameter(durationConfig, "durationConfig");
        this.i = durationConfig;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1688400tvf.LIZIZ.getClass();
        return new C1687450tu8(R.id.l30);
    }
}
