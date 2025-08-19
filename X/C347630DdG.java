package X;

import com.bytedance.android.ec.core.apt.ActionType;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347630DdG extends AbstractC347600DdD {

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("btmId")
    public final String LIZLLL;

    @SerializedName("promotion_id")
    public String LJ;

    @Override // X.AbstractC347600DdD
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC347600DdD
    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C347630DdG() {
        this(null);
    }

    public C347630DdG(C0OP6 c0op6) {
        String strName;
        super(ActionType.ClickProduct);
        ActionType actionTypeLIZJ = LIZJ();
        if (actionTypeLIZJ != null) {
            strName = actionTypeLIZJ.name();
        } else {
            strName = null;
        }
        this.LIZJ = strName;
        this.LIZLLL = "a1128.b3295";
        this.LJ = c0op6 != null ? c0op6.getPromotionId() : null;
    }
}
