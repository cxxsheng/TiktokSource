package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.vs.player.tips.impl.VSPlayerTipServiceImpl;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.PlayerVisibilityControllerWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Y6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Y6 implements InterfaceC1772606q9, C07VH {
    public final VSApplicationScope a;
    public final Map<Integer, InterfaceC1665506Xi> b;
    public final Map<Integer, C06XK> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C06Y6(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @Override // X.InterfaceC1772606q9
    public final InterfaceC1665506Xi provideVSPlayerTipService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        InterfaceC1665506Xi interfaceC1665506Xi = (InterfaceC1665506Xi) ((LinkedHashMap) this.b).get(Integer.valueOf(dataCenter.hashCode()));
        if (interfaceC1665506Xi == null) {
            VSPlayerTipServiceImpl vSPlayerTipServiceImpl = new VSPlayerTipServiceImpl();
            this.b.put(Integer.valueOf(dataCenter.hashCode()), vSPlayerTipServiceImpl);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create IVSPlayerTipService for dataCenter:");
            sb.append(dataCenter.hashCode());
            sb.append(",now size:");
            sb.append(this.b.size());
            ALogger.w("VSPlayerServiceImpl", StringBuilderCache.release(sb));
            return vSPlayerTipServiceImpl;
        }
        return interfaceC1665506Xi;
    }

    @Override // X.InterfaceC1772606q9
    public final C06XK provideVSPlayerViewControlService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        C06XK c06xk = (C06XK) ((LinkedHashMap) this.c).get(Integer.valueOf(dataCenter.hashCode()));
        if (c06xk == null) {
            C06XK c06xk2 = new C06XK() { // from class: X.06YC
                public PlayerVisibilityControllerWidget LIZIZ;
                public WidgetManager LIZLLL;
                public final C06YB LIZ = new C06YB();
                public final CopyOnWriteArrayList<C06YI> LIZJ = new CopyOnWriteArrayList<>();

                @Override // X.C06XK
                public final WidgetManager getWidgetManager() {
                    return this.LIZLLL;
                }

                @Override // X.C06XK
                public final C06YB provideContext() {
                    return this.LIZ;
                }

                @Override // X.C06XK
                public final void clearControlWidget() {
                    this.LIZIZ = null;
                    ALogger.w(LJIIJ(), "clear activeWidget!");
                }

                @Override // X.C06XK
                public final void resetHideTask() {
                    this.LIZ.el1().LIZ(Unit.INSTANCE);
                }

                public final String LJIIJ() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VSPlayerViewControlService#");
                    sb.append(hashCode());
                    return StringBuilderCache.release(sb);
                }

                @Override // X.C06XK
                public final boolean getLockStatus() {
                    return this.LIZ.fl1().getValue().booleanValue();
                }

                @Override // X.C06XK
                public final boolean getVisibilityStatus() {
                    return this.LIZ.cl1().getValue().booleanValue();
                }

                @Override // X.C06XK
                public final void markVisibilityStatusChangeByUser() {
                    if (LJIIJJI()) {
                        return;
                    }
                    this.LIZ.dl1().setValue(Boolean.TRUE);
                }

                @Override // X.C06XK
                public final void releaseService() {
                    this.LIZIZ = null;
                    this.LIZLLL = null;
                    this.LIZJ.clear();
                    ALogger.w(LJIIJ(), "release service");
                }

                public final boolean LJIIJJI() {
                    Iterator<C06YI> it = this.LIZJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C06YI next = it.next();
                        if (next.intercept()) {
                            String strLJIIJ = LJIIJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("visibility control intercepted by ");
                            sb.append(next.getName());
                            ALogger.w(strLJIIJ, StringBuilderCache.release(sb));
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.C06XK
                public final void changeVisibilityStatus() {
                    if (LJIIJJI()) {
                        return;
                    }
                    this.LIZ.cl1().setValue(Boolean.valueOf(!this.LIZ.cl1().getValue().booleanValue()));
                }

                @Override // X.C06XK
                public final void LJIIIIZZ(RecyclableWidgetManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    this.LIZIZ = null;
                    this.LIZLLL = manager;
                }

                @Override // X.C06XK
                public final NextLiveData<Integer> LJI(PlayerViewControl.KEY key) {
                    C06YQ c06yq;
                    Intrinsics.checkNotNullParameter(key, "key");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget == null || (c06yq = (C06YQ) ((LinkedHashMap) playerVisibilityControllerWidget.k).get(key)) == null) {
                        return null;
                    }
                    return c06yq.LJIILJJIL;
                }

                @Override // X.C06XK
                public final void LJII(PlayerViewControl.KEY key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget != null) {
                        playerVisibilityControllerWidget.Hh(key, false, 0L, true);
                    }
                }

                @Override // X.C06XK
                public final void setVisibilityStatus(boolean z) {
                    if (LJIIJJI()) {
                        return;
                    }
                    this.LIZ.cl1().setValue(Boolean.valueOf(z));
                }

                @Override // X.C06XK
                public final void LJ(PlayerViewControl.KEY key) {
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(key, "key");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget != null) {
                        playerVisibilityControllerWidget.Eh(key);
                        String strLJIIJ = LJIIJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("activeWidget[");
                        PlayerVisibilityControllerWidget playerVisibilityControllerWidget2 = this.LIZIZ;
                        if (playerVisibilityControllerWidget2 != null) {
                            iHashCode = playerVisibilityControllerWidget2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        sb.append("] not null,do remove, key:");
                        sb.append(key.getDescribe());
                        ALogger.d(strLJIIJ, StringBuilderCache.release(sb));
                    }
                }

                @Override // X.C06XK
                public final void LJFF(Widget widget) {
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.LIZIZ = (PlayerVisibilityControllerWidget) widget;
                    String strLJIIJ = LJIIJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register activeWidget![");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget != null) {
                        iHashCode = playerVisibilityControllerWidget.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    sb.append(iHashCode);
                    sb.append(']');
                    ALogger.w(strLJIIJ, StringBuilderCache.release(sb));
                }

                @Override // X.C06XK
                public final void LIZIZ(C06YQ item) {
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(item, "item");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget != null) {
                        playerVisibilityControllerWidget.Ig(item);
                        String strLJIIJ = LJIIJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("activeWidget[");
                        PlayerVisibilityControllerWidget playerVisibilityControllerWidget2 = this.LIZIZ;
                        if (playerVisibilityControllerWidget2 != null) {
                            iHashCode = playerVisibilityControllerWidget2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        sb.append("] not null,do direct add, key:");
                        sb.append(item.LIZ.getDescribe());
                        ALogger.d(strLJIIJ, StringBuilderCache.release(sb));
                        return;
                    }
                    ((ArrayList) this.LIZ.f).add(item);
                    String strLJIIJ2 = LJIIJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("activeWidget null,add to tmp list,key:");
                    sb2.append(item.LIZ.getDescribe());
                    ALogger.w(strLJIIJ2, StringBuilderCache.release(sb2));
                }

                @Override // X.C06XK
                public final void LJIIIZ(boolean z) {
                    if (LJIIJJI()) {
                        return;
                    }
                    String strLJIIJ = LJIIJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setVisibilityStatus[");
                    sb.append(z);
                    sb.append("] with customDuration:");
                    sb.append(0L);
                    ALogger.w(strLJIIJ, StringBuilderCache.release(sb));
                    this.LIZ.al1().setValue(0L);
                    this.LIZ.cl1().setValue(Boolean.valueOf(z));
                }

                @Override // X.C06XK
                public final void LIZ(PlayerViewControl.KEY key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget != null) {
                        playerVisibilityControllerWidget.Hh(key, z, 300L, false);
                    }
                }

                @Override // X.C06XK
                public final void LIZJ(PlayerViewControl.KEY key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.LIZIZ;
                    if (playerVisibilityControllerWidget != null) {
                        playerVisibilityControllerWidget.Hh(key, z, 0L, false);
                    }
                }

                @Override // X.C06XK
                public final void LIZLLL(float f, View view, InterfaceC1668106Yi interfaceC1668106Yi, PlayerViewControl.KEY key, PlayerViewControl.Style style, PlayerViewControl.Type type, boolean z, boolean z2, boolean z3) {
                    C06YQ c06yq;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(style, "style");
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (interfaceC1668106Yi != null) {
                        c06yq = new C06YQ(f, view, interfaceC1668106Yi, key, style, type, z, z2, z3);
                    } else {
                        c06yq = new C06YQ(f, view, null, key, style, type, z, z2, z3);
                    }
                    LIZIZ(c06yq);
                }
            };
            this.c.put(Integer.valueOf(dataCenter.hashCode()), c06xk2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create IVSPlayerViewControlService for dataCenter:");
            sb.append(dataCenter.hashCode());
            sb.append(",now size:");
            sb.append(this.c.size());
            ALogger.w("VSPlayerServiceImpl", StringBuilderCache.release(sb));
            return c06xk2;
        }
        return c06xk;
    }

    @Override // X.InterfaceC1772606q9
    public final void releaseService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start do PlayerControlBrickService release for dataCenter:");
        sb.append(dataCenter.hashCode());
        ALogger.w("VSPlayerServiceImpl", StringBuilderCache.release(sb));
        C06XK c06xk = (C06XK) ((LinkedHashMap) this.c).get(Integer.valueOf(dataCenter.hashCode()));
        if (c06xk != null) {
            c06xk.releaseService();
        }
        int iHashCode = dataCenter.hashCode();
        this.b.remove(Integer.valueOf(iHashCode));
        this.c.remove(Integer.valueOf(iHashCode));
    }
}
