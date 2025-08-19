package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvMusic;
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
public final class GetHighScoreSungSongsResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("totoal_count")
    public String b;

    @SerializedName("songs")
    public List<KtvMusic> c;

    @SerializedName("has_more")
    public Boolean d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final String getTotoalCount() {
        return this.b;
    }

    public GetHighScoreSungSongsResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.c = new ArrayList();
        this.d = Boolean.FALSE;
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("totoal_count", 1, C260390A2g.LIZJ, null), new C21247917yk("songs", 2, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(491)), new C21247917yk("has_more", 3, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetHighScoreSungSongsResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetHighScoreSungSongsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GetHighScoreSungSongsResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetHighScoreSungSongsResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.c = new ArrayList();
        this.d = Boolean.FALSE;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }
}
