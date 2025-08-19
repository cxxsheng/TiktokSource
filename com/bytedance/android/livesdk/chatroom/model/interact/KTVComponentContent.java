package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2562409uF;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KTVComponentContent extends FlexModelBase<IKTVComponentContent> implements IKTVComponentContent, InterfaceC2508409lX, C07WH {
    public static final C2562409uF Companion = new C2562409uF();
    public static final InterfaceC21248117ym<KTVComponentContent> META;
    public static final InterfaceC21252217zR meta_KTVComponentSwitchStatus;

    @SerializedName("KTVComponentSwitchStatus")
    public int status;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KTVComponentContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IKTVComponentContent
    public void setStatus(int i) {
        getDataNode().set(meta_KTVComponentSwitchStatus, Integer.valueOf(i));
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchStatus[] $VALUES;
        public static final SwitchStatus SWITCH_OFF;
        public static final SwitchStatus SWITCH_ON;
        public static final SwitchStatus SWITCH_UNSET;
        public final int value;

        public static EnumEntries<SwitchStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SwitchStatus[] values() {
            return (SwitchStatus[]) $VALUES.clone();
        }

        static {
            SwitchStatus switchStatus = new SwitchStatus("SWITCH_UNSET", 0, 0);
            SWITCH_UNSET = switchStatus;
            SwitchStatus switchStatus2 = new SwitchStatus("SWITCH_ON", 1, 1);
            SWITCH_ON = switchStatus2;
            SwitchStatus switchStatus3 = new SwitchStatus("SWITCH_OFF", 2, 2);
            SWITCH_OFF = switchStatus3;
            SwitchStatus[] switchStatusArr = {switchStatus, switchStatus2, switchStatus3};
            $VALUES = switchStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(switchStatusArr);
        }

        public static SwitchStatus valueOf(String str) {
            return (SwitchStatus) Enum.valueOf(SwitchStatus.class, str);
        }

        public SwitchStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public KTVComponentContent() {
        super(IKTVComponentContent.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IKTVComponentContent
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_KTVComponentSwitchStatus, Integer.valueOf(SwitchStatus.SWITCH_UNSET.getValue()))).intValue();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("KTVComponentSwitchStatus", 1, C260330A2a.LIZJ, null);
        meta_KTVComponentSwitchStatus = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KTVComponentContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KTVComponentContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(KTVComponentContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
