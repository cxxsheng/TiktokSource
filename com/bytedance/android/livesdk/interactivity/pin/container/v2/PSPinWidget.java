package com.bytedance.android.livesdk.interactivity.pin.container.v2;

import X.C068O;
import X.C1595320rVX;
import X.C1595340rVZ;
import X.C1595410rVg;
import X.InterfaceC1595260rVR;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595400rVf;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PSPinWidget extends C068O implements InterfaceC1595260rVR, Observer<KVData> {
    public final InterfaceC1595270rVS b;
    public C1595320rVX c;
    public C1595340rVZ d;
    public String e;
    public Boolean f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e43;
    }

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        AbsPSHighlightComp absPSHighlightComp;
        this.b.LIZJ(this);
        super.onDestroy();
        C1595320rVX c1595320rVX = this.c;
        if (c1595320rVX != null && (absPSHighlightComp = c1595320rVX.LIZJ) != null) {
            absPSHighlightComp.LIZIZ();
        }
        this.c = null;
        C1595340rVZ c1595340rVZ = this.d;
        if (c1595340rVZ != null) {
            c1595340rVZ.LIZ(CollectionsKt__CollectionsKt.emptyList());
        }
        C1595340rVZ c1595340rVZ2 = this.d;
        if (c1595340rVZ2 != null) {
            ((LinkedHashMap) c1595340rVZ2.LIZIZ).clear();
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void Ig() {
        HighlightItem highlightItem;
        PinType pinTypeLJIILIIL;
        C1595320rVX c1595320rVX = this.c;
        if (c1595320rVX != null && (highlightItem = c1595320rVX.LIZ) != null) {
            String strLIZ = this.b.LIZ(highlightItem);
            boolean zLJFF = this.b.LJFF(highlightItem);
            if (!Intrinsics.areEqual(strLIZ, this.e) || !Intrinsics.areEqual(Boolean.valueOf(zLJFF), this.f)) {
                InterfaceC1595400rVf interfaceC1595400rVfLJI = this.b.LJI(highlightItem);
                if (interfaceC1595400rVfLJI != null) {
                    pinTypeLJIILIIL = interfaceC1595400rVfLJI.LJIILIIL();
                } else {
                    pinTypeLJIILIIL = null;
                }
                PinContainerAppLogger pinContainerAppLogger = PinContainerAppLogger.LIZ;
                List<InterfaceC1595350rVa> listLJIIIIZZ = this.b.LJIIIIZZ(pinTypeLJIILIIL);
                pinContainerAppLogger.getClass();
                PinContainerAppLogger.LJI(pinTypeLJIILIIL, "user", listLJIIIIZZ, highlightItem);
            }
            this.e = strLIZ;
            this.f = Boolean.valueOf(zLJFF);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.d = new C1595340rVZ(this.b);
        ((InterfaceC918970Zue) this.b.LJIIJ().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 812), 362));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", this);
        }
        this.b.LIZLLL(this);
    }

    public PSPinWidget(C1595410rVg pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.b = pinContainer;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[PHI: r3
      0x006d: PHI (r3v1 com.bytedance.android.livesdk.interactivity.api.pin.container.PinType) = 
      (r3v0 com.bytedance.android.livesdk.interactivity.api.pin.container.PinType)
      (r3v4 com.bytedance.android.livesdk.interactivity.api.pin.container.PinType)
     binds: [B:13:0x0033, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r12) {
        /*
            r11 = this;
            com.bytedance.ies.sdk.widgets.KVData r12 = (com.bytedance.ies.sdk.widgets.KVData) r12
            if (r12 == 0) goto L6c
            java.lang.String r2 = r12.getKey()
            int r1 = r2.hashCode()
            r0 = -1677062600(0xffffffff9c0a0e38, float:-4.5678747E-22)
            if (r1 != r0) goto L6c
            java.lang.String r0 = "cmd_anchor_broadcast_end"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6c
            X.0rVS r0 = r11.b
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.getDataCenter()
            r2 = 0
            r3 = 0
            boolean r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.isAnchor(r0, r2)
            if (r0 == 0) goto L61
            X.0rVX r0 = r11.c
            if (r0 == 0) goto L61
            com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem r10 = r0.LIZ
            X.0rVS r0 = r11.b
            X.0rVf r0 = r0.LJI(r10)
            if (r0 == 0) goto L6d
            com.bytedance.android.livesdk.interactivity.api.pin.container.PinType r3 = r0.LJIILIIL()
            X.0rVc r0 = r0.LJIIJJI(r10)
            if (r0 == 0) goto L6d
            long r4 = r0.getMessageId()
            java.lang.String r6 = r0.getCommentContent()
            if (r6 != 0) goto L4b
        L49:
            java.lang.String r6 = ""
        L4b:
            com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger r1 = com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger.LIZ
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r11.dataCenter
            boolean r7 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.isAnchor(r0, r2)
            java.lang.String r8 = "live_end"
            X.0rVS r0 = r11.b
            java.util.List r9 = r0.LJIIIIZZ(r3)
            r1.getClass()
            com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger.LJFF(r3, r4, r6, r7, r8, r9, r10)
        L61:
            X.0rVZ r1 = r11.d
            if (r1 == 0) goto L6c
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.LIZ(r0)
        L6c:
            return
        L6d:
            r4 = 0
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.pin.container.v2.PSPinWidget.onChanged(java.lang.Object):void");
    }
}
