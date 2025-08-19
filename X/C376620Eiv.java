package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.TableStorageV2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376620Eiv {
    public static final ConcurrentHashMap<String, C376630Eiw> LIZ = new ConcurrentHashMap<>();

    public static void LIZJ() {
        Iterator it = MapsKt___MapsKt.toList(LIZ).iterator();
        while (it.hasNext()) {
            C376630Eiw c376630Eiw = (C376630Eiw) ((Pair) it.next()).getSecond();
            Iterator it2 = MapsKt___MapsKt.toList(c376630Eiw.LIZIZ).iterator();
            while (it2.hasNext()) {
                ((InterfaceC376920EjP) ((Pair) it2.next()).getSecond()).release();
            }
            c376630Eiw.LIZIZ.clear();
        }
        LIZ.clear();
    }

    public static InterfaceC376920EjP LIZ(String tableName, String uid) {
        InterfaceC376920EjP<?> tableStorageV2;
        C376630Eiw c376630EiwPutIfAbsent;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        ConcurrentHashMap<String, C376630Eiw> concurrentHashMap = LIZ;
        C376630Eiw c376630Eiw = concurrentHashMap.get(uid);
        if (c376630Eiw == null && (c376630EiwPutIfAbsent = concurrentHashMap.putIfAbsent(uid, (c376630Eiw = new C376630Eiw(uid)))) != null) {
            c376630Eiw = c376630EiwPutIfAbsent;
        }
        C376630Eiw c376630Eiw2 = c376630Eiw;
        if (!C376850EjI.LIZ(tableName, true)) {
            return null;
        }
        InterfaceC376920EjP<?> interfaceC376920EjP = c376630Eiw2.LIZIZ.get(tableName);
        if (interfaceC376920EjP != null) {
            return interfaceC376920EjP;
        }
        synchronized (c376630Eiw2) {
            tableStorageV2 = c376630Eiw2.LIZIZ.get(tableName);
            if (tableStorageV2 == null) {
                tableStorageV2 = new TableStorageV2<>(TableConfigHelper.LIZLLL(tableName).LIZIZ, tableName, c376630Eiw2.LIZ);
                ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap2 = LocalizeLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('<');
                sb.append(tableName);
                sb.append(">,create storage");
                LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
                c376630Eiw2.LIZIZ.put(tableName, tableStorageV2);
            }
        }
        return tableStorageV2;
    }
}
