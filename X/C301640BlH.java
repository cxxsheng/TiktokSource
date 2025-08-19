package X;

import Y.ACListenerS242S0200000_6;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301640BlH extends AbsPreviewWidget implements InterfaceC301630BlG {
    public LiveDialog q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1421t;
    public final String p = "PermissionDialogWidget";
    public boolean r = true;
    public final Lazy s = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 53));

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJ() {
        StartLiveScene startLiveScene;
        if (!C1441520nVT.LIZJ().booleanValue()) {
            if (this.r) {
                this.r = false;
                return;
            }
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            LiveMode liveModeLIZLLL = null;
            if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null) {
                liveModeLIZLLL = startLiveScene.LIZLLL();
            }
            UF0(this.context, liveModeLIZLLL, false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C280670AsY c280670AsYLIZIZ;
        Context context;
        super.onCreate();
        if (!C1441520nVT.LIZJ().booleanValue()) {
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null) {
                context = interfaceC1445080nbD.getContext();
            } else {
                context = null;
            }
            this.q = zh(C301650BlI.LIZ(context));
        }
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 != null && (c280670AsYLIZIZ = interfaceC1445080nbD2.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC301630BlG.class, this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        if (C1441520nVT.LIZJ().booleanValue()) {
            LiveDialog liveDialog = (LiveDialog) this.s.getValue();
            if (liveDialog != null) {
                TokenCert tokenCert = C301660BlJ.LIZ;
                if (liveDialog.isShowing()) {
                    liveDialog.dismiss();
                }
            }
        } else {
            LiveDialog liveDialog2 = this.q;
            if (liveDialog2 != null) {
                TokenCert tokenCert2 = C301660BlJ.LIZ;
                if (liveDialog2.isShowing()) {
                    liveDialog2.dismiss();
                }
            }
        }
        this.f1421t = false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        InterfaceC1444510naI interfaceC1444510naI;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (interfaceC1444510naI = (InterfaceC1444510naI) interfaceC1445080nbD.getAbility(InterfaceC1444510naI.class)) != null && interfaceC1444510naI.Kx() != null) {
            UF0(this.context, liveMode, false);
        }
    }

    public final LiveDialog zh(Activity activity) {
        if (activity == null) {
            return null;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(activity, 10);
        builder.LJI(R.string.__res_0x7f11ab71);
        builder.LJFF(R.string.__res_0x7f11ab70);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LIZIZ(0, R.string.__res_0x7f11ab79, new ACListenerS242S0200000_6(activity, this, 3));
        builder.LIZLLL(0, true);
        builder.LIZIZ(1, R.string.__res_0x7f11ab78, new ACListenerS242S0200000_6(activity, this, 4));
        LiveDialog liveDialogLIZ = builder.LIZ();
        Intrinsics.checkNotNull(liveDialogLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.LiveDialog");
        return liveDialogLIZ;
    }

    @Override // X.InterfaceC301630BlG
    public final void UF0(Context context, LiveMode liveMode, boolean z) {
        this.f1421t = z;
        if (C1441520nVT.LIZJ().booleanValue()) {
            LiveDialog liveDialog = (LiveDialog) this.s.getValue();
            if (liveDialog != null) {
                C301660BlJ.LJFF(liveDialog, context, liveMode);
                return;
            }
            return;
        }
        LiveDialog liveDialog2 = this.q;
        if (liveDialog2 == null) {
            return;
        }
        C301660BlJ.LJFF(liveDialog2, context, liveMode);
    }
}
