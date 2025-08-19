package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289700BGz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, String channel, String str, String str2) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (str3 == null) {
            str3 = "";
        }
        TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams(str3, "", 0, false, -1, null, str2);
        tokenShareDialogParams.setTargetChannelKey(channel);
        tokenShareDialogParams.setNeedMobShow(true);
        C19453610x1.LIZIZ.inviteFriendsByChannel(activity, tokenShareDialogParams);
    }
}
