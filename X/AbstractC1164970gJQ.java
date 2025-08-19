package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1164970gJQ {
    public static final int LIZJ = UnitUtils.dp2px(16.0d);
    public final View LIZ;
    public int LIZIZ;

    public abstract void LIZ();

    public AbstractC1164970gJQ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }

    public void LIZLLL(SearchSugEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.LIZ.setVisibility(0);
    }

    public boolean LIZIZ(SearchSugEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.LIZ.setVisibility(8);
        int i = this.LIZIZ;
        LIZ();
        if (i >= Integer.MAX_VALUE) {
            return false;
        }
        return true;
    }

    public void LIZJ(int i, SearchSugEntity entity, String str) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        LIZLLL(entity);
    }
}
