package com.bytedance.android.live.liveinteract.digitavatar;

import X.C0CGU;
import X.C309430Bxq;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public abstract class AvatarGender {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarGender[] $VALUES;

    @SerializedName("Female")
    public static final AvatarGender Female;

    @SerializedName("Male")
    public static final AvatarGender Male;

    public static EnumEntries<AvatarGender> getEntries() {
        return $ENTRIES;
    }

    public abstract String getStickId();

    public static AvatarGender[] values() {
        return (AvatarGender[]) $VALUES.clone();
    }

    static {
        AvatarGender avatarGender = new AvatarGender("Male", 0) { // from class: com.bytedance.android.live.liveinteract.digitavatar.AvatarGender.Male
            @Override // com.bytedance.android.live.liveinteract.digitavatar.AvatarGender
            public String getStickId() {
                if (C309430Bxq.LJJIJL()) {
                    String str = C0CGU.LIZ;
                    return C0CGU.LIZLLL;
                }
                String str2 = C0CGU.LIZ;
                return C0CGU.LIZIZ;
            }
        };
        Male = avatarGender;
        AvatarGender avatarGender2 = new AvatarGender("Female", 1) { // from class: com.bytedance.android.live.liveinteract.digitavatar.AvatarGender.Female
            @Override // com.bytedance.android.live.liveinteract.digitavatar.AvatarGender
            public String getStickId() {
                if (C309430Bxq.LJJIJL()) {
                    String str = C0CGU.LIZ;
                    return C0CGU.LJ;
                }
                String str2 = C0CGU.LIZ;
                return C0CGU.LIZJ;
            }
        };
        Female = avatarGender2;
        AvatarGender[] avatarGenderArr = {avatarGender, avatarGender2};
        $VALUES = avatarGenderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarGenderArr);
    }

    public static AvatarGender valueOf(String str) {
        return (AvatarGender) Enum.valueOf(AvatarGender.class, str);
    }

    public AvatarGender(String str, int i) {
    }
}
