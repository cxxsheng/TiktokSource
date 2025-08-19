package X;

import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS837S0100000_6;

/* renamed from: X.0nfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447910nfm extends AbsPreviewWidget {
    public final String p = "PreviewScreenRecordCastPluginWidget";
    public Boolean q = Boolean.FALSE;
    public InterfaceC1447930nfo r;
    public final Lazy s;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
    }

    public C1447910nfm() {
        BroadcastService.Companion.getClass();
        this.r = ((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LJIILLIIL.get();
        this.s = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 52));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        LiveMode liveModeLIZLLL;
        StartLiveScene startLiveScene;
        super.onResume();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null) {
            liveModeLIZLLL = startLiveScene.LIZLLL();
        } else {
            liveModeLIZLLL = null;
        }
        if (liveModeLIZLLL == LiveMode.SCREEN_RECORD) {
            if (C301360Bkp.LIZ.getValue().booleanValue()) {
                if (LiveFlavorUtils.isDouyin) {
                    this.q = Boolean.FALSE;
                }
            } else {
                if (!LiveFlavorUtils.isDouyinOnly) {
                    return;
                }
                this.q = Boolean.FALSE;
                InterfaceC1447930nfo interfaceC1447930nfo = this.r;
                if (interfaceC1447930nfo == null) {
                    return;
                }
                interfaceC1447930nfo.tryInitCastService(null, (C301620BlF) this.s.getValue());
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode == LiveMode.SCREEN_RECORD) {
            if (C301360Bkp.LIZ.getValue().booleanValue()) {
                if (LiveFlavorUtils.isDouyin) {
                    this.q = Boolean.TRUE;
                    InterfaceC1447930nfo interfaceC1447930nfo = this.r;
                    if (interfaceC1447930nfo != null) {
                        interfaceC1447930nfo.LIZIZ((C301620BlF) this.s.getValue());
                    }
                    InterfaceC1447930nfo interfaceC1447930nfo2 = this.r;
                    if (interfaceC1447930nfo2 != null) {
                        interfaceC1447930nfo2.tryInitBrowseCastService((C301620BlF) this.s.getValue());
                    }
                    InterfaceC1447930nfo interfaceC1447930nfo3 = this.r;
                    if (interfaceC1447930nfo3 != null) {
                        interfaceC1447930nfo3.tryInitWiredCastService(null, (C301620BlF) this.s.getValue());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!LiveFlavorUtils.isDouyinOnly) {
                return;
            }
            this.q = Boolean.TRUE;
            InterfaceC1447930nfo interfaceC1447930nfo4 = this.r;
            if (interfaceC1447930nfo4 == null) {
                return;
            }
            interfaceC1447930nfo4.tryInitCastService(null, (C301620BlF) this.s.getValue());
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1447930nfo interfaceC1447930nfo;
        InterfaceC1447930nfo interfaceC1447930nfo2;
        super.onActivityResult(i, i2, intent);
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (interfaceC1447930nfo2 = this.r) != null) {
                interfaceC1447930nfo2.onActivityResult(i, i2, intent, "wired");
                return;
            }
            return;
        }
        if (!LiveFlavorUtils.isDouyinOnly || (interfaceC1447930nfo = this.r) == null) {
            return;
        }
        interfaceC1447930nfo.onActivityResult(i, i2, intent, "old");
    }
}
