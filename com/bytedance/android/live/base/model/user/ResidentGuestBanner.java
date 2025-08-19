package com.bytedance.android.live.base.model.user;

import X.C0A48;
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
public final class ResidentGuestBanner implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("ui_config")
    public C0A48 b;

    @SerializedName("members")
    public List<? extends IBaseUser> c;

    @SerializedName("resident_linkmic_room_anchor")
    public IBaseUser d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResidentGuestBanner(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ResidentGuestBanner() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("resident_linkmic_room_anchor", 3, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(353)), new C21247917yk("members", 2, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(352)), new C21247917yk("ui_config", 1, new C21247617yh("webcast.api.user.ResidentGuestBanner.UIConfig"), AFLambdaS301S0000000_5.get$arr$(354))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ResidentGuestBanner.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ResidentGuestBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ResidentGuestBanner.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
