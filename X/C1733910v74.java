package X;

import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733910v74 implements ActivityStack.OnAppBackGroundListener {
    public static final C1733910v74 a;
    public static final LruCache<String, C1702210uHw> b;
    public static final LruCache<String, C1733920v75> c;

    public static boolean LIZJ(int i) {
        return i == 27 || i == 30 || i == 111 || i == 116 || i == 91 || i == 92;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        b.evictAll();
    }

    static {
        C1733910v74 c1733910v74 = new C1733910v74();
        a = c1733910v74;
        ActivityStack.addAppBackGroundListener(c1733910v74);
        b = new LruCache<>(50);
        c = new LruCache<>(50);
    }

    public static C1733920v75 LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        return c.get(str);
    }

    public static void LIZ(List list) {
        if (list != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                C1733910v74 c1733910v74 = a;
                int msgType = message.getMsgType();
                c1733910v74.getClass();
                if (LIZJ(msgType)) {
                    String uuid = message.getUuid();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                    LruCache<String, C1702210uHw> lruCache = b;
                    C1702210uHw c1702210uHw = lruCache.get(uuid);
                    if (c1702210uHw == null) {
                        c1702210uHw = new C1702210uHw();
                        lruCache.put(uuid, c1702210uHw);
                    }
                    c1702210uHw.LIZ = Long.valueOf(jCurrentTimeMillis);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.im.core.model.Message r11) throws org.json.JSONException {
        /*
            if (r11 != 0) goto L3
            return
        L3:
            int r0 = r11.getMsgType()
            boolean r0 = LIZJ(r0)
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r11.getUuid()
            X.0v75 r10 = LIZIZ(r0)
            if (r10 == 0) goto Lc5
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r1 = "message_type"
            int r0 = r11.getMsgType()
            r9.put(r1, r0)
            java.lang.String r2 = "from_user_id"
            long r0 = r11.getSender()
            r9.put(r2, r0)
            boolean r0 = X.C20456814uR.LIZIZ(r11)
            if (r0 == 0) goto Ld9
            java.lang.String r1 = "group"
        L36:
            java.lang.String r0 = "chat_type"
            r9.put(r0, r1)
            boolean r1 = r11.isSelf()
            java.lang.String r0 = "is_from_me"
            r9.put(r0, r1)
            boolean r1 = r10.LIZLLL
            java.lang.String r0 = "local_video_resource"
            r9.put(r0, r1)
            boolean r1 = r10.LJ
            java.lang.String r0 = "remote_video_url"
            r9.put(r0, r1)
            java.lang.Long r0 = r10.LIZIZ
            r3 = -1
            if (r0 == 0) goto Ld6
            long r7 = r0.longValue()
            java.lang.Long r0 = r10.LIZ
            if (r0 == 0) goto L66
            long r0 = r0.longValue()
            long r3 = r7 - r0
        L66:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r7
            r0 = r3
            r3 = r5
        L6d:
            java.lang.String r2 = "image_render_cost"
            r9.put(r2, r3)
            java.lang.String r2 = "push_cost"
            r9.put(r2, r0)
            boolean r3 = r10.LJIIIZ
            java.lang.String r2 = "is_image_load_suc"
            r9.put(r2, r3)
            java.lang.String r2 = r10.LIZJ
            if (r2 == 0) goto Ld4
            boolean r3 = X.C0MGX.LJIIIIZZ(r2)
        L86:
            java.lang.String r2 = "local_poster"
            r9.put(r2, r3)
            java.lang.Long r2 = r10.LJFF
            r3 = 0
            if (r2 == 0) goto Ld1
            long r7 = r2.longValue()
            java.lang.Long r2 = r10.LJI
            if (r2 == 0) goto Ld1
            long r5 = r2.longValue()
            long r5 = r5 - r7
        L9e:
            java.lang.String r2 = "fetch_url_cost"
            r9.put(r2, r5)
            java.lang.Long r2 = r10.LJII
            if (r2 == 0) goto Lb4
            long r7 = r2.longValue()
            java.lang.Long r2 = r10.LJIIIIZZ
            if (r2 == 0) goto Lb4
            long r3 = r2.longValue()
            long r3 = r3 - r7
        Lb4:
            java.lang.String r2 = "first_frame_cost"
            r9.put(r2, r3)
            long r0 = r0 + r5
            long r0 = r0 + r3
            java.lang.String r2 = "duration"
            r9.put(r2, r0)
            java.lang.String r0 = "im_media_performance_show"
            X.C1866710yZG.LJI(r0, r9)
        Lc5:
            java.lang.String r1 = r11.getUuid()
            if (r1 == 0) goto Ld0
            android.util.LruCache<java.lang.String, X.0v75> r0 = X.C1733910v74.c
            r0.remove(r1)
        Ld0:
            return
        Ld1:
            r5 = 0
            goto L9e
        Ld4:
            r3 = 0
            goto L86
        Ld6:
            r0 = -1
            goto L6d
        Ld9:
            java.lang.String r1 = "private"
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1733910v74.LIZLLL(com.bytedance.im.core.model.Message):void");
    }

    public static void LJFF(long j, String str) {
        C1733920v75 c1733920v75LIZIZ;
        if (str != null && (c1733920v75LIZIZ = LIZIZ(str)) != null) {
            c1733920v75LIZIZ.LJII = Long.valueOf(j);
        }
    }

    public static void LJ(String uuid, String str) {
        C1733920v75 c1733920v75LIZIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (str != null && (c1733920v75LIZIZ = LIZIZ(uuid)) != null) {
            c1733920v75LIZIZ.LIZJ = str;
        }
    }
}
