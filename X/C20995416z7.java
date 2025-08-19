package X;

import Y.AObjectS104S1100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.ui.MultiOptFrameLayout;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16z7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995416z7 implements InterfaceC20884016h9 {
    public final IRoom LIZ;
    public final FrameLayout LIZIZ;
    public final C20994916z2 LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final C20995316z6 LJFF;
    public final C17AQ LJI;
    public final C20996616zJ LJII;

    @Override // X.InterfaceC20921516nC
    public final C20996616zJ LJI() {
        return this.LJII;
    }

    @Override // X.InterfaceC20921516nC
    public final void LIZIZ() {
        C20995316z6 c20995316z6 = this.LJFF;
        c20995316z6.LJII = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c20995316z6.LIZ);
    }

    @Override // X.InterfaceC20884016h9
    public final void LIZ() {
        View view = this.LIZLLL;
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.draw(canvas);
            C210139175a.LIZ().LJII(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
    }

    @Override // X.InterfaceC20921516nC
    public final void LIZLLL(C20921816nF config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJFF.LIZIZ(config);
    }

    @Override // X.InterfaceC20921516nC
    public final void LJIIJ(C20977616wF layoutStatus) {
        Intrinsics.checkNotNullParameter(layoutStatus, "layoutStatus");
        C20995316z6 c20995316z6 = this.LJFF;
        RectF visibleArea = layoutStatus.LIZIZ;
        c20995316z6.getClass();
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        c20995316z6.LJI = visibleArea;
        c20995316z6.LIZ();
        this.LIZJ.LIZIZ(layoutStatus);
    }

    @Override // X.InterfaceC20921516nC
    public final Disposable LJ(String str, String source, AObjectS46S0000000_43 onSuccess, AObjectS332S0100000_43 onFail) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        return this.LJI.LIZIZ(str, source, onSuccess, onFail);
    }

    @Override // X.InterfaceC20921516nC
    public final Disposable LJFF(String uid, RevLiveFollowScene scene, AObjectS104S1100000_43 onSuccess, AObjectS332S0100000_43 onFail) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        return this.LJI.LIZ(uid, scene, onSuccess, onFail);
    }

    public C20995416z7(Context context, IRoom iRoom, DataCenter dataCenter, FrameLayout containerView, C20994916z2 windowServiceImpl, WidgetManager widgetManager, View widgetContainerView, MultiOptFrameLayout lynxCentralContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(windowServiceImpl, "windowServiceImpl");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(widgetContainerView, "widgetContainerView");
        Intrinsics.checkNotNullParameter(lynxCentralContainer, "lynxCentralContainer");
        this.LIZ = iRoom;
        this.LIZIZ = containerView;
        this.LIZJ = windowServiceImpl;
        this.LIZLLL = widgetContainerView;
        this.LJ = lynxCentralContainer;
        this.LJFF = new C20995316z6(context, containerView);
        new ArrayList();
        this.LJI = new C17AQ(context);
        this.LJII = new C20996616zJ(widgetManager);
    }
}
