package X;

import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C988570biu implements InterfaceC988760bjD {
    public final String LIZ;
    public String LIZIZ;
    public final ArrayList<InterfaceC988760bjD> LIZJ;
    public final HashMap<String, Object> LIZLLL;
    public final HashMap<String, Object> LJ;
    public final HashMap<String, Object> LJFF;
    public final HashMap<String, Object> LJI;

    @Override // X.InterfaceC988760bjD
    public final String getParentSessionId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC988760bjD
    public final String getSessionId() {
        return this.LIZ;
    }

    public Map<String, Object> LJIIIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC988760bjD
    public final void LIZ(String str) {
        this.LIZIZ = str;
    }

    public C988570biu(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
        this.LJI = new HashMap<>();
    }

    @Override // X.InterfaceC988760bjD
    public final HashMap<String, Object> LIZJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, Object> map = new HashMap<>();
        if (TextUtils.equals(sessionId, this.LIZ)) {
            map.putAll(this.LJFF);
        } else {
            Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                HashMap<String, Object> mapLIZJ = it.next().LIZJ(sessionId);
                if (!mapLIZJ.isEmpty()) {
                    map.putAll(this.LJFF);
                    map.putAll(mapLIZJ);
                }
            }
        }
        return map;
    }

    @Override // X.InterfaceC988760bjD
    public final HashMap<String, Object> LJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, Object> map = new HashMap<>();
        if (TextUtils.equals(sessionId, this.LIZ)) {
            map.putAll(this.LJ);
        } else {
            Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                HashMap<String, Object> mapLJ = it.next().LJ(sessionId);
                if (!mapLJ.isEmpty()) {
                    map.putAll(this.LJ);
                    map.putAll(mapLJ);
                }
            }
        }
        return map;
    }

    @Override // X.InterfaceC988760bjD
    public final InterfaceC988760bjD LJI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (TextUtils.equals(sessionId, this.LIZ)) {
            return this;
        }
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            InterfaceC988760bjD interfaceC988760bjDLJI = this.LIZJ.get(i).LJI(sessionId);
            if (interfaceC988760bjDLJI != null) {
                return interfaceC988760bjDLJI;
            }
        }
        return null;
    }

    @Override // X.InterfaceC988760bjD
    public final HashMap<String, Object> getExtraParams(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, Object> map = new HashMap<>();
        if (TextUtils.equals(sessionId, this.LIZ)) {
            map.putAll(this.LJI);
        } else {
            Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                HashMap<String, Object> extraParams = it.next().getExtraParams(sessionId);
                if (!extraParams.isEmpty()) {
                    map.putAll(this.LJI);
                    map.putAll(extraParams);
                }
            }
        }
        return map;
    }

    @Override // X.InterfaceC988760bjD
    public final HashMap<String, Object> LIZIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, Object> map = new HashMap<>();
        this.LIZLLL.putAll(LJIIIZ());
        if (TextUtils.equals(sessionId, this.LIZ)) {
            map.putAll(this.LIZLLL);
            map.putAll(this.LJ);
            map.putAll(this.LJFF);
        } else {
            Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                HashMap<String, Object> mapLIZIZ = it.next().LIZIZ(sessionId);
                if (!mapLIZIZ.isEmpty()) {
                    map.putAll(this.LIZLLL);
                    map.putAll(this.LJ);
                    map.putAll(this.LJFF);
                    map.putAll(mapLIZIZ);
                }
            }
        }
        Log.d("Session", "session params: " + map);
        return map;
    }

    @Override // X.InterfaceC988760bjD
    public final boolean LJFF(InterfaceC988760bjD session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (TextUtils.isEmpty(session.getParentSessionId())) {
            session.LIZ(this.LIZ);
        }
        if (TextUtils.equals(this.LIZ, session.getParentSessionId())) {
            ArrayList<InterfaceC988760bjD> arrayList = this.LIZJ;
            if (arrayList != null) {
                Iterator<InterfaceC988760bjD> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC988760bjD next = it.next();
                    if (TextUtils.equals(this.LIZ, next.getSessionId())) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                this.LIZJ.add(session);
            } else {
                this.LIZJ.add(session);
            }
            return true;
        }
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            if (this.LIZJ.get(i).LJFF(session)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC988760bjD
    public final InterfaceC988760bjD LJIIIIZZ(String sessionId) {
        InterfaceC988760bjD next;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(sessionId, next.getSessionId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC988760bjD interfaceC988760bjD = next;
        if (interfaceC988760bjD != null) {
            this.LIZJ.remove(interfaceC988760bjD);
            return interfaceC988760bjD;
        }
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            InterfaceC988760bjD interfaceC988760bjDLJIIIIZZ = this.LIZJ.get(i).LJIIIIZZ(sessionId);
            if (interfaceC988760bjDLJIIIIZZ != null) {
                return interfaceC988760bjDLJIIIIZZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC988760bjD
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZLLL.putAll(LJIIIZ());
        if (this.LIZLLL.containsKey(key)) {
            return this.LIZLLL.get(key);
        }
        if (this.LJ.containsKey(key)) {
            return this.LJ.get(key);
        }
        if (this.LJFF.containsKey(key)) {
            return this.LJFF.get(key);
        }
        if (this.LJI.containsKey(key)) {
            return this.LJI.get(key);
        }
        return null;
    }

    @Override // X.InterfaceC988760bjD
    public final HashMap<String, Object> getCommonParams(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, Object> map = new HashMap<>();
        this.LIZLLL.putAll(LJIIIZ());
        if (TextUtils.equals(sessionId, this.LIZ)) {
            map.putAll(this.LIZLLL);
        } else {
            Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                HashMap<String, Object> commonParams = it.next().getCommonParams(sessionId);
                if (!commonParams.isEmpty()) {
                    map.putAll(this.LIZLLL);
                    map.putAll(commonParams);
                }
            }
        }
        return map;
    }

    @Override // X.InterfaceC988760bjD
    public final void LJII(String sessionId, HashMap<String, Object> params, SessionParamsType type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(type, "type");
        if (TextUtils.equals(sessionId, this.LIZ)) {
            int i = C519101tS.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.LIZLLL.putAll(params);
                        return;
                    } else {
                        this.LJI.putAll(params);
                        return;
                    }
                }
                this.LJFF.putAll(params);
                return;
            }
            this.LJ.putAll(params);
            return;
        }
        Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LJII(sessionId, params, type);
        }
    }

    @Override // X.InterfaceC988760bjD
    public final void LIZLLL(String sessionId, String key, Object value, SessionParamsType type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        if (TextUtils.equals(sessionId, this.LIZ)) {
            int i = C519101tS.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.LIZLLL.put(key, value);
                        return;
                    } else {
                        this.LJI.put(key, value);
                        return;
                    }
                }
                this.LJFF.put(key, value);
                return;
            }
            this.LJ.put(key, value);
            return;
        }
        Iterator<InterfaceC988760bjD> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(sessionId, key, value, type);
        }
    }
}
