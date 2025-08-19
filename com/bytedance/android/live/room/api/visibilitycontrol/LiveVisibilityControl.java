package com.bytedance.android.live.room.api.visibilitycontrol;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes34.dex */
public @interface LiveVisibilityControl {
    float attachMarginDp() default 0.0f;

    boolean ignoreLock() default false;

    KEY key();

    boolean needDynamicControl() default false;

    boolean reverse() default false;

    Style style() default Style.HIDE;

    Type type();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class KEY {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ KEY[] $VALUES;
        public static final KEY LandscapeBlockComment;
        public static final KEY LivePlayControl;
        public static final KEY LiveProgressBar;
        public static final KEY LiveThumb;
        public final String describe;

        public static EnumEntries<KEY> getEntries() {
            return $ENTRIES;
        }

        public final String getDescribe() {
            return this.describe;
        }

        public static KEY[] values() {
            return (KEY[]) $VALUES.clone();
        }

        static {
            KEY key = new KEY("LivePlayControl", 0, "普通直播间播放、暂停按钮");
            LivePlayControl = key;
            KEY key2 = new KEY("LiveProgressBar", 1, "普通直播间进度条");
            LiveProgressBar = key2;
            KEY key3 = new KEY("LiveThumb", 2, "普通直播间拖动进度条时的遮罩层");
            LiveThumb = key3;
            KEY key4 = new KEY("LandscapeBlockComment", 3, "媒体节目融合直播间屏蔽按钮");
            LandscapeBlockComment = key4;
            KEY[] keyArr = {key, key2, key3, key4};
            $VALUES = keyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(keyArr);
        }

        public static KEY valueOf(String str) {
            return (KEY) Enum.valueOf(KEY.class, str);
        }

        public KEY(String str, int i, String str2) {
            this.describe = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style ATTACH;
        public static final Style HIDE;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("HIDE", 0);
            HIDE = style;
            Style style2 = new Style("ATTACH", 1);
            ATTACH = style2;
            Style[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ALPHA;
        public static final Type BOTTOM;
        public static final Type LEFT;
        public static final Type NONE;
        public static final Type RIGHT;
        public static final Type TOP;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("TOP", 0);
            TOP = type;
            Type type2 = new Type("BOTTOM", 1);
            BOTTOM = type2;
            Type type3 = new Type("LEFT", 2);
            LEFT = type3;
            Type type4 = new Type("RIGHT", 3);
            RIGHT = type4;
            Type type5 = new Type("NONE", 4);
            NONE = type5;
            Type type6 = new Type("ALPHA", 5);
            ALPHA = type6;
            Type[] typeArr = {type, type2, type3, type4, type5, type6};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
