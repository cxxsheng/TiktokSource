package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349420l6v extends ListenAwemeBasePresenter {
    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            C20139813kP.LJIILL(listenAwemeFragmentVMU);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1349420l6v(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(X.C20140813kZ r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r5.getQuery()
            r0 = 2131385919(0x7f0a5e3f, float:1.8392282E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r4 = r0.viewNullable()
            boolean r1 = r4 instanceof com.ss.android.ugc.aweme.listen.v2.widget.LADescriptionView
            r0 = 0
            if (r1 == 0) goto L4f
            com.ss.android.ugc.aweme.listen.v2.widget.LADescriptionView r4 = (com.ss.android.ugc.aweme.listen.v2.widget.LADescriptionView) r4
            if (r4 == 0) goto L50
            float r3 = r4.getDescTextSize()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.listen.experiment.ListenAwemeFeedBaseOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5f
            if (r6 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
            if (r0 == 0) goto L5f
            android.content.Context r2 = com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt.getContext(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.getAweme()
            r0 = 2131104185(0x7f0611b9, float:1.7820857E38)
            android.text.SpannableStringBuilder r0 = X.C565650M0i.LIZ(r2, r1, r3, r0)
        L47:
            r4.setText(r0)
            r0 = 0
            r4.setVisibility(r0)
        L4e:
            return
        L4f:
            r4 = r0
        L50:
            if (r6 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getDesc()
            if (r0 == 0) goto L6d
            return
        L5f:
            if (r6 == 0) goto L6d
        L61:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getDesc()
            if (r0 != 0) goto L47
        L6d:
            java.lang.String r0 = ""
            if (r4 == 0) goto L4e
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1349420l6v.Z(X.13kZ):void");
    }
}
