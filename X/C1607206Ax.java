package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.ChatMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.06Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1607206Ax extends RoomRecyclableWidget implements OnMessageListener {
    public IMessageManager a;
    public final List<String> b;
    public final List<String> c;
    public final List<String> d;
    public final int e;
    public final int f;
    public final Regex g;
    public final Regex h;
    public final Regex i;
    public int j;
    public long k;
    public boolean l;

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1607206Ax() {
        /*
            r22 = this;
            r2 = r22
            r2.<init>()
            java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
            if (r0 == 0) goto L97
            X.06Aw r1 = r0.getAudioDetectService()
            if (r1 == 0) goto L1b
            java.util.List r4 = r1.getNoVolumeStrList()
            if (r4 != 0) goto L1f
        L1b:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L1f:
            r2.b = r4
            if (r1 == 0) goto L29
            java.util.List r13 = r1.getVolumeLowStrList()
            if (r13 != 0) goto L2d
        L29:
            java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
        L2d:
            r2.c = r13
            if (r1 == 0) goto L37
            java.util.List r3 = r1.getExcludeStrList()
            if (r3 != 0) goto L3b
        L37:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L3b:
            r2.d = r3
            if (r1 == 0) goto L94
            int r0 = r1.getAbnormalAudioReviewThreshold()
        L43:
            r2.e = r0
            if (r1 == 0) goto L92
            int r0 = r1.getAbnormalAudioReviewCheckWindow()
        L4b:
            r2.f = r0
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r5 = "|"
            r6 = 0
            r8 = 0
            r11 = 62
            r7 = r6
            r9 = r6
            r10 = r6
            r12 = r6
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1.<init>(r0)
            r2.g = r1
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r14 = "|"
            r15 = r6
            r16 = r6
            r17 = r8
            r18 = r6
            r19 = r6
            r20 = r11
            r21 = r6
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r1.<init>(r0)
            r2.h = r1
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r4 = "|"
            r5 = r6
            r6 = r6
            r7 = r8
            r8 = r6
            r9 = r6
            r10 = r11
            r11 = r6
            r3 = r3
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1.<init>(r0)
            r2.i = r1
            return
        L92:
            r0 = 1
            goto L4b
        L94:
            r0 = 1000(0x3e8, float:1.401E-42)
            goto L43
        L97:
            r1 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607206Ax.<init>():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastChatMessage", this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ChatMessage chatMessage;
        String content;
        ILinkServiceExternal iLinkServiceExternal;
        C0CMU pkService;
        String messageMethod = null;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        }
        if (Intrinsics.areEqual(messageMethod, "WebcastChatMessage") && (iMessage instanceof ChatMessage) && (chatMessage = (ChatMessage) iMessage) != null && !chatMessage.fromIntercom && (content = chatMessage.getContent()) != null && content.length() > 0 && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null && (pkService = iLinkServiceExternal.getPkService()) != null) {
            if (pkService.LJFF() != 0) {
                if (!this.l) {
                    String content2 = chatMessage.getContent();
                    Intrinsics.checkNotNullExpressionValue(content2, "getContent(...)");
                    boolean zContainsMatchIn = this.g.containsMatchIn(content2);
                    boolean zContainsMatchIn2 = this.h.containsMatchIn(content2);
                    boolean zContainsMatchIn3 = this.i.containsMatchIn(content2);
                    if ((zContainsMatchIn || zContainsMatchIn2) && !zContainsMatchIn3) {
                        this.j++;
                        if (this.k == 0) {
                            this.k = System.currentTimeMillis();
                        }
                    }
                    if (this.j > this.e) {
                        if (System.currentTimeMillis() - this.k < this.f * 1000) {
                            ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                            if (iLinkServiceExternal2 != null) {
                                iLinkServiceExternal2.notifyStartAudioDiagnosis();
                            }
                            this.l = true;
                        }
                        this.k = 0L;
                        this.j = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            this.l = false;
        }
    }
}
