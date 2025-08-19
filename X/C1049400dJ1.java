package X;

import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1049400dJ1 extends BaseCmtInputModule<C1049470dJ8, C1049460dJ7> {

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f2853m;
    public DuxCheckBox n;
    public boolean o;

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIJ() {
        /*
            r4 = this;
            boolean r0 = r4.o
            r3 = 0
            if (r0 == 0) goto L17
            X.0cyx r1 = X.InterfaceC1036970cyy.c0
            X.0dTA r0 = r4.e
            r1.getClass()
            X.0cyy r0 = X.C1036960cyx.LIZ(r0)
            if (r0 == 0) goto L15
            r0.oL()
        L15:
            r4.o = r3
        L17:
            boolean r0 = X.C0M0Z.LIZ
            if (r0 == 0) goto L5c
            X.0dTA r0 = r4.e
            androidx.fragment.app.FragmentActivity r1 = r0.b
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.lifecycle.ViewModelProvider r2 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.String r1 = "CommentInputAnonymousViewModel"
            java.lang.Class<X.0dJ3> r0 = X.C1049420dJ3.class
            androidx.lifecycle.ViewModel r0 = r2.get(r1, r0)
            X.0dJ3 r0 = (X.C1049420dJ3) r0
            boolean r0 = r0.a
            if (r0 == 0) goto L5c
            r1 = 1
        L37:
            com.bytedance.dux.widget.DuxCheckBox r0 = r4.n
            if (r0 == 0) goto L3e
            r0.setChecked(r1)
        L3e:
            X.0dTA r0 = r4.e
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.A
            if (r0 == 0) goto L52
            boolean r0 = r0.isAnonymousDisabled()
            if (r0 != 0) goto L52
            android.widget.LinearLayout r0 = r4.f2853m
            if (r0 == 0) goto L51
            r0.setVisibility(r3)
        L51:
            return
        L52:
            android.widget.LinearLayout r1 = r4.f2853m
            if (r1 == 0) goto L51
            r0 = 8
            r1.setVisibility(r0)
            return
        L5c:
            r1 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1049400dJ1.LJJIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1049400dJ1(C1055690dTA inputContext, C1049460dJ7 viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.o = true;
    }
}
