package X;

import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1685510tr0 extends C2Section {
    public final ViewGroup.LayoutParams i;

    public abstract int LJJIJIIJI();

    public abstract int LJJIJIIJIL();

    public AbstractC1685510tr0(ViewGroup.LayoutParams config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.i = config;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, this.i);
        duxImageView.setId(LJJIJIIJIL());
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.ImageViewSection.generateSectionView()");
        duxImageView.setImageResource(LJJIJIIJI());
        c1688390tve.getClass();
        return C1688390tve.LIZ(duxImageView);
    }
}
