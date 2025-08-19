package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.panelmodel.model.DividerItem;
import com.ss.android.ugc.aweme.sharer.panelmodel.model.VerDividerModel;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0diA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1064990diA extends QPresenter {
    public C1064650dhc a;
    public ViewGroup b;

    public void U(View rootView, C1064650dhc qModel, C1069070dok model) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        ViewGroup viewGroup;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof C1064650dhc)) {
            return;
        }
        C1064650dhc c1064650dhc = (C1064650dhc) qModel2;
        this.a = c1064650dhc;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3_c_res_0x7f0ac468);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1067890dmq.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1064650dhc.q, getQContext().context());
        }
        this.b = new FrameLayout(getQContext().context());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, (int) UIUtils.dip2Px(getQContext().context(), 400.0f));
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
        if (c1064650dhc.p && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewGroup.addView(this.b);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        U(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1064650dhc, c1069070dok);
    }

    public final void T(View root, QUIModule module, C1069070dok panelModel, Context context, int i) {
        boolean z;
        VisualMode visualMode;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        Intrinsics.checkNotNullParameter(context, "context");
        C1064650dhc c1064650dhc = this.a;
        if (c1064650dhc != null && !c1064650dhc.r) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            QUIManager qUIManager = new QUIManager();
            VerDividerModel verDividerModel = new VerDividerModel(i, 0);
            C1064650dhc c1064650dhc2 = this.a;
            if (c1064650dhc2 == null || (visualMode = c1064650dhc2.s) == null) {
                visualMode = VisualMode.initial;
            }
            verDividerModel.LIZ(visualMode);
            Constructor<?>[] constructors = DividerItem.class.getConstructors();
            Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
            Object objNewInstance = ((Constructor) ArraysKt___ArraysKt.first(constructors)).newInstance(-1);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem");
            ChannelItem channelItem = (ChannelItem) objNewInstance;
            qUIManager.init((QUIModule) channelItem, context, true);
            if (root instanceof ViewGroup) {
                ((ViewGroup) root).addView(qUIManager.rootView());
            }
            panelModel.j.put(channelItem.LJIIZILJ(), verDividerModel);
            qUIManager.bind(channelItem.getClass(), panelModel);
        }
        C1064650dhc c1064650dhc3 = this.a;
        if (c1064650dhc3 != null) {
            c1064650dhc3.r = false;
        }
        QUIManager qUIManager2 = new QUIManager();
        qUIManager2.init(module, context, true);
        if (root instanceof ViewGroup) {
            ((ViewGroup) root).addView(qUIManager2.rootView());
        }
        qUIManager2.bind(module.getClass(), panelModel);
    }
}
