package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685540tr3 extends C2Section {
    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        FrameLayout frameLayout = new FrameLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, R.id.l4r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.setId(R.id.cv1);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.ad.AdContainerSection.generateSectionView()");
        frameLayout.setVisibility(8);
        c1688390tve.getClass();
        return C1688390tve.LIZ(frameLayout);
    }
}
