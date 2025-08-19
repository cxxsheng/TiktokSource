package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiDataRepository;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7Q, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7Q {
    @JvmStatic
    public static AutoEmojiDataRepository LIZIZ(FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (AutoEmojiDataRepository) C1727890uxM.LIZ(ctx).get(AutoEmojiDataRepository.class);
    }

    public static C551910Ldy LIZ(boolean z, Integer num, String keyword, String cid, String source, int i, boolean z2) {
        String strValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!z) {
            strValueOf = String.valueOf(C1754620veT.LJ(cid));
        } else {
            strValueOf = "0";
        }
        C551910Ldy c551910Ldy = new C551910Ldy(keyword, source, strValueOf, cid, 0);
        c551910Ldy.LJIIIIZZ = z2;
        c551910Ldy.LJFF = i;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c551910Ldy.LJI = iIntValue;
        return c551910Ldy;
    }
}
