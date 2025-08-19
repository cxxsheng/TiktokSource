package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611610rvo implements IInterceptorWithName {
    public final Map<Integer, String> a;
    public final Map<String, IWRDSSupportMessage> b;
    public final long c;
    public final ILogger d;

    @Override // com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName
    public final String getName() {
        return "WRDSVersionCheck";
    }

    public static String LIZ(IMessage iMessage) {
        if (!(iMessage instanceof IWRDSSupportMessage)) {
            return LIZIZ(iMessage.getMessageMethod(), null);
        }
        if (!((IWRDSSupportMessage) iMessage).isWRDSMessage()) {
            return LIZIZ(iMessage.getMessageMethod(), null);
        }
        return LIZIZ(iMessage.getMessageMethod(), ((IWRDSSupportMessage) iMessage).getWRDSSubKey());
    }

    public final void LIZLLL(IMessage message) {
        String messageMethod;
        Intrinsics.checkNotNullParameter(message, "message");
        if ((message instanceof IWRDSSupportMessage) && ((IWRDSSupportMessage) message).isWRDSMessage() && (messageMethod = message.getMessageMethod()) != null) {
            ((HashMap) this.a).put(Integer.valueOf(message.getIntType()), messageMethod);
            ((HashMap) this.b).put(LIZ(message), message);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onMessage(com.ss.ugc.live.sdk.message.data.IMessage r12) {
        /*
            r11 = this;
            java.lang.String r6 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r6)
            boolean r0 = r12 instanceof com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
            r10 = 0
            if (r0 != 0) goto Lb
            return r10
        Lb:
            r0 = r12
            com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage r0 = (com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage) r0
            boolean r0 = r0.isWRDSMessage()
            if (r0 != 0) goto L15
            return r10
        L15:
            long r3 = r12.getRoomId()
            long r1 = r11.c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 1
            if (r0 == 0) goto Lb7
            long r2 = r12.getRoomId()
            r9 = r12
            com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage r9 = (com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage) r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            java.util.Set<java.lang.Long> r1 = X.C280520AsJ.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.util.concurrent.CopyOnWriteArraySet r1 = (java.util.concurrent.CopyOnWriteArraySet) r1
            boolean r0 = r1.contains(r0)
            java.lang.String r8 = "message.wrdsKey"
            if (r0 == 0) goto Lb5
            java.lang.String r1 = r9.getWRDSKey()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            java.lang.String r0 = r9.getWRDSSubKey()
            java.lang.String r7 = X.C280520AsJ.LIZ(r1, r0)
            java.util.Map<java.lang.Long, java.util.Map<java.lang.String, com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage>> r1 = X.C280520AsJ.LIZIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r6 = r1.get(r0)
            java.util.Map r6 = (java.util.Map) r6
            if (r6 != 0) goto L65
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.put(r0, r6)
        L65:
            java.lang.Object r0 = r6.get(r7)
            com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage r0 = (com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage) r0
            if (r0 == 0) goto L79
            long r3 = r9.getWRDSVersion()
            long r1 = r0.getWRDSVersion()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb5
        L79:
            r6.put(r7, r9)
        L7c:
            com.ss.ugc.live.sdk.message.interfaces.ILogger r3 = r11.d
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "receive preload wrds: "
            r2.append(r0)
            java.lang.String r1 = r9.getWRDSKey()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            java.lang.String r0 = r9.getWRDSSubKey()
            java.lang.String r0 = X.C280520AsJ.LIZ(r1, r0)
            r2.append(r0)
            r0 = 95
            r2.append(r0)
            long r0 = r12.getRoomId()
            r2.append(r0)
            java.lang.String r0 = ", preload: "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C1618190s6Q.LIZJ(r3, r0)
            return r10
        Lb5:
            r5 = 0
            goto L7c
        Lb7:
            java.util.Map<java.lang.String, com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage> r1 = r11.b
            java.lang.String r0 = LIZ(r12)
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
            com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage r0 = (com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage) r0
            if (r0 == 0) goto Ld6
            com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage r12 = (com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage) r12
            long r3 = r12.getWRDSVersion()
            long r1 = r0.getWRDSVersion()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Ld6
            return r5
        Ld6:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1611610rvo.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):boolean");
    }

    public C1611610rvo(long j, ILogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.c = j;
        this.d = logger;
        this.a = new HashMap();
        this.b = new HashMap();
    }

    public static String LIZIZ(String str, String str2) {
        if (str == null) {
            str = "Unknown";
        }
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final IMessage LIZJ(int i, String str) {
        String str2 = (String) ((HashMap) this.a).get(Integer.valueOf(i));
        Object obj = null;
        if (str2 == null) {
            return null;
        }
        Object obj2 = ((HashMap) this.b).get(LIZIZ(str2, str));
        if (obj2 instanceof IMessage) {
            obj = obj2;
        }
        return (IMessage) obj;
    }
}
