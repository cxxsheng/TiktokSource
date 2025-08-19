package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0izQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1267890izQ<T> {
    public final WeakReference<T> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public final Map<String, String> LJ;

    public boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZ(boolean z) {
        if (z) {
            RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            renamedArrayMap.putAll(this.LJ);
            renamedArrayMap.put("mock", ProfileManager.VERSION);
            return renamedArrayMap;
        }
        return this.LJ;
    }

    public void LIZJ(long j, boolean z, boolean z2) {
        this.LIZLLL = z;
    }

    public AbstractC1267890izQ(String str, String str2, Object obj, RenamedArrayMap renamedArrayMap) {
        this.LIZ = new WeakReference<>(obj);
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LJ = renamedArrayMap;
    }
}
