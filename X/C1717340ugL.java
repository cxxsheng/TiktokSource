package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.ChatPopStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.sdk.abtest.LivePreviewTopSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717340ugL extends BaseImComponent implements InterfaceC1719600ujz {
    public final GroupSessionInfo g;
    public int h;

    @Override // X.InterfaceC1719600ujz
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1719600ujz
    public final AnchorType LIZLLL() {
        return AnchorType.MoreView;
    }

    @Override // X.InterfaceC1719600ujz
    public final String LJII() {
        return C0FEA.LIZ(R.string.__res_0x7f113f85);
    }

    @Override // X.InterfaceC1719600ujz
    public final int getPriority() {
        return ChatPopStrategy.LiveAdvance.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJI(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJJ(this);
        }
    }

    @Override // X.InterfaceC1719600ujz
    public final void LJIIJJI() {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("KEY_SHOW_LIVE_ANNOUNCEMENT_COUNT", System.currentTimeMillis());
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        int i = this.h + 1;
        this.h = i;
        c1754050vdYLJ2.LIZ.storeInt("KEY_LAST_SHOW_LIVE_ANNOUNCEMENT_BUBBLE_TIME", i);
    }

    @Override // X.InterfaceC1719600ujz
    public final C1717330ugK canShow() {
        int i;
        if (((Boolean) LivePreviewTopSetting.LIZ.getValue()).booleanValue()) {
            return new C1717330ugK(false, "in LivePreviewTopSetting");
        }
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIIJ) {
            return new C1717330ugK(false, "in saas");
        }
        Map<String, C1705260uMr> map = C1705250uMq.LIZ;
        GroupSessionInfo sessionInfo = this.g;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.getGroupRole() == GroupRole.OWNER.getValue() && GroupConfigsManager.LJLIIL(sessionInfo)) {
            i = C1754050vdY.LJ().LIZ.getInt("KEY_LAST_SHOW_LIVE_ANNOUNCEMENT_BUBBLE_TIME", 0);
            if (i < 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showFansLiveAnnouncementBubbleCount countt is ");
                sb.append(i);
                IMLog.i("IM_CHAT_MANAGER", StringBuilderCache.release(sb));
                if (System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("KEY_SHOW_LIVE_ANNOUNCEMENT_COUNT", 0L) < 604800000) {
                }
            }
            this.h = i;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g.getConversationId());
            if (this.h == -1 && !ConversationExtKt.LLJJIJIIJIL(conversationLJII)) {
                return new C1717330ugK(true, "");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cnt = ");
            sb2.append(this.h);
            return new C1717330ugK(false, StringBuilderCache.release(sb2));
        }
        IMLog.i("IM_CHAT_MANAGER", "showFansLiveAnnouncementBubbleCount nott fans Group owner");
        i = -1;
        this.h = i;
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.g.getConversationId());
        if (this.h == -1) {
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("cnt = ");
        sb22.append(this.h);
        return new C1717330ugK(false, StringBuilderCache.release(sb22));
    }

    public C1717340ugL(GroupSessionInfo groupSessionInfo) {
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        this.g = groupSessionInfo;
        this.h = -1;
    }
}
