package X;

import android.os.SystemClock;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2$setup$1$onMsgInit$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2$setup$1$onReaderDataGet$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0uW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710990uW6 implements InterfaceC1710970uW4 {
    public final /* synthetic */ ReadStateViewModelV2 LIZ;
    public final /* synthetic */ MessageReadStatusModel LIZIZ;
    public final /* synthetic */ AbstractC1714740uc9 LIZJ;

    @Override // X.InterfaceC1710970uW4
    public final void LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onMsgUpdate update msg ref ");
        sb.append(message.getMsgId());
        sb.append(' ');
        sb.append(System.identityHashCode(message));
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        ReadStateViewModelV2 readStateViewModelV2 = this.LIZ;
        readStateViewModelV2.getClass();
        readStateViewModelV2.Yk1().LIZ = message;
        this.LIZJ.LJJIIZ(message);
    }

    @Override // X.InterfaceC1710970uW4
    public final void LIZIZ(Message message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onMsgSuccess ");
        sb.append(message.getMsgId());
        sb.append(' ');
        sb.append(System.identityHashCode(message));
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LIZJ.LJJIIZ(message);
        if (this.LIZ.al1(message)) {
            this.LIZ.e = SystemClock.uptimeMillis();
            ReadStateViewModelV2 readStateViewModelV2 = this.LIZ;
            readStateViewModelV2.getClass();
            readStateViewModelV2.Yk1().LIZ = message;
            if (z) {
                this.LIZ.el1(message, true);
                this.LIZ.fl1(2000L, message, true);
            } else {
                this.LIZ.el1(message, false);
                this.LIZ.fl1(2000L, message, true);
            }
        }
    }

    @Override // X.InterfaceC1710970uW4
    public final void LIZJ(int i, Message message) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" init msg ");
        sb.append(System.identityHashCode(message));
        sb.append(" from = ");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Message message2 = this.LIZ.Yk1().LIZ;
        if (message2 == null || message2.getMsgId() != message.getMsgId()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" new readState ");
            MessageReadStatusModel messageReadStatusModel = this.LIZIZ;
            if (messageReadStatusModel != null) {
                lValueOf = Long.valueOf(messageReadStatusModel.getMsgId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(' ');
            sb2.append(message.getMsgId());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            MessageReadStatusModel messageReadStatusModel2 = this.LIZIZ;
            if (messageReadStatusModel2 != null && messageReadStatusModel2.getMsgId() == message.getMsgId()) {
                List<Long> readUidList = this.LIZIZ.getReadUidList();
                Intrinsics.checkNotNullExpressionValue(readUidList, "getReadUidList(...)");
                List<Long> allUidList = this.LIZIZ.getAllUidList();
                Intrinsics.checkNotNullExpressionValue(allUidList, "getAllUidList(...)");
                C1706920uPX c1706920uPX = new C1706920uPX(message, readUidList, allUidList, 8);
                this.LIZ.bl1(c1706920uPX, false);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.LIZ), ImThreadManager.LJ(), null, new ReadStateViewModelV2$setup$1$onMsgInit$1(this.LIZIZ, c1706920uPX, null), 2, null);
            } else {
                this.LIZ.bl1(new C1706920uPX(message, null, null, 14), false);
            }
        }
        if (message.isSuccessOrNormal()) {
            LIZIZ(message, false);
        }
    }

    public C1710990uW6(ReadStateViewModelV2 readStateViewModelV2, MessageReadStatusModel messageReadStatusModel, AbstractC1714740uc9 abstractC1714740uc9) {
        this.LIZ = readStateViewModelV2;
        this.LIZIZ = messageReadStatusModel;
        this.LIZJ = abstractC1714740uc9;
    }

    @Override // X.InterfaceC1710970uW4
    public final void LIZ(String msgUUID, String from, List readerIdList, List allReaderIdList) {
        String uuid;
        Long lValueOf;
        boolean z;
        String uuid2;
        long jUptimeMillis;
        Intrinsics.checkNotNullParameter(msgUUID, "msgUUID");
        Intrinsics.checkNotNullParameter(readerIdList, "readerIdList");
        Intrinsics.checkNotNullParameter(allReaderIdList, "allReaderIdList");
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onReaderDataGet from ");
        sb.append(from);
        sb.append(' ');
        Message message = this.LIZ.Yk1().LIZ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(' ');
        sb.append(msgUUID);
        sb.append(' ');
        Message message2 = this.LIZ.Yk1().LIZ;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        boolean z2 = false;
        if ((!allReaderIdList.isEmpty()) && allReaderIdList.size() != this.LIZ.Yk1().LIZJ.size()) {
            z = true;
        } else {
            z = false;
        }
        Message message3 = this.LIZ.Yk1().LIZ;
        if (message3 != null) {
            uuid2 = message3.getUuid();
        } else {
            uuid2 = null;
        }
        if (Intrinsics.areEqual(msgUUID, uuid2) && (readerIdList.size() >= this.LIZ.Yk1().LIZIZ.size() || z)) {
            if (!Intrinsics.areEqual(this.LIZ.Yk1().LIZIZ, readerIdList)) {
                this.LIZ.Yk1().LIZIZ = readerIdList;
                z2 = true;
            }
            if (!Intrinsics.areEqual(this.LIZ.Yk1().LIZJ, allReaderIdList)) {
                this.LIZ.Yk1().LIZJ = allReaderIdList;
                z2 = true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("result diff: ");
        sb2.append(z2);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (z2) {
            if (Intrinsics.areEqual(from, "from_p2p")) {
                if (this.LIZ.e > 0) {
                    jUptimeMillis = 250 - (SystemClock.uptimeMillis() - this.LIZ.e);
                } else {
                    jUptimeMillis = 0;
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.READ_STATE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("remainWt: ");
                sb3.append(jUptimeMillis);
                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                if (jUptimeMillis <= 0) {
                    ReadStateViewModelV2 readStateViewModelV2 = this.LIZ;
                    readStateViewModelV2.bl1(readStateViewModelV2.Yk1(), true);
                    return;
                } else {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.LIZ), null, null, new ReadStateViewModelV2$setup$1$onReaderDataGet$1(jUptimeMillis, this.LIZ, null), 3, null);
                    return;
                }
            }
            ReadStateViewModelV2 readStateViewModelV22 = this.LIZ;
            readStateViewModelV22.bl1(readStateViewModelV22.Yk1(), true);
        }
    }
}
