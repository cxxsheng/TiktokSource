package com.bytedance.android.gamecp.business.floatwindow.installguide;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2467309eu;
import X.C2510909lw;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuide;
import com.bytedance.android.gamecp.business.download.custommade.bean.InInstallGuide;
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

@ProtoMessage("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.Data")
/* loaded from: classes51.dex */
public final class GetFloatWindowInstallGuideResponse implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("install_step_descs")
    public List<C2510909lw> a;

    @SerializedName("show_floating_window")
    public Boolean b;

    @SerializedName("install_auth_guides")
    public List<C2467309eu> c;

    @SerializedName("has_gift")
    public Boolean d;

    @SerializedName("before_install_guide")
    public BeforeInstallGuide e;

    @SerializedName("in_install_guide")
    public InInstallGuide f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public GetFloatWindowInstallGuideResponse() {
        Boolean bool = Boolean.FALSE;
        this.b = bool;
        this.d = bool;
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("install_step_descs", 1, new C1607280rop(new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InstallStepDesc")), AFLambdaS301S0000000_5.get$arr$(62));
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("show_floating_window", 2, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("install_auth_guides", 3, new C1607280rop(new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InstallAuthGuide")), AFLambdaS301S0000000_5.get$arr$(61)), new C21247917yk("before_install_guide", 6, new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.BeforeInstallGuide"), AFLambdaS301S0000000_5.get$arr$(59)), new C21247917yk("in_install_guide", 5, new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InInstallGuide"), AFLambdaS301S0000000_5.get$arr$(60)), c21247917yk, c21247917yk2, new C21247917yk("has_gift", 4, c260360A2d, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetFloatWindowInstallGuideResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(GetFloatWindowInstallGuideResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetFloatWindowInstallGuideResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        Boolean bool = Boolean.FALSE;
        this.b = bool;
        this.d = bool;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }
}
