package X;

import com.bd.im.model.group.tag.DisplayTagChooseKey;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagCustomizedType;

/* renamed from: X.0vUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748530vUe {
    public static final DisplayTagSetting LIZ;
    public static final DisplayTagSetting LIZIZ;

    static {
        DisplayTagChooseKey displayTagChooseKey = DisplayTagChooseKey.ACTIVE_INFO_ITEM;
        LIZ = new DisplayTagSetting("0", displayTagChooseKey.getKey(), "", "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
        LIZIZ = new DisplayTagSetting("0", displayTagChooseKey.getKey(), "", "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
    }
}
