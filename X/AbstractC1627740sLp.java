package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1627740sLp<STATE> extends AbstractC1627750sLq<STATE> {
    public final STATE f;
    public final int g;
    public int h;
    public final int i;

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final STATE LIZ() {
        return this.f;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final int LJIILJJIL() {
        return this.g;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getIconHeight() {
        return this.i;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getIconWidth() {
        return this.h;
    }

    @Override // X.AbstractC1627750sLq, X.InterfaceC1627770sLs
    /* renamed from: LJJIIZ, reason: merged with bridge method [inline-methods] */
    public final C1627510sLS getDataContext() {
        ViewModel dataContext = this.c.getDataContext();
        Intrinsics.checkNotNull(dataContext, "null cannot be cast to non-null type com.bytedance.live.datacontext.DataContext");
        return (C1627510sLS) dataContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1627740sLp(STATE initialState, int i) {
        super(initialState, i);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.f = initialState;
        this.g = i;
        this.h = UtilityKotlinExtentionsKt.LJIIJ(36);
        this.i = UtilityKotlinExtentionsKt.LJIIJ(36);
    }
}
