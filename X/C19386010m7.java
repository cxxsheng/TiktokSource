package X;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19386010m7 {
    public final PreloadScene LIZ;
    public final C19385910m6 LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C19386010m7(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        C19394710nW.LIZ.LIZ();
        this.LIZIZ = C19385910m6.LIZ;
    }

    public final FeedItemList LIZ(String str, String str2) {
        FeedItemList feedItemListLJ = this.LIZIZ.LJ(str2, str, this.LIZ, 60000L, 15000L);
        this.LIZIZ.LIZLLL(this.LIZ, PreloadType.POST);
        return feedItemListLJ;
    }

    public final UserResponse LIZIZ(String str, String str2) {
        UserResponse userResponseLJII = this.LIZIZ.LJII(str2, str, this.LIZ, 60000L, 15000L);
        this.LIZIZ.LIZLLL(this.LIZ, PreloadType.USER);
        return userResponseLJII;
    }

    public final boolean LIZJ(String str, String str2) {
        if (((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) || !C1020003s3.LIZ(str2, this.LIZJ) || !C1020003s3.LIZ(str, this.LIZLLL)) {
            return false;
        }
        return this.LIZIZ.LJFF(str2, str, this.LIZ, PreloadType.POST);
    }

    public final boolean LIZLLL(String str, String str2) {
        if (((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) || !C1020003s3.LIZ(str2, this.LIZJ) || !C1020003s3.LIZ(str, this.LIZLLL)) {
            return false;
        }
        return this.LIZIZ.LJFF(str2, str, this.LIZ, PreloadType.USER);
    }

    public final void LJ(int i, String str, String str2, String str3) {
        String str4 = str2;
        String str5 = str;
        if ((str4 == null || str4.length() == 0) && (str5 == null || str5.length() == 0)) {
            return;
        }
        this.LIZJ = str4;
        this.LIZLLL = str5;
        if (!LIZLLL(str5, str4)) {
            str4 = str4;
            str5 = str5;
            this.LIZIZ.LJI(str4, str5, null, str3, this.LIZ);
        }
        if (!LIZJ(str5, str4)) {
            this.LIZIZ.LIZ(str4, str5, i, 0, "", this.LIZ);
        }
    }
}
