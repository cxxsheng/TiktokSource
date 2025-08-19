package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jWN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288320jWN {
    public final String LIZ;
    public final Map<Object, Object> LIZIZ;
    public final InterfaceC825660WKj LIZJ;
    public final C0HQO LIZLLL;

    public C1288320jWN(String mUrl, Map params, C0HQO mHttpClient) {
        C825650WKi mCallback = C825650WKi.LIZ;
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        Intrinsics.checkNotNullParameter(mHttpClient, "mHttpClient");
        this.LIZ = mUrl;
        this.LIZIZ = params;
        this.LIZJ = mCallback;
        this.LIZLLL = mHttpClient;
    }

    public static String LIZ(byte[] bArr, byte[] bArr2, InputStream inputStream) throws Throwable {
        if (bArr != null && bArr2 != null) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, new IvParameterSpec(bArr2).getIV());
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeySpec, gCMParameterSpec);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(cipher.doFinal(ByteStreamsKt.readBytes(inputStream))));
            Throwable th = null;
            try {
                String text = TextStreamsKt.readText(new InputStreamReader(gZIPInputStream));
                CloseableKt.closeFinally(gZIPInputStream, null);
                return text;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.bdt.set.SettingUpdateRequest", "decryptReponseWithAes256gcm", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(gZIPInputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } else {
            return TextStreamsKt.readText(new InputStreamReader(inputStream));
        }
    }
}
