package com.bytedance.android.live.base.model.banner;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C261370A6a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.feed.OperationCard.OperationMultipleRoom.Tag")
/* loaded from: classes51.dex */
public final class OperationMultipleRoomTag implements InterfaceC2508409lX {
    public static final C261370A6a Companion = new C261370A6a();
    public static final InterfaceC21248117ym<OperationMultipleRoomTag> META;
    public static final InterfaceC21252217zR meta_image;
    public transient FlexDataNode dataNode;

    @SerializedName("image")
    public ImageModel image;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationMultipleRoomTag(ProtoReader reader) {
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

    public OperationMultipleRoomTag() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(177));
        meta_image = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OperationMultipleRoomTag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.OperationCard.OperationMultipleRoom.Tag");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(OperationMultipleRoomTag.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
