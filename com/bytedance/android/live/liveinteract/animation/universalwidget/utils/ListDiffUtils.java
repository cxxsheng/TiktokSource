package com.bytedance.android.live.liveinteract.animation.universalwidget.utils;

import X.AbstractC664820Pvh;
import X.C0CID;
import X.C0PN8;
import X.C664550PvG;
import X.C664560PvH;
import X.C664570PvI;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ListDiffUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list, List itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (list == null) {
            return false;
        }
        if (Intrinsics.areEqual(list, itemData)) {
            return true;
        }
        if (list.size() != itemData.size()) {
            return false;
        }
        int size = itemData.size();
        for (int i = 0; i < size; i++) {
            AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) list.get(i);
            AbstractC664820Pvh abstractC664820Pvh2 = (AbstractC664820Pvh) itemData.get(i);
            if (!Intrinsics.areEqual(abstractC664820Pvh.getClass(), abstractC664820Pvh2.getClass())) {
                return false;
            }
            if ((abstractC664820Pvh2 instanceof C664550PvG) && (abstractC664820Pvh instanceof C664550PvG)) {
                C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh2;
                if (!((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ.getFanTicketDisplayStr().equals(c664550PvG.LJIIJ.LIZ.getFanTicketDisplayStr())) {
                    return false;
                }
                c664550PvG.LJIIJ.LIZLLL.get("EXT_KEY_QUICK_INTERACT_TASK");
            }
        }
        return true;
    }

    public static boolean LIZIZ(List list, List itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (list == null) {
            return false;
        }
        if (Intrinsics.areEqual(list, itemData)) {
            return true;
        }
        if (list.size() != itemData.size()) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) list.get(0);
        AbstractC664820Pvh abstractC664820Pvh2 = (AbstractC664820Pvh) itemData.get(0);
        if (!(abstractC664820Pvh instanceof C664550PvG)) {
            if (abstractC664820Pvh2 instanceof C664550PvG) {
                return false;
            }
        } else {
            if (!(abstractC664820Pvh2 instanceof C664550PvG)) {
                return false;
            }
            if (abstractC664820Pvh2 instanceof C664550PvG) {
                C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh2;
                Object obj = ((C664550PvG) abstractC664820Pvh).LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_HAMLET_AVATAR_POSITION");
                Object obj2 = null;
                if (!(obj instanceof C0PN8)) {
                    obj = null;
                }
                Object obj3 = c664550PvG.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_HAMLET_AVATAR_POSITION");
                if (obj3 instanceof C0PN8) {
                    obj2 = obj3;
                }
                if (!Intrinsics.areEqual(obj, obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(java.util.List r15, java.util.List r16) {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.utils.ListDiffUtils.LIZLLL(java.util.List, java.util.List):boolean");
    }

    public static boolean LJ(Object obj, Object obj2, Function0 function0) {
        if (obj != null && obj2 != null) {
            return ((Boolean) function0.invoke()).booleanValue();
        }
        return false;
    }

    public static boolean LIZJ(int i, int i2, List list, List itemData) {
        String str;
        boolean z;
        boolean z2;
        IImageModel image;
        List<String> urls;
        String str2;
        IImageModel image2;
        List<String> urls2;
        String str3;
        String str4;
        boolean z3;
        boolean z4;
        IImageModel image3;
        List<String> urls3;
        IImageModel image4;
        List<String> urls4;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (list == null) {
            return false;
        }
        if (Intrinsics.areEqual(list, itemData)) {
            return true;
        }
        if (list.size() != itemData.size()) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        if (i != i2) {
            return false;
        }
        AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) list.get(0);
        AbstractC664820Pvh abstractC664820Pvh2 = (AbstractC664820Pvh) itemData.get(0);
        boolean z5 = abstractC664820Pvh instanceof C664570PvI;
        if (!z5) {
            if (abstractC664820Pvh2 instanceof C664570PvI) {
                return false;
            }
        } else if (!(abstractC664820Pvh2 instanceof C664570PvI)) {
            return false;
        }
        String str5 = "";
        if (z5 && (abstractC664820Pvh2 instanceof C664570PvI)) {
            C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
            Linkmic2DAvatar linkmic2DAvatar = c664550PvG.LJIIJ.LIZ.getLinkmic2DAvatar();
            if (linkmic2DAvatar == null || (image4 = linkmic2DAvatar.getImage()) == null || (urls4 = image4.getUrls()) == null || (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls4)) == null) {
                str3 = "";
            }
            C664550PvG c664550PvG2 = (C664550PvG) abstractC664820Pvh2;
            Linkmic2DAvatar linkmic2DAvatar2 = c664550PvG2.LJIIJ.LIZ.getLinkmic2DAvatar();
            if (linkmic2DAvatar2 == null || (image3 = linkmic2DAvatar2.getImage()) == null || (urls3 = image3.getUrls()) == null || (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls3)) == null) {
                str4 = "";
            }
            Linkmic2DAvatar linkmic2DAvatar3 = c664550PvG.LJIIJ.LIZ.getLinkmic2DAvatar();
            if (linkmic2DAvatar3 != null && Intrinsics.areEqual(linkmic2DAvatar3.getEnableAvatar(), Boolean.TRUE) && str3.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            Linkmic2DAvatar linkmic2DAvatar4 = c664550PvG2.LJIIJ.LIZ.getLinkmic2DAvatar();
            if (linkmic2DAvatar4 != null && Intrinsics.areEqual(linkmic2DAvatar4.getEnableAvatar(), Boolean.TRUE) && str4.length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 != z4) {
                return false;
            }
            if (z3 && !Intrinsics.areEqual(str3, str4)) {
                return false;
            }
            C0CID c0cid = InteractiveSongContext.x;
            if (C0CID.LIZLLL(c0cid, c664550PvG.LJIIJ, i2, false, 4) != C0CID.LIZLLL(c0cid, c664550PvG2.LJIIJ, i2, false, 4)) {
                return false;
            }
        }
        if (i2 == 30) {
            if (!(abstractC664820Pvh instanceof C664560PvH)) {
                if (abstractC664820Pvh2 instanceof C664560PvH) {
                    return false;
                }
            } else {
                if (!(abstractC664820Pvh2 instanceof C664560PvH)) {
                    return false;
                }
                if (abstractC664820Pvh2 instanceof C664560PvH) {
                    C664550PvG c664550PvG3 = (C664550PvG) abstractC664820Pvh;
                    Linkmic2DAvatar linkmic2DAvatar5 = c664550PvG3.LJIIJ.LIZ.getLinkmic2DAvatar();
                    if (linkmic2DAvatar5 == null || (image2 = linkmic2DAvatar5.getImage()) == null || (urls2 = image2.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2)) == null) {
                        str = "";
                    }
                    C664550PvG c664550PvG4 = (C664550PvG) abstractC664820Pvh2;
                    Linkmic2DAvatar linkmic2DAvatar6 = c664550PvG4.LJIIJ.LIZ.getLinkmic2DAvatar();
                    if (linkmic2DAvatar6 != null && (image = linkmic2DAvatar6.getImage()) != null && (urls = image.getUrls()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null) {
                        str5 = str2;
                    }
                    Linkmic2DAvatar linkmic2DAvatar7 = c664550PvG3.LJIIJ.LIZ.getLinkmic2DAvatar();
                    if (linkmic2DAvatar7 != null && Intrinsics.areEqual(linkmic2DAvatar7.getEnableAvatar(), Boolean.TRUE) && str.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Linkmic2DAvatar linkmic2DAvatar8 = c664550PvG4.LJIIJ.LIZ.getLinkmic2DAvatar();
                    if (linkmic2DAvatar8 != null && Intrinsics.areEqual(linkmic2DAvatar8.getEnableAvatar(), Boolean.TRUE) && str5.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z != z2) {
                        return false;
                    }
                    if (z && !Intrinsics.areEqual(str, str5)) {
                        return false;
                    }
                    C0CID c0cid2 = InteractiveSongContext.x;
                    if (C0CID.LIZLLL(c0cid2, c664550PvG3.LJIIJ, i2, false, 4) != C0CID.LIZLLL(c0cid2, c664550PvG4.LJIIJ, i2, false, 4)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
