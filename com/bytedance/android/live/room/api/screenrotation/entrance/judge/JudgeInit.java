package com.bytedance.android.live.room.api.screenrotation.entrance.judge;

import X.InterfaceC1903107Qs;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class JudgeInit {
    @JvmStatic
    public static final List<InterfaceC1903107Qs> LIZ(RoomContext roomContext, DataCenter dataCenter) {
        if (roomContext == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(AFLambdaS416S0000000_3.get$arr$(3).invoke(roomContext, dataCenter));
        arrayList.add(AFLambdaS416S0000000_3.get$arr$(4).invoke(roomContext, dataCenter));
        return arrayList;
    }

    @JvmStatic
    public static final List<InterfaceC1903107Qs> LIZIZ(RoomContext roomContext, DataCenter dataCenter, Bundle playFragArgs) {
        Intrinsics.checkNotNullParameter(playFragArgs, "playFragArgs");
        if (roomContext == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ALambdaS940S0100000_3(playFragArgs, 0).invoke(roomContext, dataCenter));
        return arrayList;
    }
}
