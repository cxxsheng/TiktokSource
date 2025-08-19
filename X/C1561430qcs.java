package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561430qcs extends C1561440qct {
    public final String LIZLLL;
    public final List<String> LJ;
    public final Map<String, C1561410qcq> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1561430qcs(String channelPath, C1569840qqR trace) {
        super(trace);
        Intrinsics.checkNotNullParameter(channelPath, "channelPath");
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZLLL = channelPath;
        this.LJ = new ArrayList();
        this.LJFF = new HashMap();
    }
}
