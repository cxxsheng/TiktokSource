package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SSRDataDecodingFormat {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SSRDataDecodingFormat[] $VALUES;

    @SerializedName("0")
    public static final SSRDataDecodingFormat DECODE_TYPE_BASE64;

    public static EnumEntries<SSRDataDecodingFormat> getEntries() {
        return $ENTRIES;
    }

    public static SSRDataDecodingFormat[] values() {
        return (SSRDataDecodingFormat[]) $VALUES.clone();
    }

    static {
        SSRDataDecodingFormat sSRDataDecodingFormat = new SSRDataDecodingFormat("DECODE_TYPE_BASE64", 0);
        DECODE_TYPE_BASE64 = sSRDataDecodingFormat;
        SSRDataDecodingFormat[] sSRDataDecodingFormatArr = {sSRDataDecodingFormat};
        $VALUES = sSRDataDecodingFormatArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sSRDataDecodingFormatArr);
    }

    public static SSRDataDecodingFormat valueOf(String str) {
        return (SSRDataDecodingFormat) Enum.valueOf(SSRDataDecodingFormat.class, str);
    }

    public SSRDataDecodingFormat(String str, int i) {
    }
}
