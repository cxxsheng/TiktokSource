package com.bytedance.android.livesdk.interactivity.comment.highlight;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.ugm.api.webcast_replay_biz.HighlightUrl")
/* loaded from: classes51.dex */
public final class HighlightData implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("hl_id")
    public long b;

    @SerializedName("m3u8_url")
    public String c;

    @SerializedName("ts_urls")
    public List<String> d;

    @SerializedName("cover")
    public ImageModel e;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String f;

    @SerializedName("body")
    public String g;

    @SerializedName("sub_title")
    public String h;

    @SerializedName("challenge")
    public String i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HighlightData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public HighlightData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("hl_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("m3u8_url", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("ts_urls", 3, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk4 = new C21247917yk("cover", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1105));
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("body", 5, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("sub_title", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("challenge", 4, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk8, c21247917yk, c21247917yk5, c21247917yk6, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HighlightData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.ugm.api.webcast_replay_biz.HighlightUrl");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(HighlightData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
