package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0aLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935660aLZ {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("collect_interval")
    public int LIZIZ = 30000;

    @SerializedName("collect_window")
    public int LIZJ = LivePhotoEditExperiments.DEFAULT;

    public final boolean LIZ() {
        return this.LIZ;
    }
}
