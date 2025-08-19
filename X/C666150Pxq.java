package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666150Pxq {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final C659270Pmk LIZJ;
    public final C0CFM LIZLLL;
    public final BaseMultiLinkWindowManager LJ;

    public C666150Pxq(Context context, DataCenter dataCenter, ViewGroup playModeViewContainer, ViewGroup playModeViewAlignContainer, C664400Pv1 c664400Pv1, C659270Pmk mLayerManager, C0CFM callBack, BaseMultiLinkWindowManager windowManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(playModeViewContainer, "playModeViewContainer");
        Intrinsics.checkNotNullParameter(playModeViewAlignContainer, "playModeViewAlignContainer");
        Intrinsics.checkNotNullParameter(mLayerManager, "mLayerManager");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        this.LIZ = playModeViewContainer;
        this.LIZIZ = playModeViewAlignContainer;
        this.LIZJ = mLayerManager;
        this.LIZLLL = callBack;
        this.LJ = windowManager;
    }
}
