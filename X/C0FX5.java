package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupActiveTagsRulesDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FX5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FX5 {
    @JvmStatic
    public static void LIZ(Context context, String conversationId, String enterFrom) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        GroupActiveTagsRulesDialog groupActiveTagsRulesDialog = new GroupActiveTagsRulesDialog();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", conversationId);
        bundle.putString("enter_from", enterFrom);
        groupActiveTagsRulesDialog.setArguments(bundle);
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            groupActiveTagsRulesDialog.show(supportFragmentManager, "GroupActiveTagsRulesDialog");
        }
    }
}
