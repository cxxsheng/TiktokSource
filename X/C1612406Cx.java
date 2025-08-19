package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.template.config.IElementConfig;
import com.bytedance.android.livesdk.widgetdescriptor.template.ElementRegistery;
import com.bytedance.android.livesdk.widgetdescriptor.template.Old2NewRelation;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1612406Cx {
    public final C1567305y8 LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Map<String, Function0<IElementConfig<C1567305y8>>> LIZLLL;
    public final Map<ElementType, C1612506Cy> LJ;
    public final Map<String, ContainerType> LJFF;

    public C1612406Cx(boolean z, C1567305y8 layerContext) {
        Map<ElementType, C1612506Cy> map;
        Map<String, ContainerType> map2;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZ = layerContext;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 499));
        this.LIZIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, LivePhotoEditExperiments.DEFAULT));
        this.LIZJ = lazy2;
        this.LIZLLL = ((ElementRegistery) lazy.getValue()).LIZIZ;
        Old2NewRelation old2NewRelation = (Old2NewRelation) lazy2.getValue();
        if (z) {
            map = (Map) old2NewRelation.LIZIZ.getValue();
        } else {
            map = (Map) old2NewRelation.LIZJ.getValue();
        }
        this.LJ = map;
        Map<String, ContainerType> map3 = C1612306Cw.LIZ;
        if (z) {
            map2 = C1612306Cw.LIZ;
        } else {
            map2 = C1612306Cw.LIZIZ;
        }
        this.LJFF = map2;
    }
}
