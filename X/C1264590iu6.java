package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.ICrashFilter;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.util.ListMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.0iu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264590iu6 {
    public static boolean LJIJ;
    public ICrashFilter LJIILL;
    public boolean LJIILLIIL;
    public volatile boolean LJIIZILJ = true;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, String> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();
    public final ListMap<CrashType, AttachUserData> LIZLLL = new ListMap<>();
    public final ListMap<CrashType, ICrashCallback> LJ = new ListMap<>();
    public final ListMap<CrashType, C1264760iuN> LJFF = new ListMap<>();
    public final List<IOOMCallback> LJI = new CopyOnWriteArrayList();
    public final List<IOOMCallback> LJII = new CopyOnWriteArrayList();
    public final List<InterfaceC1258970il2> LJIIIIZZ = new CopyOnWriteArrayList();
    public final List<InterfaceC1264830iuU> LJIIJJI = new CopyOnWriteArrayList();
    public final List<InterfaceC1260470inS> LJIIL = new CopyOnWriteArrayList();
    public final Map<String, LinkedList<String>> LJIILIIL = new ConcurrentHashMap();
    public final Map<String, Integer> LJIILJJIL = new ConcurrentHashMap();
    public final ListMap<CrashType, InterfaceC1266760ixb> LJIIIZ = new ListMap<>();
    public final ListMap<CrashType, InterfaceC1264780iuP> LJIIJ = new ListMap<>();

    public final List<AttachUserData> LIZLLL(CrashType crashType) {
        List<AttachUserData> list;
        synchronized (this.LIZLLL) {
            list = this.LIZLLL.getList(crashType);
        }
        return list;
    }

    public final List<InterfaceC1266760ixb> LJFF(CrashType crashType) {
        List<InterfaceC1266760ixb> list;
        synchronized (this.LJIIIZ) {
            list = this.LJIIIZ.getList(crashType);
        }
        return list;
    }

    public final void LJIIIIZZ(String str) {
        if (NativeBridge.LJJIJIIJIL() && this.LJIILLIIL) {
            if (this.LJIIZILJ) {
                NativeBridge.LJJJJ(str);
                return;
            } else {
                this.LIZ.remove(str);
                return;
            }
        }
        this.LIZ.remove(str);
    }

    public final Map<String, String> LJ(CrashType crashType) {
        List<AttachUserData> list;
        synchronized (this.LIZLLL) {
            list = this.LIZLLL.getList(crashType);
        }
        HashMap map = new HashMap();
        Iterator<AttachUserData> it = list.iterator();
        while (it.hasNext()) {
            Map<? extends String, ? extends String> userData = it.next().getUserData(crashType);
            if (userData != null) {
                map.putAll(userData);
            }
        }
        return map;
    }

    public final void LIZJ(Map<? extends String, ? extends String> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (NativeBridge.LJJIJIIJIL() && this.LJIILLIIL) {
                            if (value == null) {
                                NativeBridge.LJJJJ(key);
                            } else if (!TextUtils.isEmpty(key)) {
                                NativeBridge.LJJJIL(key, value);
                            }
                        } else if (value == null) {
                            this.LIZ.remove(key);
                        } else if (key != null) {
                            this.LIZ.put(key, value);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.UserDataCenter", "addCustomTags", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJII(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            synchronized (this.LIZLLL) {
                if (crashType == CrashType.ALL) {
                    this.LIZLLL.removeAll(attachUserData);
                } else {
                    this.LIZLLL.removeInList(crashType, attachUserData);
                }
            }
        }
    }

    public final void LIZ(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            synchronized (this.LIZLLL) {
                if (crashType == CrashType.ALL) {
                    this.LIZLLL.addMulti(attachUserData, CrashType.ANR, CrashType.LAUNCH, CrashType.JAVA, CrashType.DART, CrashType.GAME, CrashType.NATIVE);
                } else {
                    this.LIZLLL.add(crashType, attachUserData);
                }
            }
        }
    }

    public final void LIZIZ(String str, String str2) {
        if (NativeBridge.LJJIJIIJIL() && this.LJIILLIIL) {
            if (str2 == null) {
                NativeBridge.LJJJJ(str);
                return;
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                NativeBridge.LJJJIL(str, str2);
                return;
            }
        }
        if (str2 == null) {
            this.LIZ.remove(str);
        } else {
            if (str == null) {
                return;
            }
            this.LIZ.put(str, str2);
        }
    }

    public final boolean LJI(CrashType crashType, JSONObject jSONObject) {
        ICrashFilter iCrashFilter = this.LJIILL;
        if (iCrashFilter == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.UserDataCenter", "isIgnored", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (crashType == CrashType.NATIVE) {
            return !this.LJIILL.onNativeCrashFilter(jSONObject.optString("data"), jSONObject.optString("crash_thread_name"));
        }
        if (crashType == CrashType.ANR && (iCrashFilter instanceof InterfaceC1264770iuO)) {
            jSONObject.optString("data");
            jSONObject.optString("anr_info");
            return !((InterfaceC1264770iuO) this.LJIILL).LIZ();
        }
        return false;
    }
}
