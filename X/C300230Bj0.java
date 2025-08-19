package X;

import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300230Bj0 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final IMessageBoardInfo LJFF;

    public C300230Bj0() {
        this(0);
    }

    public /* synthetic */ C300230Bj0(int i) {
        this("", "", false, false, false, (IMessageBoardInfo) C21248617yr.LIZLLL(IMessageBoardInfo.class));
    }

    public C300230Bj0(String uid, String secUid, boolean z, boolean z2, boolean z3, IMessageBoardInfo messageBoardInfo) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(messageBoardInfo, "messageBoardInfo");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = messageBoardInfo;
    }
}
