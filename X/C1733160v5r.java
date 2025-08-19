package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1733160v5r implements InterfaceC1714930ucS {
    public final HashSet<String> LIZ = new HashSet<>();

    @Override // X.InterfaceC1714930ucS
    public C1733170v5s LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return null;
    }

    @Override // X.InterfaceC1714930ucS
    public Disposable LIZIZ(List<C1733170v5s> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return null;
    }

    @Override // X.InterfaceC1714930ucS
    public boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    public final synchronized void LIZLLL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.add(msg.getUuid());
    }

    public final synchronized void LJFF(List<C1733170v5s> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Iterator<T> it = msgList.iterator();
        while (it.hasNext()) {
            this.LIZ.remove(((C1733170v5s) it.next()).LIZ.getUuid());
        }
    }

    public static boolean LJ(Message message, String key) {
        Long longOrNull;
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = RealTimeUpdateUtil.LIZ;
        String str = message.getLocalExt().get(key);
        if (str != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        } else {
            longOrNull = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgId=");
        sb.append(Long.valueOf(message.getMsgId()));
        sb.append(", key = ");
        sb.append(key);
        sb.append(", time = ");
        sb.append((jCurrentTimeMillis - jLongValue) / 1000);
        IMLog.i("RealTimeUpdateUtil", StringBuilderCache.release(sb));
        if (longOrNull != null) {
            longOrNull.longValue();
            if (System.currentTimeMillis() - longOrNull.longValue() <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                return false;
            }
            return true;
        }
        return true;
    }
}
