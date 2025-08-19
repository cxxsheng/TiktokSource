package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.official.feed.OfficialActivityDialog;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1638606Mz extends LiveRecyclableWidget implements C06N1 {
    public C06N0 a;
    public Activity b;
    public OfficialActivityDialog c;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a216";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        this.a.detachView();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (Activity) getContext();
        this.a = new C06N0();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        this.a.attachView(this);
    }

    @Override // X.C06N1
    public final void pI(C2488309iI c2488309iI) {
        if (c2488309iI == null || Lists.isEmpty(c2488309iI.h) || c2488309iI.h.size() <= 0 || this.b == null) {
            return;
        }
        OfficialActivityDialog officialActivityDialog = this.c;
        if (officialActivityDialog != null && officialActivityDialog.isShowing()) {
            return;
        }
        boolean z = true;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.b) != 1) {
            z = false;
        }
        this.c = OfficialActivityDialog.createRecommendUserDialog(z, c2488309iI, this.dataCenter);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_official_hide", Boolean.TRUE);
        }
        this.c.show(((FragmentActivity) this.b).getSupportFragmentManager(), "recommend_live");
    }

    @Override // X.C06N1
    public final void yb0(C09Z1 c09z1) {
        if (c09z1 == null || Lists.isEmpty(c09z1.a) || c09z1.a.size() <= 0 || this.b == null) {
            return;
        }
        OfficialActivityDialog officialActivityDialog = this.c;
        if (officialActivityDialog != null && officialActivityDialog.isShowing()) {
            return;
        }
        boolean z = true;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.b) != 1) {
            z = false;
        }
        this.c = OfficialActivityDialog.createRecommendDialog(z, c09z1.a, this.dataCenter);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_official_hide", Boolean.TRUE);
        }
        this.c.show(((FragmentActivity) this.b).getSupportFragmentManager(), "recommend_live");
    }
}
