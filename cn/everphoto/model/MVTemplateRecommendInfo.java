package cn.everphoto.model;

import com.ss.android.ttve.model.refactor.algorithm.VEModelMVTemplateInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MVTemplateRecommendInfo implements Serializable {
    public final MusicFeatInfo[] music_edit_info;
    public final VEModelMVTemplateInfo[] templates_info;

    public final MusicFeatInfo[] getMusic_edit_info() {
        return this.music_edit_info;
    }

    public final VEModelMVTemplateInfo[] getTemplates_info() {
        return this.templates_info;
    }

    public MVTemplateRecommendInfo(VEModelMVTemplateInfo[] templates_info, MusicFeatInfo[] musicFeatInfoArr) {
        Intrinsics.checkNotNullParameter(templates_info, "templates_info");
        this.templates_info = templates_info;
        this.music_edit_info = musicFeatInfoArr;
    }
}
