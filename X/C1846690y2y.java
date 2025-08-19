package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.IIMShareService;
import com.ss.android.ugc.aweme.im.share.impl.IMShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846690y2y implements IIMShareService {
    public static final C1846690y2y LIZIZ = new C1846690y2y();
    public final /* synthetic */ IIMShareService LIZ;

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final String LIZ(DmtTextView view, String str, String str2, Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(view, str, str2, context);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final String LIZIZ(SharePackage sharePackage) {
        return this.LIZ.LIZIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1070230dqc LIZJ(String str, ViewGroup viewGroup, SharePackage sharePackage, Boolean bool, Boolean bool2) {
        return this.LIZ.LIZJ(str, viewGroup, sharePackage, bool, bool2);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1066480dkZ LIZLLL(C1849180y6z params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZLLL(params);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final View LJ(MutableLiveData<Boolean> mutableLiveData, MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData2, C1840530xt2 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return this.LIZ.LJ(mutableLiveData, mutableLiveData2, payload);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1082490eAO LJFF(C1082370eAC config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LJFF(config);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1090110eMg LJII(C1846430y2Y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LJII(config);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final Context LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIIIZZ(context);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIIIZ(boolean z) {
        this.LIZ.LJIIIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ.LJIIJ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIIJJI(List<? extends IMContact> contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.LIZ.LJIIJJI(contacts);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1066490dka LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC498090JYm LJIILIIL(int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJIILIIL(i, scene);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIILJJIL(String scene, Function1<? super List<? extends IMContact>, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        this.LIZ.LJIILJJIL(scene, resultCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIILL(String panelSource, SharePackage sharePackage, Aweme aweme, Long l, boolean z) {
        Intrinsics.checkNotNullParameter(panelSource, "panelSource");
        this.LIZ.LJIILL(panelSource, sharePackage, aweme, l, z);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void addExternalDataSource(List<? extends AbstractC391050FEu> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        this.LIZ.addExternalDataSource(sourceList);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final IMContact getSharePanelFlowContact() {
        return this.LIZ.getSharePanelFlowContact();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void removeExternalDataSource(List<String> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        this.LIZ.removeExternalDataSource(sourceList);
    }

    public C1846690y2y() {
        IIMShareService iIMShareServiceLJIILLIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMShareService.class, false);
        if (serviceFromMap != null) {
            iIMShareServiceLJIILLIIL = (IIMShareService) serviceFromMap;
        } else {
            iIMShareServiceLJIILLIIL = IMShareServiceImpl.LJIILLIIL();
        }
        this.LIZ = iIMShareServiceLJIILLIIL;
    }
}
