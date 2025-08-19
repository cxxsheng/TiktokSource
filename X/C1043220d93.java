package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0d93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043220d93 {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.mutableListOf(0, 1, 2);

    public static void LIZ(InterfaceC1043230d94 interfaceC1043230d94, InterfaceC1043310d9C interfaceC1043310d9C, int i) {
        CommentListVMData commentListVMDataFx;
        C1043750d9u c1043750d9u;
        if (interfaceC1043230d94 != null) {
            if (interfaceC1043230d94.i0() != 2 && i == 1) {
                return;
            }
            interfaceC1043230d94.v1(i);
            if (interfaceC1043310d9C == null || (commentListVMDataFx = interfaceC1043310d9C.Fx()) == null || (c1043750d9u = commentListVMDataFx.LJIILL) == null) {
                return;
            }
            c1043750d9u.Z = Integer.valueOf(i);
        }
    }
}
