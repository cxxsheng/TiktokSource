package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "CommonPanelData.build()", imports = {""}))
/* renamed from: X.1DCM, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCM {
    public final int LIZ;
    public final C1DCO<User> LIZIZ;
    public final C1DCO<User> LIZJ;
    public boolean LIZLLL;
    public List<? extends User> LJ;
    public Throwable LJFF;

    public C1DCM(int i, C1DCO<User> c1dco, C1DCO<User> c1dco2) {
        this.LIZ = i;
        this.LIZIZ = c1dco;
        this.LIZJ = c1dco2;
    }
}
