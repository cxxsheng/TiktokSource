package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.AlbumOneClickFilmPanelEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.MixMaterialOneClickFilmPanelEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.MultiPhotoOneClickFilmPanelEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.OneClickFilmPanelEntranceShowLimitCount;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.AlbumOneClickFilmSlideEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.MixMaterialOneClickFilmSlideEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.MultiPhotoOneClickFilmSlideEnable;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xe7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831280xe7 {
    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Lazy lazy = MultiPhotoOneClickFilmPanelEnable.LIZ;
        if (!((Boolean) MultiPhotoOneClickFilmPanelEnable.LIZ.getValue()).booleanValue() || !MultiPhotoOneClickFilmSlideEnable.LIZ(creationData)) {
            Lazy lazy2 = AlbumOneClickFilmPanelEnable.LIZ;
            if (!((Boolean) AlbumOneClickFilmPanelEnable.LIZ.getValue()).booleanValue() || !AlbumOneClickFilmSlideEnable.LIZ(creationData)) {
                Lazy lazy3 = MixMaterialOneClickFilmPanelEnable.LIZ;
                if (!((Boolean) MixMaterialOneClickFilmPanelEnable.LIZ.getValue()).booleanValue() || !MixMaterialOneClickFilmSlideEnable.LIZ(creationData)) {
                    return false;
                }
            }
        }
        if (OneClickFilmPanelEntranceShowLimitCount.LIZ(creationData)) {
            return true;
        }
        return false;
    }
}
