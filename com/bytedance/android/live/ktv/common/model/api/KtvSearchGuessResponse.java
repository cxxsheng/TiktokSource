package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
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
public final class KtvSearchGuessResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("sug_list")
    public List<GuessWord> a;

    @SerializedName("impr_id")
    public String b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvSearchGuessResponse)) {
            return false;
        }
        KtvSearchGuessResponse ktvSearchGuessResponse = (KtvSearchGuessResponse) obj;
        return Intrinsics.areEqual(this.a, ktvSearchGuessResponse.a) && Intrinsics.areEqual(this.b, ktvSearchGuessResponse.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        List<GuessWord> list = this.a;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvSearchGuessResponse(guessList=");
        sb.append(this.a);
        sb.append(", imprId=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GuessWord> getGuessList() {
        return this.a;
    }

    public final String getImprId() {
        return this.b;
    }

    public KtvSearchGuessResponse() {
        this(new ArrayList(), "");
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("sug_list", 1, new C1607280rop(new C21247617yh("webcast.api.ktv.SearchSongSugResponse.SugWord")), AFLambdaS301S0000000_5.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)), new C21247917yk("impr_id", 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvSearchGuessResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.SearchSongSugResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(KtvSearchGuessResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvSearchGuessResponse(ProtoReader reader) {
        this(new ArrayList(), "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public KtvSearchGuessResponse(List<GuessWord> list, String imprId) {
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        this.a = list;
        this.b = imprId;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
