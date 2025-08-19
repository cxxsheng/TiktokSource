package com.bytedance.android.live.broadcast.api.model;

import X.C0AYF;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.CreateInfoResponse.RoomIntroInfo")
/* loaded from: classes51.dex */
public final class RoomIntroInfo implements InterfaceC2508409lX {
    public static final C0AYF Companion = new Object() { // from class: X.0AYF
    };
    public static final InterfaceC21248117ym<RoomIntroInfo> META;
    public static final InterfaceC21252217zR meta_intro_switch;
    public transient FlexDataNode dataNode;

    @SerializedName("intro_switch")
    public int introSwitch;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomIntroInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public RoomIntroInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomIntroInfo(introSwitch=");
        sb.append(this.introSwitch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AYF] */
    static {
        C21247917yk c21247917yk = new C21247917yk("intro_switch", 1, C260330A2a.LIZJ, null);
        meta_intro_switch = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomIntroInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.RoomIntroInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomIntroInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setRoomIntroState(boolean z) {
        if (z) {
            this.introSwitch = 1;
        } else {
            this.introSwitch = 2;
        }
    }
}
