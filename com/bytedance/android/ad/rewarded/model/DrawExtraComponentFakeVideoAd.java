package com.bytedance.android.ad.rewarded.model;

import X.C101U;
import X.C21472518ts;
import X.C21472718tu;
import X.C21486918wC;
import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.excitingvideo.model.AdMeta;
import com.ss.android.excitingvideo.model.StyleInfo;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.data.ComponentLayoutParams;
import com.ss.android.mannor_data.model.ComponentData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DrawExtraComponentFakeVideoAd extends VideoAd {
    public final ComponentLayoutParams LIZ;

    public DrawExtraComponentFakeVideoAd() {
    }

    public final ComponentLayoutParams getComponentLayoutParams() {
        return this.LIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawExtraComponentFakeVideoAd(ComponentData componentData) {
        JSONObject jSONObject;
        Object objCreateFailure;
        Object obj;
        int iLIZ;
        this();
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        String data = componentData.getData();
        if (data != null) {
            jSONObject = new JSONObject(data);
        } else {
            jSONObject = new JSONObject();
        }
        this.mAdData = jSONObject;
        C101U c101u = StyleInfo.Companion;
        String meta = componentData.getMeta();
        c101u.getClass();
        setAdMeta(new AdMeta(C101U.LIZ(meta), null));
        if (componentData.getDataModel() != null) {
            Object dataModel = componentData.getDataModel();
            obj = (C21472518ts) (dataModel instanceof C21472518ts ? dataModel : null);
        } else {
            try {
                objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<C21472518ts>() { // from class: X.18tv
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.rewarded.mo.DrawExtraComponentFakeVideoAd", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            obj = (InterfaceC891803Tt) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
            componentData.setDataModel(obj);
        }
        C21472518ts c21472518ts = (C21472518ts) obj;
        if (c21472518ts != null) {
            C21472718tu c21472718tuLIZJ = c21472518ts.LIZJ();
            this.LIZ = c21472718tuLIZJ != null ? c21472718tuLIZJ.LIZ() : null;
            C21486918wC c21486918wCLIZ = c21472518ts.LIZ();
            if (c21486918wCLIZ != null) {
                iLIZ = c21486918wCLIZ.LIZ();
            } else {
                iLIZ = 0;
            }
            this.inspireTime = iLIZ;
            this.mSdkAbTestParams = c21472518ts.LIZIZ();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawExtraComponentFakeVideoAd(VideoAd videoAd, String templateUrl, JSONObject jSONObject, ComponentLayoutParams componentLayoutParams) {
        this();
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        this.mAdData = jSONObject;
        setAdMeta(new AdMeta(new StyleInfo(0, 0, 0, null, 0, null, templateUrl), null));
        this.LIZ = componentLayoutParams;
        if (videoAd != null) {
            this.mSdkAbTestParams = videoAd.getSdkAbTestParams();
            this.id = videoAd.getId();
            this.logExtra = videoAd.getLogExtra();
            setAdParamsModel(videoAd.getAdParamsModel());
            this.requestId = videoAd.getRequestId();
            setAdCount(videoAd.getAdCount());
        }
    }
}
