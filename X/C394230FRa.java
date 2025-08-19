package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGrowthDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394230FRa {
    public static void LIZ(FragmentManager fragmentManager, IMUser iMUser, long j, Map map) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        GroupAIAssistantGrowthDialog groupAIAssistantGrowthDialog = new GroupAIAssistantGrowthDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("con_short_id", j);
        bundle.putSerializable("ai_assistant", iMUser);
        C1837340xnt.LIZJ(bundle, "mob_map", map);
        groupAIAssistantGrowthDialog.setArguments(bundle);
        groupAIAssistantGrowthDialog.show(fragmentManager, "GroupAIAssistantGrowthDialog");
    }
}
