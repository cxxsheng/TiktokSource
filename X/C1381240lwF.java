package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupSilentMemberListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381240lwF {
    public static GroupSilentMemberListFragment LIZ(int i, String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        GroupSilentMemberListFragment groupSilentMemberListFragment = new GroupSilentMemberListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", conversationId);
        bundle.putInt("member_select_container_id", i);
        bundle.putBoolean("hide_top_label", z);
        groupSilentMemberListFragment.setArguments(bundle);
        return groupSilentMemberListFragment;
    }
}
