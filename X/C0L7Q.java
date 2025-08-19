package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.social.model.DualCamera;
import com.ss.android.ugc.aweme.social.model.Permission;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.Text;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "use PublishComposer instead", replaceWith = @ReplaceWith(expression = "PublishComposer", imports = {}))
/* renamed from: X.0L7Q, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7Q {

    @SerializedName("text")
    public Text LIZ;

    @SerializedName("anchor")
    public Anchor LIZIZ;

    @SerializedName("is_commerce_anchor")
    public boolean LIZJ = true;

    @SerializedName("permission")
    public Permission LIZLLL;

    @SerializedName("dual_camera")
    public DualCamera LJ;

    @SerializedName("landing_strategy")
    public LandingStrategy LJFF;

    public final Anchor LIZ() {
        return this.LIZIZ;
    }

    public final DualCamera LIZIZ() {
        return this.LJ;
    }

    public final LandingStrategy LIZJ() {
        return this.LJFF;
    }

    public final Permission LIZLLL() {
        return this.LIZLLL;
    }

    public final Text LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final void LJI(Anchor anchor) {
        this.LIZIZ = anchor;
    }

    public final void LJII(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIIIIZZ(DualCamera dualCamera) {
        this.LJ = dualCamera;
    }

    public final void LJIIIZ(LandingStrategy landingStrategy) {
        this.LJFF = landingStrategy;
    }

    public final void LJIIJ(Permission permission) {
        this.LIZLLL = permission;
    }

    public final void LJIIJJI(Text text) {
        this.LIZ = text;
    }
}
