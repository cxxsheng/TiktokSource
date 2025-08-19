package com.bytedance.android.live.base.model.user;

import X.C0A4A;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.user.GroupLiveBanner")
/* loaded from: classes51.dex */
public final class GroupLiveBanner implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("ui_config")
    public C0A4A b;

    @SerializedName("text")
    public String c;

    @SerializedName("members")
    public List<? extends IBaseUser> d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupLiveBanner(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public GroupLiveBanner() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("members", 3, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(341)), new C21247917yk("text", 1, C260390A2g.LIZJ, null), new C21247917yk("ui_config", 2, new C21247617yh("webcast.api.user.GroupLiveBanner.UIConfig"), AFLambdaS301S0000000_5.get$arr$(342))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupLiveBanner.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GroupLiveBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GroupLiveBanner.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
