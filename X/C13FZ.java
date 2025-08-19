package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13FZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FZ {
    public final JSONObject LIZ;
    public final Function1<JSONObject, Unit> LIZIZ;
    public final int LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public List<? extends Aweme> LJIIIIZZ;
    public List<? extends Aweme> LJIIIZ;
    public Function0<String> LJIIJ;

    public C13FZ(int i, Function1 function1, JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
        this.LIZIZ = function1;
        this.LIZJ = i;
        this.LIZLLL = new JSONObject();
        this.LJ = new JSONObject();
    }
}
