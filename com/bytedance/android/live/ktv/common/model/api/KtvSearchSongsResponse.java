package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvSearchSongsResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("has_more")
    public final boolean a;

    @SerializedName("musiclist")
    public final List<KtvMusic> b;

    @SerializedName("chorusList")
    public final List<KtvMusic> c;

    @SerializedName("search_id")
    public final String d;

    @SerializedName("query_source")
    public final Integer e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvSearchSongsResponse)) {
            return false;
        }
        KtvSearchSongsResponse ktvSearchSongsResponse = (KtvSearchSongsResponse) obj;
        return this.a == ktvSearchSongsResponse.a && Intrinsics.areEqual(this.b, ktvSearchSongsResponse.b) && Intrinsics.areEqual(this.c, ktvSearchSongsResponse.c) && Intrinsics.areEqual(this.d, ktvSearchSongsResponse.d) && Intrinsics.areEqual(this.e, ktvSearchSongsResponse.e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        List<KtvMusic> list = this.b;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<KtvMusic> list2 = this.c;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvSearchSongsResponse(hasMore=");
        sb.append(this.a);
        sb.append(", musicList=");
        sb.append(this.b);
        sb.append(", chorusList=");
        sb.append(this.c);
        sb.append(", searchId=");
        sb.append(this.d);
        sb.append(", querySource=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasMore() {
        return this.a;
    }

    public final List<KtvMusic> getMusicList() {
        return this.b;
    }

    public final Integer getQuerySource() {
        return this.e;
    }

    public final String getSearchId() {
        return this.d;
    }

    public KtvSearchSongsResponse() {
        this(false, null, null, null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("query_source", 5, C260330A2a.LIZJ, null), new C21247917yk("chorusList", 3, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)), new C21247917yk("has_more", 2, C260360A2d.LIZJ, null), new C21247917yk("musiclist", 1, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)), new C21247917yk("search_id", 4, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvSearchSongsResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.SearchSongResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(KtvSearchSongsResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvSearchSongsResponse(ProtoReader reader) {
        this(false, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public KtvSearchSongsResponse(boolean z, List<KtvMusic> list, List<KtvMusic> list2, String str, Integer num) {
        this.a = z;
        this.b = list;
        this.c = list2;
        this.d = str;
        this.e = num;
        this.f = new ReflectiveFlexDataNode(this);
    }
}
