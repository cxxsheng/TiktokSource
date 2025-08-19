package com.bytedance.android.livesdk.chatroom.replay.interactionmsg;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayMessageTracer {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SubTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SubTag[] $VALUES;
        public static final SubTag Comment;
        public static final SubTag Danmaku;
        public static final SubTag Seek;
        public final String tag;

        public static EnumEntries<SubTag> getEntries() {
            return $ENTRIES;
        }

        public final String getTag() {
            return this.tag;
        }

        public static SubTag[] values() {
            return (SubTag[]) $VALUES.clone();
        }

        static {
            SubTag subTag = new SubTag("Danmaku", 0, "Danmaku");
            Danmaku = subTag;
            SubTag subTag2 = new SubTag("Comment", 1, "Comment");
            Comment = subTag2;
            SubTag subTag3 = new SubTag("Seek", 2, "Seek");
            Seek = subTag3;
            SubTag[] subTagArr = {subTag, subTag2, subTag3};
            $VALUES = subTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(subTagArr);
        }

        public static SubTag valueOf(String str) {
            return (SubTag) Enum.valueOf(SubTag.class, str);
        }

        public SubTag(String str, int i, String str2) {
            this.tag = str2;
        }
    }

    @JvmStatic
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSMessage_");
        sb.append(SubTag.Comment.getTag());
        ALogger.i(StringBuilderCache.release(sb), info);
    }

    @JvmStatic
    public static final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSMessage_");
        sb.append(SubTag.Danmaku.getTag());
        ALogger.i(StringBuilderCache.release(sb), info);
    }

    @JvmStatic
    public static final void LIZJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSMessage_");
        sb.append(SubTag.Seek.getTag());
        ALogger.i(StringBuilderCache.release(sb), info);
    }
}
