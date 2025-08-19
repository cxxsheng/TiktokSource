package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DQB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQB {
    public static final void LIZIZ(MusicBuzModel musicBuzModel) {
        Intrinsics.checkNotNullParameter(musicBuzModel, "<this>");
        if (IMusicExternalServiceKt.LIZ().LJIIIZ().isNeedToSwitchToHttps()) {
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
}
