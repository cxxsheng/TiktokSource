package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder;
import com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder;
import com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeSessionRatioStrategyKey;
import java.lang.Enum;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0Rdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704740Rdt<KEY extends Enum<KEY>> extends SessionContextBuilderImpl<KEY> implements ITransparentContextBuilder<KEY>, IStrategicalContextBuilder<KEY> {
    public final LinkedHashMap<InterfaceC704930ReC, Function1<ITransparentContextBuilder<KEY>, Unit>> LIZLLL;
    public final LinkedHashMap<InterfaceC704930ReC, Function1<ITransparentContextBuilder<KEY>, Unit>> LJ;
    public final LinkedHashMap<InterfaceC704930ReC, Function1<ITransparentContextBuilder<KEY>, Unit>> LJFF;
    public final Map<C0RA8<KEY>, Set<KProperty1<ICaptureSessionContext, Object>>> LJI;

    public C704740Rdt(boolean z) {
        super(z);
        this.LIZLLL = new LinkedHashMap<>();
        this.LJ = new LinkedHashMap<>();
        this.LJFF = new LinkedHashMap<>();
        this.LJI = new LinkedHashMap();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder
    public final void LIZ(AwemeSessionRatioStrategyKey key, boolean z, boolean z2, Function1 builder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL.put(key, builder);
        if (z) {
            Set<InterfaceC704930ReC> setKeySet = this.LJ.keySet();
            Intrinsics.checkNotNull(setKeySet, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.Any>");
            if (!setKeySet.contains(key.getClass())) {
                this.LJ.put(key, builder);
            }
        }
        if (z2) {
            Set<InterfaceC704930ReC> setKeySet2 = this.LJFF.keySet();
            Intrinsics.checkNotNull(setKeySet2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.Any>");
            if (!setKeySet2.contains(key.getClass())) {
                this.LJFF.put(key, builder);
            }
        }
    }
}
