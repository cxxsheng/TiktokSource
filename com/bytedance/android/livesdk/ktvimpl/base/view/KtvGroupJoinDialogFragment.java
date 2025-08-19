package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.C0B5L;
import X.C0XNL;
import X.C1615680s2N;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C650040PUx;
import X.InterfaceC1702406ep;
import Y.AObjectS142S0100000_2;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvGroupJoinDialogFragment extends KtvBaseBottomDialogFragment {
    public final View.OnClickListener accessOnClicklistener = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.ktvimpl.base.view.KtvGroupJoinDialogFragment$accessOnClicklistener$1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, KtvGroupJoinDialogFragment$accessOnClicklistener$1.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(KtvGroupJoinDialogFragment$accessOnClicklistener$1 ktvGroupJoinDialogFragment$accessOnClicklistener$1, View view) {
            InterfaceC1702406ep<KtvGroupViewModel> interfaceC1702406epZk1;
            KtvGroupViewModel value;
            ktvGroupJoinDialogFragment$accessOnClicklistener$1.getClass();
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            String simpleName = null;
            if (c650040PUxLIZ != null && (interfaceC1702406epZk1 = c650040PUxLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                value.cl1(KtvGroupJoinDialogFragment.source_type, KtvGroupJoinDialogFragment.enter_type, new ALambdaS890S0100000_6(ktvGroupJoinDialogFragment$accessOnClicklistener$1.a, 586));
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(ktvGroupJoinDialogFragment$accessOnClicklistener$1.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.v.KtvGroupJoinDialogFragment$accessOnClicklistener$1", "com_bytedance_android_livesdk_ktvimpl_base_view_KtvGroupJoinDialogFragment$accessOnClicklistener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };
    public ImageView bgImage;
    public GroupInfo groupInfo;
    public TextView mAccessBtn;
    public static final C0B5L Companion = new Object() { // from class: X.0B5L
    };
    public static int source_type = 23;
    public static int enter_type = 1;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/view/KtvGroupJoinDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KtvGroupJoinDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bf2);
        initTitleText("歌友群");
    }

    @JvmStatic
    public static final KtvGroupJoinDialogFragment newInstance(int i, int i2) {
        Companion.getClass();
        source_type = i;
        enter_type = i2;
        return new KtvGroupJoinDialogFragment();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment
    public View initBodyView(LayoutInflater inflater, ViewGroup container) throws Throwable {
        KtvGroupViewModel value;
        InterfaceC1702406ep<KtvGroupViewModel> interfaceC1702406epZk1;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1702406epZk1 = c650040PUxLIZ.Zk1()) != null) {
            value = interfaceC1702406epZk1.getValue();
        } else {
            value = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d95, container, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n0b).setVisibility(0);
        this.bgImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n0a);
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        c1615680s2NLJIIJJI.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ktv_group_description_pic.png");
        c1615680s2NLJIIJJI.LJFF(this.bgImage);
        if (value != null) {
            NextLiveData<SpannableString> nextLiveData = value.f;
            if (nextLiveData != null) {
                nextLiveData.observe(this, new AObjectS142S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 49), true);
            }
            value.Yk1();
            value.al1(new ALambdaS479S0200000_6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 64), true);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void checkBtnState(TextView textView, int i) {
        String string;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        long population;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkBtnState:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(TextView.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (i == GroupInfo.UserInGroupStatus.Clear.getValue()) {
            textView.setEnabled(true);
            TextView textView2 = this.mAccessBtn;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this.accessOnClicklistener);
            }
            View bodyView = getBodyView();
            if (bodyView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bodyView, R.id.n0e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
            }
            View bodyView2 = getBodyView();
            if (bodyView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bodyView2, R.id.nz__res_0x7f0a5d99)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("user_type", KtvLoggerHelper.LJJIJIIJIL());
            GroupInfo groupInfo = this.groupInfo;
            if (groupInfo != null) {
                population = groupInfo.getPopulation();
            } else {
                population = 0;
            }
            pairArr[1] = TuplesKt.to("member_cnt", String.valueOf(population));
            KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_join_icon_show", MapsKt__MapsKt.mapOf(pairArr));
            string = textView.getContext().getString(R.string.__res_0x7f119e42);
        } else if (i == GroupInfo.UserInGroupStatus.Applied.getValue()) {
            textView.setEnabled(false);
            View bodyView3 = getBodyView();
            if (bodyView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bodyView3, R.id.n0e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View bodyView4 = getBodyView();
            if (bodyView4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bodyView4, R.id.nz__res_0x7f0a5d99)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            string = "已申请";
        } else if (i == GroupInfo.UserInGroupStatus.Engaged.getValue()) {
            textView.setEnabled(false);
            View bodyView5 = getBodyView();
            if (bodyView5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bodyView5, R.id.n0e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View bodyView6 = getBodyView();
            if (bodyView6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bodyView6, R.id.nz__res_0x7f0a5d99)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            string = "已加入";
        } else {
            string = textView.getContext().getString(R.string.__res_0x7f119e42);
        }
        textView.setText(string);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            viewOnCreateView.setBackgroundResource(R.drawable.__res_0x7f086dd3);
            return viewOnCreateView;
        }
        return null;
    }
}
