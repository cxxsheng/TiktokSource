package com.bytedance.accountseal;

import X.C0WKZ;
import X.C823710WCw;
import X.InterfaceC823670WCs;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.domain.SettingsManager;
import com.bytedance.accountseal.sdk.IProcessor;
import com.bytedance.accountseal.view.BdAccountSealActivity;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class BdAccountSeal {
    public static final BdAccountSeal INSTANCE = new BdAccountSeal();
    public static final LinkedList<IProcessor> LIZ = new LinkedList<>();
    public static AccountSealConfig LIZIZ;
    public static boolean LIZJ;
    public static SettingsManager LIZLLL;

    public enum NativeThemeMode {
        DARK("dark"),
        LIGHT("light");

        public String value;

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.value = str;
        }

        NativeThemeMode(String str) {
            this.value = str;
        }
    }

    public final AccountSealConfig getConfig() {
        return LIZIZ;
    }

    public final LinkedList<IProcessor> getProcessors$seal_cnRelease() {
        return LIZ;
    }

    public final SettingsManager getSettingsManager$seal_cnRelease() {
        return LIZLLL;
    }

    public final void setSettingsManager$seal_cnRelease(SettingsManager settingsManager) {
        LIZLLL = settingsManager;
    }

    public final void addProcessor(IProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        LIZ.add(processor);
    }

    public final void init(AccountSealConfig config) throws JSONException {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZJ = !LIZJ;
            LIZIZ = config;
            LIZLLL = new SettingsManager(config);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
            C0WKZ.LIZ("self_unpunish_sdk_init", jSONObject);
        }
    }

    public final void unseal(Context context, String str, String str2, NativeThemeMode nativeThemeMode, InterfaceC823670WCs callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AccountSealConfig accountSealConfig = LIZIZ;
        if (accountSealConfig != null) {
            accountSealConfig.LIZIZ = str;
        }
        C0WKZ.LIZ("self_unpunish_sdk_call", null);
        int andIncrement = C823710WCw.LIZIZ.getAndIncrement();
        C823710WCw.LIZ.put(Integer.valueOf(andIncrement), callback);
        Intent intent = new Intent(context, (Class<?>) BdAccountSealActivity.class);
        intent.putExtra("request", andIncrement);
        intent.putExtra("uid", str);
        intent.putExtra("sec_uid", str2);
        if (nativeThemeMode == null) {
            nativeThemeMode = NativeThemeMode.DARK;
        }
        intent.putExtra("theme_mode", nativeThemeMode);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
