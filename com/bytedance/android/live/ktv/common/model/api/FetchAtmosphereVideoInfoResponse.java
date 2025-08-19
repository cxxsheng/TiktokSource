package com.bytedance.android.live.ktv.common.model.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C264810AJg;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class FetchAtmosphereVideoInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("video_info")
    public C264810AJg b;

    @SerializedName("vertical_video_info")
    public KtvMVInfo c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FetchAtmosphereVideoInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final KtvMVInfo getVerticalVideoInfo() {
        return this.c;
    }

    public final C264810AJg getVideoInfo() {
        return this.b;
    }

    public FetchAtmosphereVideoInfoResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("vertical_video_info", 2, new C21247617yh("webcast.data.KTVMVInfo"), AFLambdaS301S0000000_5.get$arr$(486)), new C21247917yk("video_info", 1, new C21247617yh("webcast.data.KtvAtmosphereVideoInfo"), AFLambdaS301S0000000_5.get$arr$(487))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FetchAtmosphereVideoInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.FetchAtmosphereVideoInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(FetchAtmosphereVideoInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
