package X;

import com.bytedance.android.livesdk.chatroom.ui.VSMsgBoardInputConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387841ISt {

    @SerializedName("switch_on")
    public boolean LIZ;

    @SerializedName("basic")
    public C2387861ISv LIZIZ;

    @SerializedName("background")
    public C2387851ISu LIZJ;

    public final VSMsgBoardInputConfig LIZ() {
        String strLIZJ;
        int i;
        String strLIZ;
        String strLIZIZ;
        String strLIZ2;
        String strLJFF;
        String strLIZJ2;
        String strLIZIZ2;
        String strLIZ3;
        String strLJ;
        C2387831ISs c2387831ISsLIZIZ;
        C2387831ISs c2387831ISsLIZIZ2;
        C2387861ISv c2387861ISv = this.LIZIZ;
        String strLIZLLL = null;
        if (c2387861ISv != null) {
            strLIZJ = c2387861ISv.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, "image")) {
            i = 2;
        } else {
            i = 1;
        }
        C2387861ISv c2387861ISv2 = this.LIZIZ;
        if (c2387861ISv2 != null) {
            strLIZ = c2387861ISv2.LIZ();
        } else {
            strLIZ = null;
        }
        C2387861ISv c2387861ISv3 = this.LIZIZ;
        if (c2387861ISv3 != null && (c2387831ISsLIZIZ2 = c2387861ISv3.LIZIZ()) != null) {
            strLIZIZ = c2387831ISsLIZIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C2387861ISv c2387861ISv4 = this.LIZIZ;
        if (c2387861ISv4 != null && (c2387831ISsLIZIZ = c2387861ISv4.LIZIZ()) != null) {
            strLIZ2 = c2387831ISsLIZIZ.LIZ();
        } else {
            strLIZ2 = null;
        }
        C2387851ISu c2387851ISu = this.LIZJ;
        if (c2387851ISu != null) {
            strLJFF = c2387851ISu.LJFF();
        } else {
            strLJFF = null;
        }
        VSMsgBoardInputConfig.TitleConfig titleConfig = new VSMsgBoardInputConfig.TitleConfig(i, strLIZIZ, strLIZ2, strLJFF);
        C2387851ISu c2387851ISu2 = this.LIZJ;
        if (c2387851ISu2 != null) {
            strLIZJ2 = c2387851ISu2.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        C2387851ISu c2387851ISu3 = this.LIZJ;
        if (c2387851ISu3 != null) {
            strLIZIZ2 = c2387851ISu3.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        C2387851ISu c2387851ISu4 = this.LIZJ;
        if (c2387851ISu4 != null) {
            strLIZ3 = c2387851ISu4.LIZ();
        } else {
            strLIZ3 = null;
        }
        C2387851ISu c2387851ISu5 = this.LIZJ;
        if (c2387851ISu5 != null) {
            strLJ = c2387851ISu5.LJ();
        } else {
            strLJ = null;
        }
        C2387851ISu c2387851ISu6 = this.LIZJ;
        if (c2387851ISu6 != null) {
            strLIZLLL = c2387851ISu6.LIZLLL();
        }
        return new VSMsgBoardInputConfig(strLIZ, titleConfig, strLIZJ2, strLIZIZ2, strLIZ3, strLJ, strLIZLLL);
    }
}
