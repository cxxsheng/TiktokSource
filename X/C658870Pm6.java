package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C658870Pm6 extends AbstractC658900Pm9 {
    public C658870Pm6() {
        this(null, null, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C658870Pm6(String linkId, String name, int i) {
        linkId = (i & 1) != 0 ? "" : linkId;
        name = (i & 2) != 0 ? "VideoOff" : name;
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        Intrinsics.checkNotNullParameter(name, "name");
        super(linkId, 0, name);
    }
}
