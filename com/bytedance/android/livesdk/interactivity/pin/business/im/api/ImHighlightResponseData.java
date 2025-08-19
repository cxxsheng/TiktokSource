package com.bytedance.android.livesdk.interactivity.pin.business.im.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C261670A7e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.ImCommonHighlightResponse.Response")
/* loaded from: classes51.dex */
public final class ImHighlightResponseData implements InterfaceC2508409lX {
    public static final C261670A7e Companion = new Object() { // from class: X.0A7e
    };
    public static final InterfaceC21248117ym<ImHighlightResponseData> META;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_item;
    public static final InterfaceC21252217zR meta_skip_review;
    public transient FlexDataNode dataNode;

    @SerializedName("event_time")
    public long eventTime;

    @SerializedName("item")
    public HighlightItem item;

    @SerializedName("skip_review")
    public long skipReview;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImHighlightResponseData(ProtoReader reader) {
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

    public ImHighlightResponseData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A7e] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("event_time", 1, c0a2z, null);
        meta_event_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item", 2, new C21247617yh("webcast.im.HighlightItem"), AFLambdaS301S0000000_5.get$arr$(BuildConfig.VERSION_CODE));
        meta_item = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("skip_review", 3, c0a2z, null);
        meta_skip_review = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ImHighlightResponseData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ImCommonHighlightResponse.Response");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ImHighlightResponseData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
