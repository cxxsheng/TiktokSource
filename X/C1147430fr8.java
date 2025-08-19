package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0fr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147430fr8 {
    public static final Map<String, InterfaceC1147480frD> LIZ;
    public static final C1147430fr8 LIZIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put("weixin", new InterfaceC1147480frD() { // from class: X.0frB
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "微信";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.tencent.mm";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f11b8a4);
            }
        });
        map.put("qq", new InterfaceC1147480frD() { // from class: X.0frA
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "QQ";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.tencent.mobileqq";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f1172b8);
            }
        });
        LIZIZ = new C1147430fr8();
    }
}
