package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0szK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652230szK implements IParamModel {

    @SerializedName("imageUrl")
    public String LIZ;

    @SerializedName("giftCellFrame")
    public C1652460szh LIZIZ;

    @SerializedName("giftToolbarFrame")
    public C1652470szi LIZJ;

    @SerializedName("giftId")
    public Integer LIZLLL;

    @SerializedName("mainTitle")
    public String LJ;

    @SerializedName("subTitle")
    public String LJFF;

    @SerializedName("price")
    public Integer LJI;

    @SerializedName("pluginList")
    public List<C1658190t8w> LJII;

    public final C1652460szh LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final C1652470szi LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final List<C1658190t8w> LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
