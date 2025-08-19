package com.bytedance.android.ec.store.product.presenter.element.video;

import X.AbstractC605140Nhd;
import X.C0A4O;
import X.C0NN8;
import X.C0NN9;
import X.C0NNA;
import X.C0NNC;
import X.C0NNF;
import X.C0NRZ;
import X.C337620D5h;
import X.C596600NLj;
import X.C605170Nhg;
import X.C605190Nhi;
import X.C605690NiW;
import X.InterfaceC605640NiR;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.element.layout.ECStoreVideoContainer;
import com.bytedance.android.ec.store.product.presenter.element.video.StoreCardVideoElementPresenter;
import com.bytedance.android.ec.store.repository.vo.ScrollStatus;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.ec.store.view.ECRemoteVideoView;
import com.bytedance.android.ec.store.view.ECShopVideoView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class StoreCardVideoElementPresenter extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener, C0NN9 {
    public final C0NNC h;
    public final Lazy i;
    public C605690NiW j;
    public boolean k;
    public final C605170Nhg l;

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNA.LIZ(this);
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNA.LIZJ(this);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNA.LIZIZ(this);
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        return PlayAbleType.OTHER;
    }

    @Override // X.C0NN9
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.C0NN9
    public final void LJJIJ() {
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            c605690NiW.LJJIJ();
        }
    }

    @Override // X.C0NN9
    public final void LJJJLL() {
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            c605690NiW.LJJJLL();
        }
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            c605690NiW.LJJLIIIJILLIZJL();
        }
    }

    @Override // X.C0NN9
    public final void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.C0NN9
    public final void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            return c605690NiW.g;
        }
        return null;
    }

    public final ECDraweeView LLJLILLLLZIIL() {
        return (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_v_res_0x7f0a3314);
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        C605690NiW c605690NiW = this.j;
        if (c605690NiW == null || !c605690NiW.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            C0NNA.LJFF(c605690NiW);
        }
        C605690NiW c605690NiW2 = this.j;
        if (c605690NiW2 != null) {
            c605690NiW2.b = null;
        }
        this.h.a = null;
    }

    public final void LLJZ() {
        C605190Nhi c605190Nhi;
        T t2 = this.f;
        if (t2 != 0 && (c605190Nhi = t2.H) != null && c605190Nhi.LIZJ()) {
            ECDraweeView eCDraweeViewLLJLILLLLZIIL = LLJLILLLLZIIL();
            if (eCDraweeViewLLJLILLLLZIIL != null) {
                ExtensionsKt.visible(eCDraweeViewLLJLILLLLZIIL);
                return;
            }
            return;
        }
        ECDraweeView eCDraweeViewLLJLILLLLZIIL2 = LLJLILLLLZIIL();
        if (eCDraweeViewLLJLILLLLZIIL2 == null) {
            return;
        }
        ExtensionsKt.gone(eCDraweeViewLLJLILLLLZIIL2);
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            c605690NiW.g = c0nn8;
        }
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        float f;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        if (!this.k) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (!this.a.LJIILL(this.f)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (isPlaying()) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_w_res_0x7f0a3315);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            zLIZ = C596600NLj.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, visibleArea, f);
        } else {
            zLIZ = false;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频是否可以播放 visible:");
        sb.append(zLIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (!zLIZ) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        C605690NiW c605690NiW = this.j;
        if (c605690NiW != null) {
            arrayList.add(c605690NiW);
        }
        return arrayList;
    }

    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) throws Throwable {
        C0A4O c0a4oLIZIZ;
        ECUrlModel eCUrlModelLIZ;
        List<String> urlList;
        String str;
        ECDraweeView eCDraweeViewLLJLILLLLZIIL;
        C605190Nhi c605190Nhi;
        ECUrlModel eCUrlModelLJ;
        String firstUrl;
        if (storeV2ProductItemVO == null) {
            return;
        }
        C605690NiW c605690NiW = null;
        if (this.a.LJIILIIL(storeV2ProductItemVO) && (c605190Nhi = storeV2ProductItemVO.H) != null && (eCUrlModelLJ = c605190Nhi.LJ()) != null && (firstUrl = eCUrlModelLJ.getFirstUrl()) != null && !StringsKt__StringsKt.isBlank(firstUrl)) {
            this.k = true;
            ECStoreVideoContainer eCStoreVideoContainer = (ECStoreVideoContainer) this.i.getValue();
            if (!eCStoreVideoContainer.c) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(eCStoreVideoContainer.getContext()), R.layout.__res_0x7f0d0ed3, eCStoreVideoContainer, true);
                eCStoreVideoContainer.c = true;
            }
            ExtensionsKt.visible((View) this.i.getValue());
            if (this.j == null) {
                ECRemoteVideoView eCRemoteVideoView = (ECRemoteVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_w_res_0x7f0a3315);
                if (eCRemoteVideoView != null) {
                    c605690NiW = new C605690NiW(eCRemoteVideoView, this.a.LJIIIIZZ(), AFLambdaS311S0000000_14.get$arr$(115));
                }
                this.j = c605690NiW;
            }
        } else {
            this.k = false;
            ExtensionsKt.gone((View) this.i.getValue());
        }
        if (this.a.LJIIIZ() != -1) {
            Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
            C0NRZ.LIZ().LIZ(this.a.LJIIIZ(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS539S0200000_14(this, storeV2ProductItemVO, 16));
        } else {
            LLJLLL(storeV2ProductItemVO);
        }
        C605190Nhi c605190Nhi2 = storeV2ProductItemVO.H;
        if (c605190Nhi2 != null && (c0a4oLIZIZ = c605190Nhi2.LIZIZ()) != null && (eCUrlModelLIZ = c0a4oLIZIZ.LIZ()) != null && (urlList = eCUrlModelLIZ.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && (!StringsKt__StringsKt.isBlank(str)) && eCUrlModelLIZ != null && (eCDraweeViewLLJLILLLLZIIL = LLJLILLLLZIIL()) != null) {
            AbstractC605140Nhd.LLJJL(this, eCDraweeViewLLJLILLLLZIIL, eCUrlModelLIZ);
        }
        C605190Nhi c605190Nhi3 = storeV2ProductItemVO.H;
        if (c605190Nhi3 != null && !c605190Nhi3.LIZJ()) {
            ECDraweeView eCDraweeViewLLJLILLLLZIIL2 = LLJLILLLLZIIL();
            if (eCDraweeViewLLJLILLLLZIIL2 != null) {
                ExtensionsKt.gone(eCDraweeViewLLJLILLLLZIIL2);
            }
        } else {
            ECDraweeView eCDraweeViewLLJLILLLLZIIL3 = LLJLILLLLZIIL();
            if (eCDraweeViewLLJLILLLLZIIL3 != null) {
                ExtensionsKt.visible(eCDraweeViewLLJLILLLLZIIL3);
            }
        }
        this.h.a = this;
    }

    public final void LLJLLL(StoreV2ProductItemVO storeV2ProductItemVO) {
        String source;
        ECUrlModel eCUrlModelLJ;
        C605190Nhi c605190Nhi = storeV2ProductItemVO.H;
        String str = null;
        if (c605190Nhi != null && (eCUrlModelLJ = c605190Nhi.LJ()) != null) {
            source = eCUrlModelLJ.getFirstUrl();
        } else {
            source = null;
        }
        List<String> list = storeV2ProductItemVO.f;
        boolean z = true;
        if (this.a.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            List<String> list2 = storeV2ProductItemVO.A;
            if (!list2.isEmpty()) {
                str = (String) CollectionsKt___CollectionsKt.first((List) list2);
            }
            if (C337620D5h.LIZJ(str)) {
                list = storeV2ProductItemVO.A;
            }
        }
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (source != null && !StringsKt__StringsKt.isBlank(source) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            ExtensionsKt.visible((View) this.i.getValue());
            C605690NiW c605690NiW = this.j;
            if (c605690NiW != null) {
                Intrinsics.checkNotNullParameter(source, "source");
                c605690NiW.f = source;
            }
            C605690NiW c605690NiW2 = this.j;
            if (c605690NiW2 != null) {
                C605190Nhi c605190Nhi2 = storeV2ProductItemVO.H;
                if (c605190Nhi2 != null && c605190Nhi2.LIZ() != null) {
                    z = false;
                }
                c605690NiW2.e = z;
                c605690NiW2.LIZ().LJIILL(z);
            }
            ECShopVideoView eCShopVideoView = (ECShopVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_w_res_0x7f0a3315);
            if (eCShopVideoView != null) {
                eCShopVideoView.setCoverUrl(str2);
            }
            C605690NiW c605690NiW3 = this.j;
            if (c605690NiW3 != null) {
                c605690NiW3.b = this.l;
            }
            T t2 = this.f;
            if (t2 != 0) {
                ScrollStatus scrollStatus = ScrollStatus.CAN_BUT_NOT_SCROLL;
                Intrinsics.checkNotNullParameter(scrollStatus, "<set-?>");
                t2.I = scrollStatus;
                return;
            }
            return;
        }
        ExtensionsKt.gone((View) this.i.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Nhg] */
    public StoreCardVideoElementPresenter(Fragment fragment, C0NNC playableProxy) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.h = playableProxy;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 54));
        this.l = new InterfaceC605640NiR() { // from class: X.0Nhg
            @Override // X.InterfaceC605640NiR
            public final void onPlayCompleted() {
                this.LIZ.LLJZ();
            }

            @Override // X.InterfaceC605640NiR
            public final void onStopPlay() {
                this.LIZ.LLJZ();
            }

            @Override // X.InterfaceC605640NiR
            public final void onStartPlay() {
                T t2 = this.LIZ.f;
                if (t2 != 0) {
                    ScrollStatus scrollStatus = ScrollStatus.SCROLLED;
                    Intrinsics.checkNotNullParameter(scrollStatus, "<set-?>");
                    t2.I = scrollStatus;
                }
                ECDraweeView eCDraweeViewLLJLILLLLZIIL = this.LIZ.LLJLILLLLZIIL();
                if (eCDraweeViewLLJLILLLLZIIL != null) {
                    ExtensionsKt.visible(eCDraweeViewLLJLILLLLZIIL);
                }
            }

            @Override // X.InterfaceC605640NiR
            public final void LJLIL(long j) {
                C605190Nhi c605190Nhi;
                Integer numLIZ;
                C0NNF c0nnfLJLL;
                T t2 = this.LIZ.f;
                if (t2 != 0 && (c605190Nhi = t2.H) != null && (numLIZ = c605190Nhi.LIZ()) != null && j >= numLIZ.intValue()) {
                    StoreCardVideoElementPresenter storeCardVideoElementPresenter = this.LIZ;
                    storeCardVideoElementPresenter.getClass();
                    storeCardVideoElementPresenter.LJJLIIIJILLIZJL();
                    storeCardVideoElementPresenter.LJJIJIIJIL();
                    StoreCardVideoElementPresenter storeCardVideoElementPresenter2 = this.LIZ;
                    C605690NiW c605690NiW = storeCardVideoElementPresenter2.j;
                    if (c605690NiW != null && (c0nnfLJLL = storeCardVideoElementPresenter2.LJLL()) != null) {
                        c0nnfLJLL.LIZ(c605690NiW);
                    }
                }
            }
        };
    }
}
