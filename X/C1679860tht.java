package X;

import android.os.Parcelable;
import android.util.SparseArray;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679860tht {
    public static Aweme LIZ;
    public static int LIZIZ;
    public static Aweme LIZJ;
    public static final SparseArray<Parcelable> LIZLLL = new SparseArray<>();
    public static String LJ;
    public static boolean LJFF;
    public static boolean LJI;

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.previewVideoStatus == 1 && !RelationService.INSTANCE.isRecUserBigCard(aweme) && aweme.getAwemeType() != 4008) {
            return true;
        }
        return false;
    }
}
