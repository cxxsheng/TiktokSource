package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.C1615680s2N;
import X.C311440C2p;
import Y.ACListenerS19S0200000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvGroupCreateDialogFragment extends KtvBaseBottomDialogFragment {
    public static final C311440C2p Companion = new Object() { // from class: X.0C2p
    };
    public ImageView bgImage;
    public TextView mAccessBtn;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/view/KtvGroupCreateDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KtvGroupCreateDialogFragment";
    }

    @JvmStatic
    public static final KtvGroupCreateDialogFragment newInstance() {
        Companion.getClass();
        return new KtvGroupCreateDialogFragment();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bf2);
        initTitleText("歌友群");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvBaseBottomDialogFragment
    public View initBodyView(LayoutInflater inflater, ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        container.setBackgroundResource(R.drawable.__res_0x7f086dd3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d93, container, false);
        this.bgImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n0a);
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        c1615680s2NLJIIJJI.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ktv_group_description_pic.png");
        c1615680s2NLJIIJJI.LJFF(this.bgImage);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nz__res_0x7f0a5d97);
        this.mAccessBtn = textView;
        if (textView != null) {
            textView.setText("创建歌友群");
            KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_create_icon_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page", "interact_function")));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(textView, this, 46));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
