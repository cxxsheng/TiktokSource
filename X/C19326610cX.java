package X;

import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationItemViewMobParams.build()", imports = {""}))
/* renamed from: X.10cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19326610cX {
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Function0<Integer> LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public Function0<String> LJIIIIZZ;
    public String LJIIJ;
    public Function0<String> LJIIJJI;
    public RecommendList LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public int LIZ = 30;
    public String LJIIIZ = "";
    public Map<String, ? extends Object> LJIILLIIL = MapsKt__MapsKt.emptyMap();

    public final C19326710cY LIZ() {
        return new C19326710cY(this);
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }
}
