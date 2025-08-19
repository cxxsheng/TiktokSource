package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMThreadSessionInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2379909Ec implements InterfaceC2380009Ed {
    public final SessionInfo a;
    public final Message b;
    public final Lazy c;

    @Override // X.InterfaceC2380009Ed
    public final SessionInfo LJ(String str) {
        Message message;
        String rootMsgId;
        ThreadSessionInfo threadSessionInfo;
        if (this.a.isThreadChat() && (message = this.b) != null && Long.valueOf(message.getMsgId()) != null) {
            String strValueOf = String.valueOf(this.b.getMsgId());
            SessionInfo sessionInfo = this.a;
            if ((sessionInfo instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo) != null) {
                rootMsgId = threadSessionInfo.getRootMsgId();
            } else {
                rootMsgId = null;
            }
            if (Intrinsics.areEqual(strValueOf, rootMsgId)) {
                List<String> list = ((C2005207mZ) IMThreadSessionInfoSetting.LIZLLL.getValue()).LIZ;
                if (list == null) {
                    list = IMThreadSessionInfoSetting.LIZ;
                }
                if (str != null && list.contains(str)) {
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_MSG_CELL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rootMessage, currentSessionInfo, cellName = ");
                    sb.append(str);
                    sb.append(", msg = ");
                    sb.append(this.b.getMsgId());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return this.a;
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_MSG_CELL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rootMessage, rootWrapperSessionInfo, cellName = ");
                sb2.append(str);
                sb2.append(",msg = ");
                sb2.append(this.b.getMsgId());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return (SessionInfo) this.c.getValue();
            }
            List list2 = ((C2005207mZ) IMThreadSessionInfoSetting.LIZLLL.getValue()).LIZIZ;
            if (list2 == null) {
                list2 = IMThreadSessionInfoSetting.LIZIZ;
            }
            if (str != null && list2.contains(str)) {
                IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_MSG_CELL;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("thread message, rootWrapperSessionInfo, cellName = ");
                sb3.append(str);
                sb3.append(",msg = ");
                sb3.append(this.b.getMsgId());
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return (SessionInfo) this.c.getValue();
            }
            IMModuleTag iMModuleTag4 = IMModuleTag.THREAD_MSG_CELL;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("thread message, currentSessionInfo, cellName = ");
            sb4.append(str);
            sb4.append(",msg = ");
            sb4.append(this.b.getMsgId());
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            return this.a;
        }
        return this.a;
    }

    public C2379909Ec(Message currentMessage, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        this.a = sessionInfo;
        this.b = currentMessage;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 422));
    }
}
