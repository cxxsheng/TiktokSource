package X;

import com.bytedance.android.livesdk.backupsei.core.BackupSeiProducer2;
import com.bytedance.android.livesdk.message.model.BackupSeiMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270020AbN {
    public final LiveCore LIZ;
    public final IMessageManager LIZIZ;
    public boolean LIZJ;
    public final BackupSeiProducer2 LIZLLL;
    public final C270030AbO LJ;

    public final void LIZ() {
        C069B.LIZ(hashCode(), "BackupSeiAnchor", "call attach", true);
        if (!this.LIZJ) {
            BackupSeiProducer2 backupSeiProducer2 = this.LIZLLL;
            LiveCore liveCore = this.LIZ;
            backupSeiProducer2.getClass();
            Intrinsics.checkNotNullParameter(liveCore, "liveCore");
            C069B.LIZ(backupSeiProducer2.hashCode(), "BackupSeiProducer", "attach: ", false);
            liveCore.setAddSeiListener(backupSeiProducer2.LJFF);
            backupSeiProducer2.LIZ();
            this.LIZIZ.addMessageListener(MessageType.BACKUP_SEI_MESSAGE.getIntType(), this.LJ);
            this.LIZJ = true;
        }
    }

    public final void LIZIZ() {
        C069B.LIZ(hashCode(), "BackupSeiAnchor", "call detach", true);
        if (this.LIZJ) {
            BackupSeiProducer2 backupSeiProducer2 = this.LIZLLL;
            LiveCore liveCore = this.LIZ;
            backupSeiProducer2.getClass();
            Intrinsics.checkNotNullParameter(liveCore, "liveCore");
            C069B.LIZ(backupSeiProducer2.hashCode(), "BackupSeiProducer", "detach: ", false);
            liveCore.setAddSeiListener(null);
            backupSeiProducer2.LIZLLL.clear();
            this.LIZIZ.removeMessageListener(MessageType.BACKUP_SEI_MESSAGE.getIntType(), this.LJ);
            this.LIZJ = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0AbO] */
    public C270020AbN(LiveCore liveCore, IMessageManager messageManager, C0AZE testListener) {
        Intrinsics.checkNotNullParameter(liveCore, "liveCore");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(testListener, "testListener");
        this.LIZ = liveCore;
        this.LIZIZ = messageManager;
        this.LIZLLL = new BackupSeiProducer2(new C936660aNB(null, 0), testListener);
        this.LJ = new OnMessageListener() { // from class: X.0AbO
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                if (iMessage instanceof BackupSeiMessage) {
                    this.a.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receiveMsg: msgId = ");
                    BackupSeiMessage backupSeiMessage = (BackupSeiMessage) iMessage;
                    sb.append(backupSeiMessage.getMessageId());
                    sb.append(", ");
                    sb.append(backupSeiMessage.getSource());
                    sb.append(", ");
                    sb.append(backupSeiMessage.getStreamId());
                    sb.append(", ");
                    sb.append(backupSeiMessage.getBackupSeiListStr());
                    C069B.LIZIZ("BackupSeiAnchor", StringBuilderCache.release(sb));
                }
            }
        };
    }
}
