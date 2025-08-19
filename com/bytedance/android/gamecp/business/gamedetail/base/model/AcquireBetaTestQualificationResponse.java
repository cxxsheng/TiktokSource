package com.bytedance.android.gamecp.business.gamedetail.base.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2539209qV;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.AcquireBetaTestQualificationResponse.Data")
/* loaded from: classes51.dex */
public final class AcquireBetaTestQualificationResponse implements InterfaceC2508409lX {
    public static final C2539209qV Companion = new Object() { // from class: X.09qV
    };
    public static final InterfaceC21248117ym<AcquireBetaTestQualificationResponse> META;
    public static final InterfaceC21252217zR meta_activation_code;
    public static final InterfaceC21252217zR meta_has_testing_qualification;

    @SerializedName("activation_code")
    public String activationCode;
    public transient FlexDataNode dataNode;

    @SerializedName("has_testing_qualification")
    public Boolean hasTestingQualification;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcquireBetaTestQualificationResponse(ProtoReader reader) {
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

    public AcquireBetaTestQualificationResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09qV] */
    static {
        C21247917yk c21247917yk = new C21247917yk("has_testing_qualification", 1, C260360A2d.LIZJ, null);
        meta_has_testing_qualification = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("activation_code", 2, C260390A2g.LIZJ, null);
        meta_activation_code = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AcquireBetaTestQualificationResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.AcquireBetaTestQualificationResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AcquireBetaTestQualificationResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
