package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727110uw6 {
    public static void LIZ(Context context, ActionType actionType, SessionInfo session, List msgList, String shootWay, String enterFrom, String entranceFrom, String shootEnterFrom) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (!supportFragmentManager.isDestroyed()) {
                MsgPublishPreviewFragment msgPublishPreviewFragment = new MsgPublishPreviewFragment(session, msgList);
                Bundle bundle = new Bundle();
                bundle.putInt("action_type", actionType.getValue());
                bundle.putString("shoot_way", shootWay);
                bundle.putString("enter_from", enterFrom);
                bundle.putString("entrance_from", entranceFrom);
                bundle.putString("shoot_enter_from", shootEnterFrom);
                msgPublishPreviewFragment.setArguments(bundle);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(msgPublishPreviewFragment, "MsgPublishPreviewFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "show failed, fragmentManager is destroyed");
            return;
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "show failed, fragmentActivity not found");
    }
}
