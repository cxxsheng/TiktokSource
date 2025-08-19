package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationPostAwemeConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationItemViewConfig.build()", imports = {""}))
/* renamed from: X.10c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19323410c1 {
    public LifecycleOwner LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LJIIIZ;
    public Function1<? super Integer, Unit> LJIIJJI;
    public int LJIILIIL;
    public int LJIILJJIL;
    public C19324110c8 LIZLLL = new C19324110c8(new C19323710c4());
    public C19323910c6 LJ = new C19323910c6(new C19323610c3());
    public C19324010c7 LJFF = new C19324010c7(new C19323810c5());
    public RelationActionConfig LJI = new RelationActionConfig(new C19321110be());
    public RelationPostAwemeConfig LJII = new RelationPostAwemeConfig(false, "unknown", null, null, null, 60);
    public final int LJIIIIZZ = -1;
    public String LJIIJ = "";
    public final Map<String, Boolean> LJIIL = new LinkedHashMap();

    public final C19322910bw LIZ() {
        return new C19322910bw(this);
    }

    public final void LIZIZ(RelationPostAwemeConfig relationPostAwemeConfig) {
        Intrinsics.checkNotNullParameter(relationPostAwemeConfig, "<set-?>");
        this.LJII = relationPostAwemeConfig;
    }
}
