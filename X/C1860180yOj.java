package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1860180yOj {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;

    public C1860180yOj(int i, int i2, String roomId, String anchorId, String chatType) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = roomId;
        this.LIZLLL = anchorId;
        this.LJ = chatType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1860180yOj(int i, int i2, String str, String str2, int i3) {
        String str3 = str2;
        String str4 = str;
        int i4 = i2;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        this(i5, (i3 & 2) != 0 ? i5 : i4, (i3 & 4) != 0 ? "" : str4, (i3 & 8) != 0 ? "" : str3, (i3 & 16) == 0 ? null : "");
    }
}
