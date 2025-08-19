package com.bytedance.android.live.broadcast.widget;

import X.C1408110mda;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C2359291HGy;
import X.C279740Ar3;
import X.C302640Bmt;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.broadcast.api.BroadcastUserApi;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "TASK")
/* loaded from: classes52.dex */
public final class PreviewTaskWidget extends AbsPreviewWidget {

    /* renamed from: t, reason: collision with root package name */
    public HybridDialog f5697t;
    public final Lazy p = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS302S0000000_6.get$arr$(9));
    public final List<C302640Bmt> q = CollectionsKt__CollectionsKt.emptyList();
    public final List<C302640Bmt> r = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy s = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 61));
    public final Map<String, String> u = new LinkedHashMap();

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewTaskWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43aa;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.u);
        ((LinkedHashMap) this.u).clear();
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        wh(new ALambdaS890S0100000_6(this, 52));
        vh(new ALambdaS837S0100000_6(this, 60));
        getCompositeDisposable().add(((BroadcastUserApi) LiveBroadcastBaseClient.LIZ(BroadcastUserApi.class)).getUserTasks(MapsKt__MapsKt.mapOf(TuplesKt.to("appId", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId())), TuplesKt.to("liveId", ProfileManager.VERSION), TuplesKt.to("targetType", "3"), TuplesKt.to("triggerTask", ProfileManager.VERSION))).subscribe(new AConsumerS94S0100000_6(this, 21), RxErrorConsumer.INSTANCE));
    }

    public final void zh() {
        Activity activity;
        boolean z;
        boolean z2;
        Dialog dialog;
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        SharedPrefHelper sharedPrefHelper = (SharedPrefHelper) value;
        if (sharedPrefHelper.LIZIZ == null) {
            sharedPrefHelper.LIZIZ = sharedPrefHelper.LIZ.edit();
        }
        sharedPrefHelper.LIZIZ.clear();
        sharedPrefHelper.LIZ();
        for (C302640Bmt c302640Bmt : this.r) {
            Object value2 = this.p.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((SharedPrefHelper) value2).LJIIIZ(c302640Bmt.LIZIZ(), String.valueOf(c302640Bmt.LIZ()));
        }
        Object value3 = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((SharedPrefHelper) value3).LIZ();
        UrlBuilder urlBuilder = new UrlBuilder(C1408110mda.LIZ.getValue());
        urlBuilder.addParam("enter_from", "live_takepage");
        WeakReference<Activity> weakReference = ActivityUtil.LIZIZ;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if ((activity instanceof FragmentActivity) && activity != null) {
            HybridDialog hybridDialog = this.f5697t;
            if (hybridDialog != null && hybridDialog.getDialog() != null) {
                HybridDialog hybridDialog2 = this.f5697t;
                if (hybridDialog2 != null) {
                    dialog = hybridDialog2.getDialog();
                } else {
                    dialog = null;
                }
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    HybridDialog hybridDialog3 = this.f5697t;
                    if (hybridDialog3 != null) {
                        hybridDialog3.dismissAllowingStateLoss();
                    }
                    this.f5697t = null;
                }
            }
            String strBuild = urlBuilder.build();
            Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
            Uri uriBuild = AnnieHelper.createH5SchemeByUrl(strBuild).buildUpon().appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom").build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            this.f5697t = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(activity, uriBuild, null);
        }
        View view = (View) this.s.getValue();
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.q, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        Map<String, String> map = this.u;
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            z2 = c1441490nVQ.w;
        } else {
            z2 = false;
        }
        map.put("is_dot_show", String.valueOf(z2));
        this.u.put("task_id", strJoinToString$default);
        if (C1441540nVV.LIZ().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_mission_icon_");
            sb.append("click");
            String strRelease = StringBuilderCache.release(sb);
            Map<String, String> mapLJFF = C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue());
            mapLJFF.put("is_yellow_dot", C279740Ar3.LIZIZ(z));
            mapLJFF.put("task_id", strJoinToString$default);
            C2359291HGy.LIZLLL().sendLogAsync(strRelease, mapLJFF, new Object[0]);
        }
        View view2 = (View) this.s.getValue();
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
    }
}
