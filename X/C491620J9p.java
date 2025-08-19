package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491620J9p implements BdpShareCallback {
    public static final /* synthetic */ int LIZLLL = 0;
    public final BdpAppContext LIZ;
    public String LIZIZ;
    public String LIZJ;

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onProcess(BdpShareCallback.ProcessResult processResult) {
        Intrinsics.checkNotNullParameter(processResult, "processResult");
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, boolean z3, String str3) {
    }

    public C491620J9p(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onCancel(String str) {
        BdpLogger.i("ScreenshotShareHelper", "截屏分享 onCancel");
        C482310Ip0.LJJJ(this.LIZ, null, "screenshot", null, this.LIZIZ, "cancel", null, null, null, 0, this.LIZJ);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onFail(String str, JSONArray jSONArray) {
        BdpLogger.i("ScreenshotShareHelper", "截屏分享 onFail");
        C482310Ip0.LJJJ(this.LIZ, null, "screenshot", null, this.LIZIZ, "fail", str, null, null, 0, this.LIZJ);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onSuccess(String str, JSONArray jSONArray) {
        BdpLogger.i("ScreenshotShareHelper", "截屏分享 onSuccess");
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.sha.ScreenshotShareHelper", "osu", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse share result json err:");
                sb.append(e);
                BdpLogger.e("ScreenshotShareHelper", StringBuilderCache.release(sb));
            }
        }
        C482310Ip0.LJJJ(this.LIZ, null, "screenshot", null, this.LIZIZ, "success", null, jSONObject.optString("share_type"), jSONObject.optString("to_user_id"), jSONObject.optInt("share_num"), this.LIZJ);
    }

    public static Bundle LIZ(BdpAppContext bdpAppContext, String str) {
        String string = new Uri.Builder().scheme("sslocal").authority(SchemaInfo.Host.MICROGAME.getValue()).appendQueryParameter(Constants.APP_ID, bdpAppContext.getAppInfo().getAppId()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "Builder()\n            .s…)\n            .toString()");
        Bundle bundle = new Bundle();
        bundle.putString("key_anchor_type", ProfileManager.VERSION);
        bundle.putString("_param_for_special", "mirco_game");
        bundle.putString("mp_id", bdpAppContext.getAppInfo().getAppId());
        bundle.putString("mp_name", bdpAppContext.getAppInfo().getAppName());
        bundle.putString("mp_icon", bdpAppContext.getAppInfo().getIcon());
        bundle.putString("from_schema", string);
        bundle.putString("mp_share_image_path", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snapshotPath=");
        sb.append(str);
        sb.append(", share object=");
        sb.append(bundle);
        BdpLogger.i("ScreenshotShareHelper", StringBuilderCache.release(sb));
        return bundle;
    }
}
