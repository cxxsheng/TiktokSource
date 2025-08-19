package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Stack;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1863407Bl {
    public static final void LIZ(List<ExtendedToolbarButton> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<ExtendedToolbarButton> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof ExtendedToolbarButton.NetworkIcon) {
                it.remove();
            }
        }
    }

    public static final void LIZIZ(List list, ExtendedToolbarButton.NetworkIcon button) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(button, "button");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) it.next();
            if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
                ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton;
                if (networkIcon.r == button.r && networkIcon.q == button.q && !Intrinsics.areEqual(networkIcon.l, button.l)) {
                    it.remove();
                }
            }
        }
    }

    public static final boolean LJ(List<ExtendedToolbarButton> list, C078V toolbarManager) {
        InterfaceC1772006q3 interfaceC1772006q3;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
        for (ExtendedToolbarButton extendedToolbarButton : list) {
            C078W c078wLJIIL = toolbarManager.LJIIL(extendedToolbarButton);
            if (c078wLJIIL != null && extendedToolbarButton.a) {
                return true;
            }
            if ((c078wLJIIL instanceof C1771906q2) && (interfaceC1772006q3 = ((C1771906q2) c078wLJIIL).e) != null && interfaceC1772006q3.Mu()) {
                return true;
            }
        }
        return false;
    }

    public static final void LIZJ(List list, C078V toolbarManager) {
        C1771906q2 c1771906q2;
        boolean zMu;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C078W c078wLJIIL = toolbarManager.LJIIL((ExtendedToolbarButton) it.next());
            if ((c078wLJIIL instanceof C1771906q2) && (c1771906q2 = (C1771906q2) c078wLJIIL) != null) {
                InterfaceC1772006q3 interfaceC1772006q3 = c1771906q2.e;
                if (interfaceC1772006q3 != null) {
                    zMu = interfaceC1772006q3.Mu();
                } else {
                    zMu = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zMu);
                if (!boolValueOf.booleanValue()) {
                    boolValueOf.booleanValue();
                    it.remove();
                }
            }
        }
    }

    public static final boolean LIZLLL(List<ExtendedToolbarButton> list, ExtendedToolbarButton.NetworkIcon toolbarButton) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        for (ExtendedToolbarButton extendedToolbarButton : list) {
            if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
                ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton;
                if (Intrinsics.areEqual(networkIcon.l, toolbarButton.l) && networkIcon.q == toolbarButton.q && networkIcon.r == toolbarButton.r && Intrinsics.areEqual(networkIcon.p, toolbarButton.p)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void LJFF(List list, long j, Stack needHideButtonStack) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(needHideButtonStack, "needHideButtonStack");
        if (list.size() <= j) {
            return;
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            listIterator.next();
        }
        needHideButtonStack.clear();
        while (listIterator.hasPrevious()) {
            ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) listIterator.previous();
            if (extendedToolbarButton.c == TempStateAreaReachMessage.ELEM_TYPE.OPEN_GAME.type) {
                needHideButtonStack.push(extendedToolbarButton);
            }
            if (list.size() - needHideButtonStack.size() <= j) {
                return;
            }
        }
    }

    public static final int LJI(String id, String iconUrl, String iconName, String iconDescription, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        Iterator it = list.iterator();
        int i = -1;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) it.next();
            i++;
            if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
                ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton;
                if (Intrinsics.areEqual(networkIcon.l, id)) {
                    List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(iconUrl);
                    Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
                    networkIcon.i = listMutableListOf;
                    networkIcon.j = iconName;
                    networkIcon.p = iconDescription;
                    break;
                }
            }
        }
        return i;
    }
}
