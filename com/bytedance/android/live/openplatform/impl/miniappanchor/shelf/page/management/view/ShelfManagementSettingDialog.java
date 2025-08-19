package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view;

import X.C040O;
import X.C1461460o1d;
import X.C1461470o1e;
import X.C1461490o1g;
import X.C1461510o1i;
import X.C1461520o1j;
import X.C1461530o1k;
import X.C1461540o1l;
import X.C1469280oEF;
import X.C1470590oGM;
import X.C639570Ow4;
import X.InterfaceC1469380oEP;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShelfManagementSettingDialog extends OpenPlatformBottomSettingDialog {
    public static final C1461530o1k Companion = new Object() { // from class: X.0o1k
    };
    public final /* synthetic */ C639570Ow4 $$delegate_0 = new C639570Ow4();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC1469380oEP miniAppAnchorService;
    public C1461510o1i showImportantCardView;
    public View showImportantCardViewDivider;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public String getTitle() {
        return "设置";
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dispose();
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    private final void createShowImportantCardView() {
        Context context = getContext();
        if (context != null) {
            this.showImportantCardViewDivider = generateDividerView();
            this.showImportantCardView = new C1461510o1i(context);
        }
    }

    public ShelfManagementSettingDialog() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1461540o1l.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 915), 408));
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public List<C040O> getSettingViews() {
        String string;
        Context context = getContext();
        if (context != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1461470o1e(context));
            arrayList.add(new C1461460o1d(context));
            if (C1470590oGM.LIZ.getValue().LJIJJ() == 1) {
                arrayList.add(new C1461490o1g(context));
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString(Constants.APP_ID);
            } else {
                string = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.getString("schema");
            }
            arrayList.add(new C1461520o1j(context, string));
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void updateShowImportantCardView(boolean z) {
        ViewParent parent;
        LiveSwitchButton liveSwitchButton;
        C1461510o1i c1461510o1i = this.showImportantCardView;
        if (c1461510o1i != null) {
            parent = c1461510o1i.getParent();
        } else {
            parent = null;
        }
        boolean z2 = false;
        if (parent == null) {
            if (this.showImportantCardView == null) {
                createShowImportantCardView();
            }
            if (this.showImportantCardView != null) {
                int i = 0;
                int i2 = -1;
                for (View view : UtilityKotlinExtentionsKt.LJII((ViewGroup) _$_findCachedViewById(R.id.xxf))) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if ((view instanceof C1461460o1d) || (view instanceof C1461490o1g)) {
                        i2 = i;
                    }
                    i = i3;
                }
                if (i2 != -1) {
                    ((ViewGroup) _$_findCachedViewById(R.id.xxf)).addView(this.showImportantCardViewDivider, i2 + 1);
                    ((ViewGroup) _$_findCachedViewById(R.id.xxf)).addView(this.showImportantCardView, i2 + 2);
                } else {
                    ((ViewGroup) _$_findCachedViewById(R.id.xxf)).addView(this.showImportantCardViewDivider);
                    ((ViewGroup) _$_findCachedViewById(R.id.xxf)).addView(this.showImportantCardView);
                }
            }
        }
        if (z) {
            View view2 = this.showImportantCardViewDivider;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            C1461510o1i c1461510o1i2 = this.showImportantCardView;
            if (c1461510o1i2 != null) {
                c1461510o1i2.setVisibility(0);
            }
            C1461510o1i c1461510o1i3 = this.showImportantCardView;
            if (c1461510o1i3 != null && (liveSwitchButton = c1461510o1i3.b) != null) {
                if (c1461510o1i3.getMiniAppAnchorService().getMemoryStatus().d == 1) {
                    z2 = true;
                }
                liveSwitchButton.setChecked(z2);
                return;
            }
            return;
        }
        View view3 = this.showImportantCardViewDivider;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C1461510o1i c1461510o1i4 = this.showImportantCardView;
        if (c1461510o1i4 == null) {
            return;
        }
        c1461510o1i4.setVisibility(8);
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getMiniAppAnchorService().getMemoryStatus().d != -1) {
            z = true;
        } else {
            z = false;
        }
        updateShowImportantCardView(z);
    }
}
