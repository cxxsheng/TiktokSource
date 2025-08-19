package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.flag.Country;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526330Kdo {
    public static final C526330Kdo LIZ = new C526330Kdo();
    public static final ArrayList<String> LIZIZ = new ArrayList<>();
    public static final C01Z5 LIZJ;
    public static final String LIZLLL;
    public static final ArrayList<Country> LJ;
    public static final InterfaceC526320Kdn LJFF;

    public static C526290Kdk LIZIZ() {
        C526290Kdk c526290KdkLIZ = LJFF.LIZ();
        return new C526290Kdk(c526290KdkLIZ.LIZ, c526290KdkLIZ.LIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0061  */
    static {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C526330Kdo.<clinit>():void");
    }

    public static Country LIZ(String str) {
        ArrayList<Country> arrayList = LJ;
        if (arrayList != null) {
            Iterator<Country> it = arrayList.iterator();
            while (it.hasNext()) {
                Country next = it.next();
                if (Intrinsics.areEqual(str, next.getKey())) {
                    return next;
                }
            }
        }
        if (LJ == null) {
            ALog.e("nation_flag_gecko", "error: NationFlag.getCountry: Null countryList.");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: NationFlag.getCountry: Country key(");
        sb.append(str);
        sb.append(") dose not exist in settings.json");
        ALog.e("nation_flag_gecko", StringBuilderCache.release(sb));
        return null;
    }
}
