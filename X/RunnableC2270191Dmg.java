package X;

import android.net.Uri;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.JSModuleWrapper;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2270191Dmg implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractSchemaFromDolphin a;
    public final /* synthetic */ C2269391DlO b;

    public RunnableC2270191Dmg(AbstractSchemaFromDolphin abstractSchemaFromDolphin, C2269391DlO c2269391DlO) {
        this.a = abstractSchemaFromDolphin;
        this.b = c2269391DlO;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        JSModule module;
        TransferModule transferModule;
        JSModuleManager moduleManager;
        JSModuleWrapper module2;
        String queryParameter;
        if (!this.a.LJ().LIZIZ) {
            this.a.LJ().LIZIZ = true;
            C2269391DlO c2269391DlO = this.b;
            Uri uriBuild = c2269391DlO.LIZJ;
            if (c2269391DlO.LIZLLL && (queryParameter = uriBuild.getQueryParameter("url")) != null) {
                C2269391DlO c2269391DlO2 = this.b;
                if (queryParameter.length() > 0) {
                    String strDecode = URLDecoder.decode(queryParameter, "UTF-8");
                    Uri uriBuild2 = c2269391DlO2.LIZJ;
                    Lazy lazy = ToolsKt.LIZ;
                    Intrinsics.checkNotNullParameter(uriBuild2, "<this>");
                    if (uriBuild2.isHierarchical()) {
                        Uri.Builder builderClearQuery = uriBuild2.buildUpon().clearQuery();
                        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
                        for (String str : uriBuild2.getQueryParameterNames()) {
                            if (!Intrinsics.areEqual(str, "url")) {
                                Iterator<String> it = uriBuild2.getQueryParameters(str).iterator();
                                while (it.hasNext()) {
                                    builderClearQuery.appendQueryParameter(str, it.next());
                                }
                            }
                        }
                        uriBuild2 = builderClearQuery.build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
                    }
                    uriBuild = uriBuild2.buildUpon().appendQueryParameter("url", strDecode).build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                }
            }
            C1029870cnW.LIZIZ(this.b.LIZ, uriBuild);
            AbstractSchemaFromDolphin abstractSchemaFromDolphin = this.a;
            Function0<Unit> function0 = this.b.LJFF;
            abstractSchemaFromDolphin.getClass();
            AbstractSchemaFromDolphin.LIZJ(function0);
            this.a.LIZLLL().LIZIZ = true;
            ECTransferInterceptorEvent eCTransferInterceptorEventLIZLLL = this.a.LIZLLL();
            eCTransferInterceptorEventLIZLLL.getClass();
            eCTransferInterceptorEventLIZLLL.LIZJ = "time out";
            this.a.LIZLLL().LIZ();
            JsWorker jsWorker = this.a.LIZ;
            if (jsWorker != null && (moduleManager = jsWorker.getModuleManager()) != null && (module2 = moduleManager.getModule("TransferModule")) != null) {
                module = module2.getModule();
            } else {
                module = null;
            }
            if ((module instanceof TransferModule) && (transferModule = (TransferModule) module) != null) {
                transferModule.setEvent(null);
                transferModule.setParams(null);
            }
        }
    }
}
