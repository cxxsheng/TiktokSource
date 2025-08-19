package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090900eNx implements QIPresenter {
    public final LongPressPanelAbsModule a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        this.b = false;
        this.a.LJJIJIIJIL();
    }

    public C1090900eNx(LongPressPanelAbsModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.a = module;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        final LongPressPanelParams longPressPanelParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = true;
        if (qModel instanceof LongPressPanelParams) {
            longPressPanelParams = (LongPressPanelParams) qModel;
        } else {
            longPressPanelParams = null;
        }
        this.a.LJJIIJ();
        if (longPressPanelParams == null) {
            return;
        }
        if (view instanceof LongPressPanelExpandableCommonItemView) {
            LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = (LongPressPanelExpandableCommonItemView) view;
            longPressPanelExpandableCommonItemView.setExpandListener(new ALambdaS497S0200000_24(this, longPressPanelParams, 94));
            longPressPanelExpandableCommonItemView.setOnClickInterceptor(new InterfaceC1279604sp() { // from class: X.0eNy
                @Override // X.InterfaceC1279604sp
                public final void onClick(Boolean bool) {
                    LongPressPanelParams longPressPanelParamsLJIL = this.LIZ.a.LJIL();
                    String strLJFF = C1090930eO0.LJFF(this.LIZ.a);
                    LongPressPanelAbsModule longPressPanelAbsModule = this.LIZ.a;
                    C1072280dtv.LIZIZ(longPressPanelParamsLJIL, strLJFF, null, longPressPanelAbsModule.LJIIZILJ(longPressPanelAbsModule.LJIL()), bool, 4);
                    longPressPanelParams.p = C1090580eNR.LIZIZ(this.LIZ.a.LJJ());
                }
            });
        } else if (view instanceof LongPressPanelCommonItemView) {
            ((LongPressPanelCommonItemView) view).setOnClickInterceptor(new InterfaceC1279604sp() { // from class: X.0eNz
                @Override // X.InterfaceC1279604sp
                public final void onClick(Boolean bool) {
                    LongPressPanelParams longPressPanelParamsLJIL = this.LIZ.a.LJIL();
                    String strLJFF = C1090930eO0.LJFF(this.LIZ.a);
                    LongPressPanelAbsModule longPressPanelAbsModule = this.LIZ.a;
                    C1072280dtv.LIZIZ(longPressPanelParamsLJIL, strLJFF, null, longPressPanelAbsModule.LJIIZILJ(longPressPanelAbsModule.LJIL()), bool, 4);
                    longPressPanelParams.p = C1090580eNR.LIZIZ(this.LIZ.a.LJJ());
                }
            });
        } else if (view instanceof C1090720eNf) {
            ((C1090720eNf) view).setOnClickInterceptor(new ALambdaS549S0200000_24(this, longPressPanelParams, 67));
        } else {
            if (!(view instanceof C1088690eKO)) {
                return;
            }
            ((C1088690eKO) view).setOnClickInterceptor(new ALambdaS549S0200000_24(this, longPressPanelParams, 68));
        }
    }
}
