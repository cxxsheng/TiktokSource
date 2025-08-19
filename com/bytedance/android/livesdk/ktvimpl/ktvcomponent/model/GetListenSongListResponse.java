package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model;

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
public final class GetListenSongListResponse implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("songs")
    public final List<KtvMusic> a;

    @SerializedName("next_want_listen_cursor")
    public final String b;

    @SerializedName("next_recommend_list_cursor")
    public final long c;

    @SerializedName("query_id")
    public final String d;
    public final transient ReflectiveFlexDataNode e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetListenSongListResponse)) {
            return false;
        }
        GetListenSongListResponse getListenSongListResponse = (GetListenSongListResponse) obj;
        return Intrinsics.areEqual(this.a, getListenSongListResponse.a) && Intrinsics.areEqual(this.b, getListenSongListResponse.b) && this.c == getListenSongListResponse.c && Intrinsics.areEqual(this.d, getListenSongListResponse.d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        List<KtvMusic> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.c;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetListenSongListResponse(songs=");
        sb.append(this.a);
        sb.append(", nextWantListenCursor=");
        sb.append(this.b);
        sb.append(", nextRecommendListCursor=");
        sb.append(this.c);
        sb.append(", queryId=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getNextRecommendListCursor() {
        return this.c;
    }

    public final String getNextWantListenCursor() {
        return this.b;
    }

    public final String getQueryId() {
        return this.d;
    }

    public final List<KtvMusic> getSongs() {
        return this.a;
    }

    public GetListenSongListResponse() {
        this(null, null, 0L, "");
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("songs", 1, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(1150));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("next_want_listen_cursor", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("next_recommend_list_cursor", 3, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk4 = new C21247917yk("query_id", 4, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetListenSongListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetListenSongListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(GetListenSongListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetListenSongListResponse(ProtoReader reader) {
        this(null, null, 0L, "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public GetListenSongListResponse(List<KtvMusic> list, String str, long j, String queryId) {
        Intrinsics.checkNotNullParameter(queryId, "queryId");
        this.a = list;
        this.b = str;
        this.c = j;
        this.d = queryId;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
