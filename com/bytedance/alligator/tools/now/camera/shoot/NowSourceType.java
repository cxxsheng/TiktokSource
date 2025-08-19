package com.bytedance.alligator.tools.now.camera.shoot;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class NowSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowSourceType[] $VALUES;
    public static final NowSourceType NotesAudio;
    public static final NowSourceType NotesPicture;
    public static final NowSourceType ShootPicture;
    public static final NowSourceType UploadPicture;
    public final String content;
    public final boolean fromUpload;
    public final boolean isNormalMoment;
    public final boolean isNormalUpload;
    public final boolean isNotes;
    public final boolean supportEditText;
    public final boolean supportSetting;

    public NowSourceType() {
        throw null;
    }

    public static EnumEntries<NowSourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getFromUpload() {
        return this.fromUpload;
    }

    public final boolean getSupportEditText() {
        return this.supportEditText;
    }

    public final boolean getSupportSetting() {
        return this.supportSetting;
    }

    public final boolean isNormalMoment() {
        return this.isNormalMoment;
    }

    public final boolean isNormalUpload() {
        return this.isNormalUpload;
    }

    public final boolean isNotes() {
        return this.isNotes;
    }

    public static NowSourceType[] values() {
        return (NowSourceType[]) $VALUES.clone();
    }

    static {
        NowSourceType nowSourceType = new NowSourceType("ShootPicture", 0, UGCMonitor.TYPE_PHOTO, false, false, false, false, false, false, 126, null);
        ShootPicture = nowSourceType;
        NowSourceType nowSourceType2 = new NowSourceType("UploadPicture", 1, "upload", false, true, true, false, false, false, 114, null);
        UploadPicture = nowSourceType2;
        NowSourceType nowSourceType3 = new NowSourceType("NotesPicture", 2, "notes", false, false, false, false, false, true, 12, null);
        NotesPicture = nowSourceType3;
        NowSourceType nowSourceType4 = new NowSourceType("NotesAudio", 3, "voice", false, false, false, false, false, true, 12, null);
        NotesAudio = nowSourceType4;
        NowSourceType[] nowSourceTypeArr = {nowSourceType, nowSourceType2, nowSourceType3, nowSourceType4};
        $VALUES = nowSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nowSourceTypeArr);
    }

    public static NowSourceType valueOf(String str) {
        return (NowSourceType) Enum.valueOf(NowSourceType.class, str);
    }

    public NowSourceType(String str, int i, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i2 & 2) != 0 ? true : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        z3 = (i2 & 8) != 0 ? false : z3;
        z4 = (i2 & 16) != 0 ? true : z4;
        z5 = (i2 & 32) != 0 ? true : z5;
        z6 = (i2 & 64) != 0 ? false : z6;
        this.content = str2;
        this.isNormalMoment = z;
        this.isNormalUpload = z2;
        this.fromUpload = z3;
        this.supportEditText = z4;
        this.supportSetting = z5;
        this.isNotes = z6;
    }
}
