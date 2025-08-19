package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0No3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC609120No3<T extends WindowV2ProductItemVO> extends QFragmentPresenter {
    public InterfaceC608690NnM a;
    public InterfaceC609110No2 b;
    public InterfaceC609180No9 c;
    public C609230NoE d;
    public T e;
    public final C609190NoA f;

    public abstract void LLJJL(T t2);

    public final void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.a.isClickable()) {
            return;
        }
        LLJL(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NoA] */
    public AbstractC609120No3(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new InterfaceC608690NnM() { // from class: X.0NVq
            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return true;
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }
        };
        this.b = new InterfaceC609110No2() { // from class: X.0NoD
            @Override // X.InterfaceC609110No2
            public final void LIZIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJI(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIIZZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LJII(C608970Nno item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }
        };
        this.c = new InterfaceC609180No9() { // from class: X.0No7
            @Override // X.InterfaceC609180No9
            public final void LIZ(WindowV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams, List<String> tagCodeList, List<? extends Map<String, String>> highlightTagCode, EventTags tag) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(tagCodeList, "tagCodeList");
                Intrinsics.checkNotNullParameter(highlightTagCode, "highlightTagCode");
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        };
        this.f = new AbstractViewOnClickListenerC324150CgU(this) { // from class: X.0NoA
            public final /* synthetic */ AbstractC609120No3<T> g;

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

    public void LLJL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        PageFinder pageFinderVia = PageFinder.via(getView());
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        EcomBcmTracker.setUnitParams(pageFinderVia, bcmParams);
        T t2 = this.e;
        if (t2 != null) {
            this.b.LIZIZ(t2);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        T t2;
        if (qModel instanceof WindowV2ProductItemVO) {
            t2 = (T) qModel;
        } else {
            t2 = null;
        }
        this.e = t2;
        LLJJL(t2);
        if (this.a.isClickable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), this.f);
        }
        T t3 = this.e;
        if (t3 != null) {
            this.b.LJIIIZ(t3);
        }
    }
}
