package com.bytedance.android.livesdk.interactivity.interactive;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2421509Uc;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class VSMessageBoardCommentLikeResponseData implements InterfaceC2508409lX {
    public static final C2421509Uc Companion = new Object() { // from class: X.09Uc
    };
    public static final InterfaceC21248117ym<VSMessageBoardCommentLikeResponseData> META;
    public static final InterfaceC21252217zR meta_thumbup_list;

    @SerializedName("thumbup_list")
    public Map<Long, Boolean> _thumbUpList;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSMessageBoardCommentLikeResponseData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._thumbUpList == null) {
            this._thumbUpList = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<Long, Boolean> getThumbUpList() {
        return this._thumbUpList;
    }

    public final Map<Long, Boolean> get_thumbUpList() {
        return this._thumbUpList;
    }

    public final void setThumbUpList(Map<Long, Boolean> map) {
        this._thumbUpList = map;
    }

    public final void set_thumbUpList(Map<Long, Boolean> map) {
        this._thumbUpList = map;
    }

    public VSMessageBoardCommentLikeResponseData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09Uc] */
    static {
        C21247917yk c21247917yk = new C21247917yk("thumbup_list", 1, new C1607300ror(C0A2Z.LIZJ, C260360A2d.LIZJ), null);
        meta_thumbup_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSMessageBoardCommentLikeResponseData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.activity.InteractThumbupResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(VSMessageBoardCommentLikeResponseData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
