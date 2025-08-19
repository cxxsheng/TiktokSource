package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;

/* renamed from: X.1EIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283351EIw {
    public static final HashMap<String, Integer> LIZ;
    public static final C2283361EIx LIZIZ = new C2283361EIx();

    static {
        HashMap<String, Integer> map = new HashMap<>(13);
        LIZ = map;
        map.put(LiveAudienceAvatarConfig.DEFAULT, 400);
        map.put("bold", 700);
        map.put("bolder", 1);
        map.put("lighter", -1);
        map.put("100", 100);
        map.put("200", Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
        map.put("300", 300);
        map.put("400", 400);
        map.put("500", Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        map.put("600", 600);
        map.put("700", 700);
        map.put("800", 800);
        map.put("900", 900);
    }
}
