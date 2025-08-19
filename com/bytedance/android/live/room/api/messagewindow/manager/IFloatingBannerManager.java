package com.bytedance.android.live.room.api.messagewindow.manager;

import android.view.View;
import android.view.ViewGroup;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IFloatingBannerManager {
    ViewGroup LIZ();

    void gj(View view);

    void hj(View view, View view2, Element element);

    void v5(View view);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Element {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Element[] $VALUES;
        public static final Element EntryAnim;
        public static final Element PublicScreen;

        public static EnumEntries<Element> getEntries() {
            return $ENTRIES;
        }

        public static Element[] values() {
            return (Element[]) $VALUES.clone();
        }

        static {
            Element element = new Element("PublicScreen", 0);
            PublicScreen = element;
            Element element2 = new Element("EntryAnim", 1);
            EntryAnim = element2;
            Element[] elementArr = {element, element2};
            $VALUES = elementArr;
            $ENTRIES = EnumEntriesKt.enumEntries(elementArr);
        }

        public static Element valueOf(String str) {
            return (Element) Enum.valueOf(Element.class, str);
        }

        public Element(String str, int i) {
        }
    }
}
