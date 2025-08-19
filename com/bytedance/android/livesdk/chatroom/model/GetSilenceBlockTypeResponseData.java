package com.bytedance.android.livesdk.chatroom.model;

import X.C0A0R;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetSilenceBlockTypeResponseData implements InterfaceC2508409lX {
    public static final C0A0R Companion = new C0A0R();
    public static final InterfaceC21248117ym<GetSilenceBlockTypeResponseData> META;
    public static final InterfaceC21252217zR meta_block_type;
    public static final InterfaceC21252217zR meta_toast_text;

    @SerializedName("block_type")
    public long _blockType;

    @SerializedName("toast_text")
    public String _toastText;
    public transient FlexDataNode dataNode;
    public long latestTimestamp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetSilenceBlockTypeResponseData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final long getBlockType() {
        return this._blockType;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getToastText() {
        return this._toastText;
    }

    public final long get_blockType() {
        return this._blockType;
    }

    public final String get_toastText() {
        return this._toastText;
    }

    public final void setBlockType(long j) {
        this._blockType = j;
    }

    public final void setToastText(String str) {
        this._toastText = str;
    }

    public final void set_blockType(long j) {
        this._blockType = j;
    }

    public final void set_toastText(String str) {
        this._toastText = str;
    }

    public final long getLatestTimestamp() {
        return this.latestTimestamp;
    }

    public GetSilenceBlockTypeResponseData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean isValid() {
        if (System.currentTimeMillis() - this.latestTimestamp < PageSessionHandleDelay.DEFAULT) {
            return true;
        }
        return false;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("block_type", 1, C0A2Z.LIZJ, null);
        meta_block_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast_text", 2, C260390A2g.LIZJ, null);
        meta_toast_text = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetSilenceBlockTypeResponseData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.GetSilenceBlockTypeResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GetSilenceBlockTypeResponseData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLatestTimestamp(long j) {
        this.latestTimestamp = j;
    }
}
