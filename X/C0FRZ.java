package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantAutoTalkDialog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRZ {
    public static void LIZ(FragmentManager fragmentManager, long j, Map map) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        GroupAIAssistantAutoTalkDialog groupAIAssistantAutoTalkDialog = new GroupAIAssistantAutoTalkDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("con_short_id", j);
        if (map != null) {
            C1837340xnt.LIZJ(bundle, "mob_map", map);
        }
        groupAIAssistantAutoTalkDialog.setArguments(bundle);
        groupAIAssistantAutoTalkDialog.show(fragmentManager, "GroupAIAssistantAutoTalkDialog");
    }
}
