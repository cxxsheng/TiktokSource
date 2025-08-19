package X;

import android.security.keystore.KeyGenParameterSpec;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.CertificateException;
import kotlin.TypeCastException;
import kotlin.reflect.KProperty;

/* renamed from: X.0Vod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813320Vod extends AbstractC813420Von {
    public static String LIZ;
    public static final C813320Vod LIZIZ = new C813320Vod();

    @Override // X.AbstractC813420Von
    public final String LIZLLL() {
        return "Huawei";
    }

    @Override // X.AbstractC813420Von
    public final KeyStore LIZIZ() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("HwKeystore");
        keyStore.load(null);
        return keyStore;
    }

    @Override // X.AbstractC813420Von
    public final boolean LJFF() {
        C809820Viz.LJJIJIIJI.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJJIFFI;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        return ((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue();
    }

    @Override // X.AbstractC813420Von
    public final boolean LJ() {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.security.keystore.HwUniversalKeyStoreProvider").newInstance();
            if (objNewInstance != null) {
                Security.addProvider((Provider) objNewInstance);
                C812910Vny.LIZIZ("HuaweiAttestationAdapter", "install hw provider success");
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.security.Provider");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.attestation.HuaweiAttestationAdapter", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C812910Vny.LIZJ(6, "HuaweiAttestationAdapter", "install hw provider failed", th);
            return false;
        }
    }

    @Override // X.AbstractC813420Von
    public final KeyPairGenerator LIZJ(KeyGenParameterSpec keyGenParameterSpec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "HwUniversalKeyStoreProvider");
        keyPairGenerator.initialize(keyGenParameterSpec);
        return keyPairGenerator;
    }
}
