package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339481Gb9 {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final boolean LIZ;

    @SerializedName("address_update_config")
    public C2339511GbC LIZIZ;

    @SerializedName("notify_dialog_config")
    public C2339491GbA LIZJ;

    @SerializedName("address_strategy")
    public C1F72 LIZLLL;

    @SerializedName("hook_schema_list")
    public List<C2339501GbB> LJ;

    @SerializedName("locate_config")
    public C355101Ji LJFF;

    @SerializedName("page_btm_code")
    public Map<String, String> LJI;

    @SerializedName("use_default_location")
    public Boolean LJII;
    public Map<String, C2339501GbB> LJIIIIZZ;

    public final Map<String, String> LJFF() {
        return this.LJI;
    }

    public C2339481Gb9() {
        this(false);
    }

    public final C2339511GbC LIZIZ() {
        C2339511GbC c2339511GbC = this.LIZIZ;
        if (c2339511GbC == null) {
            C2339511GbC c2339511GbC2 = new C2339511GbC(LivePhotoEditExperiments.DEFAULT, 2);
            this.LIZIZ = c2339511GbC2;
            return c2339511GbC2;
        }
        return c2339511GbC;
    }

    public final C355101Ji LIZLLL() {
        C355101Ji c355101Ji = this.LJFF;
        if (c355101Ji == null) {
            C355101Ji c355101Ji2 = new C355101Ji(null);
            this.LJFF = c355101Ji2;
            return c355101Ji2;
        }
        return c355101Ji;
    }

    public final boolean LJI() {
        return Intrinsics.areEqual(this.LJII, Boolean.TRUE);
    }

    public final C1F72 LIZ() {
        C1F72 c1f72 = this.LIZLLL;
        if (c1f72 == null) {
            C1F72 c1f722 = new C1F72(null, null, null, null, false);
            this.LIZLLL = c1f722;
            return c1f722;
        }
        return c1f72;
    }

    public final C2339491GbA LJ() {
        C2339491GbA c2339491GbA = this.LIZJ;
        if (c2339491GbA == null) {
            C2339491GbA c2339491GbA2 = new C2339491GbA(1440, 3, null, LivePhotoEditExperiments.DEFAULT, false);
            this.LIZJ = c2339491GbA2;
            return c2339491GbA2;
        }
        return c2339491GbA;
    }

    public final Map<String, C2339501GbB> LIZJ() {
        if (this.LJIIIIZZ == null) {
            List<C2339501GbB> list = this.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (list != null) {
                for (C2339501GbB c2339501GbB : list) {
                    if (c2339501GbB.LIZIZ() != null && c2339501GbB.LIZ() != null) {
                        linkedHashMap.put(c2339501GbB.LIZIZ(), c2339501GbB);
                    }
                }
            }
            this.LJIIIIZZ = linkedHashMap;
        }
        return this.LJIIIIZZ;
    }

    public C2339481Gb9(boolean z) {
        this.LIZ = z;
    }
}
