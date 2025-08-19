package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS51S2100000_37;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplateMgr$logError$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SlcTemplateLoadContext a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Throwable c;

    public SlcGeckoTemplateMgr$logError$1(SlcTemplateLoadContext slcTemplateLoadContext, String str, Throwable th) {
        this.a = slcTemplateLoadContext;
        this.b = str;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strJoinToString$default;
        byte[] bArrProvideBytes;
        try {
            Response response = this.a.LJIIIZ;
            if (response != null && (bArrProvideBytes = response.provideBytes()) != null) {
                strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(bArrProvideBytes, (CharSequence) null, (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (Function1) null, 57, (Object) null);
            } else {
                strJoinToString$default = null;
            }
            SlcLogUtil.INSTANCE.e(new ALambdaS51S2100000_37(this, String.valueOf(this.a.LJIIIZ), strJoinToString$default, 2));
            Map<String, ? extends Object> mapLIZLLL = this.a.LIZLLL();
            SlcGeckoTemplateMgr.INSTANCE.getClass();
            SliceRender sliceRender = SliceRender.INSTANCE;
            ISliceRenderConfig config = sliceRender.getConfig();
            if (config != null) {
                config.logEvent("slice_load_template", mapLIZLLL);
            }
            ISliceRenderConfig config2 = sliceRender.getConfig();
            if (config2 != null) {
                config2.logEvent("slice_load_template_error", mapLIZLLL);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.SlcGeckoTemplateMgr$logError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            SlcGeckoTemplateMgr.INSTANCE.getClass();
            ISliceRenderConfig config3 = SliceRender.INSTANCE.getConfig();
            if (config3 != null) {
                config3.ensureNotReachHere(th, "slice gecko reported an error in logs");
            }
        }
    }
}
