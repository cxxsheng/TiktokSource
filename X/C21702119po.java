package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702119po {
    public static final AtomicReference<EventType> LIZ = new AtomicReference<>(EventType.LOAD_SUCCESS);
    public static final SdkSharedPrefs LIZIZ = TTWebContext.getInstance().getSdkSharedPrefs();

    public static String LIZIZ() {
        String strOptString;
        try {
            strOptString = new JSONObject(LIZIZ.LIZIZ.getString("prepareError", "{}")).optString(Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"), "");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.SdkSharedPrefs", "readPrepareError", "org/json/JSONException", ProfileManager.VERSION);
            C21704019q7.LIZIZ(O.C("[RecordError] readPrepareError error: ", e.getMessage()));
            strOptString = "";
        }
        if (Objects.equals(strOptString, "")) {
            return EventType.PREPARE_SUCCESS.getEventName();
        }
        return strOptString;
    }

    public static JSONObject LIZJ() {
        TTWebContext.getInstance().getClass();
        LIZ(TTWebContext.LJIIJJI(false));
        HashMap map = new HashMap();
        map.put("prepare", LIZIZ());
        map.put(TrackLoadSettingsAtom.TYPE, LIZ.get().getEventName());
        String string = LIZIZ.LIZIZ.getString("settingError", "");
        if (Objects.equals(string, "")) {
            string = EventType.SETTING_SUCCESS.getEventName();
        }
        map.put("setting", string);
        return new JSONObject(map);
    }

    public static void LIZLLL(EventType eventType) {
        if (eventType == null) {
            C21704019q7.LIZIZ("[RecordError] recordLoadError: eventType is null.");
        } else {
            LIZ.set(eventType);
        }
    }

    public static void LIZ(String str) {
        if (Objects.equals(str, Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"))) {
            LIZIZ.LIZIZ.edit().remove("prepareError").apply();
        }
        if (!Objects.equals(str, "0620010001")) {
            LIZ.set(EventType.LOAD_SUCCESS);
        }
    }

    public static void LJFF(EventType eventType) {
        SdkSharedPrefs sdkSharedPrefs = LIZIZ;
        if (eventType == null) {
            sdkSharedPrefs.getClass();
            C21704019q7.LIZIZ("[RecordError] saveSettingError: eventType is null.");
        } else {
            sdkSharedPrefs.LIZIZ.edit().putString("settingError", eventType.getEventName()).apply();
        }
    }

    public static void LJ(C21701119pe c21701119pe, EventType eventType) {
        String str;
        if (c21701119pe != null && (str = c21701119pe.a) != null) {
            SdkSharedPrefs sdkSharedPrefs = LIZIZ;
            if (eventType == null) {
                C21704019q7.LIZIZ("[RecordError] savePrepareError: soVersion or eventType is null.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(sdkSharedPrefs.LIZIZ.getString("prepareError", "{}"));
                jSONObject.put(str, eventType.getEventName());
                sdkSharedPrefs.LIZIZ.edit().putString("prepareError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.SdkSharedPrefs", "savePrepareError", "org/json/JSONException", ProfileManager.VERSION);
                C21704019q7.LIZIZ(O.C("[RecordError] savePrepareError error: ", e.getMessage()));
            }
        }
    }
}
