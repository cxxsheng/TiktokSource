package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetSungSongListResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("list_info")
    public List<SungSongInfo> c;

    @SerializedName("sung_song_count")
    public long d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetSungSongListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final long getSungSongCount() {
        return this.d;
    }

    public final List<SungSongInfo> getSungSongInfos() {
        return this.c;
    }

    public GetSungSongListResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("list_info", 1, new C1607280rop(new C21247617yh("webcast.api.ktv.GetSungSongListResponse.ResponseData.SungSongInfo")), AFLambdaS301S0000000_5.get$arr$(LivePhotoEditExperiments.DEFAULT)), new C21247917yk("sung_song_count", 3, C0A2Z.LIZJ, null), new C21247917yk("has_more", 2, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetSungSongListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetSungSongListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GetSungSongListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
