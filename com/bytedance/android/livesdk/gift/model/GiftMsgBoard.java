package com.bytedance.android.livesdk.gift.model;

import X.C0AIP;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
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
public class GiftMsgBoard implements InterfaceC2508409lX {
    public static final C0AIP Companion = new C0AIP();
    public static final InterfaceC21248117ym<GiftMsgBoard> META;
    public static final InterfaceC21252217zR meta_for_msg_board;
    public static final InterfaceC21252217zR meta_prompt_text;
    public transient FlexDataNode dataNode;

    @SerializedName("for_msg_board")
    public boolean forMsgBoard;

    @SerializedName("prompt_text")
    public String promptText;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public GiftMsgBoard() {
        this.promptText = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("for_msg_board", 1, C260360A2d.LIZJ, null);
        meta_for_msg_board = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("prompt_text", 2, C260390A2g.LIZJ, null);
        meta_prompt_text = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftMsgBoard.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftMsgBoard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GiftMsgBoard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftMsgBoard(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.promptText = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
