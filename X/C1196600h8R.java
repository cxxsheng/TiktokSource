package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196600h8R {

    @SerializedName("open_search_spec_webview_enable")
    public final boolean LIZ;

    @SerializedName("open_search_spec_webview_need_replace")
    public final String LIZIZ;

    @SerializedName("open_search_fg_webview_enable")
    public final boolean LIZJ;

    @SerializedName("open_search_fg_webview_need_replace")
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1196600h8R) {
            return CheckNpe.checkEqual(((C1196600h8R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchFeelGoodAddQuerySettings$SearchFgAddQuery:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1196600h8R() {
        this(false, ProfileManager.VERSION, true, ProfileManager.VERSION);
    }

    public C1196600h8R(boolean z, String openSearchSpecWebViewNeedReplace, boolean z2, String openSearchFGWebViewNeedReplace) {
        Intrinsics.checkNotNullParameter(openSearchSpecWebViewNeedReplace, "openSearchSpecWebViewNeedReplace");
        Intrinsics.checkNotNullParameter(openSearchFGWebViewNeedReplace, "openSearchFGWebViewNeedReplace");
        this.LIZ = z;
        this.LIZIZ = openSearchSpecWebViewNeedReplace;
        this.LIZJ = z2;
        this.LIZLLL = openSearchFGWebViewNeedReplace;
    }
}
