package X;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.0wHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778810wHU implements InterfaceC1778820wHV {
    public final MediaExtractor LIZ;
    public final int LIZIZ;

    public C1778810wHU(Context context, Uri uri) throws IOException, SecurityException, IllegalArgumentException {
        this.LIZ = null;
        this.LIZIZ = 0;
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.LIZ = mediaExtractor;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
                mediaMetadataRetriever.setDataSource(context, uri);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                    this.LIZIZ = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                }
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                    Long.parseLong(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                mediaMetadataRetriever.release();
            }
        } catch (IOException unused3) {
        }
    }
}
