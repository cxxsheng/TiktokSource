package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714270ubO {
    public final List<Message> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final ReceiveMsgExtra LJ;
    public final List<C1714590ubu> LJFF;

    public C1714270ubO(List<Message> list, int i, int i2, String from, ReceiveMsgExtra receiveMsgExtra, List<C1714590ubu> list2) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = from;
        this.LJ = receiveMsgExtra;
        this.LJFF = list2;
    }
}
