package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20446614sn {
    public abstract InterfaceC20446414sl LIZIZ();

    public abstract void LIZJ();

    public final Map<String, C20447314su> LIZ(String str) {
        InterfaceC20446414sl interfaceC20446414slLIZIZ = LIZIZ();
        if (interfaceC20446414slLIZIZ == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PRAGMA table_info(");
            sb.append(str);
            sb.append(')');
            CursorImpl cursorImplLIZ = interfaceC20446414slLIZIZ.LIZ(StringBuilderCache.release(sb));
            if (cursorImplLIZ != null) {
                Integer columnIndex = cursorImplLIZ.getColumnIndex("name");
                if (columnIndex != null) {
                    int iIntValue = columnIndex.intValue();
                    Integer columnIndex2 = cursorImplLIZ.getColumnIndex("type");
                    if (columnIndex2 != null) {
                        int iIntValue2 = columnIndex2.intValue();
                        while (Intrinsics.areEqual(cursorImplLIZ.moveToNext(), Boolean.TRUE)) {
                            String string = cursorImplLIZ.getString(iIntValue);
                            String str2 = "";
                            if (string == null) {
                                string = "";
                            }
                            String string2 = cursorImplLIZ.getString(iIntValue2);
                            if (string2 != null) {
                                str2 = string2;
                            }
                            linkedHashMap.put(string, new C20447314su(string, str, str2));
                        }
                    }
                }
            } else {
                cursorImplLIZ = null;
            }
            if (cursorImplLIZ != null) {
                try {
                    cursorImplLIZ.close();
                    return linkedHashMap;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.sc.bas36", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                    return linkedHashMap;
                }
            }
        } finally {
            return linkedHashMap;
        }
        return linkedHashMap;
    }
}
