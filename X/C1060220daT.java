package X;

import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1060220daT extends BaseInputBarEditViewModel {
    public boolean n;

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel
    public void pl1() {
        this.n = false;
        super.pl1();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060220daT(C1055690dTA inputContext, C1063740dg9 initialState) {
        super(inputContext, initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }
}
