package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedLoadCacheProxyParam;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedRefreshParam;
import com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedLoadCacheProxy;
import com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023540cdJ extends FullFeedFamiliarFetchPresenter implements IFTFeedLoadCacheProxy, IFTFeedSendRequestProxy {
    public final FTFeedFlowCoordinator e;

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final Pair<String, FTFeedRequestInsertAidPriority> LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final boolean Q0() {
        return isLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final List<FamiliarFeed> getItems() {
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) getModel();
        if (abstractC1023460cdB != null) {
            return abstractC1023460cdB.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final boolean hasMore() {
        return ((AbstractC1023460cdB) getModel()).isHasMore();
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final boolean LJJLIIIJILLIZJL() {
        FTFeedFlowCoordinator fTFeedFlowCoordinator = this.e;
        fTFeedFlowCoordinator.getClass();
        C1023340ccz.LJ(fTFeedFlowCoordinator, "loadmore");
        return fTFeedFlowCoordinator.LIZLLL().LIZJ();
    }

    public C1023540cdJ(FTFeedFlowCoordinator feedFlowCoordinator) {
        Intrinsics.checkNotNullParameter(feedFlowCoordinator, "feedFlowCoordinator");
        this.e = feedFlowCoordinator;
        feedFlowCoordinator.LJI(this, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final void LJJJJZI(FTFeedRefreshParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        this.e.LIZJ(requestParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final boolean LJJLIIJ(FTFeedRefreshParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        FTFeedFlowCoordinator fTFeedFlowCoordinator = this.e;
        fTFeedFlowCoordinator.getClass();
        C1023340ccz.LJ(fTFeedFlowCoordinator, "refresh");
        return fTFeedFlowCoordinator.LIZLLL().LIZLLL(requestParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    @Deprecated(message = "FTFeedOptExp 全量后删除")
    public final void deleteItemByUid(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByUid: uid=");
        sb.append(uid);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        super.deleteItemByUid(uid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final boolean LJJJJLL(Object obj) {
        Boolean boolValueOf;
        if (obj instanceof Aweme) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteItem: item=");
            Aweme aweme = (Aweme) obj;
            sb.append(aweme.getAid());
            C1023340ccz.LJ(this, StringBuilderCache.release(sb));
            FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) getModel();
            if (familiarFeedModel != null) {
                boolValueOf = Boolean.valueOf(familiarFeedModel.LJLLI(aweme));
            } else {
                boolValueOf = null;
            }
            return C0G0D.LIZLLL(boolValueOf);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedLoadCacheProxy
    public final void LJJIJIL(FTFeedLoadCacheProxyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJLIIIJ(param.LIZJ(), param.LIZIZ());
        if (param.LIZLLL()) {
            String strLIZ = C1023910cdu.LIZ(param.LIZ());
            if (!TextUtils.isEmpty(strLIZ)) {
                this.b = strLIZ;
            }
        }
        if (!param.LIZLLL() || param.LIZJ() != FamiliarFeedStashType.PRELOAD) {
            if (!param.LIZLLL()) {
                if (param.LIZJ() != FamiliarFeedStashType.PRELOAD && param.LIZJ() != FamiliarFeedStashType.CACHE_UNREAD) {
                    return;
                }
            } else {
                return;
            }
        }
        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = LJJJLIIL();
        if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
            familiarFullFeedFragmentPanelLJJJLIIL.L1 = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final boolean LJJIJLIJ(int i, C1023860cdp familiarFeedParam) {
        Intrinsics.checkNotNullParameter(familiarFeedParam, "familiarFeedParam");
        return sendRequest(Integer.valueOf(i), familiarFeedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final boolean LJJJLZIJ(Object obj, int i) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertItem: position=");
        sb.append(i);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel != null) {
            boolValueOf = Boolean.valueOf(familiarFeedModel.LJZ(i, (FamiliarFeed) obj));
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final void LJJLI(int i, List list) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertItemList: position=");
        sb.append(i);
        sb.append(", shouldLanding=");
        sb.append(false);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel != null) {
            boolValueOf = Boolean.valueOf(familiarFeedModel.LJZI(i, list));
        } else {
            boolValueOf = null;
        }
        C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    public final boolean Nf0(String str, FTFeedCRUDScene scene) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByAid: aid=");
        sb.append(str);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel != null) {
            boolValueOf = Boolean.valueOf(familiarFeedModel.LJLL(str));
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    @Deprecated(message = "FTFeedOptExp 全量后删除")
    public final void zF(int i, Aweme aweme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByPos: position=");
        sb.append(i);
        sb.append(", aid=");
        sb.append(aweme.getAid());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        super.zF(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    public final void rN(Aweme aweme, int i, int i2, FTFeedCRUDScene scene) {
        String aid;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertAweme: aweme=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", position=");
        sb.append(i);
        sb.append(", feedType=");
        sb.append(i2);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel != null) {
            familiarFeedModel.LJLZ(i, i2, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    public final boolean gt0(Aweme aweme, int i, int i2, FTFeedCRUDScene scene) {
        String aid;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceAweme: aweme=");
        Boolean boolValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", position=");
        sb.append(i);
        sb.append(", feedType=");
        sb.append(i2);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel != null) {
            boolValueOf = Boolean.valueOf(familiarFeedModel.LL(i, i2, aweme));
        }
        return C0G0D.LIZLLL(boolValueOf);
    }
}
