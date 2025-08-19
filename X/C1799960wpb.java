package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799960wpb {
    public static C1799960wpb LJFF;
    public final SharedPreferences LIZ;
    public final List<InterfaceC1800110wpq> LIZIZ;
    public final C1799970wpc LIZJ;
    public C1799950wpa LIZLLL;
    public final C1799980wpd LJ;

    public static C1799960wpb LIZ() {
        if (LJFF == null) {
            synchronized (C1799960wpb.class) {
                if (LJFF == null) {
                    LJFF = new C1799960wpb();
                }
            }
        }
        return LJFF;
    }

    public C1799960wpb() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.LIZIZ = copyOnWriteArrayList;
        this.LIZJ = new C1799970wpc(this);
        C1799980wpd c1799980wpd = new C1799980wpd();
        this.LJ = c1799980wpd;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(GRecorderSDK.LIZ, "grecorder_settings", 0);
        this.LIZ = sharedPreferences;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("settings", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    c1799980wpd.LIZ(new JSONObject(string));
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1800110wpq) it.next()).onSettingsUpdate();
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gre3.ba.set1.SettingsManager", "loadSettingsFromSp", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
    }
}
