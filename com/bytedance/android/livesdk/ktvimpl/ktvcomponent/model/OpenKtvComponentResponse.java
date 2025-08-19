package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model;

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
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class OpenKtvComponentResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("open_audience_add_song_switch")
    public Boolean b;

    @SerializedName("open_audience_multi_chorus_switch")
    public Boolean c;

    @SerializedName("can_auto_turn_on_sing_challenge")
    public Boolean d;

    @SerializedName("open_stage_hide_lyrics_switch")
    public Boolean e;

    @SerializedName("open_realtime_chorus_switch")
    public Boolean f;

    public final Boolean getAudienceSingEnable() {
        return this.b;
    }

    public final Boolean getAutoOpenChallenge() {
        return this.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Boolean getMultiChorusEnable() {
        return this.c;
    }

    public OpenKtvComponentResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        Boolean bool = Boolean.FALSE;
        this.b = bool;
        this.c = bool;
        this.d = bool;
        this.e = bool;
        this.f = bool;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("open_audience_add_song_switch", 1, c260360A2d, null), new C21247917yk("can_auto_turn_on_sing_challenge", 3, c260360A2d, null), new C21247917yk("open_stage_hide_lyrics_switch", 4, c260360A2d, null), new C21247917yk("open_realtime_chorus_switch", 5, c260360A2d, null), new C21247917yk("open_audience_multi_chorus_switch", 2, c260360A2d, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenKtvComponentResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.OpenKTVComponentResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(OpenKtvComponentResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenKtvComponentResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        Boolean bool = Boolean.FALSE;
        this.b = bool;
        this.c = bool;
        this.d = bool;
        this.e = bool;
        this.f = bool;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
