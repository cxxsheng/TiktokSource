package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSelectFontStyleGridLayout;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370980lfh extends C1370970lfg {
    public ViewGroup LJFF;
    public boolean LJI;
    public final C1361360lQB LJII;
    public final /* synthetic */ TextStickerInputLayoutV3 LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3.Font
    public final InterfaceC1371310lgE LIZ() {
        return this.LJII;
    }

    @Override // X.C1370970lfg, com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3.Font
    public final TextFontTypeLayoutConfig LIZIZ() {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJIIIIZZ.getContext(), R.color.__res_0x7f0624e9);
        return new TextFontTypeLayoutConfig(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new TextFontDrawableConfig(-1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, -1), new TextFontDrawableConfig(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0, iRoundToInt, -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0lQB] */
    public C1370980lfh(final TextStickerInputLayoutV3 textStickerInputLayoutV3) {
        super(textStickerInputLayoutV3);
        this.LJIIIIZZ = textStickerInputLayoutV3;
        this.LJII = new InterfaceC1371310lgE() { // from class: X.0lQB
            @Override // X.InterfaceC1371310lgE
            public final void LIZ(C1371380lgL c1371380lgL) {
                AbstractC737950SqM abstractC737950SqM;
                int i;
                this.LIZ.LIZJ.LIZ(c1371380lgL);
                TextStickerInputLayoutV3.Template template = textStickerInputLayoutV3.getTemplate();
                if (template != null && (abstractC737950SqM = template.LIZ) != null) {
                    TextStickerInputLayoutV3.Template template2 = textStickerInputLayoutV3.getTemplate();
                    if (template2 != null) {
                        i = template2.LJFF;
                    } else {
                        i = 0;
                    }
                    abstractC737950SqM.LJIIL(i, null, null, null, c1371380lgL);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3.Font
    public final void LIZLLL(boolean z) {
        if (this.LJIIIIZZ.getCurEffect() == null) {
            super.LIZLLL(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3.Font
    public final void LIZJ(View view) {
        ViewGroup viewGroup;
        boolean z;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dpa);
        } else {
            viewGroup = null;
        }
        this.LJFF = viewGroup;
        Context context = this.LJIIIIZZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = new TextSelectFontStyleGridLayout(context, null, this.LJIIIIZZ.getScene(), 2);
        textSelectFontStyleGridLayout.setFontUIConfig(LIZIZ());
        this.LJI = textSelectFontStyleGridLayout.LIZJ(C0T36.LJIIIIZZ().LJI());
        this.LIZ = textSelectFontStyleGridLayout;
        ViewGroup viewGroup2 = this.LJFF;
        if (viewGroup2 != null) {
            viewGroup2.addView(textSelectFontStyleGridLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        LJI();
        LJ();
        if (BaseTextStickerInputLayoutV3.this.getScene() == 0) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL(z);
    }
}
