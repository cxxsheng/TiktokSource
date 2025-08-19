package X;

import Y.ARunnableS96S0300000_47;
import android.webkit.WebView;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.1BmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219051BmO implements ISdkToGlueSdk113.RequestDiskCacheCallback {
    public final /* synthetic */ C2219071BmQ LIZ;
    public final /* synthetic */ C2219021BmL LIZIZ;

    public C2219051BmO(C2219021BmL c2219021BmL, C2219071BmQ c2219071BmQ) {
        this.LIZIZ = c2219021BmL;
        this.LIZ = c2219071BmQ;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113.RequestDiskCacheCallback
    public final void onReadFinish(String str, String str2, int i, Map<String, String> map, byte[] bArr) throws JSONException {
        boolean z;
        String str3;
        String url;
        C2219021BmL c2219021BmL = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onImageLoaded - onReadFinish content null?");
        if (bArr == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(String.valueOf(z));
        c2219021BmL.LIZLLL(StringBuilderCache.release(sb), this.LIZ.LIZ);
        if (bArr != null) {
            C2219021BmL c2219021BmL2 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onImageLoaded - content length?");
            sb2.append(String.valueOf(bArr.length));
            c2219021BmL2.LIZLLL(StringBuilderCache.release(sb2), this.LIZ.LIZ);
            if (bArr.length > 0) {
                this.LIZIZ.LIZLLL("onImageLoaded - on content checked：", this.LIZ.LIZ);
                TTExecutors.getIOThreadPool().submit(new ARunnableS96S0300000_47(this, this.LIZ, str, bArr, 0));
                return;
            }
        }
        JsonObject jsonObject = new JsonObject();
        if (bArr == null) {
            str3 = "null";
        } else {
            str3 = "empty";
        }
        jsonObject.addProperty(MiPushMessage.KEY_CONTENT, str3);
        jsonObject.addProperty("statusCode", Integer.valueOf(i));
        jsonObject.addProperty("imageUrl", this.LIZ.LIZ);
        WebView webView = this.LIZIZ.h.get();
        if (webView != null && (url = webView.getUrl()) != null) {
            jsonObject.addProperty("pageUrl", url);
        }
        if (map != null && !map.isEmpty()) {
            JsonObject jsonObject2 = new JsonObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jsonObject2.addProperty(entry.getKey(), entry.getValue());
            }
            jsonObject.add("responseHeaders", jsonObject2);
        }
        C2218981BmH.LJ("ttwebview_content_error", jsonObject.toString());
        C2219021BmL c2219021BmL3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ttwebview content error: ");
        sb3.append(jsonObject.toString());
        c2219021BmL3.LIZLLL(StringBuilderCache.release(sb3), this.LIZ.LIZ);
        this.LIZIZ.j.sendEmptyMessage(202);
    }
}
