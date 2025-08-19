package com.bytedance.android.livehostapi.business;

import X.C19GI;
import X.C19GJ;
import android.content.Context;
import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IHostLiveAdForSaas {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostLiveAdForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$action(IHostLiveAdForSaas iHostLiveAdForSaas, Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        }

        public static void $default$cancelDownload(IHostLiveAdForSaas iHostLiveAdForSaas, Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        }

        public static C19GI $default$getLiveAdAnchorView(IHostLiveAdForSaas iHostLiveAdForSaas, Context context, Bundle bundle) {
            return null;
        }

        public static void $default$subscribe(IHostLiveAdForSaas iHostLiveAdForSaas, Context context, JSONObject jSONObject, JSONObject jSONObject2, C19GJ c19gj) {
        }

        public static void $default$unSubscribe(IHostLiveAdForSaas iHostLiveAdForSaas, Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        }

        public static void $default$updateDownloadConfig(IHostLiveAdForSaas iHostLiveAdForSaas, Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        }
    }

    void action(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void cancelDownload(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    C19GI getLiveAdAnchorView(Context context, Bundle bundle);

    void subscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2, C19GJ c19gj);

    void unSubscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void updateDownloadConfig(Context context, JSONObject jSONObject, JSONObject jSONObject2);
}
