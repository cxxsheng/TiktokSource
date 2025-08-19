package X;

import android.util.LruCache;
import com.dragon.reader.lib.util.log.LogHelper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216691Bia {
    public C2216661BiX LIZ;
    public final C2216731Bie LIZIZ = new LruCache<String, C2216661BiX>() { // from class: X.1Bie
        {
            super(5);
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, C2216661BiX c2216661BiX, C2216661BiX c2216661BiX2) {
            C2216661BiX c2216661BiX3 = c2216661BiX;
            super.entryRemoved(z, str, c2216661BiX3, c2216661BiX2);
            if (c2216661BiX3 != null) {
                this.LIZ.LIZ = c2216661BiX3;
            }
        }
    };
    public final HashMap<String, C2216661BiX> LIZJ = new HashMap<>();
    public final LogHelper LIZLLL = new LogHelper("ReaderLog-TaskPipeline");

    public final synchronized void LIZ(C2216661BiX c2216661BiX) {
        if (Intrinsics.areEqual(get(c2216661BiX.LJI), c2216661BiX)) {
            remove(c2216661BiX.LJI);
        } else if (Intrinsics.areEqual(this.LIZJ.get(c2216661BiX.LJI), c2216661BiX)) {
            this.LIZJ.remove(c2216661BiX.LJI);
        }
    }
}
