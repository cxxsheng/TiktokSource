package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.ExtraData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.DialogUiConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980110bVG {
    public final String LIZ;
    public final String LIZIZ;
    public final ExtraData LIZJ;
    public final DialogUiConfig LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980110bVG)) {
            return false;
        }
        C980110bVG c980110bVG = (C980110bVG) obj;
        return Intrinsics.areEqual(this.LIZ, c980110bVG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c980110bVG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c980110bVG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c980110bVG.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ExtraData extraData = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (extraData == null ? 0 : extraData.hashCode())) * 31;
        DialogUiConfig dialogUiConfig = this.LIZLLL;
        return iHashCode3 + (dialogUiConfig != null ? dialogUiConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityEntranceData(scene=");
        sb.append(this.LIZ);
        sb.append(", sceneSchema=");
        sb.append(this.LIZIZ);
        sb.append(", extraData=");
        sb.append(this.LIZJ);
        sb.append(", uiConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C980110bVG(String str, String str2, ExtraData extraData, DialogUiConfig dialogUiConfig) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = extraData;
        this.LIZLLL = dialogUiConfig;
    }
}
