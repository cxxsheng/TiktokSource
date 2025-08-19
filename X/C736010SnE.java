package X;

import android.view.View;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736010SnE {
    public final View LIZ;
    public final InterfaceC735970SnA LIZIZ;
    public final InterfaceC733730SjY<Layer> LIZJ;
    public Layer LIZLLL;
    public final Lazy LJ;
    public final RunnableC736000SnD LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final C735700Smj LIZ(Layer layer) {
        String strLJIIIIZZ;
        if (layer != null) {
            strLJIIIIZZ = layer.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        if (!Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextLayer_typeName_get()) && !Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextTemplateLayer_typeName_get())) {
            if (!Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.StickerLayer_typeName_get())) {
                return null;
            }
            return (C735700Smj) this.LJII.getValue();
        }
        return (C735700Smj) this.LJI.getValue();
    }

    public C736010SnE(C735950Sn8 layerView, C735990SnC layerInfo, InterfaceC733730SjY callback) {
        Intrinsics.checkNotNullParameter(layerView, "layerView");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = layerView;
        this.LIZIZ = layerInfo;
        this.LIZJ = callback;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 343));
        this.LJFF = new RunnableC736000SnD(this);
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 345));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 344));
    }
}
