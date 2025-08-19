package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12oD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19908612oD extends AbstractC19909312oK {
    public static final /* synthetic */ int f = 0;
    public Keva c;
    public boolean d;
    public final ConcurrentHashMap<String, C19905512ni> b = new ConcurrentHashMap<>();
    public final String e = "smart_user_profile_and_result_keva_saver";

    public final Keva LJI() {
        long jCurrentTimeMillis;
        Keva keva = this.c;
        if (keva == null && !this.d) {
            if (C19908812oF.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            synchronized (this.e) {
                if (this.c == null) {
                    this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(this.e, 0);
                }
            }
            this.d = true;
            if (C19908812oF.LIZ) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SmartUserProfile ");
                sb.append(this.e);
                sb.append(" getKeva cost:");
                sb.append(jCurrentTimeMillis2);
                sb.append(" keva:");
                sb.append(this.c);
                StringBuilderCache.release(sb);
            }
            return this.c;
        }
        return keva;
    }

    @Override // X.AbstractC19909312oK
    public final boolean LIZ(String str, PortraitType type) {
        Keva kevaLJI;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return false;
        }
        if (!this.b.containsKey(str) && ((kevaLJI = LJI()) == null || !kevaLJI.contains(str))) {
            return false;
        }
        return true;
    }

    public final void LJII(long j, Object value, String key, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C19905512ni c19905512ni = new C19905512ni(value, j);
        this.b.put(key, c19905512ni);
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("v", c19905512ni.LIZ);
            jSONObject.putOpt("t", Long.valueOf(c19905512ni.LIZIZ));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Keva kevaLJI = LJI();
            if (kevaLJI != null) {
                kevaLJI.storeString(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    @Override // X.AbstractC19909312oK
    public final C1760580vo5 LIZJ(PortraitType type, String str, String str2, JSONObject jSONObject) {
        String string;
        JSONObject jSONObjectLIZJ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return null;
        }
        C19905512ni c19905512ni = this.b.get(str);
        if (c19905512ni != null) {
            return new C1760580vo5(c19905512ni.LIZ);
        }
        Keva kevaLJI = LJI();
        if (kevaLJI == null || (string = kevaLJI.getString(str, "")) == null || Intrinsics.areEqual(string, "") || (jSONObjectLIZJ = C1760160vnP.LIZJ(string)) == null) {
            return null;
        }
        Object objOpt = jSONObjectLIZJ.opt("v");
        long jOptLong = jSONObjectLIZJ.optLong("t");
        if (objOpt == null || jOptLong <= 0) {
            return null;
        }
        C19905512ni c19905512ni2 = new C19905512ni(objOpt, jOptLong);
        this.b.put(str, c19905512ni2);
        return new C1760580vo5(c19905512ni2.LIZ);
    }
}
