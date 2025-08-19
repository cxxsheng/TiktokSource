package com.bytedance.android.bst.api;

import X.InterfaceC588980Mwf;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BstItem {
    public BtmItemBuilder LIZIZ;
    public String LIZJ;
    public Object LIZLLL;
    public String LJ;
    public InterfaceC588980Mwf LJFF;
    public IBstReporter LJII;
    public final View LJIIIIZZ;
    public String LIZ = "";
    public int LJI = -1;

    public final String LIZ() {
        String str = this.LIZJ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("event");
        }
        return str;
    }

    public final IBstReporter LIZIZ() {
        IBstReporter iBstReporter = this.LJII;
        if (iBstReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reporter");
        }
        return iBstReporter;
    }

    public final String LIZJ() {
        BtmItemBuilder btmItemBuilder;
        BtmItem btmItemBuild;
        String btm = this.LIZ;
        if (btm.length() != 0 || ((btmItemBuilder = this.LIZIZ) != null && (btmItemBuild = btmItemBuilder.build()) != null && (btm = btmItemBuild.getBtm()) != null)) {
            return btm;
        }
        return "";
    }

    public BstItem(View view) {
        this.LJIIIIZZ = view;
    }
}
