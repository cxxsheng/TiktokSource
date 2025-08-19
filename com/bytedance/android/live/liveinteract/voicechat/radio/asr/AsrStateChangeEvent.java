package com.bytedance.android.live.liveinteract.voicechat.radio.asr;

import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AsrStateChangeEvent {

    @SerializedName("type")
    public Type LIZ;

    @SerializedName("textMsg")
    public String LIZIZ;

    @SerializedName("isConnected")
    public Boolean LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type implements IResultCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Failed;
        public static final Type Finished;
        public static final Type GetAudioFile;
        public static final Type GetPartialResulted;
        public static final Type GetResulted;
        public static final Type Started;
        public static final Type WebSocketStateChanged;
        public final int value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
        public int getCode() {
            return this.value;
        }

        public final int getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("Started", 0, 100);
            Started = type;
            Type type2 = new Type("GetResulted", 1, 101);
            GetResulted = type2;
            Type type3 = new Type("Finished", 2, 102);
            Finished = type3;
            Type type4 = new Type("Failed", 3, 103);
            Failed = type4;
            Type type5 = new Type("WebSocketStateChanged", 4, 104);
            WebSocketStateChanged = type5;
            Type type6 = new Type("GetPartialResulted", 5, 105);
            GetPartialResulted = type6;
            Type type7 = new Type("GetAudioFile", 6, 106);
            GetAudioFile = type7;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final JSONObject LIZJ() throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject = new JSONObject();
        Type type = this.LIZ;
        if (type != null) {
            numValueOf = Integer.valueOf(type.getCode());
        } else {
            numValueOf = null;
        }
        jSONObject.put("type", numValueOf);
        jSONObject.put("textMsg", this.LIZIZ);
        jSONObject.put("isConnected", this.LIZJ);
        return jSONObject;
    }

    public final void LIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZIZ(Type type) {
        this.LIZ = type;
    }
}
