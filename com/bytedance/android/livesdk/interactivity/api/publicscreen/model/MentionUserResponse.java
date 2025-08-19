package com.bytedance.android.livesdk.interactivity.api.publicscreen.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MentionUserResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public String a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("user_list")
    public List<MentionUserData> c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MentionUserResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public MentionUserResponse() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("user_list", 1, new C1607280rop(new C21247617yh("webcast.api.interaction.GetChatMentionListResponse.UserDataMeta")), AFLambdaS301S0000000_5.get$arr$(1100))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MentionUserResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.GetChatMentionListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        d = new C21247717yi(MentionUserResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
