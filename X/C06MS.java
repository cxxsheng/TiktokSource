package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;

/* renamed from: X.06MS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06MS extends LiveTetris {
    public String o = "";
    public String p = "";
    public String q = "";
    public ViewGroup r;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJIIZ(X.C1699506eM r7) {
        /*
            r6 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.Map r2 = r6.getExtraInfo()
            java.lang.String r1 = ""
            if (r2 == 0) goto L17
            java.lang.String r0 = "container_id"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L18
        L17:
            r0 = r1
        L18:
            r6.o = r0
            if (r2 == 0) goto L2b
            java.lang.String r0 = "dsl_id"
            r2.get(r0)
            java.lang.String r0 = "dsl_url"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L2c
        L2b:
            r0 = r1
        L2c:
            r6.p = r0
            if (r2 == 0) goto L3b
            java.lang.String r0 = "dsl_target"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3b
            r1 = r0
        L3b:
            r6.q = r1
            kotlin.Lazy r0 = com.bytedance.android.livesdk.dsl.util.DSLLog.LIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "load dsl tetris in "
            r2.append(r0)
            java.lang.String r0 = r6.o
            r2.append(r0)
            r1 = 32
            r2.append(r1)
            java.lang.String r0 = r6.q
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r6.p
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.livesdk.dsl.util.DSLLog.LIZ(r0)
            java.lang.String r0 = r6.p
            int r0 = r0.length()
            if (r0 <= 0) goto Le3
            r0 = 1
        L72:
            r3 = 2131573481(0x7f0d3ae9, float:1.8772703E38)
            java.lang.String r5 = "null cannot be cast to non-null type android.view.ViewGroup"
            if (r0 == 0) goto La8
            X.06MR r2 = X.C06MR.LIZ
            com.bytedance.android.live.core.tetris.layer.LayerContext r1 = r6.LJJIJIIJI()
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r1 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r1
            java.lang.String r0 = r6.o
            com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy r0 = r2.LIZ(r1, r0, r6)
            r6.setDslComponentHelper(r0)
            com.bytedance.android.livesdk.room.api.ITetrisDSLComponent r0 = r6.getDslComponentHelper()
            if (r0 == 0) goto La3
            android.view.ViewGroup r0 = r0.createDSLRootView()
            if (r0 == 0) goto La3
        L96:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r6.r = r0
        L9d:
            android.view.ViewGroup r0 = r6.r
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)
            return r0
        La3:
            android.view.View r0 = r7.LIZJ(r3)
            goto L96
        La8:
            android.view.View r0 = r7.LIZJ(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r6.r = r0
            if (r0 == 0) goto L9d
            X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r6.LJJIJIIJI()
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r0
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r0.getDataCenter()
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r4, r3, r1, r0)
            if (r0 == 0) goto L9d
            X.06ep r0 = r0.eo1()
            if (r0 == 0) goto L9d
            java.lang.Object r2 = r0.getValue()
            X.06MW r2 = (X.C06MW) r2
            if (r2 == 0) goto L9d
            java.lang.String r1 = r6.q
            X.06MT r0 = new X.06MT
            r0.<init>(r6)
            r2.LIZ(r1, r0)
            goto L9d
        Le3:
            r0 = 0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06MS.LJJIIZ(X.06eM):android.view.View");
    }
}
