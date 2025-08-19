package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07PI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PI extends LiveWidget implements InterfaceC1912107Ue, Observer<KVData> {
    public final RoomSession a;
    public final String b;
    public AbsLivePlayerView c;
    public ViewGroup d;
    public InterfaceC1144304Sw<ILivePlayerWidget> e;
    public final LinkedHashMap<PaidSceneEnum, C07PL> f;
    public C07PL g;
    public PaidSceneEnum h;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C07PA Jg() {
        return C07NN.LIZ(this.a.LJIIL, null);
    }

    @Override // X.InterfaceC1912107Ue
    public final void n4() {
        ILivePlayerWidget iLivePlayerWidget;
        InterfaceC1144304Sw<ILivePlayerWidget> interfaceC1144304Sw = this.e;
        if (interfaceC1144304Sw != null && (iLivePlayerWidget = interfaceC1144304Sw.get()) != null) {
            iLivePlayerWidget.showChangeResolutionAnim();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        Kg("onStart");
        th();
    }

    public final void Lg() {
        int i;
        FrameLayout.LayoutParams layoutParams;
        View selfView;
        ViewGroup.LayoutParams layoutParams2 = null;
        VideoViewParams videoViewParams = (VideoViewParams) this.dataCenter.get("live_render_view_params", (String) null);
        if (videoViewParams != null) {
            AbsLivePlayerView absLivePlayerView = this.c;
            if (absLivePlayerView != null) {
                IRenderView renderView = absLivePlayerView.getRenderView();
                if (renderView != null && (selfView = renderView.getSelfView()) != null) {
                    layoutParams2 = selfView.getLayoutParams();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("playerView");
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                i = layoutParams.topMargin;
            } else {
                i = videoViewParams.c;
            }
            if (i < 0) {
                i = 0;
            }
            Ig(videoViewParams.a, videoViewParams.b, i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (Jg().getPaidSceneViewEntry().isInRoom()) {
            Jg().Lg(InterfaceC1912107Ue.class, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy register null, paidManageService:");
            sb.append(Jg());
            Kg(StringBuilderCache.release(sb));
        } else if (Jg().getPaidSceneViewEntry().isPreview()) {
            ALogger.e(this.b, "wtf!!! onDestroy register in preview,skip register null");
        } else if (Jg().isDefault()) {
            ALogger.e(this.b, "onDestroy register in default service ,skip register null");
        }
        this.g = null;
        this.h = null;
    }

    public final void th() {
        if (Jg().getPaidSceneViewEntry().isInRoom()) {
            Jg().Lg(InterfaceC1912107Ue.class, this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerAbility register instance:");
            sb.append(this);
            sb.append(", paidManageService:");
            sb.append(Jg());
            Kg(StringBuilderCache.release(sb));
        } else if (Jg().getPaidSceneViewEntry().isPreview()) {
            ALogger.e(this.b, "wtf!!! onStart register in preview,skip register");
        } else if (Jg().isDefault()) {
            ALogger.e(this.b, "onStart register in default service ,skip register");
        }
        this.dataCenter.observe("live_render_view_params", this);
    }

    public final void Kg(String str) {
        ALogger.i(this.b, str);
    }

    public C07PI(RoomSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePaidPlayerContainerWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.f = new LinkedHashMap<>();
    }

    @Override // X.InterfaceC1912107Ue
    public final boolean La(PaidSceneEnum paidScene) {
        C07PL c07pl;
        ViewParent parent;
        C07PL c07pl2;
        View view;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        if ((paidScene != PaidSceneEnum.ALL && this.h != paidScene) || (c07pl = this.g) == null) {
            return false;
        }
        View view2 = c07pl.getView();
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, this.d) || (c07pl2 = this.g) == null || (view = c07pl2.getView()) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1912107Ue
    public final IQuality h1(String sdkKey) {
        LiveCoreSDKData.Quality next;
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        AudienceVideoResolutionManager.LIZ.getClass();
        Iterator<LiveCoreSDKData.Quality> it = AudienceVideoResolutionManager.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.sdkKey, sdkKey)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC1912107Ue
    public final void c3(PaidSceneEnum paidScene) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        C07PL c07pl = this.f.get(paidScene);
        if (c07pl != null) {
            ViewParent parent = c07pl.getView().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c07pl.getView());
                c07pl.uM();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove paid floating layer [");
                sb.append(paidScene);
                sb.append(']');
                Kg(StringBuilderCache.release(sb));
            }
            if (Intrinsics.areEqual(this.g, c07pl)) {
                this.g = null;
                if (this.h == paidScene) {
                    this.h = null;
                }
                Kg("set currentLayerEndView null");
            }
            this.f.remove(paidScene);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        VideoViewParams videoViewParams;
        int i;
        FrameLayout.LayoutParams layoutParams;
        View selfView;
        KVData kVData = (KVData) obj;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1882223254 && key.equals("live_render_view_params") && (videoViewParams = (VideoViewParams) kVData.getData()) != null) {
            AbsLivePlayerView absLivePlayerView = this.c;
            if (absLivePlayerView != null) {
                IRenderView renderView = absLivePlayerView.getRenderView();
                if (renderView != null && (selfView = renderView.getSelfView()) != null) {
                    layoutParams2 = selfView.getLayoutParams();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("playerView");
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                i = layoutParams.topMargin;
            } else {
                i = videoViewParams.c;
            }
            if (i < 0) {
                i = 0;
            }
            Ig(videoViewParams.a, videoViewParams.b, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0099 A[PHI: r6
      0x0099: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:41:0x0096, B:20:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0078 A[EDGE_INSN: B:50:0x0078->B:34:0x0078 BREAK  A[LOOP:0: B:29:0x0062->B:51:?], SYNTHETIC] */
    @Override // X.InterfaceC1912107Ue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Q4(java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "targetResolutionName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.android.livesdk.chatroom.room.RoomSession r0 = r8.a
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r0.LJI
            r7 = 0
            if (r4 == 0) goto La1
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0 = 0
            r2 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r4, r0, r2)
            if (r0 == 0) goto L9f
            X.04Zt r0 = r0.getCameraId()
            if (r0 == 0) goto L9f
            java.lang.Object r1 = r0.getValue()
            java.lang.Long r1 = (java.lang.Long) r1
        L23:
            r0 = 0
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.buildFakeRoom(r4, r0, r1)
        L28:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZLLL()
            if (r0 == 0) goto L9d
            java.lang.String r4 = r0.name
        L30:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r9)
            if (r0 != 0) goto L94
            if (r1 == 0) goto L95
            boolean r0 = r1.isMultiPullDataValid()
            if (r0 != 0) goto L95
            java.lang.String r6 = r1.buildPullUrl(r9)
        L42:
            boolean r0 = r1.isMultiPullDataValid()
            if (r0 != 0) goto L99
            java.lang.String r5 = r1.getSdkParams(r9)
        L4c:
            boolean r0 = r1.isMultiPullDataValid()
            if (r0 == 0) goto L7a
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r1.getStreamUrl()
            if (r0 == 0) goto L7a
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L7a
            java.util.Iterator r2 = r0.iterator()
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
            java.lang.String r0 = r0.name
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L62
            r7 = r1
        L78:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r7 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r7
        L7a:
            com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent r3 = new com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent
            r3.<init>(r9, r6, r5, r7)
            if (r10 == 0) goto L8d
            r0 = 0
            r3.showToast = r0
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.dataCenter
            java.lang.String r1 = "data_switch_resolution_toast_vs"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.lambda$put$1(r1, r0)
        L8d:
            com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            r0.LIZ(r3)
        L94:
            return r4
        L95:
            r6 = r7
            if (r1 == 0) goto L99
            goto L42
        L99:
            r5 = r7
            if (r1 == 0) goto L7a
            goto L4c
        L9d:
            r4 = r7
            goto L30
        L9f:
            r1 = r7
            goto L23
        La1:
            r1 = r7
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07PI.Q4(java.lang.String, boolean):java.lang.String");
    }

    public final void Ig(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustLayoutParams width : ");
        sb.append(i);
        sb.append(" , height : ");
        sb.append(i2);
        sb.append(" , topMargin : ");
        sb.append(i3);
        Kg(StringBuilderCache.release(sb));
        C07PL c07pl = this.g;
        if (c07pl != null) {
            c07pl.ya(i, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1912107Ue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R9(com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r19, X.C07PL r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07PI.R9(com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum, X.07PL, boolean):void");
    }
}
