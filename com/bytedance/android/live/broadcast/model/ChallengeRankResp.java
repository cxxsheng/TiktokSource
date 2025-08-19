package com.bytedance.android.live.broadcast.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2551409sT;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.interact.ChallengeRankResp")
/* loaded from: classes51.dex */
public final class ChallengeRankResp implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("is_challenge_resource")
    public boolean b;

    @SerializedName("challenge_info")
    public C2551409sT c;

    @SerializedName("anchor_challenging_info")
    public C2551409sT d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChallengeRankResp(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChallengeRankResp() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("challenge_info", 2, new C21247617yh("webcast.api.interact.InteractChallenge"), AFLambdaS301S0000000_5.get$arr$(445)), new C21247917yk("anchor_challenging_info", 3, new C21247617yh("webcast.api.interact.InteractChallenge"), AFLambdaS301S0000000_5.get$arr$(444)), new C21247917yk("is_challenge_resource", 1, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChallengeRankResp.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interact.ChallengeRankResp");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ChallengeRankResp.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
