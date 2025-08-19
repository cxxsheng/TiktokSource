package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C260950A4k;
import X.C260960A4l;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicAudienceSetting extends FlexModelBase<ILinkmicAudienceSetting> implements ILinkmicAudienceSetting, InterfaceC2508409lX, C07WH {
    public static final C260960A4l Companion = new C260960A4l();
    public static final InterfaceC21248117ym<LinkmicAudienceSetting> META;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_value;

    @SerializedName("key")
    public Integer key;

    @SerializedName("value")
    public LinkmicAudienceSettingValue value;
    public NullableCachedModelProperty<LinkmicAudienceSettingValue> valueDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting
    public Integer getKey() {
        return (Integer) getDataNode().get(meta_key, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting
    public LinkmicAudienceSettingValue getValue() {
        return this.valueDelegate.getValue();
    }

    public void setKey(Integer num) {
        getDataNode().set(meta_key, num);
    }

    public void setValue(LinkmicAudienceSettingValue linkmicAudienceSettingValue) {
        this.valueDelegate.setValue(linkmicAudienceSettingValue);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes52.dex */
    public static final class LinkmicAudienceSettingKey {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicAudienceSettingKey[] $VALUES;
        public static final LinkmicAudienceSettingKey ENABLE_CROSS_LINK_BACK_TO_VIDEO;
        public static final LinkmicAudienceSettingKey ENABLE_DELEGATED_TO_FRIENDS;
        public static final LinkmicAudienceSettingKey ENABLE_DELEGATED_TO_FRIENDS_ACQUAINTANCE;
        public static final LinkmicAudienceSettingKey ENABLE_FASTMATCH_SHAKE;
        public static final LinkmicAudienceSettingKey ENABLE_KTV_MIDI;
        public static final LinkmicAudienceSettingKey ENABLE_MIC_DRESS_BUTTON;
        public static final LinkmicAudienceSettingKey LIVE_ROOM_FORBIDDEN_SHAKE;
        public static final LinkmicAudienceSettingKey UNKOWN;
        public int value;

        public static EnumEntries<LinkmicAudienceSettingKey> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LinkmicAudienceSettingKey[] values() {
            return (LinkmicAudienceSettingKey[]) $VALUES.clone();
        }

        static {
            LinkmicAudienceSettingKey linkmicAudienceSettingKey = new LinkmicAudienceSettingKey("UNKOWN", 0, 0);
            UNKOWN = linkmicAudienceSettingKey;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey2 = new LinkmicAudienceSettingKey("ENABLE_DELEGATED_TO_FRIENDS", 1, 1);
            ENABLE_DELEGATED_TO_FRIENDS = linkmicAudienceSettingKey2;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey3 = new LinkmicAudienceSettingKey("ENABLE_DELEGATED_TO_FRIENDS_ACQUAINTANCE", 2, 2);
            ENABLE_DELEGATED_TO_FRIENDS_ACQUAINTANCE = linkmicAudienceSettingKey3;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey4 = new LinkmicAudienceSettingKey("ENABLE_FASTMATCH_SHAKE", 3, 3);
            ENABLE_FASTMATCH_SHAKE = linkmicAudienceSettingKey4;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey5 = new LinkmicAudienceSettingKey("LIVE_ROOM_FORBIDDEN_SHAKE", 4, 4);
            LIVE_ROOM_FORBIDDEN_SHAKE = linkmicAudienceSettingKey5;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey6 = new LinkmicAudienceSettingKey("ENABLE_MIC_DRESS_BUTTON", 5, 7);
            ENABLE_MIC_DRESS_BUTTON = linkmicAudienceSettingKey6;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey7 = new LinkmicAudienceSettingKey("ENABLE_KTV_MIDI", 6, 8);
            ENABLE_KTV_MIDI = linkmicAudienceSettingKey7;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey8 = new LinkmicAudienceSettingKey("ENABLE_CROSS_LINK_BACK_TO_VIDEO", 7, 9);
            ENABLE_CROSS_LINK_BACK_TO_VIDEO = linkmicAudienceSettingKey8;
            LinkmicAudienceSettingKey[] linkmicAudienceSettingKeyArr = {linkmicAudienceSettingKey, linkmicAudienceSettingKey2, linkmicAudienceSettingKey3, linkmicAudienceSettingKey4, linkmicAudienceSettingKey5, linkmicAudienceSettingKey6, linkmicAudienceSettingKey7, linkmicAudienceSettingKey8};
            $VALUES = linkmicAudienceSettingKeyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicAudienceSettingKeyArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static LinkmicAudienceSettingKey valueOf(String str) {
            return (LinkmicAudienceSettingKey) Enum.valueOf(LinkmicAudienceSettingKey.class, str);
        }

        public LinkmicAudienceSettingKey(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicAudienceSettingValue extends FlexModelBase<ILinkmicAudienceSettingValue> implements ILinkmicAudienceSettingValue, InterfaceC2508409lX, C07WH {
        public static final C260950A4k Companion = new C260950A4k();
        public static final InterfaceC21248117ym<LinkmicAudienceSettingValue> META;
        public static final InterfaceC21252217zR meta_extra;
        public static final InterfaceC21252217zR meta_status;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public String extra;

        @SerializedName("status")
        public Integer linkmicAudienceSettingValue;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicAudienceSettingValue(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue
        public String getExtra() {
            return (String) getDataNode().get(meta_extra, null);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue
        public Integer getLinkmicAudienceSettingValue() {
            return (Integer) getDataNode().get(meta_status, null);
        }

        public void setExtra(String str) {
            getDataNode().set(meta_extra, str);
        }

        public void setLinkmicAudienceSettingValue(Integer num) {
            getDataNode().set(meta_status, num);
        }

        public LinkmicAudienceSettingValue() {
            super(ILinkmicAudienceSettingValue.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
            meta_status = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 2, C260390A2g.LIZJ, null);
            meta_extra = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicAudienceSettingValue.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudienceSettingValue");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(LinkmicAudienceSettingValue.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final Type meta_value$_anonymous_() {
        LinkmicAudienceSettingValue.Companion.getClass();
        return LinkmicAudienceSettingValue.META;
    }

    public LinkmicAudienceSetting() {
        super(ILinkmicAudienceSetting.class);
        this.valueDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_value, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("key", 1, C260330A2a.LIZJ, null);
        meta_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("value", 2, new C21247617yh("webcast.data.LinkmicAudienceSettingValue"), new AObjectS15S0000000_5(140));
        meta_value = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicAudienceSetting.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudienceSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkmicAudienceSetting.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicAudienceSetting(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.valueDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_value, null);
        getDataNode().initWith(reader, META);
    }
}
