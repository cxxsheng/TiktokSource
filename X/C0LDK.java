package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0LDK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LDK {
    public static boolean LIZ(ShareDataWrapService wrap, String path) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(path, "path");
        C0LFF c0lff = wrap.LIZIZ;
        AlbumImportConfig albumImportConfig = wrap.LIZ.albumService().getAlbumImportConfig();
        float imageRatio = albumImportConfig.getImageRatio();
        boolean enableImageRatio = albumImportConfig.getEnableImageRatio();
        int[] iArrPhotoInfo = wrap.LIZ.abilityService().infoService().photoInfo(path);
        int i = iArrPhotoInfo[0];
        int i2 = iArrPhotoInfo[1];
        List<String> listLIZ = c0lff.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Image(");
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append(',');
        sb.append(path);
        sb.append(')');
        listLIZ.add(StringBuilderCache.release(sb));
        if (i * i2 == 0) {
            return false;
        }
        if (enableImageRatio) {
            float f = i2;
            float f2 = i;
            if (f > f2 * imageRatio || f2 > f * imageRatio) {
                return false;
            }
        }
        return true;
    }

    public static void LIZIZ(FragmentActivity activity, ShareDataWrapService wrap, String creationId, C0LFF shareData, ShareContext shareModel, InterfaceC544500LGz interfaceC544500LGz, Function1 next, Function1 failedCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        shareModel.setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_EDIT);
        C0LDI.LIZIZ(activity, wrap, shareModel, creationId, true, interfaceC544500LGz, next, failedCallback);
    }
}
