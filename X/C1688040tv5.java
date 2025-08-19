package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688040tv5 extends C2Section {
    public final InterfaceC1688340tvZ i;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C1688540tvt(this.i));
    }

    public C1688040tv5(InterfaceC1688340tvZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.i = config;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setId(R.id.b8m);
        SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.title.TitleSection.generateSectionView()");
        appCompatTextView.setTextSize(14.0f);
        appCompatTextView.setLineHeight(UtilityKotlinExtentionsKt.LIZJ(20));
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        appCompatTextView.setTextColor(ViewExtentionKt.getResToColor(R.color.TextPrimary));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new ViewGroup.LayoutParams(-1, -2));
        c1688390tve.getClass();
        return C1688390tve.LIZ(appCompatTextView);
    }
}
