package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprErrorInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcMonitorEvent;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplateMgr$asyncLogPreExecuteFail$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SlcExprErrorInfo a;
    public final /* synthetic */ SlcTemplateLoadContext b;

    public SlcGeckoTemplateMgr$asyncLogPreExecuteFail$1(SlcExprErrorInfo slcExprErrorInfo, SlcTemplateLoadContext slcTemplateLoadContext) {
        this.a = slcExprErrorInfo;
        this.b = slcTemplateLoadContext;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String message;
        Throwable throwable = this.a.getThrowable();
        if (throwable == null || (message = throwable.getMessage()) == null) {
            message = "";
        }
        HashMap map = new HashMap();
        this.b.LIZ(map);
        map.put("error_code", "compile_expr");
        map.put("error_msg", message);
        map.put("expression", this.a.getExpr());
        SlcGeckoTemplateMgr.INSTANCE.getClass();
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.logEvent("slice_render_error", map);
        }
        SlcTemplateLoadContext slcTemplateLoadContext = this.b;
        slcTemplateLoadContext.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz", slcTemplateLoadContext.LJIILIIL);
        jSONObject.put("template_name", slcTemplateLoadContext.LJIILLIIL);
        jSONObject.put("template_url", slcTemplateLoadContext.LJIILL);
        jSONObject.put("EVENT_PAGE_TECHNOLOGY", "Android");
        jSONObject.put("slice_version", "2.24");
        jSONObject.put("load_from", slcTemplateLoadContext.LJI());
        new SlcMonitorEvent(jSONObject, "express", "expr_error", this.b.LJ(), null, this.b.LIZIZ(), this.a.getExpr(), message, this.a.getThrowable(), null, null, 1552, null).report();
        SlcDebug.assertNotPossible(this.a.getThrowable(), new ALambdaS868S0100000_37(this, 26));
    }
}
