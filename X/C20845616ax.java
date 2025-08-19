package X;

import com.ss.android.ugc.aweme.im.service.share.model.IMGameInviteSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;

/* renamed from: X.16ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20845616ax {
    @JvmStatic
    public static IMGameInviteSharePackage LIZ(String str, String str2, String str3, String str4, String str5, String str6) {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZ = "game_invite";
        builder.LJ = str3;
        builder.LIZJ("room_id", str4);
        builder.LIZJ("game_id", str5);
        builder.LIZJ("enter_from", String.valueOf(1));
        builder.LIZJ("scheme", str6);
        builder.LIZJ("game_name", str2);
        if (str == null) {
            str = "";
        }
        builder.LIZJ("msg", str);
        return new IMGameInviteSharePackage(builder);
    }
}
