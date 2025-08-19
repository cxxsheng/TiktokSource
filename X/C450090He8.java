package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0He8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450090He8 {

    @SerializedName("signal_name")
    public String LIZ;

    @SerializedName("signal_type")
    public int LIZIZ;

    @SerializedName("report_interval")
    public long LIZJ;

    @SerializedName("signal_scene")
    public List<String> LIZLLL = new ArrayList();

    @SerializedName("extra_config")
    public Map<String, String> LJ = new HashMap();

    public final String toString() {
        return C0HW1.LIZIZ(this);
    }
}
