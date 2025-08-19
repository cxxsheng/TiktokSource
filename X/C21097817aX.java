package X;

import com.bytedance.android.live.api.IImageModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21097817aX extends AbstractC21097717aW {
    public static final /* synthetic */ KProperty<Object>[] LJII;
    public final C956860atl LIZJ;
    public final Map LIZLLL;
    public final Map LJ;
    public final Map LJFF;
    public final Map LJI;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C21097817aX.class, "parallaxAsset", "getParallaxAsset()Lcom/bytedance/android/live/profit/dress/config/DressResource$ResourceState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C21097817aX.class, "panelExitWebp", "getPanelExitWebp()Lcom/bytedance/android/live/profit/dress/config/DressResource$ResourceState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C21097817aX.class, "borderEnterWebp", "getBorderEnterWebp()Lcom/bytedance/android/live/profit/dress/config/DressResource$ResourceState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C21097817aX.class, "borderLoopWebp", "getBorderLoopWebp()Lcom/bytedance/android/live/profit/dress/config/DressResource$ResourceState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        LJII = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4};
    }

    public C21097817aX(C956860atl config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZJ = config;
        Map<String, AbstractC21098317ac<?>> map = this.LIZ;
        this.LIZLLL = map;
        this.LJ = map;
        this.LJFF = map;
        this.LJI = map;
    }

    public final void LIZLLL(AbstractC21098317ac<? extends IImageModel> abstractC21098317ac) {
        Intrinsics.checkNotNullParameter(abstractC21098317ac, "<set-?>");
        this.LJFF.put(LJII[2].getName(), abstractC21098317ac);
    }

    public final void LJ(AbstractC21098317ac<? extends IImageModel> abstractC21098317ac) {
        Intrinsics.checkNotNullParameter(abstractC21098317ac, "<set-?>");
        this.LJI.put(LJII[3].getName(), abstractC21098317ac);
    }

    public final void LJFF(AbstractC21098317ac<? extends IImageModel> abstractC21098317ac) {
        Intrinsics.checkNotNullParameter(abstractC21098317ac, "<set-?>");
        this.LJ.put(LJII[1].getName(), abstractC21098317ac);
    }

    public final void LJI(AbstractC21098317ac<String> abstractC21098317ac) {
        Intrinsics.checkNotNullParameter(abstractC21098317ac, "<set-?>");
        this.LIZLLL.put(LJII[0].getName(), abstractC21098317ac);
    }
}
