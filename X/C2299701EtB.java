package X;

import android.graphics.Rect;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.ImageProps;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.image.ImageSpanFactory;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2299701EtB extends ImageSpanFactory {
    public final Integer LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Rect LJ;
    public final ICustomImgHandler LJFF;
    public final Map<String, Object> LJI;

    @Override // io.noties.markwon.image.ImageSpanFactory, io.noties.markwon.SpanFactory
    public Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(props, "props");
        String strRequire = ImageProps.DESTINATION.require(props);
        Intrinsics.checkNotNullExpressionValue(strRequire, "DESTINATION.require(props)");
        String str = strRequire;
        ImageSize imageSize = ImageProps.IMAGE_SIZE.get(props);
        if (imageSize == null && this.LJ == null) {
            return Unit.INSTANCE;
        }
        Integer num = ImageProps.IMAGE_START_INDEX.get(props);
        if (num == null) {
            return Unit.INSTANCE;
        }
        int iIntValue2 = num.intValue();
        Integer num2 = ImageProps.IMAGE_END_INDEX.get(props);
        if (num2 == null) {
            return Unit.INSTANCE;
        }
        int iIntValue3 = num2.intValue();
        Integer num3 = this.LIZJ;
        if (num3 != null) {
            int iIntValue4 = num3.intValue();
            Integer num4 = this.LIZLLL;
            if (num4 != null) {
                iIntValue = num4.intValue();
            } else {
                iIntValue = 0;
            }
            MarkwonTheme markwonThemeTheme = configuration.theme();
            Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "configuration.theme()");
            Boolean bool = ImageProps.REPLACEMENT_TEXT_IS_LINK.get(props, Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(bool, "ImageProps.REPLACEMENT_TEXT_IS_LINK[props, false]");
            return new C850540XIb(iIntValue2, iIntValue3, str, markwonThemeTheme, bool.booleanValue(), imageSize, this.LIZ, this.LIZIZ, iIntValue4, iIntValue, this.LJ, this.LJFF, this.LJI);
        }
        return Unit.INSTANCE;
    }

    public C2299701EtB(Integer num, int i, Integer num2, Integer num3, Rect rect, ICustomImgHandler iCustomImgHandler, Map<String, ? extends Object> map) {
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = rect;
        this.LJFF = iCustomImgHandler;
        this.LJI = map;
    }
}
