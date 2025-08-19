package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.DialogUiConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994790bsw extends C995320btn {

    @SerializedName("ui_config")
    public final DialogUiConfig LIZIZ;

    @SerializedName("style")
    public final String LIZJ;

    @SerializedName("intercept_action")
    public final boolean LIZLLL;

    @SerializedName("nearby_dialog_open_session_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994790bsw)) {
            return false;
        }
        C994790bsw c994790bsw = (C994790bsw) obj;
        return Intrinsics.areEqual(this.LIZIZ, c994790bsw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c994790bsw.LIZJ) && this.LIZLLL == c994790bsw.LIZLLL && Intrinsics.areEqual(this.LJ, c994790bsw.LJ);
    }

    public final int hashCode() {
        DialogUiConfig dialogUiConfig = this.LIZIZ;
        int iHashCode = (dialogUiConfig == null ? 0 : dialogUiConfig.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogUpdateConfigModel(uiConfig=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", interceptAction=");
        sb.append(this.LIZLLL);
        sb.append(", sessionId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final DialogUiConfig LIZIZ() {
        return this.LIZIZ;
    }

    public C994790bsw() {
        this(null, null, false, null);
    }

    public C994790bsw(DialogUiConfig dialogUiConfig, String str, boolean z, String str2) {
        super(str2);
        this.LIZIZ = dialogUiConfig;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = str2;
    }
}
