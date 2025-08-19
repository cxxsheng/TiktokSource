package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC605140Nhd<T extends StoreV2ProductItemVO> extends QFragmentPresenter {
    public InterfaceC605120Nhb a;
    public InterfaceC605310Nhu b;
    public InterfaceC605380Ni1 c;
    public InterfaceC604800Nh5 d;
    public C604940NhJ e;
    public T f;
    public final C605420Ni5 g;

    public abstract void LLJL(T t2);

    public final void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.a.isClickable()) {
            return;
        }
        LLJLIL(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ni5] */
    public AbstractC605140Nhd(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new InterfaceC605120Nhb() { // from class: X.0Nhm
            @Override // X.InterfaceC605120Nhb
            public final String LIZ() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final String LIZJ() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final C605700NiX LJFF() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final String LJI() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final void LJII(View view) {
            }

            @Override // X.InterfaceC605120Nhb
            public final C605710NiY<ECVideoPlayer> LJIIIIZZ() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final long LJIIIZ() {
                return -1L;
            }

            @Override // X.InterfaceC605120Nhb
            public final C605700NiX LJIIJ() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final C1886380z4z LJIIJJI(Integer num) {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final C602430NdG<C596990NMw> LJIIL() {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final boolean LJIILIIL(StoreV2ProductItemVO storeV2ProductItemVO) {
                return false;
            }

            @Override // X.InterfaceC605120Nhb
            public final C1886380z4z LJIILJJIL(Integer num) {
                return null;
            }

            @Override // X.InterfaceC605120Nhb
            public final boolean LJIILL(StoreV2ProductItemVO storeV2ProductItemVO) {
                return false;
            }

            @Override // X.InterfaceC605120Nhb
            public final boolean isClickable() {
                return true;
            }

            @Override // X.InterfaceC605120Nhb
            public final LayoutTypes LJ() {
                return LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }

            @Override // X.InterfaceC605120Nhb
            public final Integer LJIILLIIL() {
                return 1;
            }
        };
        this.b = new InterfaceC605310Nhu() { // from class: X.0Ni9
            @Override // X.InterfaceC605310Nhu
            public final void LIZLLL(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIIZZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJFF(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJI(StoreV2ProductItemVO item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJII(C597200NNr c597200NNr, Map map, List list, List list2) {
                C605510NiE.LIZ(c597200NNr, map, list, list2);
            }
        };
        this.c = new InterfaceC605380Ni1() { // from class: X.0Nho
            @Override // X.InterfaceC605380Ni1
            public final void LIZ(StoreV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams, List<String> tagCodeList, List<? extends Map<String, String>> highlightTagCode, EventTags tag) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(tagCodeList, "tagCodeList");
                Intrinsics.checkNotNullParameter(highlightTagCode, "highlightTagCode");
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        };
        this.g = new AbstractViewOnClickListenerC324150CgU(this) { // from class: X.0Ni5
            public final /* synthetic */ AbstractC605140Nhd<T> g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, "bind_store_product_card", 1);
                this.g = this;
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.g.onClick(v);
            }
        };
    }

    public void LLJLIL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        PageFinder pageFinderVia = PageFinder.via(getView());
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        EcomBcmTracker.setUnitParams(pageFinderVia, bcmParams);
        T t2 = this.f;
        if (t2 != null) {
            this.b.LJIIIIZZ(t2);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        T t2;
        if (qModel instanceof StoreV2ProductItemVO) {
            t2 = (T) qModel;
        } else {
            t2 = null;
        }
        this.f = t2;
        LLJL(t2);
        if (this.a.isClickable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), this.g);
        }
        T t3 = this.f;
        if (t3 != null) {
            this.b.LIZIZ(t3);
        }
    }

    public static void LLJJL(AbstractC605140Nhd abstractC605140Nhd, GenericDraweeView draweeView, ECUrlModel eCUrlModel) {
        List<String> urlList;
        abstractC605140Nhd.getClass();
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (eCUrlModel != null) {
            urlList = eCUrlModel.getUrlList();
        } else {
            urlList = null;
        }
        ImageHelper.LIZJ(draweeView, urlList, abstractC605140Nhd.a.LJIILJJIL(null), null, null, null, null);
    }
}
