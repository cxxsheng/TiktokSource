package X;

import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725460utR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(InterfaceC559030LpS interfaceC559030LpS, String str, String str2) {
        String str3 = C1725560utb.LIZ.LIZ(false).LIZIZ;
        List listLJIIL = EmojiViewHelper.LJIIL(null, str3, null);
        Intrinsics.checkNotNullExpressionValue(listLJIIL, "getValidEmojisStr(...)");
        interfaceC559030LpS.LJJIFFI("emoji_list", CollectionsKt___CollectionsKt.joinToString$default(listLJIIL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        interfaceC559030LpS.LJJIFFI(MiPushMessage.KEY_CONTENT, str3);
        interfaceC559030LpS.LJJIFFI("sender", str);
        interfaceC559030LpS.LJJIFFI("receiver", str2);
    }

    public static void LIZLLL(boolean z, C1725470utS state, Integer num, String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, state.LIZLLL);
        LIZ(interfaceC559030LpSLIZLLL, state.LJ, state.LJFF);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(z ? 1 : 0, "success");
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJJIFFI("error_msg", str);
        c1849320y7D.LJIL(state.LIZ, "from");
        c1849320y7D.LJIL(state.LJIIJ, "type");
        C561100Lsn.LIZ(c1849320y7D, "im_tickle_anim_monitor");
    }

    public static void LJ(String str, String value, boolean z, Integer num, String str2) {
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "success");
        c1849320y7D.LJJIFFI("key", str);
        c1849320y7D.LJJIFFI("value", value);
        c1849320y7D.LJJIFFI("enter_method", str2);
        c1849320y7D.LJI(num, "error_code");
        C561100Lsn.LIZ(c1849320y7D, "im_tickle_setting_monitor");
    }

    public static void LIZIZ(long j, String str, boolean z, String str2, boolean z2, Integer num) {
        int i;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        LIZ(interfaceC559030LpSLIZLLL, C0FQE.LIZ(), str2);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "success");
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJIJJLI(j, "duration");
        c1849320y7D.LJIL(z2 ? 1 : 0, "is_pet_elf");
        C561100Lsn.LIZ(c1849320y7D, "im_tickle_action_monitor");
    }
}
