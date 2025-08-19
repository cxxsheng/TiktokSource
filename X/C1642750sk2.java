package X;

import com.bytedance.android.livesdk.gift.model.IImageTemplate;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0sk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642750sk2 {
    public static final ArrayList<String> LIZ;
    public static IImageTemplate LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static String LJ;
    public static String LJFF;

    static {
        new ArrayList();
        LIZ = new ArrayList<>();
        LIZLLL = true;
        LJ = LiveAudienceAvatarConfig.V2;
        LJFF = "tplv-obj";
    }

    public static boolean LIZ() {
        List<String> domainList;
        IImageTemplate iImageTemplate = LIZIZ;
        if (iImageTemplate == null || (domainList = iImageTemplate.getDomainList()) == null || domainList.isEmpty()) {
            return false;
        }
        return true;
    }
}
