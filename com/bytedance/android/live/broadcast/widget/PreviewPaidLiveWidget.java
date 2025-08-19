package com.bytedance.android.live.broadcast.widget;

import X.AnonymousClass0284;
import X.C07NN;
import X.C07P7;
import X.C0C7G;
import X.C1440340nTZ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1463540o4z;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C929640aBr;
import android.net.Uri;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "PAID_LIVE")
/* loaded from: classes25.dex */
public final class PreviewPaidLiveWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final String p;
    public final String q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public RoomCreateInfo f5692t;
    public boolean u;
    public boolean v;
    public final Lazy w;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d439f;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public final StartLiveViewModel Ch() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.s, this, x[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.r.getValue(), null);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("go_page", Bh()));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewPaidLiveWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        x = new KProperty[]{propertyReference1Impl};
    }

    public PreviewPaidLiveWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewPaidLiveWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.p = StringBuilderCache.release(sb);
        this.q = "paid_live_create_status";
        this.r = LazyKt__LazyJVMKt.lazy((PreviewPaidLiveWidget$mHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.broadcast.widget.PreviewPaidLiveWidget$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PreviewPaidLiveWidget$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.s = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
        this.v = true;
        this.w = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 59));
    }

    public final String Bh() {
        boolean z;
        C1463540o4z c1463540o4z;
        C1463540o4z c1463540o4z2;
        RoomCreateInfo roomCreateInfo = this.f5692t;
        boolean z2 = true;
        if (roomCreateInfo != null && (c1463540o4z2 = roomCreateInfo.u1) != null && c1463540o4z2.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        RoomCreateInfo roomCreateInfo2 = this.f5692t;
        if (roomCreateInfo2 == null || (c1463540o4z = roomCreateInfo2.u1) == null || !c1463540o4z.LIZ()) {
            z2 = false;
        }
        boolean zBooleanValue = Ch().Tl1().getValue().booleanValue();
        if (!z) {
            return "no_right";
        }
        if (zBooleanValue) {
            return "create";
        }
        if (z2) {
            return "manage";
        }
        return "sale";
    }

    public final void Dh() {
        Eh("paid_icon");
        if (C1441540nVV.LIZ().booleanValue()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Map<String, String> map = (Map) this.w.getValue();
            map.putAll(C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue()));
            map.put("go_page", Bh());
            iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_activity_icon_click", map, new Object[0]);
        }
        C929640aBr.LIZIZ.trace(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_ANCHOR_ENTRANCE_CLICK, new LinkedHashMap(), new LinkedHashMap(), "ANCHOR", "PAID_ANCHOR_ROOM");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Jg().bl1(new ALambdaS914S0100000_30(this, 442));
        wh(new ALambdaS914S0100000_30(this, 443));
        vh(new ALambdaS861S0100000_30(this, 306));
        DataContextExtensionKt.LIZ(Jg().dl1(), new ALambdaS914S0100000_30(this, 444));
        DataContextExtensionKt.LIZ(Ch().Fl1(), new ALambdaS914S0100000_30(this, 445));
        Ch().Vl1().LIZ(new ALambdaS914S0100000_30(this, 446));
    }

    public final void Eh(String str) {
        boolean z;
        String strLJ;
        C1463540o4z c1463540o4z;
        RoomCreateInfo roomCreateInfo = this.f5692t;
        if (roomCreateInfo == null) {
            ALogger.d(this.p, "null mCreateInfo, skip open panel");
            return;
        }
        if (!this.v) {
            return;
        }
        this.v = false;
        C1463540o4z c1463540o4z2 = roomCreateInfo.u1;
        boolean z2 = true;
        if (c1463540o4z2 != null && c1463540o4z2.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        RoomCreateInfo roomCreateInfo2 = this.f5692t;
        if (roomCreateInfo2 == null || (c1463540o4z = roomCreateInfo2.u1) == null || !c1463540o4z.LIZ()) {
            z2 = false;
        }
        boolean zBooleanValue = Ch().Tl1().getValue().booleanValue();
        if (z ? !(!zBooleanValue ? !z2 ? (strLJ = C1440340nTZ.LIZ.getValue().LJ()) != null : (strLJ = C1440340nTZ.LIZ.getValue().LIZIZ()) != null : (strLJ = C1440340nTZ.LIZ.getValue().LIZ()) != null) : (strLJ = C1440340nTZ.LIZ.getValue().LIZJ()) == null) {
            strLJ = "";
        }
        Uri uriAh = Ah(strLJ, "direct_shoot", str, Bh());
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(this.context, uriAh);
        }
        String str2 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openPaidLivePanel: newSchema=[");
        sb.append(uriAh);
        sb.append(']');
        ALogger.d(str2, StringBuilderCache.release(sb));
        this.u = false;
        ((Handler) this.r.getValue()).postDelayed(new Runnable() { // from class: X.0nTa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.v = true;
            }
        }, 2000L);
    }

    public final Uri Ah(String str, String str2, String str3, String str4) {
        Uri uriLIZ;
        String queryParameter;
        Uri uri = Uri.parse(str);
        if (uri != null && (queryParameter = uri.getQueryParameter("url")) != null && queryParameter.length() != 0) {
            uriLIZ = AnonymousClass0284.LIZ(uri, zh(queryParameter, str2, str3, str4));
        } else {
            uriLIZ = Uri.parse(zh(str, str2, str3, str4));
        }
        Intrinsics.checkNotNull(uriLIZ);
        return uriLIZ;
    }

    public final String zh(String str, String str2, String str3, String str4) {
        boolean z;
        boolean z2;
        String strLJJIIJ;
        List<Integer> list;
        int i;
        String str5;
        C1463540o4z c1463540o4z;
        C1463540o4z c1463540o4z2;
        C1463540o4z c1463540o4z3;
        C1463540o4z c1463540o4z4;
        C1463540o4z c1463540o4z5;
        RoomCreateInfo roomCreateInfo = this.f5692t;
        int i2 = 0;
        if (roomCreateInfo != null && (c1463540o4z5 = roomCreateInfo.u1) != null && c1463540o4z5.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        boolean zBooleanValue = Ch().Tl1().getValue().booleanValue();
        UrlBuilder urlBuilder = new UrlBuilder(str);
        if (!z) {
            urlBuilder.addParam("list_type", "live");
        }
        urlBuilder.addParam("enter_from_merge", str2);
        urlBuilder.addParam("manage_enter", str3);
        urlBuilder.addParam("go_page", str4);
        urlBuilder.addParam("live_type", C0C7G.LIZ(Jg().gl1().getValue()));
        RoomCreateInfo roomCreateInfo2 = this.f5692t;
        if (roomCreateInfo2 != null && (c1463540o4z4 = roomCreateInfo2.u1) != null) {
            z2 = c1463540o4z4.d;
        } else {
            z2 = false;
        }
        urlBuilder.addParam("has_sign", String.valueOf(z2));
        if (Ch().Fl1().getValue().intValue() == 1) {
            urlBuilder.addParam("break_context", C1621630sBy.LJJIII(R.string.__res_0x7f11b19d));
        } else {
            PreviewStatusInfo value = Jg().dl1().getValue();
            if (value.status() != 6 && value.status() != 0) {
                if (C1441540nVV.LIZIZ()) {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a4c7, "付费直播", value.currentStatusName());
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11922e, value.currentStatusName());
                }
                urlBuilder.addParam("break_toast", strLJJIIJ);
            }
        }
        urlBuilder.addParam("enter_method", "direct_shoot");
        C07P7 c07p7LIZJ = C07NN.LIZLLL(this.dataCenter).LIZJ();
        RoomCreateInfo roomCreateInfo3 = this.f5692t;
        String str6 = null;
        if (roomCreateInfo3 != null && (c1463540o4z3 = roomCreateInfo3.u1) != null) {
            list = c1463540o4z3.b;
        } else {
            list = null;
        }
        urlBuilder.addParam("paid_live_create_rights", c07p7LIZJ.LJIIZILJ(list));
        RoomCreateInfo roomCreateInfo4 = this.f5692t;
        if (roomCreateInfo4 != null && (c1463540o4z2 = roomCreateInfo4.u1) != null && c1463540o4z2.c) {
            i = 1;
        } else {
            i = 0;
        }
        urlBuilder.addParam("replay_right", i);
        List<String> listLIZIZ = Ch().fl1().getValue().LIZIZ();
        if (listLIZIZ != null) {
            str6 = listLIZIZ.get(0);
        }
        urlBuilder.addParam("paid_live_img", str6);
        String strLIZ = Ch().fl1().getValue().LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        urlBuilder.addParam("paid_live_img_uri", strLIZ);
        urlBuilder.addParam("paid_live_title", Ch().cm1().getValue());
        RoomCreateInfo roomCreateInfo5 = this.f5692t;
        if (roomCreateInfo5 != null && (c1463540o4z = roomCreateInfo5.u1) != null && c1463540o4z.d) {
            i2 = 1;
        }
        urlBuilder.addParam("is_show_agreement_page", i2 ^ 1);
        if (Ch().am1().getValue().longValue() != 0) {
            urlBuilder.addParam("ticket_id", Ch().am1().getValue().longValue());
        }
        urlBuilder.addParam("is_paid_live", Ch().Fl1().getValue().intValue());
        if (zBooleanValue) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        urlBuilder.addParam("first_create_paylive", str5);
        if (this.u) {
            urlBuilder.addParam("open_paid_live_panel", 1);
        }
        String strBuild = urlBuilder.build();
        strBuild.toString();
        return strBuild;
    }
}
