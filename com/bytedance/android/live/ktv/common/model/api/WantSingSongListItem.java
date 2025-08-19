package com.bytedance.android.live.ktv.common.model.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MultiChorusSongItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class WantSingSongListItem implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final HashMap<String, IImageModel> a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("song")
    public KtvMusic c;

    @SerializedName("multi_chorus_song_item")
    public MultiChorusSongItem d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final MultiChorusSongItem getMultiChorusSongItem() {
        return this.d;
    }

    public final KtvMusic getSong() {
        return this.c;
    }

    public final HashMap<String, IImageModel> getChorusUserAvatarMap() {
        return this.a;
    }

    public WantSingSongListItem() {
        this.a = new HashMap<>();
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("song", 1, new C21247617yh("webcast.data.KtvSongStruct"), AFLambdaS301S0000000_5.get$arr$(534)), new C21247917yk("multi_chorus_song_item", 2, new C21247617yh("webcast.data.MultiChorusSongItem"), AFLambdaS301S0000000_5.get$arr$(533))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WantSingSongListItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.WantToSingSongListResponse.SongListItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        e = new C21247717yi(WantSingSongListItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WantSingSongListItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = new HashMap<>();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
