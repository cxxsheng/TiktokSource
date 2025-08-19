package com.bytedance.android.live.broadcastgame.opengame.control.report;

import X.C1459310nyA;
import X.C941030aUE;
import Y.AFunctionS463S0100000_30;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class UploadAssister {
    public final int LIZ = C1459310nyA.LIZ.getValue().LJ * 1024;

    public final Single<C941030aUE<UploadResult>> LIZIZ(String filePath) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "webcast_report");
        jSONObject.put("encrypt", 0);
        Single<C941030aUE<UploadResult>> singleObserveOn = Single.just("https://webcast.amemv.com/webcast/resource/upload/?scene=webcast_report").subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS112S1200000_30(this, filePath, jSONObject, 0), 11)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    public static C941030aUE LIZ(String url, MultipartTypedOutput multipartTypedOutput, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(multipartTypedOutput, "multipartTypedOutput");
        IService iServiceLJIIJ = ServiceManager.LJIIJ(INetworkService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IHostNetwork iHostNetwork = (IHostNetwork) iServiceLJIIJ;
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builderBuildUpon.appendQueryParameter(next, jSONObject.opt(next).toString());
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            multipartTypedOutput.writeTo(byteArrayOutputStream);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.con7.rep1.upl20", "up", "java/io/IOException", ProfileManager.VERSION);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ALogger.d("upload", string);
        byte[] bArr = iHostNetwork.uploadFile(-1, string, new ArrayList(1), multipartTypedOutput.mimeType(), byteArrayOutputStream.toByteArray(), multipartTypedOutput.length(), multipartTypedOutput.md5Stub()).LIZ().LJ;
        Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
        String str = new String(bArr, Charsets.UTF_8);
        C941030aUE c941030aUE = (C941030aUE) GsonProtectorUtils.fromJson(GsonHelper.get(), str, new TypeToken<C941030aUE<UploadResult>>() { // from class: X.0nyD
        }.getType());
        if (c941030aUE == null) {
            return new C941030aUE();
        }
        try {
            if (c941030aUE.statusCode != 0) {
                c941030aUE.error = (RequestError) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data")), RequestError.class);
                return c941030aUE;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.con7.rep1.upl20", "up", "org/json/JSONException", ProfileManager.VERSION);
        }
        return c941030aUE;
    }
}
