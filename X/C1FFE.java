package X;

import Y.ASListenerS36S0100000_50;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FFE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFE extends ViewModel {
    public final List<RecyclerView> a = new ArrayList();
    public final ConcurrentHashMap<View, C1FFF> b = new ConcurrentHashMap<>();
    public final ASListenerS36S0100000_50 c = new ASListenerS36S0100000_50(this, 7);

    public final void Yk1() {
        Collection<C1FFF> collectionValues = this.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C1FFF c1fff : collectionValues) {
            c1fff.getClass();
            c1fff.d = System.currentTimeMillis();
            ThreadUtils.LIZJ(200L, c1fff.h);
        }
    }
}
