package X;

import android.security.keystore.KeyGenParameterSpec;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;

/* renamed from: X.0I6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465360I6p {
    public static final C465360I6p LIZ = C465390I6s.LIZ;

    public static Key LIZ() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        boolean z;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("SecCache", null);
        if (key == null) {
            KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
            keyStore2.load(null);
            if (!keyStore2.containsAlias("SecCache")) {
                LIZIZ();
            } else {
                try {
                    z = keyStore2.getEntry("SecCache", null) instanceof KeyStore.SecretKeyEntry;
                } catch (NullPointerException | UnrecoverableKeyException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.seccache.KeystoreImpl", "initKeys", "java/lang/NullPointerException", ProfileManager.VERSION);
                    z = false;
                }
                if (!z) {
                    keyStore2.deleteEntry("SecCache");
                    LIZIZ();
                }
            }
            return keyStore.getKey("SecCache", null);
        }
        return key;
    }

    public static void LIZIZ() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder("SecCache", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build());
            keyGenerator.generateKey();
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.seccache.KeystoreImpl", "generateKeysForAPIMOrGreater", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
