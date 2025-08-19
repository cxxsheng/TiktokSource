package X;

import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600220rdR extends AbstractC1601670rfm<C1598800rb9> {
    public final BarrageWidgetContext LIZ;
    public final C1600100rdF LIZIZ;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1598800rb9 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZIZ));
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1598800rb9 data) {
        BarrageWidgetContext barrageWidgetContext;
        InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
        C1599510rcI value;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Normal);
        BarrageWidgetContext barrageWidgetContext2 = this.LIZ;
        if (barrageWidgetContext2 != null && !barrageWidgetContext2.isPortrait() && (barrageWidgetContext = this.LIZ) != null && (interfaceC1702406epAl1 = barrageWidgetContext.al1()) != null && (value = interfaceC1702406epAl1.getValue()) != null) {
            entity.LIZ(C1599510rcI.class, value);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdF] */
    public C1600220rdR(final View templateView, final InterfaceC1144304Sw<C1600300rdZ> danmakuSettingConfigSupplier, BarrageWidgetContext barrageWidgetContext) {
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
        this.LIZ = barrageWidgetContext;
        this.LIZIZ = new AbstractC1601810rg0<C1598800rb9, View>(templateView, danmakuSettingConfigSupplier) { // from class: X.0rdF
            public final InterfaceC1144304Sw<C1600300rdZ> LJ;
            public final LinearLayout LJFF;
            public final ImageView LJI;
            public final StrokeColorTextView LJII;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(templateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(templateView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = danmakuSettingConfigSupplier;
                this.LJFF = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.r___res_0x7f0a78d1);
                this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._3_p_res_0x7f0ac49d);
                this.LJII = (StrokeColorTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.bpo);
            }

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                TextPaint paint;
                C1598800rb9 data = (C1598800rb9) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                C1600300rdZ c1600300rdZ = this.LJ.get();
                this.LJII.setText(data.LIZ);
                this.LJII.setTextSize(0, c1600300rdZ.LIZLLL.LIZ);
                this.LJII.setTypeface(Typeface.DEFAULT_BOLD);
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) ArraysKt___ArraysKt.first(c1600300rdZ.LIZLLL.LIZJ));
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) ArraysKt___ArraysKt.first(c1600300rdZ.LIZLLL.LIZLLL));
                Integer num = data.LIZLLL;
                if (num != null) {
                    this.LJFF.setBackgroundResource(num.intValue());
                } else {
                    this.LJFF.setBackground(data.LJ);
                }
                String[] strArr = data.LJFF;
                if (strArr != null) {
                    if (strArr.length == 1) {
                        this.LJII.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) ArraysKt___ArraysKt.first(strArr)));
                    } else {
                        float[] fArr = data.LJI;
                        if (fArr != null && fArr.length == strArr.length) {
                            ArrayList arrayList = new ArrayList(strArr.length);
                            for (String str : strArr) {
                                arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)));
                            }
                            this.LJII.LJIL(CollectionsKt___CollectionsKt.toIntArray(arrayList), fArr);
                        }
                    }
                } else {
                    this.LJII.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
                String[] strArr2 = data.LJII;
                if (strArr2 != null) {
                    this.LJII.LJIJJ(C1621630sBy.LIZJ(0.5f), -1);
                    if (strArr2.length == 1) {
                        this.LJII.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) ArraysKt___ArraysKt.first(strArr2)));
                    } else {
                        float[] fArr2 = data.LJIIIIZZ;
                        if (fArr2 != null && fArr2.length == strArr2.length) {
                            ArrayList arrayList2 = new ArrayList(strArr2.length);
                            for (String str2 : strArr2) {
                                arrayList2.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)));
                            }
                            StrokeColorTextView strokeColorTextView = this.LJII;
                            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                            strokeColorTextView.getClass();
                            Intrinsics.checkNotNullParameter(intArray, "intArray");
                            strokeColorTextView.g = new LinearGradient(0.0f, 0.0f, strokeColorTextView.getPaint().measureText(strokeColorTextView.getText(), 0, strokeColorTextView.getText().length()), 0.0f, intArray, fArr2, Shader.TileMode.CLAMP);
                            AppCompatTextView outlineTextView = strokeColorTextView.getOutlineTextView();
                            if (outlineTextView != null && (paint = outlineTextView.getPaint()) != null) {
                                paint.setShader(strokeColorTextView.g);
                            }
                        }
                    }
                } else {
                    this.LJII.LJIJJ(0.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                }
                Bitmap bitmap = data.LJIIIZ;
                if (bitmap != null) {
                    this.LJI.setImageBitmap(bitmap);
                    return;
                }
                Integer num2 = data.LIZIZ;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    LayoutParamExtensionsKt.LJIIJ(this.LJI, c1600300rdZ.LIZLLL.LIZIZ);
                    LayoutParamExtensionsKt.LJIILL(this.LJI, c1600300rdZ.LIZLLL.LIZIZ);
                    this.LJI.setImageResource(iIntValue);
                    this.LJI.setAlpha(c1600300rdZ.LIZJ / 100.0f);
                    return;
                }
                this.LJI.setImageDrawable(null);
                UtilityKotlinExtentionsKt.LJIJI(this.LJI);
            }
        };
    }
}
