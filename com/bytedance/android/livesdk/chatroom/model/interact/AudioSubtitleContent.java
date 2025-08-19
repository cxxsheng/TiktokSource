package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2530709p8;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AudioSubtitleContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AudioSubtitleContent extends FlexModelBase<IAudioSubtitleContent> implements IAudioSubtitleContent, InterfaceC2508409lX, C07WH {
    public static final C2530709p8 Companion = new C2530709p8();
    public static final InterfaceC21248117ym<AudioSubtitleContent> META;
    public static final InterfaceC21252217zR meta_audio_subtitle_value;
    public static final InterfaceC21252217zR meta_linkmic_subtitle_status;

    @SerializedName("audio_subtitle_value")
    public int status;

    @SerializedName("linkmic_subtitle_status")
    public LinkmicSubtitleSettingStatus subtitleStatus;
    public NullableCachedModelProperty<LinkmicSubtitleSettingStatus> subtitleStatusDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent
    public LinkmicSubtitleSettingStatus getSubtitleStatus() {
        return this.subtitleStatusDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent
    public void setStatus(int i) {
        getDataNode().set(meta_audio_subtitle_value, Long.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent
    public void setSubtitleStatus(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus) {
        this.subtitleStatusDelegate.setValue(linkmicSubtitleSettingStatus);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchStatus[] $VALUES;
        public static final SwitchStatus SWITCH_DISABLE;
        public static final SwitchStatus SWITCH_OFF;
        public static final SwitchStatus SWITCH_ON;
        public static final SwitchStatus SWITCH_UNKNOWN;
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
            SwitchStatus switchStatus = new SwitchStatus("SWITCH_UNKNOWN", 0, 0);
            SWITCH_UNKNOWN = switchStatus;
            SwitchStatus switchStatus2 = new SwitchStatus("SWITCH_ON", 1, 1);
            SWITCH_ON = switchStatus2;
            SwitchStatus switchStatus3 = new SwitchStatus("SWITCH_OFF", 2, 2);
            SWITCH_OFF = switchStatus3;
            SwitchStatus switchStatus4 = new SwitchStatus("SWITCH_DISABLE", 3, 3);
            SWITCH_DISABLE = switchStatus4;
            SwitchStatus[] switchStatusArr = {switchStatus, switchStatus2, switchStatus3, switchStatus4};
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

    public AudioSubtitleContent() {
        super(IAudioSubtitleContent.class);
        this.subtitleStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_subtitle_status, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent
    public int getStatus() {
        Integer numValueOf;
        Long l = (Long) getDataNode().get(meta_audio_subtitle_value, Long.valueOf(SwitchStatus.SWITCH_UNKNOWN.getValue()));
        if (l == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(l.intValue());
        }
        return numValueOf.intValue();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("audio_subtitle_value", 1, C0A2Z.LIZJ, null);
        meta_audio_subtitle_value = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_subtitle_status", 2, new C21247617yh("webcast.data.LinkmicSubtitleStatus"), AFLambdaS301S0000000_5.get$arr$(878));
        meta_linkmic_subtitle_status = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudioSubtitleContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudioSubtitleContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(AudioSubtitleContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioSubtitleContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.subtitleStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_subtitle_status, null);
        getDataNode().initWith(reader, META);
    }
}
