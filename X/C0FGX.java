package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupNameEditBottomDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGX {
    @JvmStatic
    public static GroupNameEditBottomDialog LIZ(String conversationId, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        GroupNameEditBottomDialog groupNameEditBottomDialog = new GroupNameEditBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", conversationId);
        bundle.putString("enter_from", enterFrom);
        groupNameEditBottomDialog.setArguments(bundle);
        return groupNameEditBottomDialog;
    }
}
