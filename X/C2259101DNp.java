package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.MusicPickerDiscoveryRefactor;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.MusicPromotionTagIsSupportNewPage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259101DNp {
    public static final boolean LIZIZ(InterfaceC2258751DMg interfaceC2258751DMg) {
        if (MusicPickerDiscoveryRefactor.LIZ() && interfaceC2258751DMg != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Music music) {
        Intrinsics.checkNotNullParameter(music, "<this>");
        if (music.promotedMusicTag != null) {
            if (((Boolean) MusicPromotionTagIsSupportNewPage.LIZ.getValue()).booleanValue() || !MusicPickerDiscoveryRefactor.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final int LIZ(List<MusicBuzModel> list, MusicBuzModel musicBuzModel) {
        if (musicBuzModel == null) {
            return -1;
        }
        int i = 0;
        if (musicBuzModel.getMusicType() != MusicBuzModel.MusicType.LOCAL) {
            if (list != null) {
                Iterator<MusicBuzModel> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getMusic().getMid(), musicBuzModel.getMusic().getMid())) {
                        return i;
                    }
                    i++;
                }
            }
            return -1;
        }
        if (list != null) {
            int i2 = 0;
            for (MusicBuzModel musicBuzModel2 : list) {
                if (musicBuzModel2.getMusicType() == MusicBuzModel.MusicType.LOCAL && Intrinsics.areEqual(musicBuzModel2.getLocalPath(), musicBuzModel.getLocalPath())) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }
}
