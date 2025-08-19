package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS19S0300000_18;
import Y.ACListenerS531S0100000_2;
import Y.ACListenerS55S0100000_18;
import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.videosync.ui.MaxHeightLinearLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0TEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747760TEt {
    public final Context LIZ;
    public final C287540B8r LIZIZ;
    public final PublishData LIZJ;
    public View LIZLLL;

    public final View LIZ() {
        View view = this.LIZLLL;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        return null;
    }

    public C747760TEt(FragmentActivity context, C287540B8r videoSyncPanelData, PublishData publishData) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoSyncPanelData, "videoSyncPanelData");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        this.LIZ = context;
        this.LIZIZ = videoSyncPanelData;
        this.LIZJ = publishData;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0bbc, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZLLL = viewInflate;
        View viewLIZ = LIZ();
        Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.videosync.ui.MaxHeightLinearLayout");
        ((MaxHeightLinearLayout) viewLIZ).setMaxHeight((int) ((UIUtils.getScreenHeight(context) * 0.9d) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.tv_desc);
        String string = videoSyncPanelData.LIZJ;
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!Boolean.valueOf(z).booleanValue()) {
            string = textView.getContext().getString(R.string.__res_0x7f118cb9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.oy0);
        recyclerView.setAdapter(new C747780TEv(videoSyncPanelData.LIZIZ, publishData));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.lm5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0200000_6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 123));
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.vyv);
        dmtSettingSwitch.setChecked(videoSyncPanelData.LIZ);
        dmtSettingSwitch.u = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtSettingSwitch, new ACListenerS55S0100000_18(dmtSettingSwitch, 29));
        Intrinsics.checkNotNull(dmtSettingSwitch);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtSettingSwitch, new ACListenerS19S0300000_18(dmtSettingSwitch, this, dmtSettingSwitch, 4));
    }

    public static void LIZIZ(C747760TEt c747760TEt, String str, String str2, String str3, Function0 function0, int i) {
        if ((i & 4) != 0) {
            str3 = "center";
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        final View viewInflate = LayoutInflater.from(c747760TEt.LIZ).inflate(R.layout.__res_0x7f0d0bbd, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title)).setText(str);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc);
        textView.setText(str2);
        if (Intrinsics.areEqual(str3, "left")) {
            textView.setGravity(8388611);
        } else {
            textView.setGravity(17);
        }
        Context context = c747760TEt.LIZ;
        C1DRD c1drd = new C1DRD();
        c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.0T9e
            @Override // X.InterfaceC2260331DSi
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.InterfaceC2260331DSi
            public final void LIZIZ(Context context2, FrameLayout parentView) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                parentView.addView(viewInflate);
            }
        });
        c1drd.LIZIZ(c747760TEt.LIZ.getString(R.string.__res_0x7f118cbe), new ACListenerS531S0100000_2(function0, 38));
        CreativeStyleDialogFactory.LIZ(context, 1819, c1drd).show();
    }
}
