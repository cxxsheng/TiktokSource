package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverMaskPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686500tsb extends C2Section {
    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf(new CoverMaskPresenter());
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setVisibility(C1687270ttq.LIZ());
        c1688390tve.getClass();
        return C1688390tve.LIZ(duxImageView);
    }
}
