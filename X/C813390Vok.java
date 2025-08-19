package X;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.hihonor.android.os.Build;
import com.hihonor.android.security.riskdetect.AuthRequest;
import com.hihonor.android.security.riskdetect.FraudDetect;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Vok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813390Vok extends AbstractC813420Von {
    public static volatile String LIZIZ;
    public static final C813390Vok LIZJ = new C813390Vok();
    public static final String LIZ = "ecc256";

    @Override // X.AbstractC813420Von
    public final String LIZLLL() {
        return "Honor";
    }

    @Override // X.AbstractC813420Von
    public final KeyStore LIZIZ() {
        return C813350Vog.LIZ.LIZIZ();
    }

    @Override // X.AbstractC813420Von
    public final boolean LJFF() {
        C809820Viz.LJJIJIIJI.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJJIII;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        return ((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue();
    }

    public static boolean LJI() {
        int i;
        if (StringsKt__StringsJVMKt.equals(Build.MANUFACTURER, "HONOR", true) && Build.VERSION.SDK_INT >= 31) {
            try {
                int i2 = Build.VERSION.MAGIC_SDK_INT;
                C809820Viz.LJJIJIIJI.getClass();
                C809830Vj0 c809830Vj0 = C809820Viz.LJJIJ;
                KProperty[] kPropertyArr = C809820Viz.LIZLLL;
                if (!((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue()) {
                    i = 38;
                } else {
                    i = 35;
                }
                if (i2 >= i) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.key7.attestation.HonorAttestationAdapter", "isRiskDetectSupported", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    @Override // X.AbstractC813420Von
    public final KeyPairGenerator LIZJ(KeyGenParameterSpec keyGenParameterSpec) {
        return C813350Vog.LIZ.LIZJ(keyGenParameterSpec);
    }

    public static boolean LJII(String str) {
        List listEmptyList;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (!listSplit$default.isEmpty()) {
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit$default, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Object[] array = listEmptyList.toArray(new String[0]);
        if (array != null) {
            if (((String[]) array).length >= 2) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final FraudDetect LJIIIIZZ(String str, String str2) {
        FraudDetect fraudDetect;
        synchronized (this) {
            try {
                AuthRequest authRequest = new AuthRequest();
                authRequest.setNonce(str);
                authRequest.setAppId(str2);
                authRequest.setAlg(LIZ);
                fraudDetect = new FraudDetect(authRequest);
                C812910Vny.LIZIZ("HonorAttestationAdapter", "Honor RiskDetect initialized successfully");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.key7.attestation.HonorAttestationAdapter", "prepareFraudDetectRequest", "java/lang/Exception", ProfileManager.VERSION);
                C812910Vny.LIZJ(6, "HonorAttestationAdapter", "Failed to initialize RiskDetect", e);
                throw e;
            }
        }
        return fraudDetect;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0107  */
    @Override // X.AbstractC813420Von
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C813270VoY LIZ(X.C813300Vob r12, X.C813360Voh r13) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C813390Vok.LIZ(X.0Vob, X.0Voh):X.0VoY");
    }
}
