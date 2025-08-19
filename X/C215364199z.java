package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* renamed from: X.199z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215364199z implements InterfaceC1331780keT {

    @SerializedName("code")
    public final int a;

    @SerializedName("message")
    public final String b;

    @SerializedName("data")
    public final C215361199w c;

    @SerializedName("log_pb")
    public final LogPbBean d;
    public String e;

    public final C215361199w LIZ() {
        return this.c;
    }

    public final LogPbBean LIZIZ() {
        return this.d;
    }

    public C215364199z() {
        this(0, "", null, null);
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        String imprId;
        String str = this.e;
        if (str != null && str.length() > 0) {
            return this.e;
        }
        LogPbBean logPbBean = this.d;
        if (logPbBean != null && (imprId = logPbBean.getImprId()) != null && imprId.length() > 0) {
            return this.d.getImprId();
        }
        return null;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.e = str;
    }

    public C215364199z(int i, String str, C215361199w c215361199w, LogPbBean logPbBean) {
        this.a = i;
        this.b = str;
        this.c = c215361199w;
        this.d = logPbBean;
    }
}
