package com.bytedance.android.live.soloktv.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PersonalKaraokeAnchorGetSongInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("song")
    public final KtvMusic a;

    @SerializedName("sung_count")
    public final Long b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalKaraokeAnchorGetSongInfoResponse)) {
            return false;
        }
        PersonalKaraokeAnchorGetSongInfoResponse personalKaraokeAnchorGetSongInfoResponse = (PersonalKaraokeAnchorGetSongInfoResponse) obj;
        return Intrinsics.areEqual(this.a, personalKaraokeAnchorGetSongInfoResponse.a) && Intrinsics.areEqual(this.b, personalKaraokeAnchorGetSongInfoResponse.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        KtvMusic ktvMusic = this.a;
        int iHashCode = (ktvMusic == null ? 0 : ktvMusic.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PersonalKaraokeAnchorGetSongInfoResponse(song=");
        sb.append(this.a);
        sb.append(", sungCount=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final KtvMusic getSong() {
        return this.a;
    }

    public final Long getSungCount() {
        return this.b;
    }

    public PersonalKaraokeAnchorGetSongInfoResponse() {
        this(null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("song", 1, new C21247617yh("webcast.data.KtvSongStruct"), AFLambdaS301S0000000_5.get$arr$(689)), new C21247917yk("sung_count", 2, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PersonalKaraokeAnchorGetSongInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.PersonalKaraokeAnchorGetSongInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(PersonalKaraokeAnchorGetSongInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PersonalKaraokeAnchorGetSongInfoResponse(ProtoReader reader) {
        this(null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public PersonalKaraokeAnchorGetSongInfoResponse(KtvMusic ktvMusic, Long l) {
        this.a = ktvMusic;
        this.b = l;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
