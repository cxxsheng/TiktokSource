package X;

import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20460414v1 {
    public final ConcurrentHashMap<Integer, C20460314v0> LIZ = new ConcurrentHashMap<>();
    public volatile boolean LIZIZ;

    public final void LIZIZ(List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
        Iterator it = ((ArrayList) GeneralNoticeDiskCache.Companion.LIZ(dataList)).iterator();
        while (it.hasNext()) {
            C20460314v0 c20460314v0 = (C20460314v0) it.next();
            LIZ(c20460314v0.LIZ, c20460314v0);
        }
    }

    public final void LIZ(int i, C20460314v0 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.LIZIZ) {
            this.LIZIZ = true;
        }
        this.LIZ.put(Integer.valueOf(i), value);
    }
}
