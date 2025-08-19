package X;

import com.bytedance.als.AttachOption;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.servicimpl.TabConfig;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.album.CreationAlbumShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.combine.CombineShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.video.VideoShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685680QoF {
    public static final void LIZ(FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, AttachOption attachOption, HashMap map, C689640Qud c689640Qud) {
        AttachOption attachOption2 = attachOption;
        Intrinsics.checkNotNull(cameraShootMode);
        CameraShootMode cameraShootMode2 = CameraShootMode.SHOOT_MODE_CREATION_ALBUM;
        AbstractC686040Qop abstractC686040Qop = new AbstractC686040Qop() { // from class: X.0QoI
            public final String LIZ = C739390Ssg.LIZJ(TabConfig.CREATION_ALBUM.getNameResId());

            @Override // X.InterfaceC687120QqZ
            public final CameraShootMode LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC687120QqZ
            public final CameraShootMode LIZIZ() {
                return CameraShootMode.SHOOT_MODE_CREATION_ALBUM;
            }

            @Override // X.InterfaceC687120QqZ
            public final String LJ() {
                return this.LIZ;
            }
        };
        if (cameraShootMode == cameraShootMode2) {
            attachOption2 = AttachOption.IMMEDIATE;
        }
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC685130QnM.class, CreationAlbumShootModeComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, c689640Qud, 212));
        map.put(cameraShootMode2, abstractC686040Qop);
    }

    public static final void LIZIZ(FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, AttachOption attachOption, HashMap map, C689640Qud c689640Qud, String str) {
        AttachOption attachOption2 = attachOption;
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "tab_config", "register photo mode}");
        Intrinsics.checkNotNull(cameraShootMode);
        CameraShootMode cameraShootMode2 = CameraShootMode.SHOOT_MODE_PHOTO;
        C685720QoJ c685720QoJ = new C685720QoJ(str);
        if (cameraShootMode == cameraShootMode2) {
            attachOption2 = AttachOption.IMMEDIATE;
        }
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC678450Qca.class, PhotoShootModeComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, c689640Qud, 213));
        map.put(cameraShootMode2, c685720QoJ);
    }

    public static final void LIZJ(ShortVideoContext shortVideoContext, FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, AttachOption attachOption, HashMap map, Map map2) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        AttachOption attachOption2 = attachOption;
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null && Intrinsics.areEqual(basic.getSegment(), Boolean.TRUE)) {
            final String strLIZJ = (String) map2.get(C739390Ssg.LIZJ(TabConfig.RECORD_COMBINE_60.getTagResId()));
            if (strLIZJ == null) {
                strLIZJ = C739390Ssg.LIZJ(TabConfig.RECORD_SPLIT.getNameResId());
            }
            Intrinsics.checkNotNull(cameraShootMode);
            CameraShootMode cameraShootMode2 = CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND;
            AbstractC686040Qop abstractC686040Qop = new AbstractC686040Qop(strLIZJ) { // from class: X.0QoK
                public final String LIZ;

                @Override // X.InterfaceC687120QqZ
                public final CameraShootMode LIZLLL() {
                    return null;
                }

                @Override // X.InterfaceC687120QqZ
                public final CameraShootMode LIZIZ() {
                    return CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND;
                }

                @Override // X.InterfaceC687120QqZ
                public final String LJ() {
                    String str = this.LIZ;
                    if (str == null) {
                        return "拍60s";
                    }
                    return str;
                }

                {
                    this.LIZ = strLIZJ;
                }
            };
            if (cameraShootMode == cameraShootMode2) {
                attachOption2 = AttachOption.IMMEDIATE;
            }
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC685690QoG.class, CombineShootModeComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 232));
            map.put(cameraShootMode2, abstractC686040Qop);
            return;
        }
        TabConfig tabConfig = TabConfig.RECORD_COMPLEX_QUICK;
        final String strLIZJ2 = (String) map2.get(C739390Ssg.LIZJ(tabConfig.getTagResId()));
        if (strLIZJ2 == null) {
            strLIZJ2 = C739390Ssg.LIZJ(tabConfig.getNameResId());
        }
        Intrinsics.checkNotNull(cameraShootMode);
        CameraShootMode cameraShootMode3 = CameraShootMode.SHOOT_MODE_QUICK;
        AbstractC685740QoL abstractC685740QoL = new AbstractC685740QoL(strLIZJ2) { // from class: X.0QoH
            public final String LIZ;

            @Override // X.InterfaceC687120QqZ
            public final String LJ() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(strLIZJ2, "text");
                this.LIZ = strLIZJ2;
            }
        };
        if (cameraShootMode == cameraShootMode3) {
            attachOption2 = AttachOption.IMMEDIATE;
        }
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC685640QoB.class, VideoShootModeComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 233));
        map.put(cameraShootMode3, abstractC685740QoL);
    }
}
