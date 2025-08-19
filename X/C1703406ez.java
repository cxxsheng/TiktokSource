package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.ReplayToolbarFilterUtils;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarUnfoldedVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.common.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1703406ez {
    public static Function1 LIZIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new ALambdaS887S0100000_3(dataCenter, 359);
    }

    public static Function1 LIZJ(Context context, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        boolean z = false;
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ.tl1()) != null && interfaceC1162204ZtTl1.getValue().booleanValue() && !NetworkUtils.isNetworkAvailable(context)) {
            z = true;
        }
        return new ALambdaS74S0110000_3(z, dataCenter, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<C1700406eV> LIZ(InterfaceC1700206eT interfaceC1700206eT, Context context, DataCenter dataCenter) {
        ToolbarButton toolbarButton;
        C078W c078wLIZJ;
        ToolbarButton toolbarButton2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        boolean z = !ReplayRoomFragmentScopeUtil.LIZ(C1703206ex.class).LJIIL();
        C1700406eV[] c1700406eVArr = new C1700406eV[5];
        ToolbarButton toolbarButton3 = ToolbarButton.VS_MESSAGE_BOARD;
        toolbarButton3.setPureText(false);
        c1700406eVArr[0] = new C1700406eV(new ReplayToolbarUnfoldedVSMsgBoardBehavior(context, dataCenter, DataCenterExtensionsKt.LIZLLL(dataCenter, true)), toolbarButton3);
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
            c078wLIZIZ = c06j0LIZJ2.LIZIZ(dataCenter, true, Boolean.valueOf(z), false);
        }
        c1700406eVArr[2] = new C1700406eV(c078wLIZIZ, toolbarButton2);
        c1700406eVArr[3] = new C1700406eV(new C1703606f1(context, "top_right", false), ToolbarButton.VS_SHARE);
        c1700406eVArr[4] = new C1700406eV(((C1709706g0) ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class)).LJIILL(context, dataCenter), ToolbarButton.VS_LANDSCAPE_MORE);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) c1700406eVArr);
        Function1<C1700406eV, Boolean> function1LIZIZ = interfaceC1700206eT.LIZIZ(context, dataCenter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((Boolean) function1LIZIZ.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        AFLambdaS355S0000000_3 aFLambdaS355S0000000_3 = AFLambdaS355S0000000_3.get$arr$(208);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) aFLambdaS355S0000000_3.invoke(next)).booleanValue()) {
                arrayList2.add(next);
            }
        }
        Function1 function1LIZJ = ReplayToolbarFilterUtils.LIZJ(dataCenter);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((Boolean) function1LIZJ.invoke(next2)).booleanValue()) {
                arrayList3.add(next2);
            }
        }
        return arrayList3;
    }
}
