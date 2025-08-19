package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* renamed from: X.19y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21753619y7 {
    public static final C21753619y7 LIZIZ = new C21753619y7(new C11IK());
    public final Map<String, Set<ByteString>> LIZ;

    public C21753619y7(C11IK c11ik) {
        this.LIZ = Collections.unmodifiableMap(new LinkedHashMap(c11ik.LIZ));
    }

    public static String LIZIZ(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sha1/");
            sb.append(LIZJ((X509Certificate) certificate).base64());
            return StringBuilderCache.release(sb);
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    public static ByteString LIZJ(X509Certificate x509Certificate) {
        try {
            return ByteString.of(MessageDigest.getInstance("SHA-1").digest(ByteString.of(x509Certificate.getPublicKey().getEncoded()).toByteArray()));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public final void LIZ(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        Set<ByteString> set = this.LIZ.get(str);
        int iIndexOf = str.indexOf(46);
        Set<ByteString> set2 = null;
        if (iIndexOf != str.lastIndexOf(46)) {
            Map<String, Set<ByteString>> map = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("*.");
            sb.append(str.substring(iIndexOf + 1));
            set2 = map.get(StringBuilderCache.release(sb));
        }
        if (set == null) {
            if (set2 == null || (set = set2) == null) {
                return;
            }
        } else if (set2 != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(set);
            linkedHashSet.addAll(set2);
            set = linkedHashSet;
        }
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (set.contains(LIZJ((X509Certificate) arrayList.get(i)))) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(i2);
            sb2.append("\n    ");
            sb2.append(LIZIZ(x509Certificate));
            sb2.append(": ");
            sb2.append(x509Certificate.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(str);
        sb2.append(Constants.COLON_SEPARATOR);
        for (ByteString byteString : set) {
            sb2.append("\n    sha1/");
            sb2.append(byteString.base64());
        }
        throw new SSLPeerUnverifiedException(sb2.toString());
    }
}
