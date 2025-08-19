package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGreetingDialog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRY {
    public static void LIZ(FragmentManager fragmentManager, long j, String botUid, Map map) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(botUid, "botUid");
        GroupAIAssistantGreetingDialog groupAIAssistantGreetingDialog = new GroupAIAssistantGreetingDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("con_short_id", j);
        bundle.putString("uid", botUid);
        if (map != null) {
            C1837340xnt.LIZJ(bundle, "mob_map", map);
        }
        groupAIAssistantGreetingDialog.setArguments(bundle);
        groupAIAssistantGreetingDialog.show(fragmentManager, "GroupAIAssistantGreetingDialog");
    }
}
