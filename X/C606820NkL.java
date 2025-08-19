package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0NkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606820NkL {
    public static final ConcurrentHashMap<Integer, C606820NkL> LIZIZ = new ConcurrentHashMap<>();
    public static final C606820NkL LIZJ = C606890NkS.LIZ(100);
    public static final C606820NkL LIZLLL = C606890NkS.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    public static final C606820NkL LJ = C606890NkS.LIZ(300);
    public static final C606820NkL LJFF = C606890NkS.LIZ(400);
    public static final C606820NkL LJI = C606890NkS.LIZ(LivePhotoEditExperiments.DEFAULT);
    public final int LIZ;

    public C606820NkL(int i) {
        this.LIZ = i;
    }
}
