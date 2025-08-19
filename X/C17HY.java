package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17HY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HY extends AbstractC21043317Gi {
    public static final C17HY LIZ = new C17HY();

    @Override // X.AbstractC21043317Gi
    public final INetworkService.Biz LIZIZ() {
        return INetworkService.Biz.Revenue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21043317Gi
    public final List<AbstractC21067417Pp> LIZ() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new AbstractC21067417Pp() { // from class: X.17He
            public final boolean a = true;

            @Override // X.AbstractC21067417Pp
            public final Boolean LJIIJ() {
                return Boolean.valueOf(this.a);
            }

            @Override // X.AbstractC21067417Pp
            public final String LJIIIZ(String path, String originPath) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(originPath, "originPath");
                super.LJIIIZ(path, originPath);
                return path;
            }
        });
        final InterfaceC1430390nDW interfaceC1430390nDW = (InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class);
        return CollectionsKt___CollectionsKt.plus((Collection) listKmpListOf, (Iterable) List_jvmAndroidSharedKt.mutableKmpListOf(new AbstractC21067417Pp(interfaceC1430390nDW) { // from class: X.17Ps
            public final InterfaceC1430390nDW a;

            {
                Intrinsics.checkNotNullParameter(interfaceC1430390nDW, "revNetworkService");
                this.a = interfaceC1430390nDW;
            }

            @Override // X.AbstractC21067417Pp
            public final C21067817Pt LJIILJJIL(String path, C21067617Pr request, int i, C21067817Pt error, Extra extra) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(extra, "extra");
                RequestError requestError = new RequestError();
                requestError.message = error.LIZ;
                requestError.prompts = error.LIZIZ;
                requestError.alert = error.LIZJ;
                requestError.setBlockNotice(error.LIZLLL);
                requestError.url = error.LJ;
                this.a.Ag1(i, extra, requestError, path);
                return new C21067817Pt(requestError.message, requestError.prompts, requestError.alert, error.LJ, error.LJFF, error.LJI, requestError.isBlockNotice());
            }
        }));
    }
}
