package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.uimodule;

import X.InterfaceC1680610tj6;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.presenter.DirectPlayCGCardPresenter;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DirectPlayCGCardModule extends AbsACTContentModule {
    public final Function1<Context, View> c;
    public DirectPlayCGCardPresenter d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DirectPlayCGCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        DirectPlayCGCardPresenter directPlayCGCardPresenter = new DirectPlayCGCardPresenter(this.a);
        this.d = directPlayCGCardPresenter;
        return directPlayCGCardPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DirectPlayCGCardModule(Function1<? super Context, ? extends View> pagerViewProvider) {
        Intrinsics.checkNotNullParameter(pagerViewProvider, "pagerViewProvider");
        this.c = pagerViewProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule
    public final View LJIIZILJ(Context context) {
        InterfaceC1680610tj6 interfaceC1680610tj6;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInvoke = this.c.invoke(context);
        DirectPlayCGCardPresenter directPlayCGCardPresenter = this.d;
        if (directPlayCGCardPresenter != null) {
            if (viewInvoke instanceof InterfaceC1680610tj6) {
                interfaceC1680610tj6 = (InterfaceC1680610tj6) viewInvoke;
            } else {
                interfaceC1680610tj6 = null;
            }
            directPlayCGCardPresenter.b = interfaceC1680610tj6;
        }
        return viewInvoke;
    }
}
