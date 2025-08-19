package com.bytedance.android.livesdk.ktvimpl.multichorus.model;

import X.C0A53;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvMultiChorusSyncData implements InterfaceC2508409lX {
    public static final C0A53 Companion = new Object() { // from class: X.0A53
    };
    public static final InterfaceC21248117ym<KtvMultiChorusSyncData> META;
    public static final InterfaceC21252217zR meta_update_msg;

    @SerializedName("update_msg")
    public MultiChorusUpdateMessage _multiChorusUpdateMessage;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMultiChorusSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final MultiChorusUpdateMessage getMultiChorusUpdateMessage() {
        return this._multiChorusUpdateMessage;
    }

    public final MultiChorusUpdateMessage get_multiChorusUpdateMessage() {
        return this._multiChorusUpdateMessage;
    }

    public final void setMultiChorusUpdateMessage(MultiChorusUpdateMessage multiChorusUpdateMessage) {
        this._multiChorusUpdateMessage = multiChorusUpdateMessage;
    }

    public final void set_multiChorusUpdateMessage(MultiChorusUpdateMessage multiChorusUpdateMessage) {
        this._multiChorusUpdateMessage = multiChorusUpdateMessage;
    }

    public KtvMultiChorusSyncData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A53] */
    static {
        C21247917yk c21247917yk = new C21247917yk("update_msg", 1, new C21247617yh("webcast.data.MultiChorusUpdateMessage"), AFLambdaS301S0000000_5.get$arr$(1159));
        meta_update_msg = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvMultiChorusSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvMultiChorusSyncData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(KtvMultiChorusSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
