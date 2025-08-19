package com.bytedance.android.ad.sdk.impl.settings;

import X.C1248940iUr;
import X.C19585511dC;
import X.C21387818gD;
import X.C778640UZn;
import X.InterfaceC19585311dA;
import X.InterfaceC21387518gA;
import Y.ARunnableS11S0210000_44;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS380S0100000_44;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.impl.settings.SettingsManager;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SettingsManager implements InterfaceC19585311dA {
    public static final C21387818gD LJII = new Object() { // from class: X.18gD
    };
    public static final ConcurrentHashMap<String, InterfaceC19585311dA> LJIIIIZZ = new ConcurrentHashMap<>();
    public static final ScheduledExecutorService LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(UserPublishActiveness.INVALID_VALUE);
    public final SettingsManagerType LIZ;
    public final String LIZJ;
    public final Keva LJ;
    public final List<InterfaceC21387518gA> LJFF;
    public final AtomicBoolean LJI;
    public final String LIZIZ = "bytedance_ad_sdk";
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public interface SettingsApi {
        @GET
        Call<C778640UZn> getSettings(@Url String str, @AddCommonParam boolean z);
    }

    @Override // X.InterfaceC19585311dA
    public final JSONObject getSettings() {
        Object objCreateFailure;
        Object obj = null;
        try {
            String string = this.LJ.getString("settings_json", null);
            if (string == null) {
                string = "{}";
            }
            objCreateFailure = new JSONObject(string);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.set1.SettingsManager", "gset1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JSONObject) obj;
    }

    public final void LIZJ() {
        final boolean z;
        if (ExtensionsKt.isMainThread()) {
            LJIIIZ.submit(new ARunnableS380S0100000_44(this, 96));
            return;
        }
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        if (iAdNetworkDepend == null || this.LJI.get()) {
            return;
        }
        this.LJI.set(true);
        Uri.Builder builderBuildUpon = Uri.parse(iAdNetworkDepend.addCommonParams("https://is.snssdk.com/service/settings/v3/", true)).buildUpon();
        SettingsManagerType settingsManagerType = this.LIZ;
        if (settingsManagerType == SettingsManagerType.APP) {
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
            Regex regex = new Regex("aid=\\d+");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid=");
            sb.append(this.LIZJ);
            builderBuildUpon = Uri.parse(regex.replace(string, StringBuilderCache.release(sb))).buildUpon();
        } else if (settingsManagerType == SettingsManagerType.SDK) {
            builderBuildUpon.appendQueryParameter("caller_name", this.LIZIZ).toString();
        }
        builderBuildUpon.appendQueryParameter("settings_time", String.valueOf(this.LJ.getLong("settings_time", 0L)));
        C1248940iUr c1248940iUr = C19585511dC.LIZ.get();
        if (c1248940iUr != null && c1248940iUr.LIZIZ()) {
            z = true;
            String string2 = this.LJ.getString("settings_ctx_infos", null);
            if (string2 != null && string2.length() > 0) {
                builderBuildUpon.appendQueryParameter("ctx_infos", string2);
            }
        } else {
            z = false;
        }
        SettingsApi settingsApi = (SettingsApi) iAdNetworkDepend.LIZIZ(SettingsApi.class, iAdNetworkDepend.LIZJ());
        String string3 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "uriBuilder.build().toString()");
        settingsApi.getSettings(string3, false).enqueue(new Callback<C778640UZn>() { // from class: X.18gB
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<C778640UZn> call, Throwable t2) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
                SettingsManager.LJIIIZ.submit(new ARunnableS175S0200000_44(this, t2, 37));
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<C778640UZn> call, SsResponse<C778640UZn> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                SettingsManager.LJIIIZ.submit(new ARunnableS11S0210000_44(response, z, this, 4));
            }
        });
    }

    @Override // X.InterfaceC19585311dA
    public final void LIZ(InterfaceC21387518gA updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        if (!this.LJFF.contains(updateListener)) {
            this.LJFF.add(updateListener);
        }
    }

    @Override // X.InterfaceC19585311dA
    public final void LIZIZ(InterfaceC21387518gA updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        if (this.LJFF.contains(updateListener)) {
            this.LJFF.remove(updateListener);
        }
    }

    public SettingsManager(SettingsManagerType settingsManagerType, String str) {
        this.LIZ = settingsManagerType;
        this.LIZJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_sdk_settings_cache_");
        sb.append("bytedance_ad_sdk");
        this.LJ = Keva.getRepo(StringBuilderCache.release(sb));
        this.LJFF = Collections.synchronizedList(new ArrayList());
        this.LJI = new AtomicBoolean(false);
        ExtensionsKt.LIZLLL(new ARunnableS380S0100000_44(this, 94));
        LJIIIZ.schedule(new ARunnableS380S0100000_44(this, 95), 10L, TimeUnit.SECONDS);
    }
}
