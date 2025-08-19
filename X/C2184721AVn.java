package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184721AVn extends GoldInteractionBaseViewModel {
    public static final /* synthetic */ int l = 0;

    @Override // com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel
    public final void el1(Aweme aweme, C2184761AVr item, String sendUserId, boolean z, int i) {
        String strLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        if (i == 2) {
            strLIZJ = C2184741AVp.LIZJ(item.LIZIZ(), item.LIZJ());
        } else {
            strLIZJ = "null";
        }
        boolean zAl1 = al1();
        String str2 = this.h;
        if (z) {
            str = "return_gold_coins";
        } else {
            str = "receive_gold_coins";
        }
        C1AWD.LJIIIIZZ(aweme, item, zAl1, str2, str, this.i, 0, "right_button", strLIZJ);
    }

    @Override // com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel
    public final void fl1(Aweme aweme, C2184761AVr item, String sendUserId, boolean z, int i) {
        String strLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        if (i == 2) {
            strLIZJ = C2184741AVp.LIZJ(item.LIZIZ(), item.LIZJ());
        } else {
            strLIZJ = "null";
        }
        boolean zAl1 = al1();
        String str2 = this.h;
        if (z) {
            str = "return_gold_coins";
        } else {
            str = "receive_gold_coins";
        }
        C1AWD.LJIIIIZZ(aweme, item, zAl1, str2, str, this.i, 1, "right_button", strLIZJ);
    }
}
