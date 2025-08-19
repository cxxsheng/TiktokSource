package X;

import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.vesdk.VEUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RFP {
    public static final int LIZ = C423810Gcq.LIZ(56.0d);
    public static final int LIZIZ = C423810Gcq.LIZ(60.0d);
    public static final int LIZJ = C423810Gcq.LIZ(30.0d);
    public static final int LIZLLL = C423810Gcq.LIZ(35.0d);

    @JvmStatic
    public static final MediaModel LIZ(String path, CutMultiVideoViewModel cutMultiVideoViewModel) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(cutMultiVideoViewModel, "cutMultiVideoViewModel");
        if (cutMultiVideoViewModel.l) {
            MediaModel mediaModel = new MediaModel(-1L);
            mediaModel.setFileLocalUriPath(path);
            mediaModel.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
            mediaModel.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
            mediaModel.setDuration(cutMultiVideoViewModel.f12377m);
            return mediaModel;
        }
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(path);
        if (vEVideoFileInfoLIZIZ != null) {
            MediaModel mediaModel2 = new MediaModel(-1L);
            mediaModel2.setFileLocalUriPath(path);
            mediaModel2.setWidth(vEVideoFileInfoLIZIZ.width);
            mediaModel2.setHeight(vEVideoFileInfoLIZIZ.height);
            mediaModel2.setDuration(vEVideoFileInfoLIZIZ.duration);
            return mediaModel2;
        }
        return null;
    }

    public static String LIZIZ(Activity context, float f, boolean z) throws Resources.NotFoundException {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!z && f > 60.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            int i = (int) f;
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append(':');
            String str2 = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i % 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
            String string = context.getString(R.string.__res_0x7f1155a5, StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(string);
            return string;
        }
        String str3 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String string2 = context.getResources().getString(R.string.__res_0x7f115eba, str3);
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
