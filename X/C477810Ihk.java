package X;

import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0Ihk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477810Ihk extends AbsAsyncApiHandler {
    public final String LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ArrayList arrayList = new ArrayList();
        Object param = apiInvokeInfo.getParam("texts", JSONArray.class);
        if (param instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) param;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String text = jSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(text, "text");
                if (text.length() > 0) {
                    arrayList.add(text);
                }
            }
        } else if (param != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("param ");
            sb.append("text");
            sb.append(" type is not ");
            sb.append("JSONArray");
            sb.append(" type");
            callbackFail(StringBuilderCache.release(sb), 20000, 99, "D");
            return;
        }
        ((SensitiveService) BdpManager.getInst().getService(SensitiveService.class)).detectSensitiveWords(arrayList, new InterfaceC475130IdQ<C477860Ihp>() { // from class: X.0Ihm
            @Override // X.InterfaceC475130IdQ
            public final void LIZ(Object obj, String str, boolean z) {
                List<UnisusSecuritySearchResult> list;
                C477860Ihp c477860Ihp = (C477860Ihp) obj;
                if (DebugUtil.DEBUGLOG) {
                    String str2 = this.LIZ.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("textCheck结果：");
                    sb2.append(z);
                    sb2.append("; ");
                    sb2.append(c477860Ihp);
                    sb2.append("; ");
                    sb2.append(str);
                    BdpLogger.d(str2, StringBuilderCache.release(sb2));
                }
                if (!z) {
                    C477810Ihk c477810Ihk = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("textCheck failed: ");
                    sb3.append(str);
                    c477810Ihk.callbackFail(StringBuilderCache.release(sb3), 10401, 91, "F");
                    return;
                }
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                Long lValueOf = null;
                if (c477860Ihp != null) {
                    list = c477860Ihp.LIZ;
                } else {
                    list = null;
                }
                sandboxJsonObject.put("matches", list);
                if (c477860Ihp != null) {
                    lValueOf = Long.valueOf(c477860Ihp.LIZIZ);
                }
                sandboxJsonObject.put("duration", lValueOf);
                this.LIZ.callbackOk(sandboxJsonObject);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C477810Ihk(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "RegulusAPI-TextCheckApiHandler";
    }
}
