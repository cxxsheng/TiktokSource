package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YEH, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YEH {
    public final JSONObject LIZ;
    public final ArrayList<C0YDW> LIZIZ = new ArrayList<>();
    public boolean LIZJ = true;
    public boolean LIZLLL;

    public abstract void LIZ();

    public C0YEH(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public final void LIZIZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZLLL = false;
        Iterator<C0YDW> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(list);
        }
    }
}
