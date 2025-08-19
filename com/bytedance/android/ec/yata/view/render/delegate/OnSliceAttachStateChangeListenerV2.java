package com.bytedance.android.ec.yata.view.render.delegate;

import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

/* loaded from: classes50.dex */
public final class OnSliceAttachStateChangeListenerV2 implements View.OnAttachStateChangeListener {
    public final YaTaInstance a;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    public OnSliceAttachStateChangeListenerV2(YaTaInstance yaTaInstance) {
        this.a = yaTaInstance;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object tag;
        Object obj;
        Object obj2 = null;
        if (view != null) {
            tag = view.getTag(R.id._5e3_res_0x7f0acbc5);
        } else {
            tag = null;
        }
        if (!(tag instanceof SlcTemplateViewInfo)) {
            tag = null;
        }
        SlcTemplateViewInfo slcTemplateViewInfo = (SlcTemplateViewInfo) tag;
        if (slcTemplateViewInfo != null) {
            Map<String, Object> extra = slcTemplateViewInfo.getExtra();
            if (extra != null) {
                obj = extra.get("SliceEventPosterKEY");
            } else {
                obj = null;
            }
            if (obj instanceof RenderNode) {
                obj2 = obj;
            }
            RenderNode renderNode = (RenderNode) obj2;
            if (renderNode != null) {
                this.a.LJ().LIZIZ().LIZLLL(renderNode);
                return;
            }
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS351S0000000_53 aFLambdaS351S0000000_53 = AFLambdaS351S0000000_53.get$arr$(3);
            yaTaLog.getClass();
            YaTaLog.LJIIIZ("SliceYaTaRenderDelegateV2", aFLambdaS351S0000000_53);
            return;
        }
        YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
        AFLambdaS351S0000000_53 aFLambdaS351S0000000_532 = AFLambdaS351S0000000_53.get$arr$(4);
        yaTaLog2.getClass();
        YaTaLog.LJIIIZ("SliceYaTaRenderDelegateV2", aFLambdaS351S0000000_532);
    }
}
