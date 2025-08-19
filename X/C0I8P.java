package X;

import Y.AContinuationS662S0100000_10;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.ss.android.ugc.aweme.sensitiveserver.SensitiveFileUploadApi;
import java.io.File;

/* renamed from: X.0I8P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8P {
    public static void LIZ(File file, C0I8Q c0i8q) {
        if (file.exists() && file.length() != 0) {
            TypedFile typedFile = new TypedFile("image/*", file);
            TypedString typedString = new TypedString("qualification_photo");
            SensitiveFileUploadApi.LIZ.uploadSensitiveFile(typedFile, Integer.valueOf(ProfileManager.VERSION), typedString, Integer.valueOf(ProfileManager.VERSION)).continueWith(new AContinuationS662S0100000_10(c0i8q, 6));
            return;
        }
        c0i8q.t0();
    }
}
