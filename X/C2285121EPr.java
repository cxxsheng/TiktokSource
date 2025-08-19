package X;

import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1EPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285121EPr extends LogicComponent<C0TFN> implements C0TFN, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final LinkedList<DuxPopupNotice> c;
    public final String d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.c.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2285121EPr.class, "floatManager", "getFloatManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/floatmanager/FloatManager;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public final void s0() {
        DuxPopupNotice duxPopupNoticePeekFirst;
        if (C2274291DtI.LJ(this).isFinishing() || (duxPopupNoticePeekFirst = this.c.peekFirst()) == null || duxPopupNoticePeekFirst.isShowing()) {
            return;
        }
        duxPopupNoticePeekFirst.show();
    }

    public C2285121EPr(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, FloatManager.class);
        this.c = new LinkedList<>();
        this.d = "BottomNoticeComponent";
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0TFM] */
    @Override // X.C0TFN
    public final C0TFM Nz0(Function1 builderReceiver) {
        Intrinsics.checkNotNullParameter(builderReceiver, "builderReceiver");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(C2274291DtI.LJ(this), NoticeBiz.CREATIVE_COMMON.INSTANCE);
        builderReceiver.invoke(builder);
        View view = (View) this.b.getValue(this, e[0]);
        builder.setParentView(builder.LJIIZILJ, UnitUtils.dp2px(64.0d) + ScreenUtils.getNavigationBarHeight(C2268221DjV.LIZIZ()), builder.LJIILLIIL, view);
        builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.1EPs
            @Override // X.InterfaceC21314718Ms
            public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                C1460505gu.LIZ(duxPopupNotice, hideReason);
            }

            @Override // X.InterfaceC21314718Ms
            public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.c.remove(obj);
                this.LIZ.s0();
            }
        });
        final DuxPopupNotice duxPopupNoticeBuild = builder.build();
        this.c.add(duxPopupNoticeBuild);
        s0();
        return new C0TFO() { // from class: X.0TFM
            @Override // X.C0TFO
            public final void hide() {
                duxPopupNoticeBuild.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
            }

            @Override // X.C0TFO
            public final boolean isShow() {
                return duxPopupNoticeBuild.isShowing();
            }
        };
    }
}
