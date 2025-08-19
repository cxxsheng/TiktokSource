package X;

import android.content.Context;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869210Xwa implements h {
    public final C0ZHL a;

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void oZ(Exception exc, Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void setPresenter(C1074340dxF c1074340dxF) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final Context getContext() {
        return this.a.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final boolean isViewValid() {
        return this.a.LIZIZ.isVisible();
    }

    public C869210Xwa(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.a = moduleContext;
    }
}
