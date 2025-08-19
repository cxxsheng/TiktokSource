package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggClickPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntPresenter;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ttI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686930ttI extends C2Section {
    public final C1686940ttJ i;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new DiggCntPresenter());
        C1685680trH.LIZ(new DiggClickPresenter(), listMutableListOf, this.i.LJ);
        return listMutableListOf;
    }

    public C1686930ttI(C1686940ttJ diggConfig) {
        Intrinsics.checkNotNullParameter(diggConfig, "diggConfig");
        this.i = diggConfig;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        int iRoundToInt;
        int iRoundToInt2;
        float fIntValue;
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setId(R.id.iv_icon);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntSection.generateSectionView()");
        duxImageView.setImageResource(R.drawable.__res_0x7f0848d2);
        Integer num = this.i.LIZ;
        if (num != null) {
            duxImageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, num.intValue())));
        }
        Integer num2 = this.i.LIZIZ;
        if (num2 != null) {
            iRoundToInt = UtilityKotlinExtentionsKt.getDpInt(num2.intValue());
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        Integer num3 = this.i.LIZIZ;
        if (num3 != null) {
            iRoundToInt2 = UtilityKotlinExtentionsKt.getDpInt(num3.intValue());
        } else {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt2);
        layoutParams.setMarginStart(UtilityKotlinExtentionsKt.getDpInt(8));
        layoutParams.setMarginEnd(UtilityKotlinExtentionsKt.getDpInt(2));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        linearLayout.addView(duxImageView);
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setId(R.id.tv_text);
        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntSection.generateSectionView()");
        duxTextView.setTextColor(ViewExtentionKt.getResToColor(this.i.LIZJ));
        Integer num4 = this.i.LIZLLL;
        if (num4 != null) {
            fIntValue = num4.intValue();
        } else {
            fIntValue = 12.0f;
        }
        duxTextView.setTextSize(fIntValue);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
        linearLayout.addView(duxTextView);
        c1688390tve.getClass();
        return C1688390tve.LIZ(linearLayout);
    }
}
