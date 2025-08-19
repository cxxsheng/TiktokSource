package X;

import com.ss.android.ugc.aweme.teen.IconStruct;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306370jzU {
    public static String LIZ(TeenAlbumInfo albumInfo) {
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        if (albumInfo.getDynamicCover() != null) {
            return "gif";
        }
        return "img";
    }

    public static String LIZIZ(TeenAlbumInfo albumInfo) {
        Integer iconType;
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        IconStruct icon = albumInfo.getIcon();
        if (icon != null && (iconType = icon.getIconType()) != null && iconType.intValue() == 1) {
            return "hot";
        }
        return "";
    }
}
