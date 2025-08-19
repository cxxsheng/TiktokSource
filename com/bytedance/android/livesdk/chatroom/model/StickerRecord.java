package com.bytedance.android.livesdk.chatroom.model;

import X.C0A25;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.gamelive.StickerRecord")
/* loaded from: classes51.dex */
public final class StickerRecord implements InterfaceC2508409lX {
    public static final C0A25 Companion = new C0A25();
    public static final InterfaceC21248117ym<StickerRecord> META;
    public static final InterfaceC21252217zR meta_record_id;
    public static final InterfaceC21252217zR meta_sticker_type;

    @SerializedName("record_id")
    public String _id;

    @SerializedName("sticker_type")
    public int _type;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getId() {
        return this._id;
    }

    public final int getType() {
        return this._type;
    }

    public final String get_id() {
        return this._id;
    }

    public final int get_type() {
        return this._type;
    }

    public final void setId(String str) {
        this._id = str;
    }

    public final void setType(int i) {
        this._type = i;
    }

    public final void set_id(String str) {
        this._id = str;
    }

    public final void set_type(int i) {
        this._type = i;
    }

    public StickerRecord() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._id = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("sticker_type", 1, C260330A2a.LIZJ, null);
        meta_sticker_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("record_id", 2, C260390A2g.LIZJ, null);
        meta_record_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StickerRecord.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gamelive.StickerRecord");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(StickerRecord.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerRecord(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._id = "";
        getDataNode().initWith(reader, META);
    }
}
