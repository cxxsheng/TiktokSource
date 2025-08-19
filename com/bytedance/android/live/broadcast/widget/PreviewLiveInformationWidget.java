package com.bytedance.android.live.broadcast.widget;

import X.C13472058x;
import X.C1430690nE0;
import X.C1442100nWP;
import X.C1444670naY;
import X.C2359291HGy;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "LIVE_INFO")
/* loaded from: classes25.dex */
public final class PreviewLiveInformationWidget extends AbsPreviewWidget {
    public LiveInformationDialog p;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLiveInformationWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d388c;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        LiveInformationDialog liveInformationDialog = this.p;
        if (liveInformationDialog != null && liveInformationDialog.isShowing()) {
            liveInformationDialog.dismissAllowingStateLoss();
        }
        this.p = null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        wh(new ALambdaS914S0100000_30(this, 412));
        vh(new ALambdaS861S0100000_30(this, 298));
        getCompositeDisposable().add(RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 413), 195)));
    }

    public final void zh() {
        LiveInformationDialog liveInformationDialog = this.p;
        if (liveInformationDialog != null && liveInformationDialog.isShowing()) {
            liveInformationDialog.dismissAllowingStateLoss();
        }
        LiveInformationDialog liveInformationDialog2 = this.p;
        if (liveInformationDialog2 == null || liveInformationDialog2.getContext() == null) {
            this.p = null;
            C1442100nWP c1442100nWP = LiveInformationDialog.Companion;
            PreviewWidgetContext previewWidgetContextJg = Jg();
            c1442100nWP.getClass();
            LiveInformationDialog liveInformationDialog3 = new LiveInformationDialog();
            liveInformationDialog3.dataContext = previewWidgetContextJg;
            this.p = liveInformationDialog3;
        }
        Context context = this.context;
        if (context instanceof FragmentActivity) {
            C13472058x c13472058x = LiveDialogFragment.Companion;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            LiveInformationDialog liveInformationDialog4 = this.p;
            c13472058x.getClass();
            C13472058x.LIZ((FragmentActivity) context, liveInformationDialog4);
        }
        HashMap map = new HashMap();
        try {
            IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            map.put("live_type", C1444670naY.LJFF(Jg().gl1().getValue()));
            map.put("anchor_id", currentUser.getSecUid());
            map.put("event_page", "live_take_page");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.pre105", "senllivinf17cl", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_takepage_live_info_click", map, new Object[0]);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        LiveInformationDialog liveInformationDialog = this.p;
        if (liveInformationDialog != null) {
            liveInformationDialog.onActivityResult(i, i2, intent);
        }
    }
}
