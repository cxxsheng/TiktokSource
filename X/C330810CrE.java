package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330810CrE extends AbstractC330830CrG<HeaderSliceModel> {
    public final InterfaceC330420Cqb a;
    public View b;

    public C330810CrE(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = headAbility;
    }

    @Override // X.InterfaceC331050Crc
    public final void LJIIIZ(int i, Integer num, Object obj) {
        HeaderSliceModel data = (HeaderSliceModel) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("head-cell-");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        SlcTemplateView slcTemplateView = null;
        if (data.getGeckoSlice() != null) {
            C326100Cjd c326100CjdLIZIZ = this.a.G5().LIZIZ(strRelease, data.getGeckoSlice());
            if (c326100CjdLIZIZ != null) {
                SlcTemplateView slcTemplateView2 = c326100CjdLIZIZ.LIZ.LIZJ;
                if (slcTemplateView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(slcTemplateView2, new ViewGroup.LayoutParams(-1, -1));
                    slcTemplateView = slcTemplateView2;
                }
                this.b = slcTemplateView;
                if (c326100CjdLIZIZ.LIZIZ) {
                    c326100CjdLIZIZ.LIZ.LIZIZ(data.getGeckoSlice(), this.a.G5().LIZ(), null);
                    return;
                }
                return;
            }
            return;
        }
        SlcTemplateViewInfo slcTemplateViewInfoLIZJ = this.a.G5().LIZJ(strRelease, data.getSliceTemplate());
        if (slcTemplateViewInfoLIZJ != null) {
            View view = slcTemplateViewInfoLIZJ.getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
            this.b = view;
            Map<String, Object> sliceTemplateData = data.getSliceTemplateData();
            if (sliceTemplateData != null) {
                slcTemplateViewInfoLIZJ.bindData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", sliceTemplateData)), this.a.getAnchorV4VM().c);
            }
            slcTemplateViewInfoLIZJ.setActionHandler(new ISlcActionHandler() { // from class: X.0CrF
                @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
                public final void handleAction(IAction action, View targetView) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    this.a.a.G5().LIZLLL(action, targetView, null);
                }
            });
            return;
        }
        this.b = null;
    }
}
