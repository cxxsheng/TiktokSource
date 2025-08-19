package X;

import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416680GFj {
    public static final LocalAigcResource LIZ(AigcResource aigcResource, String path, String str) {
        AigcMediaEnum aigcMediaEnum;
        AigcMediaMaterialEnum aigcMediaMaterialEnum;
        Intrinsics.checkNotNullParameter(aigcResource, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        Integer mediaTypeImpl = aigcResource.getMediaTypeImpl();
        if (mediaTypeImpl == null || mediaTypeImpl.intValue() == 1) {
            aigcMediaEnum = AigcMediaEnum.AigcMediaImage;
        } else if (mediaTypeImpl.intValue() == 2) {
            aigcMediaEnum = AigcMediaEnum.AigcMediaVideo;
        } else if (mediaTypeImpl.intValue() == 3) {
            aigcMediaEnum = AigcMediaEnum.AigcMediaText;
        } else if (mediaTypeImpl.intValue() == 4) {
            aigcMediaEnum = AigcMediaEnum.AigcMediaMusic;
        } else {
            aigcMediaEnum = AigcMediaEnum.AigcMediaImage;
        }
        Integer materialTypeImpl = aigcResource.getMaterialTypeImpl();
        if (materialTypeImpl == null || materialTypeImpl.intValue() == 1) {
            aigcMediaMaterialEnum = AigcMediaMaterialEnum.AigcMediaMaterialUrl;
        } else if (materialTypeImpl.intValue() == 2) {
            aigcMediaMaterialEnum = AigcMediaMaterialEnum.AigcMediaMaterialByte;
        } else if (materialTypeImpl.intValue() == 3) {
            aigcMediaMaterialEnum = AigcMediaMaterialEnum.AigcMediaMaterialText;
        } else {
            aigcMediaMaterialEnum = AigcMediaMaterialEnum.AigcMediaMaterialUrl;
        }
        return new LocalAigcResource(aigcMediaEnum, aigcMediaMaterialEnum, path, str, aigcResource.getExtraImpl(), aigcResource.getTextImpl(), null, 0);
    }
}
