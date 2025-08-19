package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0s9V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620100s9V extends AbstractC1620080s9T {

    @SerializedName("rules")
    public List<C1620070s9S> LJFF = new ArrayList();

    @SerializedName("scores")
    public List<C1620170s9c> LJI = new ArrayList();

    @Override // X.InterfaceC1620450sA4
    public final String LJ() {
        return "FormulaRuleStrategy";
    }

    public final List<C1620070s9S> LJIIIZ() {
        return this.LJFF;
    }

    public final List<C1620170s9c> LJIIJ() {
        return this.LJI;
    }
}
