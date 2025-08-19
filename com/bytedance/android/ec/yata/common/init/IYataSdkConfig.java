package com.bytedance.android.ec.yata.common.init;

import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IYataSdkConfig {

    public static final class DefaultImpls {
    }

    void LIZ(String str, JSONObject jSONObject);

    Map<String, Integer> LIZIZ();

    String getAppVersion();

    Map<String, Object> getReportConfig();

    boolean isDebugOrLocalTest();

    @Deprecated(message = "只允许YataLog调用", replaceWith = @ReplaceWith(expression = "YataLog", imports = {}))
    IYataLogInterface log();
}
