package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* renamed from: X.13h6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20119313h6 {
    public RateSettingsResponse LIZ;
    public RateSettingsResponse LIZIZ;

    public final synchronized RateSettingsResponse LIZ() {
        if (this.LIZ == null) {
            RateSettingsResponse rateSettingsResponse = SimKitService.INSTANCE().getConfig().getCommonConfig().getRateSettingsResponse();
            if (rateSettingsResponse != null) {
                this.LIZ = rateSettingsResponse;
            } else {
                return LIZIZ();
            }
        }
        return this.LIZ;
    }

    public final RateSettingsResponse LIZIZ() throws IOException {
        String lowerCase;
        String str;
        if (this.LIZIZ == null) {
            RateSettingsResponse defaultRateSettingsResponse = SimKitService.INSTANCE().getConfig().getCommonConfig().getDefaultRateSettingsResponse();
            this.LIZIZ = defaultRateSettingsResponse;
            if (defaultRateSettingsResponse == null) {
                Application application = C20059413Tx.LIZ;
                Locale locale = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale;
                int i = C20119513h8.LIZ;
                String country = locale.getCountry();
                if (country == null) {
                    country = "";
                }
                if (C2385251IIu.LIZIZ.contains(country)) {
                    lowerCase = "ng";
                } else if (C2385251IIu.LIZ.contains(country)) {
                    lowerCase = country.toLowerCase();
                } else if (C2385251IIu.LIZJ.contains(country)) {
                    lowerCase = "pe";
                } else {
                    lowerCase = "other";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("simkit_rate_settings/");
                sb.append(lowerCase);
                sb.append(".json");
                try {
                    InputStream inputStreamOpen = application.getAssets().open(StringBuilderCache.release(sb));
                    try {
                        byte[] bArr = new byte[inputStreamOpen.available()];
                        inputStreamOpen.read(bArr);
                        str = new String(bArr, "UTF-8");
                        inputStreamOpen.close();
                    } finally {
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.rat2", "gcon2", "java/io/IOException", ProfileManager.VERSION);
                    str = null;
                }
                this.LIZIZ = (RateSettingsResponse) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<RateSettingsResponse>() { // from class: X.13h9
                }.getType());
            }
        }
        return this.LIZIZ;
    }
}
