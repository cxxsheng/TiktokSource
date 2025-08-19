package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.context.SlcHook;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896230zKs {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public static void LIZ(final C1896230zKs c1896230zKs, final SlcTemplateContext slcTemplateContext, Throwable th, boolean z, int i) {
        final boolean z2 = z;
        final Throwable th2 = th;
        if ((i & 2) != 0) {
            th2 = null;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        final SlcRenderContext renderContext = slcTemplateContext.getRenderContext();
        SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcErrorEvent$report$$inlined$logErrorEvent$slice_render_release$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "slice_sdk_error";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                HashMap map = new HashMap();
                map.put(PushMessageHelper.ERROR_TYPE, c1896230zKs.LIZ);
                map.put("error_code", c1896230zKs.LIZIZ);
                map.put("error_desc", c1896230zKs.LIZJ);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("unique_node_id", slcTemplateContext.getUniqueNodeId());
                jSONObject.put("expression", c1896230zKs.LIZLLL);
                jSONObject.put("gecko_error_code", c1896230zKs.LJ);
                jSONObject.put("gecko_error_msg", c1896230zKs.LJFF);
                map.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
                SlcTemplateContext slcTemplateContext2 = slcTemplateContext;
                slcEventHelper.getClass();
                SlcEventHelper.LIZ(slcTemplateContext2, map, null, null);
                if (!z2) {
                    Throwable th3 = th2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errorCode:");
                    sb.append(c1896230zKs.LIZIZ);
                    sb.append(',');
                    sb.append(slcTemplateContext.getRenderContext().getBiz());
                    sb.append(',');
                    sb.append(slcTemplateContext.getTemplateName());
                    SlcDebug.ensureNotReachHere(th3, StringBuilderCache.release(sb));
                }
                SlcLogUtil.INSTANCE.e(new ALambdaS921S0100000_37(map, 6));
                ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                if (config != null) {
                    config.logEvent(this.b, map);
                }
                SlcHook hook = renderContext.getHook();
                if (hook != null) {
                    hook.LIZIZ();
                }
            }
        });
    }

    public C1896230zKs(String str, String str2, String str3, String str4, Integer num, String str5, int i) {
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        num = (i & 16) != 0 ? null : num;
        str5 = (i & 32) != 0 ? null : str5;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = str5;
    }
}
