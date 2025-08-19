package com.bytedance.android.live.broadcast.widget;

import X.C07NN;
import X.C1441520nVT;
import X.C1463540o4z;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewPaidLiveRecallWidget extends AbsPreviewWidget {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5691t;
    public boolean r;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 305));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 304));
    public final Lazy s = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d389f;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.r = false;
    }

    public final StartLiveViewModel Bh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.s, this, f5691t[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewPaidLiveRecallWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f5691t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewPaidLiveRecallWidget[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Jg().bl1(new ALambdaS914S0100000_30(this, 438));
    }

    public final String Ah() {
        C1463540o4z c1463540o4z;
        Integer numValueOf;
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && (c1463540o4z = value.u1) != null && (numValueOf = Integer.valueOf(c1463540o4z.g)) != null) {
            if (numValueOf.intValue() == 1) {
                return "on_time";
            }
            if (numValueOf.intValue() == 2) {
                return "replay";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zh() {
        /*
            r7 = this;
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.Jg()
            X.04Zy r0 = r0.kl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r0 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo) r0
            r3 = 1
            r4 = 0
            if (r0 == 0) goto Lba
            int r0 = r0.f5570J
            if (r0 != 0) goto Lba
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.Jg()
            X.04Zy r0 = r0.kl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r0 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo) r0
            if (r0 == 0) goto Le7
            int r0 = r0.o
            if (r0 != 0) goto Le7
        L2a:
            r1 = 1
        L2b:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.Jg()
            X.04Zy r0 = r0.kl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r0 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo) r0
            if (r0 == 0) goto Lb8
            X.0o4z r0 = r0.u1
            if (r0 == 0) goto Lb8
            boolean r0 = r0.e
            if (r0 != r3) goto Lb8
            if (r1 == 0) goto Lb8
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r7.Bh()
            X.04Zt r0 = r0.Fl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto Lb8
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r7.Bh()
            X.04Zt r0 = r0.dm1()
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            boolean r0 = com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils.LIZLLL(r0)
            if (r0 == 0) goto Lb8
            r6 = 1
        L6e:
            boolean r0 = r7.r
            if (r0 != 0) goto Lb7
            com.bytedance.android.livesdk.log.ILiveLogger r5 = X.C2359291HGy.LIZLLL()
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "direct_shoot"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r4] = r0
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            X.17NH r0 = (X.C17NH) r0
            java.lang.String r1 = X.C0C7G.LIZ(r0)
            java.lang.String r0 = "live_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            java.lang.String r1 = r7.Ah()
            java.lang.String r0 = "type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "livesdk_paidlive_remind_toast_show"
            r5.sendLog(r0, r2, r1)
            r7.r = r3
        Lb7:
            return r6
        Lb8:
            r6 = 0
            goto L6e
        Lba:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.Jg()
            X.04Zy r0 = r0.kl1()
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r2 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo) r2
            if (r2 == 0) goto Le7
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r7.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r1
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$BlockDetail r0 = X.C1444630naU.LIZ(r2, r1)
            if (r0 == 0) goto L2a
            int r0 = r0.b
            if (r0 == 0) goto L2a
        Le7:
            r1 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewPaidLiveRecallWidget.zh():boolean");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (C1441520nVT.LIZJ().booleanValue()) {
            if (C1441520nVT.LIZ(liveMode)) {
                if (zh()) {
                    xh();
                    return;
                } else {
                    dc();
                    return;
                }
            }
            dc();
            return;
        }
        if (C07NN.LIZLLL(this.dataCenter).LIZJ().LJFF(liveMode)) {
            if (zh()) {
                xh();
                return;
            } else {
                dc();
                return;
            }
        }
        dc();
    }
}
