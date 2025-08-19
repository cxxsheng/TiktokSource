package X;

import android.app.blob.BlobHandle;
import android.app.blob.BlobStoreManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.18pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21445718pY {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(BlobHandle blobHandle) throws IOException {
        Intrinsics.checkNotNullParameter(blobHandle, "blobHandle");
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("blob_store");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.blob.BlobStoreManager");
            CloseableUtils.close(((BlobStoreManager) systemService).openBlob(blobHandle));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.FileBlobManager", "checkBlobExit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } finally {
            CloseableUtils.close(null);
        }
    }

    public static byte[] LIZJ(String inHex1) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(inHex1, "inHex1");
        int length = inHex1.length();
        if (length % 2 == 1) {
            length++;
            bArr = new byte[length / 2];
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(inHex1);
            inHex1 = StringBuilderCache.release(sb);
        } else {
            bArr = new byte[length / 2];
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 2;
            String strSubstring = inHex1.substring(i, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            CharsKt.checkRadix(16);
            bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
            i2++;
            i = i3;
        }
        return bArr;
    }

    public static BlobHandle LIZIZ(String label, byte[] contentHash) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        try {
            return BlobHandle.createWithSha256(contentHash, label, 0L, label);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.FileBlobManager", "createBlobHandle", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.ba.ut.FileBlobManager", "createBlobHandle", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
