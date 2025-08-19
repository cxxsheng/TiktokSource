package X;

import android.text.TextUtils;
import com.adobe.xmp.XMPException;
import java.util.HashMap;

/* renamed from: X.1A2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177251A2u {
    public static final HashMap LIZ;

    public static void LIZIZ() {
        try {
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/camera/", "GCamera");
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/container/", "Container");
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/container/item/", "Item");
            c2375931Hsq.LIZLLL("http://ns.vivo.com/photos/1.0/camera/", "VCamera");
        } catch (XMPException unused) {
        }
    }

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put("com.android.camera", 1);
        map.put("com.vivo.gallery", 2);
        map.put("com.vivo.easyshare", 3);
        map.put("com.tencent.mm", 4);
        map.put("com.xingin.xhs", 5);
        map.put("com.sina.weibo", 6);
        map.put("com.ss.android.ugc.aweme", 7);
        map.put("com.smile.gifmaker", 8);
        map.put("com.mt.mtxx.mtxx", 9);
        map.put("com.meitu.meiyancamera", 10);
        map.put("com.meitu.wink", 11);
        map.put("dji.mimo", 12);
        map.put("com.shizhuang.duapp", 13);
        map.put("com.dianping.v1", 14);
    }

    public static int LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (String str2 : LIZ.keySet()) {
            if (str.startsWith(str2)) {
                return ((Integer) LIZ.get(str2)).intValue();
            }
        }
        return -1;
    }
}
