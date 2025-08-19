package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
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
public final class WantToSingSongListResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("items")
    public List<WantSingSongListItem> b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("next_cursor")
    public String d;

    @SerializedName("total_count")
    public long e;

    @SerializedName("multi_chorus_song_list_item")
    public MultiChorusSongListItem f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final MultiChorusSongListItem getMultiChorusSongListItem() {
        return this.f;
    }

    public final String getNextCursor() {
        return this.d;
    }

    public final long getTotalCount() {
        return this.e;
    }

    public WantToSingSongListResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new ArrayList();
        this.d = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("items", 1, new C1607280rop(new C21247617yh("webcast.api.ktv.WantToSingSongListResponse.SongListItem")), AFLambdaS301S0000000_5.get$arr$(535));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("next_cursor", 3, C260390A2g.LIZJ, null), new C21247917yk("total_count", 4, C0A2Z.LIZJ, null), new C21247917yk("multi_chorus_song_list_item", 5, new C21247617yh("webcast.data.MultiChorusSongListItem"), AFLambdaS301S0000000_5.get$arr$(536)), new C21247917yk("has_more", 2, C260360A2d.LIZJ, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WantToSingSongListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.WantToSingSongListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(WantToSingSongListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WantToSingSongListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new ArrayList();
        this.d = "";
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
