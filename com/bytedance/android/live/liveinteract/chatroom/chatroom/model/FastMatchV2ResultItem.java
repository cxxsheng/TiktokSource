package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2558909tg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class FastMatchV2ResultItem implements InterfaceC2508409lX {
    public static final C2558909tg Companion = new Object() { // from class: X.09tg
    };
    public static final InterfaceC21248117ym<FastMatchV2ResultItem> META;
    public static final InterfaceC21252217zR meta_anchor;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_tag;

    @SerializedName("anchor")
    public IBaseUser anchor;
    public transient FlexDataNode dataNode;

    @SerializedName("room")
    public IRoom room;

    @SerializedName("tag")
    public FastMatchV2Tag tag;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastMatchV2ResultItem(ProtoReader reader) {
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

    public FastMatchV2ResultItem() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tg] */
    static {
        C21247917yk c21247917yk = new C21247917yk("room", 1, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(574));
        meta_room = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(573));
        meta_anchor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tag", 3, new C21247617yh("webcast.api.linkmic_audience.FastMatchV2Tag"), AFLambdaS301S0000000_5.get$arr$(575));
        meta_tag = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FastMatchV2ResultItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.FastMatchV2ResultItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(FastMatchV2ResultItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
