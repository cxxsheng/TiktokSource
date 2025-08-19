package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDesEditDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGW, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGW {
    @JvmStatic
    public static GroupDesEditDialog LIZ(String conversationId, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        GroupDesEditDialog groupDesEditDialog = new GroupDesEditDialog();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", conversationId);
        bundle.putString("enter_from", enterFrom);
        groupDesEditDialog.setArguments(bundle);
        return groupDesEditDialog;
    }
}
