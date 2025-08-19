package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1359120lMZ {
    public final View LIZ;
    public final List<Pair<LiveData<?>, Observer<?>>> LIZIZ;
    public final Context LIZJ;
    public Aweme LIZLLL;
    public int LJ;

    public abstract void LIZIZ();

    public AbstractC1359120lMZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = new ArrayList();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZJ = context;
        this.LJ = -1;
    }

    public final void LIZ(int i, Aweme aweme) {
        this.LIZLLL = aweme;
        this.LJ = i;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            LiveData liveData = (LiveData) pair.getFirst();
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Any>");
            liveData.removeObserver((androidx.lifecycle.Observer) second);
        }
        ((ArrayList) this.LIZIZ).clear();
        LIZIZ();
    }
}
