package com.bytedance.android.livesdk.chatroom.viewmodule.welfare;

import O.O;
import X.C1483910obq;
import X.C1621630sBy;
import X.C18490075x;
import X.C18491075y;
import X.InterfaceC1483940obt;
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
public final class WelfareProjectCardWidget extends RoomRecyclableWidget implements InterfaceC1483940obt {
    public C1483910obq a;
    public IHybridComponent b;
    public FrameLayout c;
    public ImageView d;
    public Disposable e;
    public ManyAnimator.Controller f;
    public String g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4373;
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
        C1483910obq c1483910obq = this.a;
        if (c1483910obq != null) {
            c1483910obq.detachView();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.wel1", "gsta23par", "org/json/JSONException", ProfileManager.VERSION);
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f A[PHI: r2
      0x005f: PHI (r2v2 com.bytedance.android.annie.api.card.IHybridComponent) = 
      (r2v1 com.bytedance.android.annie.api.card.IHybridComponent)
      (r2v7 com.bytedance.android.annie.api.card.IHybridComponent)
     binds: [B:14:0x003b, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec  */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0obq] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r8) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.welfare.WelfareProjectCardWidget.onLoad(java.lang.Object[]):void");
    }
}
