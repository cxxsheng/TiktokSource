package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryFactory;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat.DefaultIMAlbumPublisher;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567870M8w extends DefaultMaterialRepositoryFactory {
    public final DefaultIMAlbumPublisher LJI() {
        C567860M8v c567860M8vLIZLLL = LIZLLL();
        InterfaceC567820M8r interfaceC567820M8rLIZIZ = LIZIZ();
        Function1<C0GRD, C0M9W> function1LIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        List<C0GRD> listLJ = LJ();
        for (C0GRD c0grd : ((C567530M7o) interfaceC567820M8rLIZIZ).LIZ) {
            if (c0grd == BuiltInMaterialType.ALL) {
                for (Object obj : listLJ) {
                    if (!arrayList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
            } else if (!arrayList.contains(c0grd)) {
                arrayList.add(c0grd);
            }
        }
        return new DefaultIMAlbumPublisher(new ALambdaS287S0300000_13((InterfaceC567620M7x) c567860M8vLIZLLL.LIZLLL(arrayList), (InterfaceC567620M7x<InterfaceC568000M9j>) interfaceC567820M8rLIZIZ, (InterfaceC567820M8r) this, (C567870M8w) 11), function1LIZJ.invoke(null), new DefaultMaterialRepositoryReleaser(this.LIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C567870M8w(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }
}
