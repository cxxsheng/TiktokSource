package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.LightInteractionType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2242541CjB {
    public void LIZ(View view, C2242671CjO holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LIZJ(C2242671CjO holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void LJ(C2242671CjO holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public static C2243081Ck3 LJFF(User user, String gdLabel, String content) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(user.getNickname());
        sb.append(": ");
        sb.append(content);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aweme://notification?gd_label=");
        sb2.append(gdLabel);
        return new C2243081Ck3(null, user, strRelease, StringBuilderCache.release(sb2));
    }

    public void LIZIZ(C2242671CjO holder, User user, String accountType, String enterMethod) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (user != null) {
            holder.m2(holder.k, user, C2242581CjF.LIZ(holder, user, enterMethod));
            holder.t2(user, accountType, holder.T, holder.U, enterMethod, null);
        }
    }

    public void LIZLLL(C2242671CjO holder, LightInteractionType btnType, User user, String gdLabel, String content) {
        C2243081Ck3 c2243081Ck3LJFF;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(content, "content");
        if (user != null) {
            c2243081Ck3LJFF = LJFF(user, gdLabel, content);
        } else {
            c2243081Ck3LJFF = null;
        }
        if (btnType == LightInteractionType.LIGHT) {
            C2242951Cjq c2242951Cjq = holder.C2;
            if (c2242951Cjq != null) {
                c2242951Cjq.LJIILL(5, c2243081Ck3LJFF, false);
                return;
            }
            return;
        }
        C2242951Cjq c2242951Cjq2 = holder.C2;
        if (c2242951Cjq2 == null) {
            return;
        }
        c2242951Cjq2.LJI(5, c2243081Ck3LJFF, holder.U);
    }
}
