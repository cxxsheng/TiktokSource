package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.mob.AladdinCardClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YER, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YER {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(view);
        AladdinCardClickMobEvent aladdinCardClickMobEvent = new AladdinCardClickMobEvent();
        aladdinCardClickMobEvent.LJJI("aladdin_card_type", "user");
        aladdinCardClickMobEvent.LJJI("card_position", MiPushMessage.KEY_CONTENT);
        aladdinCardClickMobEvent.LJJZ(itemMobParamLIZ.LJFF);
        aladdinCardClickMobEvent.LJJI("to_user_id", str);
        aladdinCardClickMobEvent.LJJLIIIJL(itemMobParamLIZ.LJIILLIIL);
        aladdinCardClickMobEvent.post();
    }

    public static void LIZIZ(View view, String cardPosition, String tagId) {
        Intrinsics.checkNotNullParameter(cardPosition, "cardPosition");
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        Intrinsics.checkNotNullParameter(view, "view");
        ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(view);
        AladdinCardClickMobEvent aladdinCardClickMobEvent = new AladdinCardClickMobEvent();
        aladdinCardClickMobEvent.LJJI("aladdin_card_type", "tag");
        aladdinCardClickMobEvent.LJJI("card_position", cardPosition);
        aladdinCardClickMobEvent.LJJZ(itemMobParamLIZ.LJFF);
        aladdinCardClickMobEvent.LJJI("tag_id", tagId);
        aladdinCardClickMobEvent.LJJLIIIJL(itemMobParamLIZ.LJIILLIIL);
        aladdinCardClickMobEvent.post();
    }
}
