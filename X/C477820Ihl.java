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
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0Ihl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477820Ihl extends AbsAsyncApiHandler {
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
        ((SensitiveService) BdpManager.getInst().getService(SensitiveService.class)).maskSensitiveWords(arrayList, new InterfaceC475130IdQ<C477850Iho>() { // from class: X.0Ihn
            @Override // X.InterfaceC475130IdQ
            public final void LIZ(Object obj, String str, boolean z) {
                List<String> list;
                List<Long> list2;
                C477850Iho c477850Iho = (C477850Iho) obj;
                if (DebugUtil.DEBUGLOG) {
                    String str2 = this.LIZ.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("textMask结果：");
                    sb2.append(z);
                    sb2.append("; ");
                    sb2.append(c477850Iho);
                    sb2.append("; ");
                    sb2.append(str);
                    BdpLogger.d(str2, StringBuilderCache.release(sb2));
                }
                if (!z) {
                    C477820Ihl c477820Ihl = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("textMask failed: ");
                    sb3.append(str);
                    c477820Ihl.callbackFail(StringBuilderCache.release(sb3), 10401, 91, "F");
                    return;
                }
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                Long lValueOf = null;
                if (c477850Iho != null) {
                    list = c477850Iho.LIZ;
                } else {
                    list = null;
                }
                sandboxJsonObject.put("maskedTexts", list);
                if (c477850Iho != null) {
                    list2 = c477850Iho.LIZIZ;
                } else {
                    list2 = null;
                }
                sandboxJsonObject.put("matchCounts", list2);
                if (c477850Iho != null) {
                    lValueOf = Long.valueOf(c477850Iho.LIZJ);
                }
                sandboxJsonObject.put("duration", lValueOf);
                this.LIZ.callbackOk(sandboxJsonObject);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C477820Ihl(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "RegulusAPI-TextMaskApiHandler";
    }
}
