package com.bytedance.android.livesdk.chatroom;

import X.C07KP;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MatchWidgetDurationMetric {
    public static final MatchWidgetDurationMetric INSTANCE = new MatchWidgetDurationMetric();
    public static final Map<Long, List<C07KP>> LIZ = new LinkedHashMap();
    public static final Map<Long, Long> LIZIZ = new LinkedHashMap();

    public final void setCold(boolean z) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ANCHOR_INFO;
        public static final Type COMMENT_INPUT;
        public static final Type EPISODE_INTERACTIVE;
        public static final Type MORE_ANCHOR;
        public static final Type PUBLIC_SCREEN;
        public static final Type TAB;
        public static final Type TITLE_BAR;
        public static final Type TOOLBAR;
        public final String widgetName;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getWidgetName() {
            return this.widgetName;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("TAB", 0, "tab");
            TAB = type;
            Type type2 = new Type("COMMENT_INPUT", 1, "comment_input");
            COMMENT_INPUT = type2;
            Type type3 = new Type("TOOLBAR", 2, "toolbar");
            TOOLBAR = type3;
            Type type4 = new Type("TITLE_BAR", 3, "title_bar");
            TITLE_BAR = type4;
            Type type5 = new Type("ANCHOR_INFO", 4, "anchor_info");
            ANCHOR_INFO = type5;
            Type type6 = new Type("MORE_ANCHOR", 5, "more_anchor");
            MORE_ANCHOR = type6;
            Type type7 = new Type("EPISODE_INTERACTIVE", 6, "episode_interactive");
            EPISODE_INTERACTIVE = type7;
            Type type8 = new Type("PUBLIC_SCREEN", 7, "public_screen");
            PUBLIC_SCREEN = type8;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.widgetName = str2;
        }
    }

    public final void startTrace(long j, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LIZIZ.containsKey(Long.valueOf(j))) {
            return;
        }
        System.currentTimeMillis();
        LIZ(j, type);
    }

    public final void endTrace(long j, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LIZIZ.containsKey(Long.valueOf(j))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C07KP c07kpLIZ = LIZ(j, type);
        if (c07kpLIZ.LIZIZ != null) {
            return;
        }
        c07kpLIZ.LIZIZ = Long.valueOf(jCurrentTimeMillis);
    }

    public static C07KP LIZ(long j, Type type) {
        List<C07KP> arrayList;
        Object next;
        Map<Long, List<C07KP>> map = LIZ;
        if (map.containsKey(Long.valueOf(j))) {
            Object obj = ((LinkedHashMap) map).get(Long.valueOf(j));
            Intrinsics.checkNotNull(obj);
            arrayList = (List) obj;
        } else {
            arrayList = new ArrayList<>();
            map.put(Long.valueOf(j), arrayList);
        }
        Iterator<T> it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C07KP) next).LIZ == type) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C07KP c07kp = (C07KP) next;
        if (c07kp == null) {
            C07KP c07kp2 = new C07KP(type);
            arrayList.add(c07kp2);
            return c07kp2;
        }
        return c07kp;
    }
}
