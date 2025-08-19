package X;

import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05gA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1455905gA implements InterfaceC21570519Nc {
    public final Context LIZ;
    public InterfaceC1455705g8 LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public DuxTextView LJ;
    public final int LJFF;

    @Override // X.InterfaceC21570519Nc
    public final void onCanceled() {
        DuxToast.showText(this.LIZ, "已取消下载");
        onRemove();
    }

    @Override // X.InterfaceC21570519Nc
    public final void onRemove() {
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            this.LIZJ = null;
        }
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZIZ(C19NY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = listener;
    }

    public C1455905gA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJFF = C1501905na.LIZ(63.0f);
    }

    public static void LJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("app", "xigua");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.download.LandscapeDownloadProgressView", "com.ss.android.ugc.aweme.longervideo.landscape.download.LandscapeDownloadProgressView", "mobProgressEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC21570519Nc
    public final void setVisibility(boolean z) {
        View view = this.LIZJ;
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            DuxToast.showText(this.LIZ, "正在下载中");
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZ(Integer num) {
        if (num == null) {
            return;
        }
        DuxTextView duxTextView = this.LJ;
        if (duxTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(num);
            sb.append('%');
            duxTextView.setText(StringBuilderCache.release(sb));
        }
        AhaUtil.Companion companion = AhaUtil.Companion;
        companion.getClass();
        View view = this.LIZLLL;
        int iIntValue = (this.LJFF * num.intValue()) / 100;
        companion.getClass();
        UIUtils.updateLayout(view, iIntValue, -3);
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZLLL(Integer num) {
        DuxTextView duxTextView = this.LJ;
        if (duxTextView != null) {
            duxTextView.setText("继续");
        }
        if (num == null) {
            return;
        }
        AhaUtil.Companion.getClass();
        UIUtils.updateLayout(this.LIZLLL, (this.LJFF * num.intValue()) / 100, -3);
        LJ("download_pause_click");
    }

    @Override // X.InterfaceC21570519Nc
    public final void LIZJ(Integer num) throws Throwable {
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            this.LIZJ = null;
        }
        Intrinsics.checkNotNull(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2309, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setElevation(C1501905na.LIZJ(8.0f));
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.n9f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3073));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3074));
        }
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id._39x_res_0x7f0ac404);
        this.LJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id._165_res_0x7f0ab6f4);
        LJ("download_bar_show");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
