package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0I6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465370I6q {
    public final KeyStore LIZ;
    public final SharedPreferences LIZIZ;

    public final SecretKeySpec LJ() throws NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException {
        String string = this.LIZIZ.getString("PREF_KEY_AES", "");
        Key key = this.LIZ.getKey("KEYSTORE_AES", null);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, key);
        return new SecretKeySpec(cipher.doFinal(Base64.decode(string, 0)), "AES/GCM/NoPadding");
    }

    public static void LIZJ() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Build.VERSION.SDK_INT=");
        sb.append(Build.VERSION.SDK_INT);
        C0IFT.LIZIZ("KEYSTORE", StringBuilderCache.release(sb));
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("KEYSTORE_AES", 3).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("PKCS1Padding").build());
        keyPairGenerator.generateKeyPair();
    }

    public final void LIZIZ() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr = new byte[16];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(bArr);
        this.LIZIZ.edit().putString("PREF_KEY_IV", Base64.encodeToString(secureRandom.generateSeed(12), 0)).apply();
        PublicKey publicKey = this.LIZ.getCertificate("KEYSTORE_AES").getPublicKey();
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        this.LIZIZ.edit().putString("PREF_KEY_AES", Base64.encodeToString(cipher.doFinal(bArr), 0)).apply();
    }

    public final String LIZ(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, LJ(), new IvParameterSpec(Base64.decode(this.LIZIZ.getString("PREF_KEY_IV", ""), 0)));
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
        } catch (Exception e) {
            C0IFT.LIZLLL("KEYSTORE", "Exception", e);
            return "";
        }
    }

    public final String LIZLLL(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, LJ(), new IvParameterSpec(Base64.decode(this.LIZIZ.getString("PREF_KEY_IV", ""), 0)));
            return new String(cipher.doFinal(bArrDecode));
        } catch (Exception e) {
            C0IFT.LIZLLL("KEYSTORE", "Exception", e);
            return "";
        }
    }

    public C465370I6q(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "KEYSTORE_SETTING", 0);
            this.LIZIZ = sharedPreferences;
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.LIZ = keyStore;
            keyStore.load(null);
            if (!keyStore.containsAlias("KEYSTORE_AES")) {
                sharedPreferences.edit().putString("PREF_KEY_IV", "").apply();
                LIZJ();
                LIZIZ();
            }
        } catch (Exception e) {
            C0IFT.LJ().LIZ(2, "KEYSTORE", "Exception", e);
        }
    }
}
