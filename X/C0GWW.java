package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GWW implements IFetcherCallback<InspirePanel> {
    public final /* synthetic */ AIProfilePortraitHomepageScene a;

    public C0GWW(AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene) {
        this.a = aIProfilePortraitHomepageScene;
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onFetchSuccess(LoadType type, InspirePanel data) {
        AppBarLayout.LayoutParams layoutParams;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        View view = this.a.n;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarRoot");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setScrollFlags(1);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        InspireRVAdapter inspireRVAdapterLLJJIJIIJIL = this.a.LLJJIJIIJIL();
        ArrayList arrayList = new ArrayList();
        List<MaterialDetail> effects = data.getEffects();
        if (effects != null) {
            AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene = this.a;
            for (MaterialDetail materialDetail : effects) {
                List<InterfaceC419050GOm> second = aIProfilePortraitHomepageScene.getUiStates().getState().LIZ.getSecond();
                if (!(second instanceof Collection) || !second.isEmpty()) {
                    for (InterfaceC419050GOm interfaceC419050GOm : second) {
                        if (interfaceC419050GOm instanceof C419070GOo) {
                            NewFaceStickerBean effect = ((C419070GOo) interfaceC419050GOm).LIZ.getEffect();
                            if (effect != null) {
                                str = effect.id;
                            } else {
                                str = null;
                            }
                            NewFaceStickerBean effect2 = materialDetail.getEffect();
                            if (effect2 != null) {
                                str2 = effect2.id;
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.areEqual(str, str2)) {
                                break;
                            }
                        }
                    }
                }
                arrayList.add(materialDetail);
            }
        }
        inspireRVAdapterLLJJIJIIJIL.onFetchSuccess(type, new InspirePanel(arrayList, data.LIZIZ, data.LIZJ));
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    public final void onFetchFailed(LoadType type, int i, String str) {
        AppBarLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.a.LLJJIJIIJIL().LLLLZ()) {
            View view = this.a.n;
            AppBarLayout.LayoutParams layoutParams2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarRoot");
                view = null;
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if ((layoutParams3 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.setScrollFlags(0);
                layoutParams2 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
        this.a.LLJJIJIIJIL().onFetchFailed(type, i, str);
    }
}
