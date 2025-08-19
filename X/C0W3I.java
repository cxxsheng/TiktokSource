package X;

import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.setting.ui.HideExifLocationInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W3I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3I extends AmeBaseFragment implements InterfaceC817150Vuo {
    public boolean h;
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean d = true;
    public final CompositeDisposable e = new CompositeDisposable();
    public boolean f = true;
    public boolean g = true;
    public final AConsumerS106S0100000_19 j = new AConsumerS106S0100000_19(this, 215);
    public final AConsumerS106S0100000_19 k = new AConsumerS106S0100000_19(this, 218);
    public final AConsumerS106S0100000_19 l = new AConsumerS106S0100000_19(this, 214);

    /* renamed from: m, reason: collision with root package name */
    public final C04Z9 f2363m = C04Z9.a;
    public final AConsumerS106S0100000_19 n = new AConsumerS106S0100000_19(this, 217);
    public final C04ZA o = C04ZA.a;
    public final AConsumerS106S0100000_19 p = new AConsumerS106S0100000_19(this, 216);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerLocationPermissionFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerLocationPermissionFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
        this.c.clear();
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Context context;
        String string;
        Context context2;
        String string2;
        Context context3;
        String string3;
        Context context4;
        String string4;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ah2);
        Intent intent = null;
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f117b23);
        }
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_w);
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        String str = "";
        if ((poiSettingLIZ == null || (string = poiSettingLIZ.LJIIIIZZ()) == null) && ((context = getContext()) == null || (string = context.getString(R.string.__res_0x7f112c63)) == null)) {
            string = "";
        }
        commonItemView.setLeftText(string);
        CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_w);
        PoiSetting poiSettingLIZ2 = C16KL.LIZ();
        if ((poiSettingLIZ2 == null || (string2 = poiSettingLIZ2.LJIIIZ()) == null) && ((context2 = getContext()) == null || (string2 = context2.getString(R.string.__res_0x7f112c64)) == null)) {
            string2 = "";
        }
        commonItemView2.setDesc(string2);
        CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.md5);
        PoiSetting poiSettingLIZ3 = C16KL.LIZ();
        if ((poiSettingLIZ3 == null || (string3 = poiSettingLIZ3.LJJJI()) == null) && ((context3 = getContext()) == null || (string3 = context3.getString(R.string.__res_0x7f11779b)) == null)) {
            string3 = "";
        }
        commonItemView3.setLeftText(string3);
        CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.md5);
        PoiSetting poiSettingLIZ4 = C16KL.LIZ();
        if ((poiSettingLIZ4 != null && (string4 = poiSettingLIZ4.LJJJIL()) != null) || ((context4 = getContext()) != null && (string4 = context4.getString(R.string.__res_0x7f11779c)) != null)) {
            str = string4;
        }
        commonItemView4.setDesc(str);
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        boolean zIsExifPermissionSwitchOn = c2397761Imx.isExifPermissionSwitchOn();
        ((CommonItemView) _$_findCachedViewById(R.id.l_w)).setChecked(zIsExifPermissionSwitchOn);
        this.d = zIsExifPermissionSwitchOn;
        boolean albumScanPermissionEnable = c2397761Imx.getAlbumScanPermissionEnable();
        ((CommonItemView) _$_findCachedViewById(R.id.md5)).setChecked(albumScanPermissionEnable);
        this.g = albumScanPermissionEnable;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ah2);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_e_res_0x7f0a52dc);
        if (view_$_findCachedViewById3 != null) {
            this.e.add(new C945210aay(view_$_findCachedViewById3).throttleFirst(1L, TimeUnit.SECONDS).subscribe(this.p));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.l_w);
        if (view_$_findCachedViewById4 != null) {
            this.e.add(new C945210aay(view_$_findCachedViewById4).doOnNext(this.j).throttleLast(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(this.l, this.f2363m));
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.md5);
        if (view_$_findCachedViewById5 != null) {
            this.e.add(new C945210aay(view_$_findCachedViewById5).doOnNext(this.k).throttleLast(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(this.n, this.o));
        }
        if (!this.h) {
            this.h = true;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy0);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
        if (AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getAccountService().isOverSeaUser() && ((Boolean) HideExifLocationInfo.LIZ.getValue()).booleanValue()) {
            _$_findCachedViewById(R.id.l_w).setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32ce, viewGroup, false);
    }
}
