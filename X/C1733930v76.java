package X;

import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v76, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733930v76 {
    public static final C1733930v76 LIZ = new C1733930v76();

    public static void LIZIZ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        UpsetSettingsExtHelper.LIZJ(cid, CollectionsKt__CollectionsJVMKt.listOf(new C1858430yLu("a:has_send_wish_sticker", "true")), null, 12);
    }

    public static void LIZJ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        UpsetSettingsExtHelper.LIZJ(cid, CollectionsKt__CollectionsJVMKt.listOf(new C1858430yLu("a:has_show_birthday_wish", "true")), null, 12);
    }

    public static void LIZ(String str, String str2, C1735050v8u sendParam) {
        Intrinsics.checkNotNullParameter(sendParam, "sendParam");
        if (str == null) {
            return;
        }
        if (sendParam.LIZLLL != null) {
            LightInteractionService.LIZIZ.LIZJ(sendParam);
        } else {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str;
            userRequestParam.LIZIZ = str2;
            c0ff8.LIZ.LJ = "launch_remind";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS918S0100000_34(sendParam, 804));
        }
        LIZIZ(C1754620veT.LIZJ(str));
    }
}
