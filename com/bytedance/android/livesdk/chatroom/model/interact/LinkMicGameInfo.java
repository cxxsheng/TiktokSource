package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2554709t0;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicGameInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicGameInfo extends FlexModelBase<ILinkMicGameInfo> implements ILinkMicGameInfo, InterfaceC2508409lX, C07WH {
    public static final C2554709t0 Companion = new C2554709t0();
    public static final InterfaceC21248117ym<LinkMicGameInfo> META;
    public static final InterfaceC21252217zR meta_game_category;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_play_id;
    public static final InterfaceC21252217zR meta_public_stream_type;
    public static final InterfaceC21252217zR meta_running_type;

    @SerializedName("game_category")
    public String gameCategory;

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("play_id")
    public long playId;

    @SerializedName("public_stream_type")
    public int publicStreamType;

    @SerializedName("running_type")
    public int runningType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicGameInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo
    public String getGameCategory() {
        return (String) getDataNode().get(meta_game_category, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo
    public String getGameId() {
        return (String) getDataNode().get(meta_game_id, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo
    public long getPlayId() {
        return ((Long) getDataNode().get(meta_play_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo
    public int getPublicStreamType() {
        return ((Integer) getDataNode().get(meta_public_stream_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo
    public int getRunningType() {
        return ((Integer) getDataNode().get(meta_running_type, 0)).intValue();
    }

    public void setGameCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_game_category, str);
    }

    public void setGameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_game_id, str);
    }

    public void setPlayId(long j) {
        getDataNode().set(meta_play_id, Long.valueOf(j));
    }

    public void setPublicStreamType(int i) {
        getDataNode().set(meta_public_stream_type, Integer.valueOf(i));
    }

    public void setRunningType(int i) {
        getDataNode().set(meta_running_type, Integer.valueOf(i));
    }

    public LinkMicGameInfo() {
        super(ILinkMicGameInfo.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("play_id", 1, C0A2Z.LIZJ, null);
        meta_play_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        meta_game_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_category", 3, c260390A2g, null);
        meta_game_category = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("running_type", 4, c260330A2a, null);
        meta_running_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("public_stream_type", 5, c260330A2a, null);
        meta_public_stream_type = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicGameInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicGameInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicGameInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMicGameInfo(playId=");
        sb.append(getPlayId());
        sb.append(", gameId='");
        sb.append(getGameId());
        sb.append("', gameCategory='");
        sb.append(getGameCategory());
        sb.append("', runningType=");
        sb.append(getRunningType());
        sb.append(", publicStreamType=");
        sb.append(getPublicStreamType());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
