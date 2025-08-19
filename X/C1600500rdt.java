package X;

import android.app.Application;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessBarrageConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS85S1200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600500rdt extends AbstractC1601670rfm<BusinessConfigure> {
    public final InterfaceC1144304Sw<C1600390rdi> LIZ;
    public final BarrageWidgetContext LIZIZ;
    public final C07OP LIZJ;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(BusinessConfigure data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
        if (interfaceC1773006qDLJIIJ != null) {
            Application applicationLIZ = C442650HHg.LIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
            final BusinessMsgView businessMsgViewLJFF = interfaceC1773006qDLJIIJ.LJFF(applicationLIZ, 0, null);
            if (businessMsgViewLJFF != null) {
                final InterfaceC1144304Sw<C1600390rdi> interfaceC1144304Sw = this.LIZ;
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, new AbstractC1601810rg0<BusinessConfigure, View>(businessMsgViewLJFF, interfaceC1144304Sw) { // from class: X.0rds
                    public final InterfaceC1600530rdw LJ;
                    public final InterfaceC1144304Sw<C1600390rdi> LJFF;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(businessMsgViewLJFF.getView(), DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                        Intrinsics.checkNotNullParameter(businessMsgViewLJFF, "itemView");
                        Intrinsics.checkNotNullParameter(interfaceC1144304Sw, "businessDanmakuSettingConfigSupplier");
                        this.LJ = businessMsgViewLJFF;
                        this.LJFF = interfaceC1144304Sw;
                    }

                    @Override // X.InterfaceC1601690rfo
                    public final void LIZIZ(RenderEntity entity, Object obj) {
                        String string;
                        String strLJIIIIZZ;
                        BusinessConfigure data2 = (BusinessConfigure) obj;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        C1600390rdi c1600390rdi = this.LJFF.get();
                        InterfaceC1600530rdw interfaceC1600530rdw = this.LJ;
                        C1600480rdr c1600480rdr = c1600390rdi.LIZLLL;
                        interfaceC1600530rdw.LIZ(c1600480rdr.LIZ, c1600480rdr.LIZIZ, c1600480rdr.LIZJ, c1600480rdr.LIZLLL, c1600480rdr.LJFF, c1600480rdr.LJ);
                        BusinessResourceConfigure businessResourceConfigure = data2.resourceConfig;
                        if (businessResourceConfigure != null && businessResourceConfigure.barrageConfig != null) {
                            this.LJ.LIZIZ(data2, "business_info_landscape");
                        }
                        String strValueOf = String.valueOf(data2.businessId);
                        BusinessResourceConfigure businessResourceConfigure2 = data2.resourceConfig;
                        String str = "";
                        if (businessResourceConfigure2 == null || (string = Long.valueOf(businessResourceConfigure2.resourceId).toString()) == null) {
                            string = "";
                        }
                        InterfaceC1773006qD interfaceC1773006qDLJIIJ2 = C1756906nc.LJIIJ();
                        if (interfaceC1773006qDLJIIJ2 != null && (strLJIIIIZZ = interfaceC1773006qDLJIIJ2.LJIIIIZZ(Long.valueOf(data2.businessType))) != null) {
                            str = strLJIIIIZZ;
                        }
                        C1598700raz c1598700raz = new C1598700raz(strValueOf, string, str);
                        entity.getClass();
                        entity.LIZ(C1598700raz.class, c1598700raz);
                    }
                }));
                if (listListOf != null) {
                    return listListOf;
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C1600500rdt(C1600720reF businessDanmakuSettingConfigSupplier, BarrageWidgetContext barrageWidgetContext) {
        boolean zIsPortrait;
        boolean zLLJJIJIIJIL;
        Intrinsics.checkNotNullParameter(businessDanmakuSettingConfigSupplier, "businessDanmakuSettingConfigSupplier");
        this.LIZ = businessDanmakuSettingConfigSupplier;
        this.LIZIZ = barrageWidgetContext;
        if (barrageWidgetContext != null) {
            zIsPortrait = barrageWidgetContext.isPortrait();
            zLLJJIJIIJIL = barrageWidgetContext.LLJJIJIIJIL();
        } else {
            zIsPortrait = true;
            zLLJJIJIIJIL = false;
        }
        this.LIZJ = new C07OP(zIsPortrait, zLLJJIJIIJIL);
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, BusinessConfigure businessConfigure) {
        BusinessBarrageConfigure businessBarrageConfigure;
        String schema;
        C1599510rcI value;
        BusinessConfigure data = businessConfigure;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Business);
        BarrageWidgetContext barrageWidgetContext = this.LIZIZ;
        if (barrageWidgetContext != null && !barrageWidgetContext.isPortrait() && (value = this.LIZIZ.al1().getValue()) != null) {
            entity.LIZ(C1599510rcI.class, value);
        }
        BusinessResourceConfigure businessResourceConfigure = data.resourceConfig;
        if (businessResourceConfigure != null && (businessBarrageConfigure = businessResourceConfigure.barrageConfig) != null && (schema = businessBarrageConfigure.getSchema()) != null && schema.length() > 0) {
            C1600510rdu.LIZ(entity, new ALambdaS85S1200000_3(this, schema, data, 1));
        }
    }
}
