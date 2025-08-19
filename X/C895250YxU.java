package X;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.android.cachalot.api.TaskInfo;

/* renamed from: X.0YxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895250YxU extends C895210YxQ {

    @SerializedName("load_start_gap")
    public long LJJJLL;

    @SerializedName("render_start_gap")
    public long LJJJLZIJ;

    @SerializedName("init_to_render_end")
    public long LJJJZ;
    public transient TaskInfo LJJL;

    public final void LJLJI(long j) {
        this.LJJJZ = j;
    }

    public final void LJLJJI(long j) {
        this.LJJJLL = j;
    }

    public final void LJLJJL(long j) {
        this.LJJJLZIJ = j;
    }
}
