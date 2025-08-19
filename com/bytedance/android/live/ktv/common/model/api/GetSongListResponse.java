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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetSongListResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("has_more")
    public boolean a;

    @SerializedName("music_list")
    public List<KtvMusic> b;

    @SerializedName("query_id")
    public String c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetSongListResponse)) {
            return false;
        }
        GetSongListResponse getSongListResponse = (GetSongListResponse) obj;
        return this.a == getSongListResponse.a && Intrinsics.areEqual(this.b, getSongListResponse.b) && Intrinsics.areEqual(this.c, getSongListResponse.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        List<KtvMusic> list = this.b;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetSongListResponse(hasMore=");
        sb.append(this.a);
        sb.append(", musicList=");
        sb.append(this.b);
        sb.append(", queryId=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasMore() {
        return this.a;
    }

    public final List<KtvMusic> getMusicList() {
        return this.b;
    }

    public final String getQueryId() {
        return this.c;
    }

    public GetSongListResponse() {
        this(false, null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("query_id", 3, C260390A2g.LIZJ, null), new C21247917yk("music_list", 1, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(499)), new C21247917yk("has_more", 2, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetSongListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetSongListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GetSongListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetSongListResponse(ProtoReader reader) {
        this(false, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public GetSongListResponse(boolean z, List<KtvMusic> list, String str) {
        this.a = z;
        this.b = list;
        this.c = str;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
