package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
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
public final class KtvPreviewSongsResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("songs")
    public List<KtvMusic> b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final List<KtvMusic> getSongs() {
        return this.b;
    }

    public KtvPreviewSongsResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new ArrayList();
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("songs", 1, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvPreviewSongsResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetKTVColdStartingSongListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(KtvPreviewSongsResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvPreviewSongsResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new ArrayList();
        reflectiveFlexDataNode.initWith(reader, c);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }
}
