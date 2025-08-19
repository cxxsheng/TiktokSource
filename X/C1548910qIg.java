package X;

import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.lynx.components.TemplateApi;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548910qIg implements DynamicComponentFetcher {
    public final boolean a;

    public C1548910qIg() {
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        this.a = boolLIZ.booleanValue();
    }

    @Override // com.lynx.tasm.component.DynamicComponentFetcher
    public final void loadDynamicComponent(final String str, final DynamicComponentFetcher.LoadedHandler loadedHandler) {
        Unit unit;
        InputStream data;
        byte[] bytes;
        if (str != null) {
            WebResourceResponse webResourceResponseInterceptRequest = LiveResourcesDistribution.INSTANCE.interceptRequest(null, str);
            if (webResourceResponseInterceptRequest != null && (data = webResourceResponseInterceptRequest.getData()) != null && (bytes = ByteStreamsKt.readBytes(data)) != null) {
                if (loadedHandler != null) {
                    loadedHandler.onComponentLoaded(bytes, null);
                    unit = Unit.INSTANCE;
                } else {
                    return;
                }
            } else {
                ((TemplateApi) RetrofitUtils.createOkRetrofit(str, null, null, null).create(TemplateApi.class)).getTemplate(str).enqueue(new Callback<TypedInput>() { // from class: X.0qIh
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<TypedInput> call, Throwable t2) throws JSONException {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        DynamicComponentFetcher.LoadedHandler loadedHandler2 = loadedHandler;
                        if (loadedHandler2 != null) {
                            loadedHandler2.onComponentLoaded(null, t2);
                        }
                        C1548910qIg c1548910qIg = this;
                        String str2 = str;
                        c1548910qIg.getClass();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("virtual_aid", "88888");
                        if (c1548910qIg.a) {
                            C1548930qIi.LIZ.LIZIZ(null, "lynx_dynamic_fetch_error", str2, null, null, jSONObject, jSONObject2, 0);
                        } else {
                            C1548930qIi.LIZ.LIZ(null, "lynx_dynamic_fetch_error", str2, null, null, jSONObject, jSONObject2, false);
                        }
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> response) throws IOException {
                        byte[] byteArray;
                        Intrinsics.checkNotNullParameter(response, "response");
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(response.body().in());
                        this.getClass();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                byte[] bArr = new byte[4096];
                                for (int i = bufferedInputStream.read(bArr); i != -1; i = bufferedInputStream.read(bArr)) {
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.com7.lyn105", "tbytar", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                bufferedInputStream.close();
                                byteArrayOutputStream.close();
                                byteArray = new byte[0];
                            }
                            DynamicComponentFetcher.LoadedHandler loadedHandler2 = loadedHandler;
                            if (loadedHandler2 != null) {
                                loadedHandler2.onComponentLoaded(byteArray, null);
                            }
                        } finally {
                            bufferedInputStream.close();
                            byteArrayOutputStream.close();
                        }
                    }
                });
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        if (loadedHandler != null) {
            loadedHandler.onComponentLoaded(null, new Exception("Url is null"));
        }
    }
}
