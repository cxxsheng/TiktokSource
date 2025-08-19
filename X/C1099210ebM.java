package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ebM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099210ebM {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("resource_types")
    public final List<String> LIZJ;

    @SerializedName("algorithm")
    public final String LIZLLL;

    @SerializedName("conf")
    public final String LJ;

    @SerializedName("output_type")
    public final String LJFF;

    @SerializedName("show_item")
    public final boolean LJI;

    @SerializedName("show_try")
    public final boolean LJII;

    @SerializedName("is_reshape")
    public final boolean LJIIIIZZ;

    @SerializedName("video_resource_id")
    public final String LJIIIZ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public C1099210ebM() {
        this("", "", new ArrayList(), "", "", "", true, false, false, "");
    }

    public C1099210ebM(String name, String icon, List<String> resourceTypes, String algorithm, String conf, String outputType, boolean z, boolean z2, boolean z3, String videoResourceId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(resourceTypes, "resourceTypes");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(conf, "conf");
        Intrinsics.checkNotNullParameter(outputType, "outputType");
        Intrinsics.checkNotNullParameter(videoResourceId, "videoResourceId");
        this.LIZ = name;
        this.LIZIZ = icon;
        this.LIZJ = resourceTypes;
        this.LIZLLL = algorithm;
        this.LJ = conf;
        this.LJFF = outputType;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = videoResourceId;
    }
}
