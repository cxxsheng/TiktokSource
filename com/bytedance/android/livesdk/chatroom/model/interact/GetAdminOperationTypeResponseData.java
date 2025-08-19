package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2558109tY;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.windowsprompt.WindowsPrompt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetAdminOperationTypeResponseData implements InterfaceC2508409lX {
    public static final C2558109tY Companion = new Object() { // from class: X.09tY
    };
    public static final InterfaceC21248117ym<GetAdminOperationTypeResponseData> META;
    public static final InterfaceC21252217zR meta_operation_type;
    public static final InterfaceC21252217zR meta_windows_prompt;

    @SerializedName("operation_type")
    public long _operationType;

    @SerializedName("windows_prompt")
    public WindowsPrompt _windowsPrompts;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetAdminOperationTypeResponseData(ProtoReader reader) {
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

    public final long getOperationType() {
        return this._operationType;
    }

    public final WindowsPrompt getWindowsPrompts() {
        return this._windowsPrompts;
    }

    public final long get_operationType() {
        return this._operationType;
    }

    public final WindowsPrompt get_windowsPrompts() {
        return this._windowsPrompts;
    }

    public final void setOperationType(long j) {
        this._operationType = j;
    }

    public final void setWindowsPrompts(WindowsPrompt windowsPrompt) {
        this._windowsPrompts = windowsPrompt;
    }

    public final void set_operationType(long j) {
        this._operationType = j;
    }

    public final void set_windowsPrompts(WindowsPrompt windowsPrompt) {
        this._windowsPrompts = windowsPrompt;
    }

    public GetAdminOperationTypeResponseData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tY] */
    static {
        C21247917yk c21247917yk = new C21247917yk("operation_type", 1, C0A2Z.LIZJ, null);
        meta_operation_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("windows_prompt", 2, new C21247617yh("webcast.api.interaction.WindowsPrompt"), AFLambdaS301S0000000_5.get$arr$(886));
        meta_windows_prompt = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetAdminOperationTypeResponseData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.GetAdminOperationTypeResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GetAdminOperationTypeResponseData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
