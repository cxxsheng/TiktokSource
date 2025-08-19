package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.singlechat.actions.CloseFriendModifyBgDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394750FTa {
    public static void LIZ(String conversationId, String from) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(from, "from");
        Activity activityLJ = C1740710vI2.LJ();
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            CloseFriendModifyBgDialog closeFriendModifyBgDialog = new CloseFriendModifyBgDialog();
            Bundle bundle = new Bundle();
            bundle.putString("key_conversation_id", conversationId);
            bundle.putString("key_enter_from", from);
            closeFriendModifyBgDialog.setArguments(bundle);
            closeFriendModifyBgDialog.show(fragmentActivity.getSupportFragmentManager(), "CloseFriendModifyBgDialog");
        }
    }
}
