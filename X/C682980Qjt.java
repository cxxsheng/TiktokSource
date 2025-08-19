package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.helper.StickPointEnterAlbumAction;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qjt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682980Qjt {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Activity activity, ArrayList arrayList, long j) {
        if (C676810QZw.LIZ(arrayList)) {
            return false;
        }
        String str = C1900810zSG.LIZ;
        Intrinsics.checkNotNull(arrayList);
        int size = 35 - arrayList.size();
        if (size <= 0) {
            CreativeStyleToastFactory.LIZJ(activity, C1900810zSG.LIZIZ(activity));
            return false;
        }
        String str2 = ShortVideoConfig.LJJIIZI;
        long j2 = 3600000 - j;
        if (activity != null) {
            C0RK2 c0rk2 = C0RK2.LIZ;
            StickPointEnterAlbumAction stickPointEnterAlbumAction = new StickPointEnterAlbumAction(activity, size, j2, arrayList);
            c0rk2.getClass();
            stickPointEnterAlbumAction.LIZ();
            return true;
        }
        return true;
    }
}
