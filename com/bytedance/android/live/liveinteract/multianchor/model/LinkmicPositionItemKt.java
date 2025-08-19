package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C21248617yr;
import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkmicPositionItemKt {
    public static final LinkmicPositionItem copy(LinkmicPositionItem linkmicPositionItem) {
        Intrinsics.checkNotNullParameter(linkmicPositionItem, "<this>");
        LinkmicPositionItem.Companion.getClass();
        LinkmicPositionItem linkmicPositionItem2 = (LinkmicPositionItem) C21248617yr.LIZLLL(LinkmicPositionItem.class);
        linkmicPositionItem2.setPosition(linkmicPositionItem.getPosition());
        linkmicPositionItem2.setStatus(linkmicPositionItem.getStatus());
        linkmicPositionItem2.setActiveName(linkmicPositionItem.getActiveName());
        linkmicPositionItem2.setVerifyStatus(linkmicPositionItem.getVerifyStatus());
        linkmicPositionItem2.setPositionType(linkmicPositionItem.getPositionType());
        return linkmicPositionItem2;
    }

    public static final boolean isChange(LinkmicPositionItem linkmicPositionItem, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(linkmicPositionItem, "<this>");
        if (iLinkPlayerInfoBridge == null) {
            return false;
        }
        if (linkmicPositionItem.getStatus() == iLinkPlayerInfoBridge.getStats() && TextUtils.equals(linkmicPositionItem.getActiveName(), iLinkPlayerInfoBridge.getActiveName()) && linkmicPositionItem.getVerifyStatus() == iLinkPlayerInfoBridge.getVerifyStatus() && linkmicPositionItem.getPositionType() == iLinkPlayerInfoBridge.getPositionType()) {
            return false;
        }
        return true;
    }

    public static final boolean isChangeIgnoreVerifyStatus(LinkmicPositionItem linkmicPositionItem, ILinkPlayerInfoBridge other) {
        Intrinsics.checkNotNullParameter(linkmicPositionItem, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (linkmicPositionItem.getStatus() == other.getStats() && TextUtils.equals(linkmicPositionItem.getActiveName(), other.getActiveName()) && linkmicPositionItem.getPositionType() == other.getPositionType()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(LinkmicPositionItem linkmicPositionItem, Object obj) {
        Intrinsics.checkNotNullParameter(linkmicPositionItem, "<this>");
        if (linkmicPositionItem == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(linkmicPositionItem.getClass(), obj.getClass())) {
            return false;
        }
        LinkmicPositionItem linkmicPositionItem2 = (LinkmicPositionItem) obj;
        if (linkmicPositionItem.getPosition() == linkmicPositionItem2.getPosition() && linkmicPositionItem.getStatus() == linkmicPositionItem2.getStatus() && linkmicPositionItem.getVerifyStatus() == linkmicPositionItem2.getVerifyStatus() && linkmicPositionItem.getPositionType() == linkmicPositionItem2.getPositionType() && TextUtils.equals(linkmicPositionItem.getActiveName(), linkmicPositionItem2.getActiveName())) {
            return true;
        }
        return false;
    }

    public static final boolean isChange(LinkmicPositionItem linkmicPositionItem, LinkmicPositionItem linkmicPositionItem2) {
        Intrinsics.checkNotNullParameter(linkmicPositionItem, "<this>");
        if (linkmicPositionItem2 == null) {
            return false;
        }
        if (linkmicPositionItem.getPosition() == linkmicPositionItem2.getPosition() && linkmicPositionItem.getPositionType() == linkmicPositionItem2.getPositionType() && linkmicPositionItem.getStatus() == linkmicPositionItem2.getStatus() && linkmicPositionItem.getVerifyStatus() == linkmicPositionItem2.getVerifyStatus() && TextUtils.equals(linkmicPositionItem.getActiveName(), linkmicPositionItem2.getActiveName())) {
            return false;
        }
        return true;
    }
}
