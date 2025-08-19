package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801810wsa {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final boolean LJI;
    public final List<C1801900wsj> LJII;

    public C1801810wsa(String title, String msgid, long j, long j2, long j3, long j4, boolean z, List<C1801900wsj> reminderlist, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(msgid, "msgid");
        Intrinsics.checkNotNullParameter(reminderlist, "reminderlist");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = title;
        this.LIZIZ = msgid;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = z;
        this.LJII = reminderlist;
    }
}
