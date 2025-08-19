package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749640TLz {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Function0 useAIImageExpand) {
        Intrinsics.checkNotNullParameter(useAIImageExpand, "useAIImageExpand");
        if (((Boolean) useAIImageExpand.invoke()).booleanValue()) {
            return 4L;
        }
        return 0L;
    }

    public static boolean LIZJ(ArrayList editInfo) {
        Intrinsics.checkNotNullParameter(editInfo, "editInfo");
        Iterator it = editInfo.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((((Number) next).longValue() & 4) != 0) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r9) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749640TLz.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData):java.util.ArrayList");
    }
}
