package X;

import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import java.util.List;
import kotlinx.serialization.json.JsonClassDiscriminator;

@JsonClassDiscriminator(discriminator = "ty")
/* renamed from: X.0EUM, reason: invalid class name */
/* loaded from: classes54.dex */
public interface C0EUM extends C0EUF {
    boolean LIZ();

    C0EUM LIZIZ();

    boolean LJFF(C0EV2 c0ev2);

    boolean LJI();

    C0EU1 LJII(C0EUW c0euw, C0EV2 c0ev2);

    float LJIIIIZZ();

    MatteMode LJIIIZ();

    Integer LJIIJ();

    Float LJIIJJI();

    C369510ETy LJIIL();

    Boolean LJIILIIL();

    C0EUM LJIILJJIL();

    List<Mask> LJIILL();

    Transform LJIIZILJ();

    boolean LJIJ(C0EV2 c0ev2);

    Boolean LJIJI();

    byte LJIJJ();

    Float LJIL();

    List<LayerEffect> getEffects();

    Integer getIndex();

    Integer getParent();

    Float getStartTime();

    void setEffects(List<? extends LayerEffect> list);
}
