package X;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS114S1200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600140rdJ extends AbstractC1601670rfm<C1594050rTU> {
    public final BarrageWidgetContext LIZ;
    public final C1600090rdE LIZIZ;
    public final C07OP LIZJ;
    public int LIZLLL;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1594050rTU data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZIZ));
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1594050rTU c1594050rTU) {
        Integer hoverSecond;
        C1599510rcI value;
        C1594050rTU data = c1594050rTU;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Official);
        BarrageWidgetContext barrageWidgetContext = this.LIZ;
        if (barrageWidgetContext != null && !barrageWidgetContext.isPortrait() && (value = this.LIZ.al1().getValue()) != null) {
            entity.LIZ(C1599510rcI.class, value);
        }
        IBaseLiveMessage message = data.getMessage();
        if (message.isInsert() && message.getHttpSendTime() > 0 && message.getReceiveTime() > message.getHttpSendTime()) {
            entity.LIZ(C1594010rTQ.class, new C1594010rTQ(C1578240r3z.LIZ(message), message.getHttpSendTime(), message.getReceiveTime(), 0L, 0L, (String) null, 120));
        }
        entity.LIZ(C1598680rax.class, new C1598680rax(message.getReceiveTime(), message.getConsumeTime(), 0L, 4));
        ScreenChatMessageContentExt contentExt = data.getContentExt();
        if (contentExt != null && (hoverSecond = contentExt.getHoverSecond()) != null && hoverSecond.intValue() > 0) {
            entity.LIZ(C1600550rdy.class, new C1600550rdy(hoverSecond.intValue() * 1000));
        }
        ScreenChatMessageContentExt contentExt2 = data.getContentExt();
        if (contentExt2 != null) {
            String schema = contentExt2.getSchema();
            if (schema != null && schema.length() > 0) {
                entity.LIZ(C1600560rdz.class, new C1600560rdz(0));
                C1600510rdu.LIZ(entity, new ALambdaS114S1200000_32(entity, this, schema, 9));
            } else {
                entity.LIZ(C1600560rdz.class, new C1600560rdz(-1));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdE] */
    public C1600140rdJ(final View templateView, final InterfaceC1144304Sw<C1600290rdY> danmakuSettingConfigSupplier, BarrageWidgetContext barrageWidgetContext) {
        boolean zIsPortrait;
        boolean zLLJJIJIIJIL;
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
        this.LIZ = barrageWidgetContext;
        this.LIZIZ = new AbstractC1601810rg0<C1594050rTU, View>(templateView, danmakuSettingConfigSupplier) { // from class: X.0rdE
            public final InterfaceC1144304Sw<C1600290rdY> LJ;
            public final View LJFF;
            public final ImageView LJI;
            public final StrokeColorTextView LJII;
            public final ImageView LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(templateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(templateView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = danmakuSettingConfigSupplier;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.container);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.z0x);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._13c_res_0x7f0ab65f);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJII = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.icon);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.LJIIIIZZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                C1594050rTU data = (C1594050rTU) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                C1600290rdY c1600290rdY = this.LJ.get();
                ViewGroup.LayoutParams layoutParams = this.LJI.getLayoutParams();
                if (layoutParams != null) {
                    int i = c1600290rdY.LJ.LIZJ;
                    layoutParams.height = i;
                    layoutParams.width = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, layoutParams);
                }
                this.LJII.setText(C1593990rTO.LIZIZ(data, c1600290rdY.LJ.LIZ));
                List<String> listLIZJ = data.LIZJ();
                if (listLIZJ == null) {
                    listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                }
                int iLJI = data.LJI();
                if (data.LJII() && listLIZJ.size() > 1) {
                    this.LJII.LJIJJLI(C1593990rTO.LIZJ(listLIZJ.get(0)), C1593990rTO.LIZJ(listLIZJ.get(1)));
                } else {
                    this.LJII.setTextColor(iLJI);
                }
                C1600460rdp c1600460rdpLIZ = C1600320rdb.LIZ(data);
                StrokeColorTextView strokeColorTextView = this.LJII;
                strokeColorTextView.LJIJJ(c1600460rdpLIZ.LIZ, c1600460rdpLIZ.LIZIZ);
                float f = c1600460rdpLIZ.LIZ;
                strokeColorTextView.setShadowLayer(f, f, f, c1600460rdpLIZ.LIZJ);
                this.LJII.setTextSize(0, c1600290rdY.LJ.LIZLLL);
                String strLJ = data.LJ();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(strLJ);
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                    View view = this.LJFF;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(60.0f);
                    gradientDrawable.setColors(new int[]{ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 178), ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0)});
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                    view.setBackground(gradientDrawable);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.bin.off16", "bi", "java/lang/Exception", ProfileManager.VERSION);
                }
                LayoutParamExtensionsKt.LJIIJ(this.LJFF, c1600290rdY.LJ.LJFF);
                Bitmap bitmap = data.b;
                if (bitmap != null) {
                    this.LJI.setImageBitmap(bitmap);
                } else {
                    this.LJI.setImageDrawable(null);
                }
                Bitmap bitmap2 = data.d;
                if (bitmap2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(this.LJIIIIZZ);
                    this.LJIIIIZZ.setImageBitmap(bitmap2);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(this.LJIIIIZZ);
                }
            }
        };
        if (barrageWidgetContext != null) {
            zIsPortrait = barrageWidgetContext.isPortrait();
            zLLJJIJIIJIL = barrageWidgetContext.LLJJIJIIJIL();
        } else {
            zIsPortrait = true;
            zLLJJIJIIJIL = false;
        }
        this.LIZJ = new C07OP(zIsPortrait, zLLJJIJIIJIL);
    }
}
