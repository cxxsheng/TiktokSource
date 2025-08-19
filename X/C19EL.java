package X;

import android.os.Bundle;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.19EL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19EL {
    public long LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LIZ = -1;
    public final List<String> LIZJ = new ArrayList();
    public Bundle LJFF = new Bundle();

    public final void LIZ(String str) throws JSONException, NumberFormatException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("render_type", "lynx");
        if (Intrinsics.areEqual("load_finish", str)) {
            linkedHashMap.put("duration", Long.valueOf(this.LIZ));
        } else if (Intrinsics.areEqual("stay_page", str)) {
            if (this.LIZIZ == 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
            this.LIZIZ = 0L;
            if (jCurrentTimeMillis <= 0) {
                return;
            } else {
                linkedHashMap.put("stay_time", Long.valueOf(jCurrentTimeMillis));
            }
        }
        Object obj = this.LJFF.get("gecko_channel");
        String str2 = "";
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("channel_name", obj);
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "ad_wap_stat";
        c19ejLIZ.LIZIZ = str;
        String string = this.LJFF.getString("creative_id");
        if (string == null) {
            string = "";
        }
        c19ejLIZ.LIZJ = string;
        String string2 = this.LJFF.getString("log_extra");
        if (string2 != null) {
            str2 = string2;
        }
        c19ejLIZ.LIZLLL(str2);
        c19ejLIZ.LIZJ(Long.valueOf(this.LJFF.getLong("group_id")));
        c19ejLIZ.LJ.LIZ("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), linkedHashMap));
        c19ejLIZ.LJI();
    }
}
