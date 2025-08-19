package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0s9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620090s9U extends AbstractC1620080s9T {

    @SerializedName("rules")
    public List<C1620110s9W> LJFF = new ArrayList();

    @SerializedName("scores")
    public List<C1620180s9d> LJI = new ArrayList();

    @Override // X.InterfaceC1620450sA4
    public final String LJ() {
        return "WeightRuleStrategy";
    }

    public final List<C1620110s9W> LJIIIZ() {
        return this.LJFF;
    }

    public final List<C1620180s9d> LJIIJ() {
        return this.LJI;
    }
}
