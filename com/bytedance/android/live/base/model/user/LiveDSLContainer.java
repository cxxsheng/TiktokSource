package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263040ACl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LiveDSLContainer implements InterfaceC2508409lX {
    public static final C263040ACl Companion = new Object() { // from class: X.0ACl
    };
    public static final InterfaceC21248117ym<LiveDSLContainer> META;
    public static final InterfaceC21252217zR meta_dsl_detail;

    @SerializedName("dsl_detail")
    public LiveDSLModel _dslModel;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveDSLContainer(ProtoReader reader) {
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

    public final LiveDSLModel getDslModel() {
        return this._dslModel;
    }

    public final LiveDSLModel get_dslModel() {
        return this._dslModel;
    }

    public final void setDslModel(LiveDSLModel liveDSLModel) {
        this._dslModel = liveDSLModel;
    }

    public final void set_dslModel(LiveDSLModel liveDSLModel) {
        this._dslModel = liveDSLModel;
    }

    public LiveDSLContainer() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ACl] */
    static {
        C21247917yk c21247917yk = new C21247917yk("dsl_detail", 1, new C21247617yh("webcast.data.DSLDetail"), AFLambdaS301S0000000_5.get$arr$(346));
        meta_dsl_detail = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveDSLContainer.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DSLContainer");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(LiveDSLContainer.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
