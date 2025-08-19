package X;

import android.os.Bundle;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299180BhJ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.containsKey("Extra_Radio_Bgtype_Converter") && bundle.containsKey("Extra_Radio_Image_Uri_Converter") && bundle.containsKey("Extra_Radio_Single_Static_Imagemodel_Converter") && bundle.containsKey("Extra_Radio_Static_Imagemodel_Converter") && bundle.containsKey("Extra_Radio_Animated_Imagemodel_Converter") && bundle.containsKey("Extra_Radio_IMAGE_TYPE") && bundle.containsKey("Extra_Radio_Public_Color")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String[] LIZIZ(IImageModel iImageModel) {
        String avgColor;
        String uri;
        String str;
        String str2;
        List<String> urls;
        String str3;
        List<String> urls2;
        List<String> urls3;
        String[] strArr = new String[5];
        String str4 = "";
        if (iImageModel == null || (avgColor = iImageModel.getAvgColor()) == null) {
            avgColor = "";
        }
        strArr[0] = avgColor;
        if (iImageModel == null || (uri = iImageModel.getUri()) == null) {
            uri = "";
        }
        strArr[1] = uri;
        if (iImageModel == null || (urls3 = iImageModel.getUrls()) == null || urls3.size() <= 0 || (str = urls3.get(0)) == null) {
            str = "";
        }
        strArr[2] = str;
        if (iImageModel == null || (urls2 = iImageModel.getUrls()) == null || 1 >= urls2.size() || (str2 = urls2.get(1)) == null) {
            str2 = "";
        }
        strArr[3] = str2;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null) {
            if (2 >= urls.size()) {
                str3 = "";
            } else {
                str3 = urls.get(2);
                if (str3 != null) {
                }
            }
            str4 = str3;
        }
        strArr[4] = str4;
        return strArr;
    }

    @JvmStatic
    public static final Bundle LIZJ(IVoiceLiveTheme voiceLiveTheme) {
        Intrinsics.checkNotNullParameter(voiceLiveTheme, "voiceLiveTheme");
        Bundle bundle = new Bundle();
        bundle.putInt("Extra_Radio_IMAGE_TYPE", voiceLiveTheme.getImageType());
        bundle.putInt("Extra_Radio_Bgtype_Converter", voiceLiveTheme.getBgType());
        String imageUri = voiceLiveTheme.getImageUri();
        String str = "";
        if (imageUri == null) {
            imageUri = "";
        }
        bundle.putString("Extra_Radio_Image_Uri_Converter", imageUri);
        bundle.putStringArray("Extra_Radio_Single_Static_Imagemodel_Converter", LIZIZ(voiceLiveTheme.getSingleStaticBackground()));
        bundle.putStringArray("Extra_Radio_Static_Imagemodel_Converter", LIZIZ(voiceLiveTheme.getStaticBackground()));
        bundle.putStringArray("Extra_Radio_Animated_Imagemodel_Converter", LIZIZ(voiceLiveTheme.getAnimatedBackground()));
        String publicScreenColorValue = voiceLiveTheme.getPublicScreenColorValue();
        if (publicScreenColorValue != null) {
            str = publicScreenColorValue;
        }
        bundle.putString("Extra_Radio_Public_Color", str);
        return bundle;
    }
}
