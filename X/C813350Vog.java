package X;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;

/* renamed from: X.0Vog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813350Vog extends AbstractC813420Von {
    public static final C813350Vog LIZ = new C813350Vog();

    @Override // X.AbstractC813420Von
    public final String LIZLLL() {
        return "Android";
    }

    @Override // X.AbstractC813420Von
    public final KeyStore LIZIZ() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    @Override // X.AbstractC813420Von
    public final KeyPairGenerator LIZJ(KeyGenParameterSpec keyGenParameterSpec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpec);
        return keyPairGenerator;
    }
}
