package X;

import android.os.Message;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iS3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247200iS3 extends AbstractC1246530iQy {
    public static int[] LIZIZ;
    public static final C1247200iS3 LIZJ;

    static {
        C1247200iS3 c1247200iS3 = new C1247200iS3();
        LIZJ = c1247200iS3;
        c1247200iS3.LJII(new InterfaceC1247480iSV() { // from class: X.0iSX
            public static final int[] LIZ = {101800, 101801, 101802, 101803, 101804, 101805, 101806, 101807, 101808, 101809};

            @Override // X.InterfaceC1247480iSV
            public final String LIZ() {
                return "Clipboard";
            }

            @Override // X.InterfaceC1247480iSV
            public final String getResourceId() {
                return "cb";
            }

            @Override // X.InterfaceC1247480iSV
            public final int[] LIZIZ() {
                return LIZ;
            }
        });
        c1247200iS3.LJII(new InterfaceC1247480iSV() { // from class: X.0iSU
            public static final int[] LIZ = {101400, 101500, 101600, 101601, 101602, 101900, 102000, 102001, 102013, 102012, 102005, 102006, 102007, 102008, 102009, 102010, 102011, 102014, 101200, 102002, 102003, 102004, 102015, 102016, 102017, 100913, 101700, 101701, 100014, 100015, 100016, 100017};

            @Override // X.InterfaceC1247480iSV
            public final String LIZ() {
                return "PhoneState";
            }

            @Override // X.InterfaceC1247480iSV
            public final String getResourceId() {
                return "ps";
            }

            @Override // X.InterfaceC1247480iSV
            public final int[] LIZIZ() {
                return LIZ;
            }
        });
        c1247200iS3.LJII(C1247460iST.LIZIZ);
        c1247200iS3.LJII(new InterfaceC1247480iSV() { // from class: X.0iSd
            public static final int[] LIZ = {101300, 101301, 101302, 101303, 101304, 101305, 101306, 101307, 101308, 101309, 101310, 101311, 102500, 102501, 102502, 102503, 102504, 102100, 102101, 102102, 102103, 102104, 102105, 102106, 102600, 102601, 102602, 102603, 102604, 102605, 102606, 102800, 102900};

            @Override // X.InterfaceC1247480iSV
            public final String LIZ() {
                return "Other";
            }

            @Override // X.InterfaceC1247480iSV
            public final String getResourceId() {
                return "ot";
            }

            @Override // X.InterfaceC1247480iSV
            public final int[] LIZIZ() {
                return LIZ;
            }
        });
        c1247200iS3.LJII(C1248860iUj.LIZJ);
        c1247200iS3.LJII(new InterfaceC1247480iSV() { // from class: X.0iSY
            public static final int[] LIZ = {102301};

            @Override // X.InterfaceC1247480iSV
            public final String LIZ() {
                return "Connection";
            }

            @Override // X.InterfaceC1247480iSV
            public final String getResourceId() {
                return "con";
            }

            @Override // X.InterfaceC1247480iSV
            public final int[] LIZIZ() {
                return LIZ;
            }
        });
        c1247200iS3.LJII(new InterfaceC1247550iSc() { // from class: X.0iSZ
            public static final int[] LIZ = {100700, 100701, 100702, 100703, 100704, 100705};
            public static final int[] LIZIZ = {0, 1};

            @Override // X.InterfaceC1247480iSV
            public final String LIZ() {
                return "Sensor";
            }

            @Override // X.InterfaceC1247480iSV
            public final String getResourceId() {
                return "ss";
            }

            @Override // X.InterfaceC1247480iSV
            public final int[] LIZIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC1247550iSc
            public final int[] getTypes() {
                return LIZIZ;
            }
        });
    }

    @Override // X.AbstractC1246530iQy
    public final int[] LJ() {
        if (LIZIZ == null) {
            int size = this.LIZ.size();
            LIZIZ = new int[size];
            for (int i = 0; i < size; i++) {
                int[] iArr = LIZIZ;
                if (iArr == null) {
                    Intrinsics.throwNpe();
                }
                iArr[i] = this.LIZ.keyAt(i);
            }
        }
        int[] iArr2 = LIZIZ;
        if (iArr2 == null) {
            Intrinsics.throwNpe();
        }
        return iArr2;
    }

    public final void LJII(InterfaceC1247480iSV interfaceC1247480iSV) {
        String resourceId = interfaceC1247480iSV.getResourceId();
        String strLIZ = interfaceC1247480iSV.LIZ();
        for (int i : interfaceC1247480iSV.LIZIZ()) {
            this.LIZ.put(i, new ApiConfig(resourceId, strLIZ, i, 2));
        }
    }

    @Override // X.AbstractC1246530iQy
    public final void LJI(PrivacyEventLegacy privacyEventLegacy) {
        if (privacyEventLegacy.u1.getExtra().containsKey("permissionType")) {
            Object obj = privacyEventLegacy.u1.getExtra().get("permissionType");
            if (obj != null) {
                privacyEventLegacy.M = (String) obj;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
        }
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        long jLIZJ = heliosEnvImpl.LJIIL.LJIIJJI().LIZJ();
        Map<String, Set<InterfaceC1247570iSe>> map = C1247580iSf.LIZ;
        Message messageObtain = Message.obtain();
        messageObtain.what = 1000;
        messageObtain.obj = privacyEventLegacy;
        C1247580iSf.LIZIZ.sendMessageDelayed(messageObtain, jLIZJ);
    }

    @Override // X.AbstractC1246530iQy
    public final void LJFF(PrivacyEventLegacy privacyEventLegacy, Throwable th) {
        ApiConfig apiConfigLIZLLL = LIZLLL(privacyEventLegacy.K);
        String canonicalName = C1247200iS3.class.getCanonicalName();
        String str = privacyEventLegacy.L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(apiConfigLIZLLL.LIZLLL);
        sb.append(".kt");
        AbstractC1246530iQy.LIZJ(canonicalName, str, StringBuilderCache.release(sb), th);
        privacyEventLegacy.LJJIIZI(th);
        LJI(privacyEventLegacy);
    }
}
