package X;

import android.os.FileObserver;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562370qeO {
    public static final /* synthetic */ int LIZLLL = 0;
    public C1562380qeP LIZ;
    public final ConcurrentHashMap<String, ResourceInfo> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, FileObserver> LIZJ = new ConcurrentHashMap<>();

    public final byte[] LIZ(String str) {
        boolean z;
        C1562380qeP c1562380qeP;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c1562380qeP = this.LIZ) == null) {
            return null;
        }
        return c1562380qeP.get(str);
    }
}
