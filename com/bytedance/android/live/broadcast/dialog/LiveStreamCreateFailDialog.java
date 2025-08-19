package com.bytedance.android.live.broadcast.dialog;

import X.C1454840nqx;
import X.C1479980oVV;
import X.C442650HHg;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes25.dex */
public final class LiveStreamCreateFailDialog extends DialogFragment {
    public static final C1454840nqx Companion = new Object() { // from class: X.0nqx
    };
    public Error liveCoreError;
    public Context mContext;
    public View mRootView;
    public String sourceString = "";
    public final Lazy commonSolution$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 137));
    public final Lazy commonLog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 136));
    public final Lazy btnClose$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 135));
    public final IHostContext mHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);

    private final Button getBtnClose() {
        return (Button) this.btnClose$delegate.getValue();
    }

    private final TextView getCommonLog() {
        return (TextView) this.commonLog$delegate.getValue();
    }

    private final TextView getCommonSolution() {
        return (TextView) this.commonSolution$delegate.getValue();
    }

    private final String getLogStr() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("entry: ");
        sb2.append(this.sourceString);
        sb.append(StringBuilderCache.release(sb2));
        StringsKt.appendln(sb);
        sb.append("LiveCore: 19.3.0.6");
        StringsKt.appendln(sb);
        if (C442650HHg.LIZIZ()) {
            sb.append("virtualEnv:true");
            StringsKt.appendln(sb);
            getLogStr$getSoErrorStr(sb, this);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Host: ");
        IHostContext iHostContext = this.mHostContext;
        Intrinsics.checkNotNull(iHostContext);
        sb3.append(iHostContext.appName());
        sb.append(StringBuilderCache.release(sb3));
        StringsKt.appendln(sb);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("HostVersion: ");
        IHostContext iHostContext2 = this.mHostContext;
        Intrinsics.checkNotNull(iHostContext2);
        sb4.append(iHostContext2.getVersionCode());
        sb.append(StringBuilderCache.release(sb4));
        StringsKt.appendln(sb);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Boe: ");
        IHostContext iHostContext3 = this.mHostContext;
        Intrinsics.checkNotNull(iHostContext3);
        sb5.append(iHostContext3.isBoe());
        sb.append(StringBuilderCache.release(sb5));
        StringsKt.appendln(sb);
        getLogStr$getSoErrorStr(sb, this);
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            window.getAttributes().gravity = 17;
            window.setLayout(UtilityKotlinExtentionsKt.LJIIJ(400), -2);
            window.getAttributes().softInputMode = 48;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView commonSolution = getCommonSolution();
        if (commonSolution != null) {
            commonSolution.setText("1.本问题一般由java与so版本不对齐导致 请根据日历检查宿主版本以及liveresource和liveplugin版本\n2.如果存在内置插件包覆盖安装的情况 请先卸载重装后再试\n3.如果是虚拟环境,请尝试clean build后卸载重装\n4.如果是Ratel出包 请确认打开liveso_flag 多宿主构建需要单独重新打\n5.其他情况和问题请复制错误信息拉直播中台oncall");
        }
        TextView commonLog = getCommonLog();
        if (commonLog != null) {
            commonLog.setText(getLogStr());
        }
        Button btnClose = getBtnClose();
        if (btnClose != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnClose, new ACListenerS40S0100000_2(this, 205));
        }
    }

    public static final void getLogStr$getSoErrorStr(StringBuilder sb, LiveStreamCreateFailDialog liveStreamCreateFailDialog) {
        String string;
        Map<String, Pair<Boolean, String>> map = C1479980oVV.LJ;
        sb.append("----------------");
        StringsKt.appendln(sb);
        sb.append("So load Status:");
        StringsKt.appendln(sb);
        Intrinsics.checkNotNull(map);
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('{');
            sb2.append((String) entry.getKey());
            sb2.append("} : status[");
            sb2.append(((Pair) entry.getValue()).first);
            sb2.append(']');
            sb.append(StringBuilderCache.release(sb2));
            if (!((Boolean) ((Pair) entry.getValue()).first).booleanValue()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("errmsg: [");
                sb3.append((String) ((Pair) entry.getValue()).second);
                sb3.append("]\n");
                sb.append(StringBuilderCache.release(sb3));
            } else {
                sb.append("\n");
            }
        }
        sb.append("------------------");
        StringsKt.appendln(sb);
        Error error = liveStreamCreateFailDialog.liveCoreError;
        if (error != null) {
            string = error.toString();
        } else {
            string = null;
        }
        sb.append(string);
        StringsKt.appendln(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a15, viewGroup, false);
        setCancelable(false);
        return this.mRootView;
    }
}
