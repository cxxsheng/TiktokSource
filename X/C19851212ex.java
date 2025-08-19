package X;

import com.ixigua.downloader.DownloadException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.SyncFailedException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.conn.ConnectTimeoutException;

/* renamed from: X.12ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19851212ex {
    public static int LIZ(Throwable th) {
        int errorCode;
        if (th instanceof ConnectTimeoutException) {
            return 13;
        }
        if (th instanceof SocketTimeoutException) {
            errorCode = 14;
        } else if (th instanceof SocketException) {
            errorCode = 15;
        } else {
            if (th instanceof SSLPeerUnverifiedException) {
                return 21;
            }
            if (th instanceof FileNotFoundException) {
                return 31;
            }
            if (th instanceof IOException) {
                errorCode = 24;
            } else if (th instanceof DownloadException) {
                errorCode = ((DownloadException) th).getErrorCode();
                if (errorCode != 24 && errorCode != 15 && errorCode != 14) {
                    return errorCode;
                }
            } else {
                if (th instanceof SyncFailedException) {
                    return 26;
                }
                return 18;
            }
        }
        if (C436430GxC.LIZ(C19849712ei.LIZLLL().LIZ)) {
            return errorCode;
        }
        return 12;
    }
}
