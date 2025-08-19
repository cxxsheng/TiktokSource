package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719860ukP extends BaseImComponent implements InterfaceC1716320ueh {
    @Override // X.InterfaceC1716320ueh
    public final void HT(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1719860ukP(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // X.InterfaceC1716320ueh
    public final Map<String, String> da0(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ConversationExtKt.LJLLI(conversation)) {
            IMLog.i("hasUnReadGroupOwnerMsg is true ");
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(new Pair("a:s_un_read_group_owner_msg", "0"), new Pair("a:s_un_read_vote_msg", "0"), new Pair("a:s_un_read_coupon_msg", "0"), new Pair("a:s_un_read_live_advance_msg", "0")));
        }
        if (!ConversationExtKt.LJLJL(conversation)) {
            IMLog.i("hasConvertHistoryGroupOwnerMsg2Flag is true ");
            linkedHashMap.put("a:s_history_unread_group_owner_msg_status", ProfileManager.VERSION);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the map is update local ext is ");
        sb.append(linkedHashMap);
        IMLog.i(StringBuilderCache.release(sb));
        return linkedHashMap;
    }
}
