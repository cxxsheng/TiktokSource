package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.window.base.utils.quick.WindowGenericUniqueModule;
import com.bytedance.android.window.shop.home.header.module.WindowHeaderModule;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.lang.reflect.GenericDeclaration;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595910NIs extends Fragment implements QViewModelOwner, SceneInterface {
    public final boolean c;
    public QUIManager d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/header/WindowHeaderFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WindowHeaderFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public C595910NIs() {
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        this.c = WindowConstDef.LJFF;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        GenericDeclaration genericDeclaration;
        QUIManager qUIManager = this.d;
        if (qUIManager != null) {
            if (this.c) {
                genericDeclaration = WindowGenericUniqueModule.class;
            } else {
                genericDeclaration = WindowHeaderModule.class;
            }
            qUIManager.unbind(genericDeclaration);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        GenericDeclaration genericDeclaration;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager qUIManager = this.d;
        if (qUIManager != null) {
            if (this.c) {
                genericDeclaration = WindowGenericUniqueModule.class;
            } else {
                genericDeclaration = WindowHeaderModule.class;
            }
            qUIManager.bind(genericDeclaration, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        QUIModule windowHeaderModule;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.d;
        if (qUIManager != null) {
            return qUIManager.rootView();
        }
        QUIManager qUIManager2 = new QUIManager();
        this.d = qUIManager2;
        if (this.c) {
            View viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.__res_0x7f0d0efc, (ViewGroup) null);
            ECHybridListContainer eCHybridListContainer = (ECHybridListContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g2h);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCHybridListContainer.getRecyclerView(), new FrameLayout.LayoutParams(-1, -2));
            Intrinsics.checkNotNull(viewInflate);
            windowHeaderModule = new WindowGenericUniqueModule(viewInflate, this, new ALambdaS898S0100000_14(eCHybridListContainer, 428));
        } else {
            View viewInflate2 = LayoutInflater.from(requireActivity()).inflate(R.layout.__res_0x7f0d0efb, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            windowHeaderModule = new WindowHeaderModule(viewInflate2);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0NMK.LIZ(qUIManager2, windowHeaderModule, contextRequireContext, this);
        return qUIManager2.rootView();
    }
}
