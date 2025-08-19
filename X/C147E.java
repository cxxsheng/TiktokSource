package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.api.model.Channel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.147E, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147E implements C148W, AnonymousClass1475 {
    public static final C147E a = new C147E();
    public static final Map<String, C148Z> b = new LinkedHashMap();

    public final void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear tag=");
        sb.append(str);
        C147P.LIZ("MessageServiceImpl", StringBuilderCache.release(sb));
        AnonymousClass1471.LIZ(this, str);
        TypeIntrinsics.asMutableMap(b).remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    @Override // X.C148W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C147E.LIZ(java.lang.String):void");
    }

    @Override // X.C148W
    public final void LIZJ(String str, String str2, C148Z c148z) {
        if (str2 == null) {
            return;
        }
        Map<String, C148Z> map = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        map.put(StringBuilderCache.release(sb), c148z);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("inject() scene=");
        sb2.append(str);
        sb2.append(" sessionId=");
        sb2.append(str2);
        sb2.append(" postMan=");
        sb2.append(c148z);
        C147P.LIZ("MessageServiceImpl", StringBuilderCache.release(sb2));
    }

    @Override // X.C148W
    public final void LIZIZ(String str, String str2, Channel channel, String str3) {
        String strName;
        Map<String, C148Z> map = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        C148Z c148z = (C148Z) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c148z == null) {
            C147P.LIZ("MessageServiceImpl", "sendMsg() IPostMan is null");
        } else {
            c148z.LIZ(channel, str3);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(' ');
        sb2.append(str2);
        sb2.append(' ');
        if (channel != null) {
            strName = channel.name();
        } else {
            strName = null;
        }
        sb2.append(strName);
        sb2.append(' ');
        sb2.append(str3);
        C147P.LIZIZ(C147E.class.getSimpleName(), "sendMsg", StringBuilderCache.release(sb2));
    }
}
