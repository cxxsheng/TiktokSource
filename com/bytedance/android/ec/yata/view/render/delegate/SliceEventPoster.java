package com.bytedance.android.ec.yata.view.render.delegate;

import X.C0E62;
import X.C0E63;
import X.C363660E7l;
import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes53.dex */
public final class SliceEventPoster {
    public final YaTaInstance LIZ;

    public SliceEventPoster(YaTaInstance yaTaInstance) {
        this.LIZ = yaTaInstance;
    }

    public final void onReceiveSliceEvent(IAction iAction, View view, Map<String, ? extends Object> map) {
        String str;
        String type = iAction.getType();
        Map<String, Object> params = iAction.getParams();
        if (params == null) {
            params = MapsKt__MapsKt.emptyMap();
        }
        if (map == null) {
            YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
            C363660E7l c363660E7l = new C363660E7l(2101, "EVENT_HANDLE_SLICE_DATA_MIS_ERROR");
            c363660E7l.LIZJ();
            c363660E7l.LIZ("extra_is_null");
            c363660E7l.LJIIJ(type);
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = "Slice传递过来的extra数据为null";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(79);
            yaTaLog.getClass();
            YaTaLog.LIZJ("EventPoster", aFLambdaS304S0000000_8);
            return;
        }
        Object obj = map.get("SliceEventPosterKEY");
        if (obj == null) {
            YataErrorManager yataErrorManagerLIZLLL2 = this.LIZ.LIZLLL();
            C363660E7l c363660E7l2 = new C363660E7l(2101, "EVENT_HANDLE_SLICE_DATA_MIS_ERROR");
            c363660E7l2.LIZJ();
            c363660E7l2.LIZ("render_data_in_extra_is_null");
            c363660E7l2.LJIIJ(type);
            c363660E7l2.LJIIIZ = true;
            c363660E7l2.LJIIJ = "Slice的extra数据中没有节点数据";
            yataErrorManagerLIZLLL2.LIZIZ(c363660E7l2);
            YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_82 = AFLambdaS304S0000000_8.get$arr$(80);
            yaTaLog2.getClass();
            YaTaLog.LIZJ("EventPoster", aFLambdaS304S0000000_82);
            return;
        }
        if (!(obj instanceof RenderNode)) {
            obj = null;
        }
        RenderNode renderNode = (RenderNode) obj;
        if (renderNode != null) {
            C0E63 c0e63 = C0E62.LIZIZ;
            YaTaInstance yaTaInstance = this.LIZ;
            String str2 = renderNode.LJFF;
            if (params.get("slc_exposure_ratio") != null) {
                str = "slice_on_exposure";
            } else {
                str = "slice";
            }
            this.LIZ.LJIIJJI().LJII(C0E63.LIZIZ(c0e63, yaTaInstance, view, str2, type, params, str, null, false, 448));
            return;
        }
        YataErrorManager yataErrorManagerLIZLLL3 = this.LIZ.LIZLLL();
        C363660E7l c363660E7l3 = new C363660E7l(2101, "EVENT_HANDLE_SLICE_DATA_MIS_ERROR");
        c363660E7l3.LIZJ();
        c363660E7l3.LIZ("data_to_renderNode_is_failed");
        c363660E7l3.LJIIJ(type);
        c363660E7l3.LJIIIZ = true;
        c363660E7l3.LJIIJ = "Slice extra中存储的data数据不是RenderNode类型";
        yataErrorManagerLIZLLL3.LIZIZ(c363660E7l3);
        YaTaLog yaTaLog3 = YaTaLog.INSTANCE;
        AFLambdaS304S0000000_8 aFLambdaS304S0000000_83 = AFLambdaS304S0000000_8.get$arr$(81);
        yaTaLog3.getClass();
        YaTaLog.LIZJ("EventPoster", aFLambdaS304S0000000_83);
    }
}
