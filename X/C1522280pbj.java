package X;

import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthConfigType;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522280pbj {
    public static final C0UQU LIZLLL = new C0UQU(1000, 999);
    public final C1522290pbk LIZ;
    public final HashMap<String, C965930b8O> LIZIZ;
    public InterfaceC1522260pbh LIZJ;

    public C1522280pbj() {
        this(0);
    }

    public final void LJ(String str) {
        this.LIZJ.log("AuthV2VerifyHelper", str);
    }

    public /* synthetic */ C1522280pbj(int i) {
        this(new C1522290pbk(null, null, NitaOptAB.OPEN_ALL));
    }

    public C1522280pbj(C1522290pbk feAuthConfig) {
        Intrinsics.checkNotNullParameter(feAuthConfig, "feAuthConfig");
        this.LIZ = feAuthConfig;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new InterfaceC1522260pbh() { // from class: X.0pbv
            @Override // X.InterfaceC1522260pbh
            public final void log(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        };
    }

    public final Pair<AuthBridgeAccess, Boolean> LIZIZ(C1522340pbp bridgeInfo) {
        boolean z;
        String[] strArr;
        int iIntValue;
        Intrinsics.checkNotNullParameter(bridgeInfo, "bridgeInfo");
        String str = bridgeInfo.LIZ;
        C1522320pbn c1522320pbn = (C1522320pbn) ((LinkedHashMap) C1522520pc7.LIZJ).get("host");
        if (c1522320pbn == null) {
            c1522320pbn = new C1522320pbn(null);
        }
        AuthConfigType authConfigType = bridgeInfo.LJ;
        AuthConfigType authConfigType2 = AuthConfigType.LYNX;
        if (authConfigType == authConfigType2) {
            z = c1522320pbn.LIZJ;
        } else {
            z = c1522320pbn.LIZ;
        }
        if (authConfigType == authConfigType2) {
            strArr = c1522320pbn.LIZLLL;
        } else {
            strArr = c1522320pbn.LIZIZ;
        }
        Map<String, Integer> map = c1522320pbn.LJ;
        if (map.containsKey(str)) {
            Integer num = map.get(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (this.LIZ.LIZLLL >= iIntValue) {
                return new Pair<>(AuthBridgeAccess.SECURE, Boolean.valueOf(z));
            }
        }
        if (ArraysKt___ArraysKt.contains(strArr, str)) {
            return new Pair<>(AuthBridgeAccess.PUBLIC, Boolean.valueOf(z));
        }
        if (z) {
            return new Pair<>(AuthBridgeAccess.PRIVATE, Boolean.valueOf(z));
        }
        return new Pair<>(bridgeInfo.LIZIZ, Boolean.valueOf(z));
    }

    public static boolean LIZLLL(String str, List list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (str == null) {
            return false;
        }
        C620702Nm.LIZ.getClass();
        return C620702Nm.LIZIZ(str, list);
    }

    public final void LJFF(C1520960pZb c1520960pZb, C1522340pbp c1522340pbp) {
        C965930b8O c965930b8O;
        if (c1520960pZb.LIZ) {
            C965930b8O c965930b8O2 = this.LIZIZ.get(c1522340pbp.LIZ);
            HashMap<String, C965930b8O> map = this.LIZIZ;
            String str = c1522340pbp.LIZ;
            if (c965930b8O2 != null) {
                c965930b8O = new C965930b8O(Long.valueOf(System.currentTimeMillis()), c965930b8O2.LIZIZ + 1, c965930b8O2.LIZJ + 1);
            } else {
                c965930b8O = new C965930b8O(Long.valueOf(System.currentTimeMillis()), 1, 1);
            }
            map.put(str, c965930b8O);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2 A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #0 {all -> 0x0171, blocks: (B:24:0x005d, B:26:0x006b, B:28:0x007e, B:36:0x0092, B:38:0x009a, B:49:0x00d2, B:39:0x00a1, B:41:0x00a9, B:42:0x00b1, B:44:0x00b9, B:45:0x00c1, B:47:0x00c9), top: B:69:0x005d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.sdk.xbridge.cn.auth.bean.AuthErrorCode LIZJ(java.util.Map r16, X.C1522340pbp r17) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1522280pbj.LIZJ(java.util.Map, X.0pbp):com.bytedance.sdk.xbridge.cn.auth.bean.AuthErrorCode");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01eb, code lost:
    
        if ((r11 instanceof java.lang.String) == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ed, code lost:
    
        r7.put(r15, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f1, code lost:
    
        r9 = r11.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "value::class.java.simpleName");
        r4.put(r15, r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028f A[EDGE_INSN: B:183:0x028f->B:131:0x028f BREAK  A[LOOP:2: B:113:0x0227->B:186:0x0227], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1520960pZb LIZ(X.C1522340pbp r24, com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1522280pbj.LIZ(X.0pbp, com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess):X.0pZb");
    }
}
