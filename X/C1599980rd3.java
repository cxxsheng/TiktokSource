package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.barrage.view.StrokeDanmakuTextView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599980rd3 extends AbstractC1601670rfm<C1598170ra8> {
    public final BarrageWidgetContext LIZ;
    public final C1599990rd4 LIZIZ;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1598170ra8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZIZ));
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1598170ra8 c1598170ra8) {
        BarrageWidgetContext barrageWidgetContext;
        InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
        C1599510rcI value;
        C1598170ra8 data = c1598170ra8;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Admin);
        BarrageWidgetContext barrageWidgetContext2 = this.LIZ;
        if (barrageWidgetContext2 != null && !barrageWidgetContext2.isPortrait() && (barrageWidgetContext = this.LIZ) != null && (interfaceC1702406epAl1 = barrageWidgetContext.al1()) != null && (value = interfaceC1702406epAl1.getValue()) != null) {
            entity.LIZ(C1599510rcI.class, value);
        }
        if (data.LIZ.isInsert()) {
            String strLIZ = C1578240r3z.LIZ(data.LIZ);
            long httpSendTime = data.LIZ.getHttpSendTime();
            long receiveTime = data.LIZ.getReceiveTime();
            long startSendTime = data.LIZ.getStartSendTime();
            long apiSuccessTime = data.LIZ.getApiSuccessTime();
            String messageMethod = data.LIZ.getMessageMethod();
            if (messageMethod == null) {
                messageMethod = "--default--";
            }
            entity.LIZ(C1594010rTQ.class, new C1594010rTQ(strLIZ, httpSendTime, receiveTime, startSendTime, apiSuccessTime, messageMethod, 64));
        }
        entity.LIZ(C1598680rax.class, new C1598680rax(data.LIZ.getReceiveTime(), data.LIZ.getConsumeTime(), data.LIZ.getDanmakuReceiveTime()));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rd4] */
    public C1599980rd3(final View templateView, final InterfaceC1144304Sw<C1600370rdg> danmakuSettingConfigSupplier, BarrageWidgetContext barrageWidgetContext) {
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
        this.LIZ = barrageWidgetContext;
        this.LIZIZ = new AbstractC1601810rg0<C1598170ra8, View>(templateView, danmakuSettingConfigSupplier) { // from class: X.0rd4
            public final InterfaceC1144304Sw<C1600370rdg> LJ;
            public final StrokeDanmakuTextView LJFF;
            public final ImageView LJI;
            public final LinearLayout LJII;
            public final int LJIIIIZZ;
            public final int LJIIIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(templateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(templateView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = danmakuSettingConfigSupplier;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._72_res_0x7f0a05a5);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJFF = (StrokeDanmakuTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._73_res_0x7f0a05a6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._71_res_0x7f0a05a4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJII = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                this.LJIIIIZZ = C1621630sBy.LJ(R.color.__res_0x7f061de0);
                this.LJIIIZ = C1621630sBy.LJ(R.color.__res_0x7f061c61);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00ea  */
            @Override // X.InterfaceC1601690rfo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.bytedance.live.artist.render.RenderEntity r10, java.lang.Object r11) {
                /*
                    Method dump skipped, instructions count: 252
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1599990rd4.LIZIZ(com.bytedance.live.artist.render.RenderEntity, java.lang.Object):void");
            }
        };
    }
}
