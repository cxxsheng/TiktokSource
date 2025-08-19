package X;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21127217fH {
    public final LinkedHashMap<String, Long> LIZ;
    public final LinkedHashMap<String, Long> LIZIZ;

    public C21127217fH(LinkedHashMap<String, Long> blackDownloadList, LinkedHashMap<String, Long> whiteDeleteList) {
        Intrinsics.checkNotNullParameter(blackDownloadList, "blackDownloadList");
        Intrinsics.checkNotNullParameter(whiteDeleteList, "whiteDeleteList");
        this.LIZ = blackDownloadList;
        this.LIZIZ = whiteDeleteList;
    }
}
