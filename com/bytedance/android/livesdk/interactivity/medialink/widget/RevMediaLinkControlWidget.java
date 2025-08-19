package com.bytedance.android.livesdk.interactivity.medialink.widget;

import X.AbstractC15869063c;
import X.C063P;
import X.C06AS;
import X.C1615940s2n;
import X.C1633706Lc;
import X.C17JF;
import X.C17JG;
import X.C270180Abd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1561905xG;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAudienceWindowManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevMediaLinkControlWidget extends AbstractC15869063c implements C17JG {
    public final C06AS b;
    public final ViewGroup c;
    public final CompositeDisposable d;
    public boolean e;
    public int f;
    public MediaMultiLinkAnchorControlWidget g;
    public MediaMultiLinkAudienceControlWidget h;
    public MediaMultiLinkAnchorWidget i;
    public MediaMultiLinkAudienceWidget j;

    @Override // X.C17JG
    public final void cd() {
    }

    @Override // X.InterfaceC1525205rL
    public final boolean o9(Runnable runnable, boolean z) {
        return false;
    }

    @Override // X.AbstractC15869063c, X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C17JG
    public final DialogFragment vc() {
        return null;
    }

    @Override // X.C17JG
    public final int LIZJ() {
        return this.f;
    }

    @Override // X.C17JG
    public final void onClickLinkIcon() {
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget = this.i;
        if (mediaMultiLinkAnchorWidget != null) {
            mediaMultiLinkAnchorWidget.th();
        }
    }

    @Override // X.C17JG
    public final void LJIILL() {
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().LJIILL();
    }

    @Override // X.C17JG
    public final LiveWidget LLJLLL() {
        if (this.e) {
            return this.i;
        }
        return this.j;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), InterfaceC1561905xG.class);
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r5 = this;
            super.onCreate()
            X.C1633706Lc.LIZJ(r5)
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.a
            r4 = 0
            if (r0 == 0) goto L93
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L93
        L1e:
            r5.e = r0
            r0 = 80
            kotlin.jvm.internal.AFLambdaS341S0000000_43 r0 = kotlin.jvm.internal.AFLambdaS341S0000000_43.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS341S0000000_43 r0 = (kotlin.jvm.internal.AFLambdaS341S0000000_43) r0
            kotlin.Pair r3 = X.C183P.LIZ(r0)
            java.lang.Object r2 = r3.getFirst()
            X.16fu r2 = (X.C20876316fu) r2
            X.0alE r1 = r2.b
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C20876316fu.d
            r0 = r0[r4]
            java.lang.Object r0 = r1.LIZ(r2, r0)
            X.06eq r0 = (X.InterfaceC1702506eq) r0
            r0.LIZLLL(r5)
            java.lang.Object r1 = r3.getFirst()
            X.0sLS r1 = (X.C1627510sLS) r1
            java.lang.String r0 = "RevMediaLinkInternalServiceContext"
            X.C183Q.LIZ(r0, r1)
            java.lang.Object r1 = r3.getSecond()
            io.reactivex.disposables.Disposable r1 = (io.reactivex.disposables.Disposable) r1
            io.reactivex.disposables.CompositeDisposable r0 = r5.d
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            boolean r2 = com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper.LIZ()
            r5.enableSubWidgetManager()
            boolean r0 = r5.e
            if (r0 == 0) goto L84
            com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget r0 = new com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget
            r0.<init>()
            r5.g = r0
            com.bytedance.ies.sdk.widgets.WidgetManager r1 = r5.subWidgetManager
            com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget r0 = r5.g
            r1.load(r0, r2, r2)
        L70:
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r5.getComponentContext()
            boolean r0 = X.C063P.LIZIZ(r0)
            if (r0 == 0) goto L83
            com.bytedance.android.live.core.tetris.layer.LayerContext r1 = r5.getComponentContext()
            java.lang.Class<X.05xG> r0 = X.InterfaceC1561905xG.class
            X.C063P.LIZJ(r1, r0, r5)
        L83:
            return
        L84:
            com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAudienceControlWidget r0 = new com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAudienceControlWidget
            r0.<init>()
            r5.h = r0
            com.bytedance.ies.sdk.widgets.WidgetManager r1 = r5.subWidgetManager
            com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAudienceControlWidget r0 = r5.h
            r1.load(r0, r2, r2)
            goto L70
        L93:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.RevMediaLinkControlWidget.onCreate():void");
    }

    @Override // X.C17JG
    public final boolean LJLJJLL(int i) {
        return C270180Abd.LIZ(this.f, i);
    }

    @Override // X.C17JG
    public final void onMultiAnchorStateChange(int i) {
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).onMultiAnchorStateChange(i);
    }

    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget, X.InterfaceC1562005xH
    public final void onSei(String str) {
        MediaMultiLinkAudienceWidget mediaMultiLinkAudienceWidget = this.j;
        if (mediaMultiLinkAudienceWidget != null) {
            mediaMultiLinkAudienceWidget.h = str;
            MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager = mediaMultiLinkAudienceWidget.g;
            if (mediaMultiLinkAudienceWindowManager != null) {
                MediaMultiLinkAudienceWindowManager.LJIJI(mediaMultiLinkAudienceWindowManager, str, false, false, 6);
            }
        }
    }

    @Override // X.C17JG
    public final void ea(C17JF c17jf) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1;
        if (C270180Abd.LIZ(this.f, 256)) {
            return;
        }
        int i = this.f | 256;
        this.f = i;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_link_state", Integer.valueOf(i));
        }
        if (this.e) {
            this.i = (MediaMultiLinkAnchorWidget) this.b.LIZIZ(c17jf);
        } else {
            this.j = (MediaMultiLinkAudienceWidget) this.b.LIZIZ(c17jf);
        }
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1162204ZtHn1 = roomContext.Hn1()) != null) {
            interfaceC1162204ZtHn1.setValue(Boolean.TRUE);
        }
        C1615940s2n.LIZ(this.e);
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).onMultiAnchorStateChange(2);
    }

    @Override // X.C17JG
    public final void x(int i) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1;
        if (!C270180Abd.LIZ(this.f, 256)) {
            return;
        }
        int iLIZIZ = C270180Abd.LIZIZ(this.f, 256);
        this.f = iLIZIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_link_state", Integer.valueOf(iLIZIZ));
        }
        if (this.e) {
            this.b.LIZ(this.i);
            this.i = null;
        } else {
            this.b.LIZ(this.j);
            this.j = null;
        }
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1162204ZtHn1 = roomContext.Hn1()) != null) {
            interfaceC1162204ZtHn1.setValue(Boolean.FALSE);
        }
        onMultiAnchorStateChange(0);
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).onMultiAnchorStateChange(0);
    }

    @Override // X.AbstractC15869063c, X.InterfaceC1561905xG
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        super.onRoomRootViewTouchEvent(view, motionEvent);
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget = this.i;
        if (mediaMultiLinkAnchorWidget != null) {
            mediaMultiLinkAnchorWidget.onRoomRootViewTouchEvent(view, motionEvent);
        }
    }

    public RevMediaLinkControlWidget(C06AS mCallback, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.b = mCallback;
        this.c = viewGroup;
        this.d = new CompositeDisposable();
    }
}
