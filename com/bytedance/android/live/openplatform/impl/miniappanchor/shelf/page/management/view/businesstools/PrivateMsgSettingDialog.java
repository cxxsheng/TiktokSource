package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools;

import X.C1469280oEF;
import X.C1472430oJK;
import X.InterfaceC1469380oEP;
import X.InterfaceC1473960oLn;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformBottomDialog;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformSwitchButton;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS142S0110000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PrivateMsgSettingDialog extends OpenPlatformBottomDialog {
    public static final C1472430oJK Companion = new C1472430oJK();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String appId;
    public InterfaceC1469380oEP miniAppAnchorService;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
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

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("param_app_id")) == null) {
            string = "";
        }
        this.appId = string;
        boolean z = false;
        ((RoundCornerImageView) _$_findCachedViewById(R.id.upu)).updateRadius(UtilityKotlinExtentionsKt.LJIIJ(20), 0, UtilityKotlinExtentionsKt.LJIIJ(20), 0);
        OfflineImageUtils.INSTANCE.loadOfflineImg((HSImageView) _$_findCachedViewById(R.id.upu), "/openplatform/ttlive_mini_app_private_msg_setting_banner.jpeg");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.upv), new ACListenerS40S0100000_2(this, 475));
        TextView textView = (TextView) _$_findCachedViewById(R.id.upw);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("param_setting_desc");
        } else {
            string2 = null;
        }
        textView.setText(string2);
        OpenPlatformSwitchButton openPlatformSwitchButton = (OpenPlatformSwitchButton) _$_findCachedViewById(R.id.upx);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("param_is_enable");
        }
        openPlatformSwitchButton.setChecked(z);
        ((OpenPlatformSwitchButton) _$_findCachedViewById(R.id.upx)).setOnCheckedChangeListener(new InterfaceC1473960oLn() { // from class: X.0oJL
            @Override // X.InterfaceC1473960oLn
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1473960oLn
            public final void LIZ(OpenPlatformSwitchButton view2, boolean z2, C1473950oLm callback) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(callback, "callback");
                OpenPlatformContext openPlatformContextLIZ = this.LIZ.getMiniAppAnchorService().LIZ();
                if (openPlatformContextLIZ != null) {
                    C1472920oK7 c1472920oK7 = (C1472920oK7) openPlatformContextLIZ.LIZIZ(C1472920oK7.class);
                    String str = this.LIZ.appId;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appId");
                        str = null;
                    }
                    c1472920oK7.LJII(str, new ALambdaS142S0110000_30(z2, callback, 6), new ALambdaS861S0100000_30((InterfaceC1472540oJV) callback, 609), z2);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a6e, viewGroup, false);
    }
}
