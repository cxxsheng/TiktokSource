package X;

import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatGroupTipBlock;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755220vfR {
    public static final void LIZ(C1755200vfP c1755200vfP, String title, boolean z) {
        Intrinsics.checkNotNullParameter(c1755200vfP, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        if (((ArrayList) c1755200vfP.s).size() > 0) {
            GroupChatGroupTipBlock groupChatGroupTipBlock = new GroupChatGroupTipBlock(new C0FQ7(title, null, 0, 62), z);
            c1755200vfP.c = groupChatGroupTipBlock;
            AbstractC1832310xfm<?, ?> abstractC1832310xfm = c1755200vfP.h;
            if (abstractC1832310xfm != null) {
                AbstractC1832310xfm.LJJIJ(abstractC1832310xfm, c1755200vfP, groupChatGroupTipBlock);
            }
            if (c1755200vfP.g == 0) {
                groupChatGroupTipBlock.LJJIIJ(0);
            } else {
                groupChatGroupTipBlock.LJJIIJ(8);
            }
        }
    }
}
