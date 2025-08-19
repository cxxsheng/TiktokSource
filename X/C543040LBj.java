package X;

import com.ss.android.ugc.aweme.services.composer.ComposerType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0LBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543040LBj {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final Map<ComposerType<?, ?>, C500100Jcb> LIZIZ = new LinkedHashMap();

    public static void LIZIZ() {
        if (LIZ.compareAndSet(false, true)) {
            C2252381Cz3.LIZIZ.LIZLLL().LJ(new ALambdaS949S0100000_12(ComposerType.CameraType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.EditorType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.PublishType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.AlbumType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.BizDataType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.DataConfigType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.FeatureConfigType.INSTANCE, (ComposerType<Object, Object>) 51), new ALambdaS949S0100000_12(ComposerType.FlowConfigType.INSTANCE, (ComposerType<Object, Object>) 51));
        }
    }

    public static Function1 LIZ(ComposerType type, String str) {
        Function1 function1Create;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return null;
        }
        if (!LIZ.get()) {
            LIZIZ();
        }
        C500100Jcb c500100Jcb = (C500100Jcb) ((LinkedHashMap) LIZIZ).get(type);
        if (c500100Jcb != null) {
            InterfaceC499980JcP interfaceC499980JcP = (InterfaceC499980JcP) ((LinkedHashMap) c500100Jcb.LIZ).get(str);
            if (interfaceC499980JcP != null) {
                function1Create = interfaceC499980JcP.create();
            } else {
                function1Create = null;
            }
            if (TypeIntrinsics.isFunctionOfArity(function1Create, 1)) {
                return function1Create;
            }
        }
        return null;
    }
}
