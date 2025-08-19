package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ixigua.create.publish.video.coverpick.CoverEditActivity;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.0wAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774540wAb {
    public static boolean LIZ(Context context, VideoAttachment videoAttachment) throws IOException {
        Uri uri;
        if (videoAttachment != null && (uri = videoAttachment.h) != null) {
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                String path = uri.getPath();
                if (!TextUtils.isEmpty(path)) {
                    File file = new File(path);
                    if (file.isFile() && file.exists()) {
                        return true;
                    }
                }
            } else {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        return true;
                    }
                } catch (FileNotFoundException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (IOException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(Fragment fragment, C459820Htp c459820Htp, Uri uri, boolean z, long j, String str) {
        if (uri != null && fragment != null && c459820Htp != null) {
            ImagePipelineFactory.getInstance().getImagePipeline().evictFromCache(uri);
            c459820Htp.LIZ();
            Intent intent = new Intent(fragment.getActivity(), (Class<?>) CoverEditActivity.class);
            intent.putExtra("cover_edit_img_path", uri.getPath());
            intent.putExtra("cover_out_img_path", c459820Htp.LIZ.getAbsolutePath());
            intent.putExtra("cover_project_id", str);
            intent.putExtra("cover_edit_type", 0);
            intent.putExtra("cover_image_is_horizontal", z);
            try {
                fragment.startActivityForResult(intent, 1001);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
