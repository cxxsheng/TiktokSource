package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.bean.BulletCacheData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745990vQY {
    public static final C1745990vQY LIZ = new C1745990vQY();
    public static final ConcurrentHashMap<String, BulletCacheData> LIZIZ = new ConcurrentHashMap<>();

    public static BulletCacheData LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashMap<String, BulletCacheData> concurrentHashMap = LIZIZ;
        BulletCacheData bulletCacheData = concurrentHashMap.get(conversationId);
        if (bulletCacheData == null) {
            BulletCacheData bulletCacheData2 = new BulletCacheData();
            concurrentHashMap.put(conversationId, bulletCacheData2);
            return bulletCacheData2;
        }
        return bulletCacheData;
    }

    @JvmStatic
    public static final void LIZLLL(BulletCacheData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.setCellCount(0);
        data.setBulletCount(0);
        data.setMsgType("");
        data.setCardType("");
        data.setAweType("");
        data.setChannel("");
        data.setBundle("");
        data.setBundleInPool("");
        data.setCardTypeInPool("");
    }

    public static String LIZJ(String bundle, String channel) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(channel, "channel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bundle);
        sb.append('_');
        sb.append(channel);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0166 A[Catch: all -> 0x01ae, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0029, B:7:0x003c, B:9:0x0048, B:10:0x0055, B:12:0x0061, B:13:0x0066, B:15:0x006c, B:17:0x0074, B:18:0x0077, B:20:0x007b, B:22:0x0081, B:27:0x008c, B:28:0x0090, B:34:0x00b0, B:36:0x00b8, B:38:0x00be, B:40:0x00c4, B:42:0x00ca, B:43:0x00d4, B:45:0x00d9, B:47:0x00df, B:48:0x00e4, B:50:0x00fc, B:52:0x0101, B:53:0x0105, B:55:0x0113, B:57:0x0117, B:59:0x011c, B:60:0x0120, B:62:0x0126, B:64:0x013a, B:66:0x013f, B:68:0x0145, B:70:0x014b, B:71:0x014e, B:74:0x0166, B:76:0x017b, B:78:0x0180, B:79:0x0184, B:32:0x0099, B:81:0x0196), top: B:88:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0196 A[Catch: all -> 0x01ae, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0029, B:7:0x003c, B:9:0x0048, B:10:0x0055, B:12:0x0061, B:13:0x0066, B:15:0x006c, B:17:0x0074, B:18:0x0077, B:20:0x007b, B:22:0x0081, B:27:0x008c, B:28:0x0090, B:34:0x00b0, B:36:0x00b8, B:38:0x00be, B:40:0x00c4, B:42:0x00ca, B:43:0x00d4, B:45:0x00d9, B:47:0x00df, B:48:0x00e4, B:50:0x00fc, B:52:0x0101, B:53:0x0105, B:55:0x0113, B:57:0x0117, B:59:0x011c, B:60:0x0120, B:62:0x0126, B:64:0x013a, B:66:0x013f, B:68:0x0145, B:70:0x014b, B:71:0x014e, B:74:0x0166, B:76:0x017b, B:78:0x0180, B:79:0x0184, B:32:0x0099, B:81:0x0196), top: B:88:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.ss.android.ugc.aweme.im.bullet.api.IContainerView LIZIZ(android.content.Context r10, java.lang.String r11, java.lang.String r12, com.ss.android.ugc.aweme.im.bullet.bean.ClientData r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745990vQY.LIZIZ(android.content.Context, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.im.bullet.bean.ClientData, java.lang.String):com.ss.android.ugc.aweme.im.bullet.api.IContainerView");
    }
}
