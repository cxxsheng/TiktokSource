package X;

import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19615911i6 {
    public static C19616011i7 LIZ(GamePromoteCommentViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        String str = vm.h;
        if (str == null) {
            str = "";
        }
        String str2 = vm.j;
        CommentEntranceInfo commentEntranceInfo = new CommentEntranceInfo();
        commentEntranceInfo.a = vm.cl1().getValue();
        commentEntranceInfo.b = vm.x;
        commentEntranceInfo.c = vm.el1().getValue();
        commentEntranceInfo.d = vm.z;
        commentEntranceInfo.e = vm.A;
        commentEntranceInfo.f = vm.B;
        commentEntranceInfo.g = vm.C;
        commentEntranceInfo.h = vm.D;
        commentEntranceInfo.i = vm.E;
        return new C19616011i7(str, str2, commentEntranceInfo);
    }
}
