package com.bytedance.android.ec.store.search.cropped;

import X.AbstractC614340NwT;
import X.C614330NwS;
import X.C614350NwU;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopCroppedContainerFragment extends ABSTabkitBottomSheetFragment {
    public static final C614350NwU Companion = new Object() { // from class: X.0NwU
    };
    public ViewGroup container;
    public final C614330NwS fragmentLifeCallBack = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0NwS
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            if (Intrinsics.areEqual(this.a.getTabKitFragment(), f)) {
                this.a.dismissAllowingStateLoss();
            }
        }
    };
    public AbstractC614340NwT tabKitFragment;

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0ed7;
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0ed8;
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/store/search/cropped/ShopCroppedContainerFragment";
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ShopCroppedContainerFragment";
    }

    public final AbstractC614340NwT getTabKitFragment() {
        return this.tabKitFragment;
    }

    public final void setTabKitFragment(AbstractC614340NwT abstractC614340NwT) {
        this.tabKitFragment = abstractC614340NwT;
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public void onClickBlank(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC614340NwT abstractC614340NwT = this.tabKitFragment;
        if (abstractC614340NwT != null) {
            abstractC614340NwT.uV();
        }
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public void onExpandStateChanged(boolean z) {
        super.onExpandStateChanged(z);
        AbstractC614340NwT abstractC614340NwT = this.tabKitFragment;
        if (abstractC614340NwT != null) {
            abstractC614340NwT.wV();
        }
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iIntValue;
        ShopCroppedRouterParams shopCroppedRouterParams;
        Integer initScreenStatus;
        Bundle bundle2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null && (bundle2 = arguments.getBundle("shop_cropped_fragment_arguments")) != null) {
            obj = bundle2.get("shop_cropped_fragment_arguments");
        }
        if ((obj instanceof ShopCroppedRouterParams) && (shopCroppedRouterParams = (ShopCroppedRouterParams) obj) != null && (initScreenStatus = shopCroppedRouterParams.getInitScreenStatus()) != null) {
            iIntValue = initScreenStatus.intValue();
        } else {
            iIntValue = 1;
        }
        setScreenStatus(iIntValue);
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public void onOffset(float f) {
        Integer numValueOf;
        super.onOffset(f);
        AbstractC614340NwT abstractC614340NwT = this.tabKitFragment;
        if (abstractC614340NwT != null) {
            abstractC614340NwT.onOffset(f);
        }
        ViewGroup viewGroup = this.container;
        if (viewGroup != null && (numValueOf = Integer.valueOf(viewGroup.getHeight())) != null && numValueOf.intValue() > getPeekHeight()) {
            numValueOf.intValue();
            getPeekHeight();
            AbstractC614340NwT abstractC614340NwT2 = this.tabKitFragment;
            if (abstractC614340NwT2 != null) {
                abstractC614340NwT2.vV();
            }
        }
    }

    private final void initContentFragment(Bundle bundle) {
        ViewGroup viewGroup;
        AbstractC614340NwT abstractC614340NwT;
        Dialog dialog;
        Serializable serializable;
        AbstractC614340NwT abstractC614340NwT2;
        Class cls;
        Constructor declaredConstructor;
        Dialog dialog2 = getDialog();
        Bundle bundle2 = null;
        if (dialog2 != null) {
            viewGroup = (ViewGroup) dialog2.findViewById(R.id.g_7_res_0x7f0a3320);
        } else {
            viewGroup = null;
        }
        this.container = viewGroup;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("shop_cropped_fragment");
        if (fragmentFindFragmentByTag instanceof AbstractC614340NwT) {
            abstractC614340NwT = (AbstractC614340NwT) fragmentFindFragmentByTag;
        } else {
            abstractC614340NwT = null;
        }
        this.tabKitFragment = abstractC614340NwT;
        if (abstractC614340NwT == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                serializable = arguments.getSerializable("shop_cropped_fragment_clazz");
            } else {
                serializable = null;
            }
            if ((serializable instanceof Class) && (cls = (Class) serializable) != null && (declaredConstructor = cls.getDeclaredConstructor(new Class[0])) != null) {
                abstractC614340NwT2 = (AbstractC614340NwT) declaredConstructor.newInstance(new Object[0]);
            } else {
                abstractC614340NwT2 = null;
            }
            this.tabKitFragment = abstractC614340NwT2;
            if (abstractC614340NwT2 != null) {
                Bundle bundle3 = new Bundle();
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    bundle2 = arguments2.getBundle("shop_cropped_fragment_arguments");
                }
                bundle3.putAll(bundle2);
                abstractC614340NwT2.setArguments(bundle3);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            AbstractC614340NwT abstractC614340NwT3 = this.tabKitFragment;
            if (abstractC614340NwT3 != null) {
                fragmentTransactionBeginTransaction.add(R.id.g_7_res_0x7f0a3320, abstractC614340NwT3, "shop_cropped_fragment");
            }
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        if (this.tabKitFragment != null && (dialog = getDialog()) != null) {
            dialog.getWindow();
        }
        getChildFragmentManager().registerFragmentLifecycleCallbacks(this.fragmentLifeCallBack, false);
        setOnBackClickListener(new ALambdaS845S0100000_14(this, 58));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initContentFragment(bundle);
    }
}
