package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yE6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853590yE6 extends AbstractC1853600yE7 {
    public final int LIZJ;
    public final String LIZLLL;
    public final Function1<View, Unit> LJ;

    @Override // X.AbstractC1853600yE7
    public final Function1<View, Unit> LIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1853600yE7
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1853590yE6(RecommendFriendsInfo info, int i, String text, Function1 clickAction) {
        super(text, clickAction);
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.LIZJ = i;
        this.LIZLLL = text;
        this.LJ = clickAction;
    }
}
