package com.bytedance.android.livesdk.chatroom.viewmodule.welfare.right;

import O.O;
import X.C077J;
import X.C1483920obr;
import X.C1483980obx;
import X.C1621630sBy;
import X.C18490075x;
import X.C18491075y;
import X.InterfaceC1477160oQx;
import X.InterfaceC1483950obu;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class WelfareProjectBottomRightCardWidget extends RoomRecyclableWidget implements InterfaceC1483950obu {
    public C1483920obr a;
    public IHybridComponent b;
    public FrameLayout c;
    public ImageView d;
    public Disposable e;
    public ManyAnimator.Controller f;
    public String g;
    public InterfaceC1477160oQx h;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4372;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Jg() {
        InterfaceC1477160oQx interfaceC1477160oQx;
        RxBus.LIZJ().LIZ(new C1483980obx(false, true, new int[2], 0));
        if (C077J.LIZ.getValue().booleanValue() && (interfaceC1477160oQx = this.h) != null) {
            interfaceC1477160oQx.LIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        if (SettingKeyUtils.LJ()) {
            IHybridComponent iHybridComponent = this.b;
            if (iHybridComponent != null) {
                iHybridComponent.release();
            }
            this.b = null;
        }
        C1483920obr c1483920obr = this.a;
        if (c1483920obr != null) {
            c1483920obr.detachView();
        }
        this.a = null;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }

    public final JSONObject Ig() throws JSONException {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return new JSONObject();
        }
        C18490075x c18490075xLIZ = C18490075x.LIZ(dataCenter);
        Intrinsics.checkNotNullExpressionValue(c18490075xLIZ, "get(...)");
        HashMap map = new HashMap();
        ILiveLogFilter iLiveLogFilterLIZIZ = c18490075xLIZ.LIZIZ(VSRoomLog.class);
        if (iLiveLogFilterLIZIZ != null) {
            iLiveLogFilterLIZIZ.filter(map);
        }
        ILiveLogFilter iLiveLogFilterLIZIZ2 = c18490075xLIZ.LIZIZ(C18491075y.class);
        if (iLiveLogFilterLIZIZ2 != null) {
            iLiveLogFilterLIZIZ2.filter(map);
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.rig3.wel2", "gsta23par", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.w("WelfareProjectCardWidget", O.C("put json with err; err=", e.getMessage()));
            }
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4_i_res_0x7f0aca97);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.iv_close);
        this.d = imageView;
        LiveAccessibilityHelper.LIZ(imageView, C1621630sBy.LJJIII(R.string.__res_0x7f118dad));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[PHI: r2
      0x006f: PHI (r2v3 com.bytedance.android.annie.api.card.IHybridComponent) = 
      (r2v2 com.bytedance.android.annie.api.card.IHybridComponent)
      (r2v9 com.bytedance.android.annie.api.card.IHybridComponent)
     binds: [B:14:0x004b, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0obr] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r10) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.welfare.right.WelfareProjectBottomRightCardWidget.onLoad(java.lang.Object[]):void");
    }
}
