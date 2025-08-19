package X;

import X.C1069070dok;
import X.C1069130doq;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.panelmodel.RootUiModule;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069130doq {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1] */
    public static PanelBuilder$buildPanel$1 LIZ(final C1069070dok panelModel) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        panelModel.j.put(panelModel.b, panelModel);
        return new RootUiModule() { // from class: com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1
            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "PanelBuilder$buildPanel$1";
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final QIPresenter presenter() {
                return panelModel.b;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final List<QUIModule> subModules() throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
                List<QUIModule> listLIZJ = C1069130doq.LIZJ(panelModel, panelModel);
                if (panelModel.LIZLLL()) {
                    ((ArrayList) listLIZJ).addAll(C1069130doq.LIZIZ(panelModel, panelModel));
                }
                return listLIZJ;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                if (context instanceof Activity) {
                    Nita nita = Nita.INSTANCE;
                    C1069070dok c1069070dok = panelModel;
                    int i = c1069070dok.a;
                    ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(context, c1069070dok, viewGroup, 33);
                    nita.getClass();
                    return Nita.LJIIIIZZ(i, (Activity) context, "share_panel", aLambdaS298S0300000_24);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), panelModel.a, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    public static List LIZJ(C1069070dok panelModel, final C1069070dok oldPanel) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        Intrinsics.checkNotNullParameter(oldPanel, "oldPanel");
        ArrayList arrayList = new ArrayList();
        int size = panelModel.i.size();
        for (int i = 0; i < size; i++) {
            final int iKeyAt = panelModel.i.keyAt(i);
            Iterator<C1069070dok> it = panelModel.i.valueAt(i).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1069070dok next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final C1069070dok c1069070dok = next;
                oldPanel.j.put(c1069070dok.b, c1069070dok);
                if (!c1069070dok.LIZLLL()) {
                    ((ArrayList) c1069070dok.k).addAll(LIZIZ(c1069070dok, oldPanel));
                }
                QUIModule qUIModule = new QUIModule(iKeyAt) { // from class: com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$2
                    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
                    public final String moduleName() {
                        return "PanelBuilder$buildPanel$2";
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
                    public final QIPresenter presenter() {
                        return c1069070dok.b;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
                    public final List<QUIModule> subModules() throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
                        List<QUIModule> listLIZJ = C1069130doq.LIZJ(c1069070dok, oldPanel);
                        if (c1069070dok.LIZLLL()) {
                            ((ArrayList) listLIZJ).addAll(C1069130doq.LIZIZ(c1069070dok, oldPanel));
                        }
                        return listLIZJ;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
                    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1069070dok c1069070dok2 = c1069070dok;
                        int i2 = c1069070dok2.a;
                        if (i2 == -1) {
                            return new FrameLayout(context);
                        }
                        if (context instanceof Activity) {
                            Nita nita = Nita.INSTANCE;
                            ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(context, c1069070dok2, viewGroup, 34);
                            nita.getClass();
                            return Nita.LJIIIIZZ(i2, (Activity) context, "share_panel", aLambdaS298S0300000_24);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), c1069070dok.a, viewGroup, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                };
                QPresenter qPresenter = c1069070dok.b;
                if ((qPresenter instanceof QPresenter) && qPresenter != null) {
                    oldPanel.j.put(qPresenter, c1069070dok);
                }
                arrayList.add(qUIModule);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZIZ(C1069070dok panelModel, C1069070dok oldPanel) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iKeyAt;
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        Intrinsics.checkNotNullParameter(oldPanel, "oldPanel");
        ArrayList arrayList = new ArrayList();
        int size = panelModel.h.size();
        for (int i = 0; i < size; i++) {
            if (panelModel.LIZLLL()) {
                iKeyAt = panelModel.h.keyAt(i);
            } else {
                iKeyAt = -1;
            }
            Iterator<AbstractC1069140dor> it = panelModel.h.valueAt(i).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AbstractC1069140dor next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AbstractC1069140dor abstractC1069140dor = next;
                Constructor<?>[] constructors = abstractC1069140dor.LJIILIIL().getConstructors();
                Intrinsics.checkNotNull(constructors);
                Object objNewInstance = ((Constructor) ArraysKt___ArraysKt.first(constructors)).newInstance(Integer.valueOf(iKeyAt));
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem");
                QUIModule qUIModule = (QUIModule) objNewInstance;
                QIPresenter qIPresenterPresenter = qUIModule.presenter();
                if ((qIPresenterPresenter instanceof QPresenter) && qIPresenterPresenter != null) {
                    oldPanel.j.put(qIPresenterPresenter, abstractC1069140dor);
                }
                if (abstractC1069140dor.f) {
                    arrayList.add(qUIModule);
                }
            }
        }
        return arrayList;
    }
}
