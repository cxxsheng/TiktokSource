package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808920x43 {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ = "";
    public int LIZIZ;
    public List<C1808910x42> LIZJ;
    public C1809020x4D LIZLLL;
    public int LJ;

    public final String LIZ() {
        int size;
        Object objValueOf;
        Object objValueOf2;
        List<C1808910x42> list = this.LIZJ;
        if (list != null && (size = list.size()) != 0) {
            C1809020x4D c1809020x4D = this.LIZLLL;
            if (c1809020x4D == null) {
                objValueOf = "0";
            } else {
                objValueOf = Integer.valueOf(c1809020x4D.LIZLLL());
            }
            if (Intrinsics.areEqual(objValueOf, "0") && size < 4) {
                return "friendless_no_score";
            }
            if (this.LIZIZ == 2 && size < 4) {
                return "friendless_not_authed";
            }
            C1809020x4D c1809020x4D2 = this.LIZLLL;
            if (c1809020x4D2 == null) {
                objValueOf2 = "0";
            } else {
                objValueOf2 = Integer.valueOf(c1809020x4D2.LIZLLL());
            }
            if (Intrinsics.areEqual(objValueOf2, "0")) {
                return "no_score";
            }
            if (size < 4) {
                return "friendless";
            }
            if (this.LIZIZ == 2) {
                return "not_authed";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return "no_friend_score";
    }
}
