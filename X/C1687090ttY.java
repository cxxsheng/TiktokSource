package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverLoadPresenter;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687090ttY extends C2Section {
    public final InterfaceC1687100ttZ i;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CoverLoadPresenter(this.i));
        AbstractC2204171B8i abstractC2204171B8iLJI = this.i.LJI();
        if (abstractC2204171B8iLJI != null) {
            listMutableListOf.add(abstractC2204171B8iLJI);
        }
        return listMutableListOf;
    }

    public C1687090ttY(InterfaceC1687100ttZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.i = config;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView = new MLCoverLoadWithColorImageView(context, null);
        mLCoverLoadWithColorImageView.setId(R.id.rga);
        SceneContextHookUtil.setViewInvokePoint(mLCoverLoadWithColorImageView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverSection.generateSectionView()");
        c1688390tve.getClass();
        return C1688390tve.LIZ(mLCoverLoadWithColorImageView);
    }
}
