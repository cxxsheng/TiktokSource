package X;

import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LoginAndContactGuideSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VX2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VX2 extends AmeBaseFragment {
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mobile/NewContactGuideFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewContactGuideFragment";
    }

    public final void mob(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("action_type", str);
        eventMapBuilder.appendParam("trigger_scene", "login_notify_popup");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_login", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mobile.NewContactGuideFragment", "com.ss.android.ugc.aweme.mobile.NewContactGuideFragment", "mob", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k19);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ra_res_0x7f0aae1e);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ov_res_0x7f0aadbb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dhe);
        String str = C241200pj.LIZ;
        if (TextUtils.isEmpty(str)) {
            str = "https://p3.douyinpic.com/obj/aweme-client-static-resource/20221122-154529.png";
        }
        if (str.length() > 0 && remoteImageView != null) {
            FrescoHelper.bindImage(remoteImageView, str);
        }
        if (textView != null) {
            String contactGuideTitle = LoginAndContactGuideSettings.LIZ().getContactGuideTitle();
            if (contactGuideTitle == null) {
                contactGuideTitle = "发现通讯录朋友";
            }
            textView.setText(contactGuideTitle);
        }
        if (textView2 != null) {
            String contactGuideDesc = LoginAndContactGuideSettings.LIZ().getContactGuideDesc();
            if (contactGuideDesc == null) {
                contactGuideDesc = "看看哪些通讯录朋友也在用抖音";
            }
            textView2.setText(contactGuideDesc);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS56S0100000_19(this, 64));
        }
        mob("show");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ab7, viewGroup, false);
    }
}
