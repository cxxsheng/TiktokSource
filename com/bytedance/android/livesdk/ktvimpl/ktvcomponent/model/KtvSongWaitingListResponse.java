package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model;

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
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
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
public final class KtvSongWaitingListResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("users")
    public List<KtvSongWaitingUser> b;

    @SerializedName("has_more")
    public Boolean c;

    @SerializedName("next_cursor")
    public String d;

    @SerializedName("total_count")
    public Long e;

    @SerializedName("own_user")
    public KtvSongWaitingUser f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Boolean getHasMore() {
        return this.c;
    }

    public final String getNextCursor() {
        return this.d;
    }

    public final KtvSongWaitingUser getOwnUser() {
        return this.f;
    }

    public final List<KtvSongWaitingUser> getSongWaitingUserList() {
        return this.b;
    }

    public final Long getTotalCount() {
        return this.e;
    }

    public KtvSongWaitingListResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = Boolean.FALSE;
        this.e = 0L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("users", 1, new C1607280rop(new C21247617yh("webcast.data.SongWaitingUser")), AFLambdaS301S0000000_5.get$arr$(1152));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("next_cursor", 3, C260390A2g.LIZJ, null), new C21247917yk("total_count", 4, C0A2Z.LIZJ, null), new C21247917yk("own_user", 5, new C21247617yh("webcast.data.SongWaitingUser"), AFLambdaS301S0000000_5.get$arr$(1151)), new C21247917yk("has_more", 2, C260360A2d.LIZJ, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvSongWaitingListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetSongWaitingListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(KtvSongWaitingListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvSongWaitingListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = Boolean.FALSE;
        this.e = 0L;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }
}
