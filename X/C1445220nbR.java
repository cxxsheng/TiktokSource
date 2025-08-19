package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;

/* renamed from: X.0nbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445220nbR extends AbsPreviewWidget {
    public final String p = "BCLogHelperWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1445270nbW.LIZIZ = "";
        C1445270nbW.LIZJ = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r5 = this;
            super.onCreate()
            java.lang.String r4 = ""
            X.C1445270nbW.LIZIZ = r4
            X.C1445270nbW.LIZJ = r4
            X.0nbD r1 = r5.f
            boolean r0 = r1 instanceof com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene
            r3 = 0
            if (r0 == 0) goto L1f
            com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene r1 = (com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene) r1
            if (r1 == 0) goto L1f
            X.0nas r0 = r1.LJ()
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L1f
            r4 = r0
        L1f:
            boolean r0 = X.C1440830nUM.LIZJ()
            java.lang.String r2 = "broadcast_enter_from"
            if (r0 == 0) goto L63
            X.0nbD r0 = r5.f
            if (r0 == 0) goto L61
            android.content.Context r1 = r0.getContext()
        L2f:
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L7e
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L7e
            android.os.Bundle r0 = r1.getArguments()
            if (r0 == 0) goto L7e
            java.lang.String r3 = r0.getString(r2)
        L41:
            if (r3 == 0) goto L7e
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            r2 = 1
            r0 = r0 ^ 1
            if (r0 != r2) goto L7e
        L4c:
            java.lang.String r1 = "<set-?>"
            if (r2 == 0) goto L5e
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L5e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            X.C1445270nbW.LIZIZ = r3
        L5b:
            X.C1445270nbW.LIZ = r4
            return
        L5e:
            X.C1445270nbW.LIZJ = r4
            goto L5b
        L61:
            r1 = r3
            goto L2f
        L63:
            X.0nbD r0 = r5.f
            if (r0 == 0) goto L7c
            android.content.Context r0 = r0.getContext()
        L6b:
            android.app.Activity r0 = X.C301650BlI.LIZ(r0)
            if (r0 == 0) goto L7e
            android.content.Intent r0 = r0.getIntent()
            if (r0 == 0) goto L7e
            java.lang.String r3 = r0.getStringExtra(r2)
            goto L41
        L7c:
            r0 = r3
            goto L6b
        L7e:
            r2 = 0
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1445220nbR.onCreate():void");
    }
}
