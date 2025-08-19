package X;

import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.DuetModel;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import org.json.JSONObject;

/* renamed from: X.0jko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297270jko {
    public static volatile C1297270jko LJ;
    public DuetModel LIZ;
    public Challenge LIZIZ;
    public NationalTask LIZJ;
    public JSONObject LIZLLL;

    public static C1297270jko LIZ() {
        if (LJ == null) {
            synchronized (C1297270jko.class) {
                if (LJ == null) {
                    LJ = new C1297270jko();
                }
            }
        }
        return LJ;
    }
}
