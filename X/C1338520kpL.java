package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.text.Regex;

/* renamed from: X.0kpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338520kpL {
    public static final /* synthetic */ int LIZ = 0;

    public static ArrayList LIZ(String str) {
        if (str.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(str, 0).toArray(new String[0])) {
            if (str2 != null && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static boolean LIZIZ(Aweme aweme, Music music, FragmentActivity fragmentActivity) {
        IMusicService iMusicService;
        if (music == null || !AbstractC1347490l3o.LJIJ(aweme).booleanValue() || (iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class)) == null || !iMusicService.LIZ(music.convertToMusicModel(), fragmentActivity, false)) {
            return false;
        }
        return true;
    }
}
