package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675570tay extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public Aweme a;
    public Function0<? extends List<? extends Aweme>> b;
    public final Set<String> c = new LinkedHashSet();
    public Keva d;
    public String e;
    public int f;
    public int g;

    public final Keva Zk1() {
        Keva keva = this.d;
        if (keva != null) {
            return keva;
        }
        Keva kevaLIZ = C1024240ceR.LIZ(this.e, true);
        this.d = kevaLIZ;
        if (kevaLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            return null;
        }
        return kevaLIZ;
    }

    public final boolean Yk1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Set<String> set = this.c;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        return set.contains(aid);
    }
}
