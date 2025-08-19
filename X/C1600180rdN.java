package X;

import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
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
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS114S1200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600180rdN extends AbstractC1601670rfm<C1594050rTU> {
    public final C1600110rdG LIZ;
    public final C07OP LIZIZ;
    public int LIZJ;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1594050rTU data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZ));
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1594050rTU c1594050rTU) {
        C1594050rTU data = c1594050rTU;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Official);
        ScreenChatMessageContentExt contentExt = data.getContentExt();
        if (contentExt != null) {
            Integer hoverSecond = contentExt.getHoverSecond();
            if (hoverSecond != null && hoverSecond.intValue() > 0) {
                entity.LIZ(C1600550rdy.class, new C1600550rdy(hoverSecond.intValue() * 1000));
            }
            String schema = contentExt.getSchema();
            if (schema != null && schema.length() > 0) {
                entity.LIZ(C1600560rdz.class, new C1600560rdz(0));
                C1600510rdu.LIZ(entity, new ALambdaS114S1200000_32(entity, this, schema, 10));
            } else {
                entity.LIZ(C1600560rdz.class, new C1600560rdz(-1));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdG] */
    public C1600180rdN(final View templateView, C1601090req danmakuSettingConfigSupplier, BarrageWidgetContext barrageWidgetContext) {
        boolean zIsPortrait;
        boolean zLLJJIJIIJIL;
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
        this.LIZ = new AbstractC1601810rg0<C1594050rTU, View>(templateView) { // from class: X.0rdG
            public final LinearLayout LJ;
            public final ImageView LJFF;
            public final StrokeColorTextView LJI;
            public final ImageView LJII;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(templateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(templateView, "itemView");
                this.LJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.r___res_0x7f0a78d1);
                this.LJFF = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._3_p_res_0x7f0ac49d);
                this.LJI = (StrokeColorTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.bpo);
                this.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.icon);
            }

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                C1594050rTU data = (C1594050rTU) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                GradientDrawable gradientDrawable = null;
                C1600300rdZ c1600300rdZ = new C1600300rdZ(null, BarrageSettingFont.PORTRAIT, 100.0f);
                this.LJI.setText(C1593990rTO.LIZIZ(data, c1600300rdZ.LIZLLL.LIZ));
                int i = 0;
                this.LJI.setTextSize(0, c1600300rdZ.LIZLLL.LIZ);
                this.LJI.setTypeface(Typeface.DEFAULT_BOLD);
                LinearLayout linearLayout = this.LJ;
                if (data.LIZIZ()) {
                    String strLJ = data.LJ();
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(strLJ);
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                        gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(50.0f);
                        gradientDrawable.setColors(new int[]{ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 76), ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 76)});
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                        Paint paint = new Paint(1);
                        paint.setShader(new LinearGradient(0.0f, 1.0f, 1.0f, 1.0f, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DDAE6FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DBAD1FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DCFDFFF")}, new float[]{0.0f, 0.48f, 1.0f}, Shader.TileMode.CLAMP));
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(1));
                        Field declaredField = GradientDrawable.class.getDeclaredField("mStrokePaint");
                        declaredField.setAccessible(true);
                        declaredField.set(gradientDrawable, paint);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.ut.bar8", "goff2badra1", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("BarrageUtils", e);
                        gradientDrawable = null;
                    }
                }
                linearLayout.setBackground(gradientDrawable);
                float[] fArr = {0.0f, 1.0f};
                String[] strArr = {"#EDF4FF", "#CDD5FF"};
                ArrayList arrayList = new ArrayList(2);
                do {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strArr[i])));
                    i++;
                } while (i < 2);
                this.LJI.LJIL(CollectionsKt___CollectionsKt.toIntArray(arrayList), fArr);
                this.LJI.LJIJJ(0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) ArraysKt___ArraysKt.first(c1600300rdZ.LIZLLL.LIZLLL)));
                this.LJFF.setImageDrawable(null);
                UtilityKotlinExtentionsKt.LJIJI(this.LJFF);
                Bitmap bitmap = data.d;
                if (bitmap != null) {
                    UtilityKotlinExtentionsKt.LJIL(this.LJII);
                    this.LJII.setImageBitmap(bitmap);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(this.LJII);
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
        this.LIZIZ = new C07OP(zIsPortrait, zLLJJIJIIJIL);
    }
}
