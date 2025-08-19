package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("open_for_good_second_party_config")
/* renamed from: X.02aV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C656402aV {
    public static volatile C656702aY LIZ;

    static {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.02i4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                C656702aY c656702aY;
                C656702aY c656702aY2 = C656402aV.LIZ;
                try {
                    InputStream inputStreamOpen = AppContextManager.INSTANCE.getApplicationContext().getResources().getAssets().open("ofg_jsb_second_party_settings.json");
                    Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    }
                    C703402i5.LIZJ("OpenForGoodSecondPartySettings", "load internal settings success");
                    c656702aY = (C656702aY) new Gson().fromJson(byteArrayOutputStream.toString("UTF-8"), C656702aY.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.set1.OpenForGoodSecondPartySettings$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C703402i5.LIZIZ("OpenForGoodSecondPartySettings", "load internal settings fail", e);
                    c656702aY = null;
                }
                C656402aV.LIZ = c656702aY;
            }
        });
    }

    public static C656702aY LIZ() {
        C656702aY c656702aY = (C656702aY) SettingsManager.getInstance().getValueSafely("open_for_good_second_party_config", C656702aY.class, null);
        if (c656702aY == null) {
            return LIZ;
        }
        return c656702aY;
    }

    public static C657002ab LIZIZ(String url) {
        C656702aY c656702aYLIZ;
        C657002ab[] c657002abArrLIZIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        String host = Uri.parse(url).getHost();
        if (host != null && (c656702aYLIZ = LIZ()) != null && (c657002abArrLIZIZ = c656702aYLIZ.LIZIZ()) != null) {
            for (C657002ab c657002ab : c657002abArrLIZIZ) {
                String[] strArrLIZJ = c657002ab.LIZJ();
                if (strArrLIZJ != null) {
                    for (String str : strArrLIZJ) {
                        if (Intrinsics.areEqual(str, host)) {
                            return c657002ab;
                        }
                    }
                }
            }
        }
        return null;
    }
}
