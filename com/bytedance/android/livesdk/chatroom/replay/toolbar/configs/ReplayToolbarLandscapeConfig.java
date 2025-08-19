package com.bytedance.android.livesdk.chatroom.replay.toolbar.configs;

import X.AnonymousClass0701;
import X.C06J0;
import X.C070B;
import X.C078W;
import X.C1678606az;
import X.C1700406eV;
import X.C1703406ez;
import X.C1703606f1;
import X.C1704106f6;
import X.C1707906fi;
import X.C1709706g0;
import X.C1739306km;
import X.InterfaceC1667106Xy;
import X.InterfaceC1700206eT;
import X.InterfaceC1725306iW;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.ReplayToolbarFilterUtils;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarPlayListBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarResolutionBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarUnfoldedVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayToolbarLandscapeConfig implements InterfaceC1700206eT {
    public static final ReplayToolbarLandscapeConfig LIZ = new ReplayToolbarLandscapeConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(148));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(149));

    @Override // X.InterfaceC1700206eT
    public final List<C1700406eV> LIZ(Context context, DataCenter dataCenter) {
        return C1703406ez.LIZ(this, context, dataCenter);
    }

    @Override // X.InterfaceC1700206eT
    public final Function1<C1700406eV, Boolean> LIZIZ(Context context, DataCenter dataCenter) {
        return C1703406ez.LIZJ(context, dataCenter);
    }

    @Override // X.InterfaceC1700206eT
    public final List<C1700406eV> LJFF(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1700206eT
    public final List<C1700406eV> LJI(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1700206eT
    public final List<C1700406eV> LIZJ(Context context, DataCenter dataCenter) {
        ToolbarButton toolbarButton;
        C078W c078wLIZJ;
        ToolbarButton toolbarButton2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1700406eV[] c1700406eVArr = new C1700406eV[4];
        c1700406eVArr[0] = new C1700406eV(new C1703606f1(context, "top_right", false), ToolbarButton.VS_SHARE);
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            toolbarButton = ToolbarButton.REPLAY_CAST_SCREEN_FEED_BACK;
        } else {
            toolbarButton = ToolbarButton.CAST_FEED_BACK;
        }
        C06J0 c06j0LIZJ = C1739306km.LIZJ();
        C078W c078wLIZIZ = null;
        if (c06j0LIZJ != null) {
            c078wLIZJ = c06j0LIZJ.LIZJ(dataCenter);
        } else {
            c078wLIZJ = null;
        }
        c1700406eVArr[1] = new C1700406eV(c078wLIZJ, toolbarButton);
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            toolbarButton2 = ToolbarButton.REPLAY_CAST_SCREEN;
        } else {
            toolbarButton2 = ToolbarButton.VS_CAST_SCREEN;
        }
        C06J0 c06j0LIZJ2 = C1739306km.LIZJ();
        if (c06j0LIZJ2 != null) {
            c078wLIZIZ = c06j0LIZJ2.LIZIZ(dataCenter, true, null, false);
        }
        c1700406eVArr[2] = new C1700406eV(c078wLIZIZ, toolbarButton2);
        ToolbarButton toolbarButton3 = ToolbarButton.VS_LANDSCAPE_MORE;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        c1700406eVArr[3] = new C1700406eV(((C1709706g0) ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class)).LJIILL(context, dataCenter), toolbarButton3);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) c1700406eVArr);
        Function1 function1LIZJ = C1703406ez.LIZJ(context, dataCenter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((Boolean) function1LIZJ.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Function1 function1LIZ = ReplayToolbarFilterUtils.LIZ();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) function1LIZ.invoke(next)).booleanValue()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1700206eT
    public final List<C1700406eV> LIZLLL(Context context, DataCenter dataCenter) {
        ReplaySpeedUpPlayBehavior replaySpeedUpPlayBehaviorLJIIIIZZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1700406eV[] c1700406eVArr = new C1700406eV[6];
        ToolbarButton toolbarButton = ToolbarButton.VS_FAST_PLAY;
        InterfaceC1667106Xy interfaceC1667106Xy = (InterfaceC1667106Xy) LIZJ.getValue();
        C1707906fi c1707906fiLIZ = null;
        if (interfaceC1667106Xy != null) {
            replaySpeedUpPlayBehaviorLJIIIIZZ = interfaceC1667106Xy.LJIIIIZZ(toolbarButton);
        } else {
            replaySpeedUpPlayBehaviorLJIIIIZZ = null;
        }
        c1700406eVArr[0] = new C1700406eV(replaySpeedUpPlayBehaviorLJIIIIZZ, toolbarButton);
        ToolbarButton toolbarButton2 = ToolbarButton.VS_CACHE;
        InterfaceC1725306iW interfaceC1725306iW = (InterfaceC1725306iW) LIZIZ.getValue();
        if (interfaceC1725306iW != null) {
            c1707906fiLIZ = interfaceC1725306iW.LIZ(context, dataCenter);
        }
        c1700406eVArr[1] = new C1700406eV(c1707906fiLIZ, toolbarButton2);
        c1700406eVArr[2] = new C1700406eV(new C070B(context, "more"), ToolbarButton.VS_SHARE);
        c1700406eVArr[3] = new C1700406eV(new C1678606az(), ToolbarButton.VS_SCHEDULE_CLOSE);
        c1700406eVArr[4] = new C1700406eV(new ReplayToolbarResolutionBehavior(context, dataCenter), ToolbarButton.VS_VERTICAL_RESOLUTION);
        c1700406eVArr[5] = new C1700406eV(new C1704106f6(context), ToolbarButton.VS_FLOAT_WINDOW);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1700406eVArr);
        Function1 function1LIZIZ = C1703406ez.LIZIZ(dataCenter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMutableListOf) {
            if (((Boolean) function1LIZIZ.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Function1<C1700406eV, Boolean> function1LIZLLL = ReplayToolbarFilterUtils.LIZLLL(dataCenter);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) function1LIZLLL.invoke(next)).booleanValue()) {
                arrayList2.add(next);
            }
        }
        Function1 function1LJ = ReplayToolbarFilterUtils.LJ();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((Boolean) function1LJ.invoke(next2)).booleanValue()) {
                arrayList3.add(next2);
            }
        }
        return arrayList3;
    }

    @Override // X.InterfaceC1700206eT
    public final List<C1700406eV> LJ(Context context, DataCenter dataCenter) {
        ReplaySpeedUpPlayBehavior replaySpeedUpPlayBehaviorLJIIIIZZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1700406eV[] c1700406eVArr = new C1700406eV[4];
        ToolbarButton toolbarButton = ToolbarButton.VS_FAST_PLAY;
        toolbarButton.setPureText(true);
        InterfaceC1667106Xy interfaceC1667106Xy = (InterfaceC1667106Xy) LIZJ.getValue();
        if (interfaceC1667106Xy != null) {
            replaySpeedUpPlayBehaviorLJIIIIZZ = interfaceC1667106Xy.LJIIIIZZ(toolbarButton);
        } else {
            replaySpeedUpPlayBehaviorLJIIIIZZ = null;
        }
        c1700406eVArr[0] = new C1700406eV(replaySpeedUpPlayBehaviorLJIIIIZZ, toolbarButton);
        ToolbarButton toolbarButton2 = ToolbarButton.VS_VIDEO_QUALITY;
        toolbarButton2.setPureText(true);
        c1700406eVArr[1] = new C1700406eV(new ReplayToolbarResolutionBehavior(context, dataCenter), toolbarButton2);
        ToolbarButton toolbarButton3 = ToolbarButton.REPLAY_CHOOSE;
        toolbarButton3.setPureText(true);
        c1700406eVArr[2] = new C1700406eV(new ReplayToolbarPlayListBehavior(context, dataCenter), toolbarButton3);
        ToolbarButton toolbarButton4 = ToolbarButton.VS_MESSAGE_BOARD;
        toolbarButton4.setPureText(false);
        c1700406eVArr[3] = new C1700406eV(new ReplayToolbarUnfoldedVSMsgBoardBehavior(context, dataCenter, DataCenterExtensionsKt.LIZLLL(dataCenter, true)), toolbarButton4);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) c1700406eVArr);
        Function1 function1LIZJ = C1703406ez.LIZJ(context, dataCenter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((Boolean) function1LIZJ.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Function1 function1LIZJ2 = ReplayToolbarFilterUtils.LIZJ(dataCenter);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) function1LIZJ2.invoke(next)).booleanValue()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
