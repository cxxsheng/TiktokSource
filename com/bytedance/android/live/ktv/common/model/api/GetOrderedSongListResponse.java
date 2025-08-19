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
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MultiChorusSongItem;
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
public final class GetOrderedSongListResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("list_info")
    public List<ListInfo> b;

    @SerializedName("want_sing_count")
    public long c;

    @SerializedName("want_sing_song_threshold")
    public long d;

    @SerializedName("display_challenge_card_threshold")
    public long e;

    @SerializedName("multi_chorus_song_list_item")
    public MultiChorusSongListItem f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final List<ListInfo> getListIfs() {
        return this.b;
    }

    public final MultiChorusSongListItem getUserInfoBase() {
        return this.f;
    }

    public final long getWantSingCount() {
        return this.c;
    }

    public final long getWantSingSongThreshold() {
        return this.d;
    }

    public static final class ListInfo implements InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("music")
        public KtvMusic b;

        @SerializedName("is_self_seeing")
        public boolean c;

        @SerializedName("multi_chorus_song_item")
        public MultiChorusSongItem d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ListInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public final MultiChorusSongItem getMultiChorusSongItem() {
            return this.d;
        }

        public final KtvMusic getMusic() {
            return this.b;
        }

        public final boolean isSelfSeeing() {
            return this.c;
        }

        public ListInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("music", 1, new C21247617yh("webcast.data.KtvSongStruct"), AFLambdaS301S0000000_5.get$arr$(497)), new C21247917yk("is_self_seeing", 2, C260360A2d.LIZJ, null), new C21247917yk("multi_chorus_song_item", 3, new C21247617yh("webcast.data.MultiChorusSongItem"), AFLambdaS301S0000000_5.get$arr$(496))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ListInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetOrderedSongListResponse.ResponseData.ListInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(ListInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public GetOrderedSongListResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new ArrayList();
        this.d = -1L;
        this.e = -1L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("list_info", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.GetOrderedSongListResponse.ResponseData.ListInfo")), AFLambdaS301S0000000_5.get$arr$(494));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("display_challenge_card_threshold", 4, c0a2z, null), new C21247917yk("want_sing_count", 2, c0a2z, null), c21247917yk, new C21247917yk("multi_chorus_song_list_item", 6, new C21247617yh("webcast.data.MultiChorusSongListItem"), AFLambdaS301S0000000_5.get$arr$(495)), new C21247917yk("want_sing_song_threshold", 3, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetOrderedSongListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetOrderedSongListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(GetOrderedSongListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetOrderedSongListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new ArrayList();
        this.d = -1L;
        this.e = -1L;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
