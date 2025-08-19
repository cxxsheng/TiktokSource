package com.bytedance.android.live.base.model.banner;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2573709w4;
import X.C260390A2g;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.feed.OperationCard.OperationActivityBanner")
/* loaded from: classes51.dex */
public final class OperationActivityBanner implements InterfaceC2508409lX {
    public static final C2573709w4 Companion = new C2573709w4();
    public static final InterfaceC21248117ym<OperationActivityBanner> META;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_schema;

    @SerializedName("cover")
    public ImageModel cover;
    public transient FlexDataNode dataNode;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("schema")
    public String schema;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationActivityBanner(ProtoReader reader) {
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

    public OperationActivityBanner() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("cover", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(169));
        meta_cover = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 2, c260390A2g, null);
        meta_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, c260390A2g, null);
        meta_extra = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OperationActivityBanner.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.OperationCard.OperationActivityBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(OperationActivityBanner.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
