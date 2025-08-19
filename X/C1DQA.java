package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DQA, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQA {
    public static final void LIZ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        List<String> urlList = urlModel.getUrlList();
        ArrayList arrayList = null;
        if (urlList != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urlList, 10));
            for (String strReplaceFirst$default : urlList) {
                if (strReplaceFirst$default != null) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strReplaceFirst$default, "http://", false, 2, null)) {
                        strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(strReplaceFirst$default, "http://", "https://", false, 4, (Object) null);
                    }
                } else {
                    strReplaceFirst$default = null;
                }
                arrayList2.add(strReplaceFirst$default);
            }
            arrayList = arrayList2;
        }
        urlModel.setUrlList(arrayList);
    }

    public static final void LIZIZ(MusicBuzModel musicBuzModel) {
        IMusicSettingConfig iMusicSettingConfigLJIIIZ;
        Intrinsics.checkNotNullParameter(musicBuzModel, "<this>");
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null && (iMusicSettingConfigLJIIIZ = iMusicExternalService.LJIIIZ()) != null && iMusicSettingConfigLJIIIZ.isNeedToSwitchToHttps()) {
            Music music = musicBuzModel.getMusic();
            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
            UrlModel urlModel = null;
            if (playUrl != null) {
                LIZ(playUrl);
            } else {
                playUrl = null;
            }
            music.setPlayUrl(playUrl);
            Music music2 = musicBuzModel.getMusic();
            UrlModel strongBeatUrl = musicBuzModel.getMusic().getStrongBeatUrl();
            if (strongBeatUrl != null) {
                LIZ(strongBeatUrl);
                urlModel = strongBeatUrl;
            }
            music2.setStrongBeatUrl(urlModel);
        }
    }
}
