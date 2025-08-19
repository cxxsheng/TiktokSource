package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02PR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PR extends BaseDispatchAction {
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public final Map<String, Set<String>> LJIIZILJ = new HashMap();

    public final int LJI() {
        int i = this.LJIILJJIL;
        if (i > 0) {
            return i;
        }
        if (this.LJIILL < this.LJIILLIIL) {
            return new Random().nextInt(this.LJIILLIIL - this.LJIILL) + this.LJIILL;
        }
        return 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction
    public final boolean LIZIZ(long j, String str, JSONObject jSONObject) {
        int i;
        int i2;
        LJ(jSONObject);
        String strOptString = jSONObject.optString("tag");
        int i3 = 0;
        if (!TextUtils.isEmpty(strOptString)) {
            for (String str2 : strOptString.split(";")) {
                ArrayList arrayList = new ArrayList();
                if (C437290Gya.LIZIZ(str2, Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Set hashSet = (Set) ((HashMap) this.LJIIZILJ).get(pair.first);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                        }
                        hashSet.add(pair.second);
                        ((HashMap) this.LJIIZILJ).put(pair.first, hashSet);
                    }
                }
            }
        }
        this.LJIILJJIL = jSONObject.optInt("delay");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("random");
        if (this.LJIILJJIL <= 0 && jSONArrayOptJSONArray != null) {
            if (jSONArrayOptJSONArray.length() != 2) {
                return false;
            }
            try {
                i2 = JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, 0);
                try {
                    i = JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, 1);
                } catch (JSONException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.DelayTypedAction", "initWithActionParam", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    i = 0;
                    if (i2 > 0) {
                    }
                    return false;
                }
            } catch (JSONException e2) {
                e = e2;
                i2 = 0;
            }
            if (i2 > 0 || i <= 0 || i2 >= i) {
                return false;
            }
            i3 = i2;
        } else {
            i = 0;
        }
        this.LJIILL = i3;
        this.LJIILLIIL = i;
        Logger.debug();
        return true;
    }
}
