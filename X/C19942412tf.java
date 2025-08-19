package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942412tf extends C0ISC {
    public static final C19942312te LJII = new C19942312te();
    public static final ConcurrentHashMap<String, C19942412tf> LJIIIIZZ = new ConcurrentHashMap<>(8);
    public static final C19935612sZ LJIIIZ = new C19935612sZ("f_live_ecom");
    public static boolean LJIIJ;
    public final String LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public String LJ;
    public final ConcurrentHashMap<String, C19942612th> LJFF;
    public final ConcurrentHashMap<String, C19942512tg> LJI;

    public final long LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.C0ISC
    public final JSONObject LJIIIIZZ() throws JSONException {
        JSONObject jSONObjectLJIIIIZZ = super.LJIIIIZZ();
        jSONObjectLJIIIIZZ.put("roomId", this.LIZIZ);
        jSONObjectLJIIIIZZ.put("displayBeginTimeMs", this.LIZJ);
        jSONObjectLJIIIIZZ.put("displayTimes", this.LIZLLL);
        jSONObjectLJIIIIZZ.put("anchorId", this.LJ);
        return jSONObjectLJIIIIZZ;
    }

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEcom(roomId=");
        sb.append(this.LIZIZ);
        sb.append(", featureMap=");
        sb.append(this.LIZ);
        sb.append(", popupCardCache:");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19942412tf(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZIZ = roomId;
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new ConcurrentHashMap<>();
    }

    @Override // X.C0ISC
    public final void LIZJ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.LIZJ(json);
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                int iHashCode = next.hashCode();
                if (iHashCode != -971181392) {
                    if (iHashCode != 644759866) {
                        if (iHashCode == 1604790180 && next.equals("displayTimes")) {
                            this.LIZLLL = json.optInt(next, 0);
                        }
                    } else if (next.equals("displayBeginTimeMs")) {
                        this.LIZJ = json.optLong(next, 0L);
                    }
                } else if (next.equals("anchorId")) {
                    this.LJ = json.optString(next);
                }
            }
        }
    }

    public static C19942512tg LJIIJ(C19942412tf c19942412tf, String str) {
        if (str == null) {
            return null;
        }
        return c19942412tf.LJI.get(str);
    }
}
