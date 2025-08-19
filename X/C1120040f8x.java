package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120040f8x {
    public static final /* synthetic */ int LJII = 0;

    @SerializedName("widget_type")
    public Integer LIZ = 0;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("sub_title")
    public String LIZJ;

    @SerializedName("desc")
    public String LIZLLL;

    @SerializedName("res_online")
    public String LJ;

    @SerializedName("float_guide_video_model")
    public C1120000f8t LJFF;

    @SerializedName("add_button_text")
    public String LJI;

    public final C1120000f8t LIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL() {
        this.LJI = "立即添加";
    }

    public final void LJII() {
        this.LIZIZ = "添加桌面小组件";
    }

    public final void LJ(C1120000f8t c1120000f8t) {
        this.LJFF = c1120000f8t;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(String str) {
        this.LIZJ = str;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZ = num;
    }

    public final String LIZIZ(String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        switch (field.hashCode()) {
            case -2090050568:
                if (!field.equals("subTitle")) {
                    return null;
                }
                return this.LIZJ;
            case 3079825:
                if (!field.equals("desc")) {
                    return null;
                }
                return this.LIZLLL;
            case 110371416:
                if (!field.equals(MiPushMessage.KEY_TITLE)) {
                    return null;
                }
                return this.LIZIZ;
            case 378582784:
                if (!field.equals("addButtonText")) {
                    return null;
                }
                return this.LJI;
            case 1389126419:
                if (!field.equals("resOnline")) {
                    return null;
                }
                return this.LJ;
            default:
                return null;
        }
    }
}
