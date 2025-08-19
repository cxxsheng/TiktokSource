package com.bytedance.android.livesdk.chatroom.ui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudienceResolutionItemInfo {
    public final String LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final PaidInfo LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;

    public final String getBottomDesc() {
        return this.LJIIIIZZ;
    }

    public final PaidInfo getPaidInfo() {
        return this.LJI;
    }

    public final boolean isVsRoom() {
        return this.LJ;
    }

    public final void setBottomDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIIZZ = str;
    }

    public AudienceResolutionItemInfo(String name, String subname, int i, String status, boolean z, String sdkKey, AudienceResolutionType type, PaidInfo paidInfo, String resolutionKey, String bottomDesc, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        sdkKey = (i2 & 32) != 0 ? "" : sdkKey;
        type = (i2 & 64) != 0 ? AudienceResolutionType.normal : type;
        paidInfo = (i2 & 128) != 0 ? new PaidInfo(false) : paidInfo;
        resolutionKey = (i2 & 256) != 0 ? "" : resolutionKey;
        bottomDesc = (i2 & 512) != 0 ? "" : bottomDesc;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subname, "subname");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(paidInfo, "paidInfo");
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        Intrinsics.checkNotNullParameter(bottomDesc, "bottomDesc");
        this.LIZ = name;
        this.LIZIZ = subname;
        this.LIZJ = i;
        this.LIZLLL = status;
        this.LJ = z;
        this.LJFF = sdkKey;
        this.LJI = paidInfo;
        this.LJII = resolutionKey;
        this.LJIIIIZZ = bottomDesc;
    }
}
