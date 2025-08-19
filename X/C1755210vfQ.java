package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatGroupTipBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755210vfQ {
    public static void LIZ(C1755260vfV c1755260vfV, AbstractC1755130vfI block, LinearLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(c1755260vfV, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (((ArrayList) c1755260vfV.s).size() > 0) {
            C1755310vfa c1755310vfa = new C1755310vfa(new C0FQ7(null, null, 0, 63));
            block.c = c1755310vfa;
            c1755260vfV.LJJIIZ(c1755310vfa, true);
            c1755260vfV.LJJIIJZLJL(block, lp, true);
        } else {
            c1755260vfV.LJJIIJZLJL(block, lp, true);
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block added, child = ");
        sb.append(block.getClass().getSimpleName());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static void LIZIZ(C1755260vfV c1755260vfV, String title, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(c1755260vfV, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        GroupChatGroupTipBlock groupChatGroupTipBlock = new GroupChatGroupTipBlock(new C0FQ7(title, null, 0, 62), false);
        c1755260vfV.getClass();
        c1755260vfV.c = groupChatGroupTipBlock;
        AbstractC1832310xfm<?, ?> abstractC1832310xfm = c1755260vfV.h;
        if (abstractC1832310xfm instanceof C1755260vfV) {
            Intrinsics.checkNotNull(abstractC1832310xfm, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chatprofile.block.layout.LinearBlockGroup");
            AbstractC1832310xfm.LJJIJIIJI(abstractC1832310xfm, c1755260vfV, groupChatGroupTipBlock, (ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            AbstractC1832310xfm<?, ?> abstractC1832310xfm2 = c1755260vfV.h;
            if (abstractC1832310xfm2 != null) {
                AbstractC1832310xfm.LJJIJ(abstractC1832310xfm2, c1755260vfV, groupChatGroupTipBlock);
            }
        }
        if (c1755260vfV.g == 0) {
            groupChatGroupTipBlock.LJJIIJ(0);
        } else {
            groupChatGroupTipBlock.LJJIIJ(8);
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("title added, title = ");
        sb.append(title);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
