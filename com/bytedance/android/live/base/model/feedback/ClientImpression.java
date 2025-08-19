package com.bytedance.android.live.base.model.feedback;

import X.C0A2Z;
import X.C0A9R;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.FeedbackCard.ClientImpression")
/* loaded from: classes51.dex */
public final class ClientImpression implements InterfaceC2508409lX {
    public static final C0A9R Companion = new C0A9R();
    public static final InterfaceC21248117ym<ClientImpression> META;
    public static final InterfaceC21252217zR meta_ignore_submit_counts;
    public static final InterfaceC21252217zR meta_ignore_submit_show_interval;
    public transient FlexDataNode dataNode;

    @IgnoreProtoFieldCheck
    @SerializedName("ignore_submit_counts")
    public Long ignoreCounts;

    @IgnoreProtoFieldCheck
    @SerializedName("ignore_submit_show_interval")
    public Long ignoreInterval;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientImpression(ProtoReader reader) {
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

    public ClientImpression() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ignore_submit_counts", 1, c0a2z, null);
        meta_ignore_submit_counts = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ignore_submit_show_interval", 2, c0a2z, null);
        meta_ignore_submit_show_interval = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ClientImpression.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackCard.ClientImpression");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ClientImpression.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
