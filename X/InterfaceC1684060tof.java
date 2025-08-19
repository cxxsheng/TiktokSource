package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;

/* renamed from: X.0tof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1684060tof {
    C1683440tnf LIZ();

    RenderType LIZIZ();

    @Deprecated(message = "直接用videoSize", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.o.oplayer.model.DIPlayModel.videoSize", imports = {}))
    Float LIZJ();

    Drawable LIZLLL();

    Drawable LJ();

    FakeHorizontalStruct LJFF();

    BlurOptions LJI();

    UrlModel LJII();

    Pair<Float, Float> getContainerSize();

    String id();
}
