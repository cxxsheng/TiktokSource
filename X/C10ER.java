package X;

import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookBulletContainerPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningCommentBridgePresenter;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.BulletContainerViewOfCanClick;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ER, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ER extends C10ES implements C10EV {
    public AnonymousClass1042 h;
    public BulletContainerViewOfCanClick j;
    public final int k = R.layout.__res_0x7f0d215f;

    @Override // X.C10ES, com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/book/book/fragment/BulletContainerTabFragment";
    }

    @Override // X.C10ES, com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BulletContainerTabFragment";
    }

    @Override // X.C10EV
    public final void l2(int i) {
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final int getLayoutId() {
        return this.k;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = this.j;
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = null;
        if (bulletContainerViewOfCanClick == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            bulletContainerViewOfCanClick = null;
        }
        BulletContext bulletContext = bulletContainerViewOfCanClick.getBulletContext();
        if (bulletContext != null) {
            bulletContext.release();
        }
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick3 = this.j;
        if (bulletContainerViewOfCanClick3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            bulletContainerViewOfCanClick3 = null;
        }
        bulletContainerViewOfCanClick3.getProviderFactory().removeAll();
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick4 = this.j;
        if (bulletContainerViewOfCanClick4 != null) {
            bulletContainerViewOfCanClick2 = bulletContainerViewOfCanClick4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
        }
        bulletContainerViewOfCanClick2.release();
        super.onDestroyView();
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final List<Pair<Integer, QPresenter>> subPresenters() {
        LearningBookBulletContainerPresenter learningBookBulletContainerPresenter = new LearningBookBulletContainerPresenter(this.h, this.g);
        Integer numValueOf = Integer.valueOf(R.id.ok9);
        LearningCommentBridgePresenter learningCommentBridgePresenter = new LearningCommentBridgePresenter(this.g);
        learningCommentBridgePresenter.c = learningBookBulletContainerPresenter;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(Integer.valueOf(R.id.ok9), learningBookBulletContainerPresenter), new Pair(numValueOf, learningCommentBridgePresenter)});
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final void uV(long j) {
        BookDetailParams bookDetailParamsZk1;
        LearningBookDetailViewModel learningBookDetailViewModel = this.g;
        String str = null;
        if (learningBookDetailViewModel != null) {
            bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
        } else {
            bookDetailParamsZk1 = null;
        }
        AnonymousClass1042 anonymousClass1042 = this.h;
        if (anonymousClass1042 != null) {
            str = anonymousClass1042.LIZJ;
        }
        C10EW.LIZJ(bookDetailParamsZk1, str, j);
    }

    @Override // X.C10ES, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "Deprecated in Java")
    public final void setUserVisibleHint(boolean z) {
        BookDetailParams bookDetailParamsZk1;
        super.setUserVisibleHint(z);
        if (z) {
            LearningBookDetailViewModel learningBookDetailViewModel = this.g;
            String str = null;
            if (learningBookDetailViewModel != null) {
                bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
            } else {
                bookDetailParamsZk1 = null;
            }
            AnonymousClass1042 anonymousClass1042 = this.h;
            if (anonymousClass1042 != null) {
                str = anonymousClass1042.LIZJ;
            }
            C10EW.LJ(bookDetailParamsZk1, str);
            LearningBookDetailViewModel learningBookDetailViewModel2 = this.g;
            if (learningBookDetailViewModel2 != null) {
                learningBookDetailViewModel2.E = true;
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = (BulletContainerViewOfCanClick) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(bulletContainerViewOfCanClick, "<set-?>");
        this.j = bulletContainerViewOfCanClick;
        super.onViewCreated(view, bundle);
    }
}
