package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ce3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322640Ce3 {
    public final AnchorV4VM LIZ;
    public final IDisposableScope LIZIZ;
    public final Map<String, ISlcAdapterItem> LIZJ;
    public boolean LIZLLL;
    public C0CT3 LJ;
    public PackResponseDTO LJFF;
    public V4NativeParams LJI;
    public List<? extends ISlcAdapterItem> LJII;
    public final List<Function0<Unit>> LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;

    public C322640Ce3(AnchorV4VM vm, AnchorV4VM disposeScope, Map voParseCache) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(disposeScope, "disposeScope");
        Intrinsics.checkNotNullParameter(voParseCache, "voParseCache");
        this.LIZ = vm;
        this.LIZIZ = disposeScope;
        this.LIZJ = voParseCache;
        this.LIZLLL = BusinessSample.LIZ();
        this.LJIIIIZZ = new ArrayList();
    }
}
