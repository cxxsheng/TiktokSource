package X;

import Y.AObjectS206S0200000_48;
import Y.ARunnableS179S0200000_48;
import Y.ATListenerS652S0100000_48;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import com.ss.android.ugc.aweme.profile.model.LiveReplayCover;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.LeftTopLabelType;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.service.MainPageExperimentService;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.android.ugc.aweme.share.RadiusConstraintLayout;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* renamed from: X.1DXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261661DXl extends AbstractC1328450kZ6 implements WeakHandler.IHandler {
    public final boolean B;
    public final boolean C;
    public final InterfaceC1477705jg D;
    public final InterfaceC869940Xxl E;
    public C2263731DcG F;
    public final boolean G;
    public final int H;
    public final C1DYS H0;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f4718J;
    public final FragmentActivity K;
    public final String L;
    public final String M;
    public C1334180kiL N;

    /* renamed from: O, reason: collision with root package name */
    public Boolean f4719O;
    public final ArrayList<LiveReplayCover> P;
    public boolean Q;
    public final WeakHandler R;
    public C10ME S;
    public final SparseIntArray T;
    public int U;
    public boolean V;
    public final String W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4720X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f4721Y;
    public long Z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final List<Aweme> getData() {
        return this.mItems;
    }

    public final void LLLZLZ() {
        this.T.clear();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "AwemeAdapter clearData()");
        this.V = true;
        super.clearData();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return LLLZL() + super.getBasicItemCount();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int basicItemCount = getBasicItemCount();
        if (basicItemCount != 0) {
            if (this.mShowFooter) {
                return basicItemCount + 1;
            }
            return basicItemCount;
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK
    public final void resetLoadMoreState() {
        super.resetLoadMoreState();
        QmiHandler.removeMessages2(this.R, 1);
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            ((DmtStatusView) c1334180kiL.itemView).setWeakInfoShow(false, "", C817760Vvn.LIZIZ(R.color.TextPrimary));
        }
    }

    public final int LLLZL() {
        boolean z = this.V;
        if (!z) {
            if (!this.G && this.H == 0 && OtherProfileScrollOptExperiment.isOptOpened) {
                return this.U;
            }
        } else if (z) {
            this.V = false;
        }
        boolean zLLLZZ = LLLZZ();
        int size = (zLLLZZ ? 1 : 0) + this.P.size() + (this.Q ? 1 : 0);
        this.U = size;
        return size;
    }

    public final boolean LLLZZ() {
        boolean z;
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS206S0200000_48(this, MainPageExperimentServiceImpl.LJI(), 6))).booleanValue() && this.G && this.H == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.f4720X) {
            this.V = true;
            this.f4720X = z;
        }
        return z;
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreLoading() {
        super.showLoadMoreLoading();
        QmiHandler.removeMessages2(this.R, 1);
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view) && this.Z < 0) {
                this.Z = System.currentTimeMillis();
            }
        }
    }

    public final String toString() {
        String str;
        int i = this.H;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 16) {
                            str = "TYPE_TOOL_MASTER";
                        } else {
                            str = "TYPE_COLLECT_AWEME";
                        }
                    } else {
                        str = "TYPE_ORIGIN_MUSIC";
                    }
                } else {
                    str = "TYPE_FAVORITE_AWEME";
                }
            } else {
                str = "TYPE_DYNAMIC_STATE";
            }
        } else {
            str = "TYPE_PUBLISH_AWEME";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profileListType: ");
        sb.append(str);
        sb.append(", itemCount: ");
        sb.append(getItemCount());
        sb.append(", baseCount: ");
        sb.append(getBasicItemCount());
        sb.append(", mShowDraftBox: ");
        sb.append(false);
        sb.append(", mShowFooter: ");
        sb.append(this.mShowFooter);
        sb.append(", isMyProfile: ");
        sb.append(this.G);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<Aweme> list) {
        super.LLLLZI(list);
        LLZ(list);
    }

    @Override // X.AbstractC1328450kZ6
    public final boolean LLLZI(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (hasStableIds()) {
            return i;
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        LLLZLZ();
        unregisterAdapterDataObserver(this.H0);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Aweme> list) {
        super.setData(list);
        this.V = true;
        this.U = -1;
        LLZ(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void setShowFooter(boolean z) {
        boolean z2;
        if (z) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setShowFooter(z2);
    }

    public final Aweme LLLZLL(int i) {
        int iLLLZL = i - LLLZL();
        List<T> list = this.mItems;
        if (list == 0 || iLLLZL < 0 || iLLLZL >= list.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(iLLLZL);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.T.get(i, -1);
        if (-1 == i2) {
            int itemViewType = super.getItemViewType(i);
            this.T.put(i, itemViewType);
            return itemViewType;
        }
        return i2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        int i = this.H;
        if (i == 0 || 2 == i) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                gridLayoutManager.setSpanSizeLookup(new C2261911DYk(this, gridLayoutManager));
            }
        }
        LLLZLZ();
        registerAdapterDataObserver(this.H0);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int i2;
        ?? LLLZZ;
        if (this.Q) {
            if (i == 0) {
                return 15;
            }
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (LLLZZ() && i2 == i) {
            return 13;
        }
        if (this.P.size() > 0 && i >= (LLLZZ = LLLZZ())) {
            if (i < (LLLZZ == true ? 1 : 0) + this.P.size()) {
                return 6;
            }
        }
        Aweme awemeLLLZLL = LLLZLL(i);
        if (awemeLLLZLL != null && awemeLLLZLL.getAwemeType() == 2) {
            return 2;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        this.N = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        if (view instanceof DmtStatusView) {
            ((DmtStatusView) view).setStartAnimationAfterAttach(true);
        }
        if (this.f4719O.booleanValue()) {
            if (this.N != null && !TextUtils.isEmpty(null)) {
                DmtStatusView dmtStatusView = (DmtStatusView) this.N.itemView;
                DmtTextLoadingLayout dmtTextLoadingLayout = new DmtTextLoadingLayout(this.K, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextLoadingLayout, new ViewGroup.LayoutParams(-1, -1));
                dmtTextLoadingLayout.setBottomText(null);
                dmtTextLoadingLayout.setBoxViewBackground(null);
                DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
                builderNewBuilder.LJIIIZ(dmtTextLoadingLayout);
                dmtStatusView.setBuilder(builderNewBuilder);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dmtStatusView.getLayoutParams();
                marginLayoutParams.height = (int) UIUtils.dip2Px(this.K, 85.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, marginLayoutParams);
            }
            this.f4719O = Boolean.FALSE;
        }
        return this.N;
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        InterfaceC869940Xxl interfaceC869940Xxl;
        super.onViewAttachedToWindow(viewHolder);
        if (this.C && viewHolder.getItemViewType() == 0 && (interfaceC869940Xxl = this.E) != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
        if (viewHolder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) viewHolder;
            liveViewHolder.h.a.observe(liveViewHolder.a, liveViewHolder);
        }
        if (viewHolder instanceof CollectionTabFolderCoverViewHolder) {
            EventBusWrapper.register(viewHolder);
        }
        if (viewHolder instanceof C10ME) {
            ((C10ME) viewHolder).onViewAttachedToWindow();
        }
        if (viewHolder instanceof MediaMixListViewHolder) {
            ((MediaMixListViewHolder) viewHolder).onViewAttachedToWindow();
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(this.H, this.G);
        interfaceC20123613hnLIZJ.LJIILLIIL();
        if (interfaceC20123613hnLIZJ.LJI() && !(viewHolder instanceof C1DXQ)) {
            interfaceC20123613hnLIZJ.LJIIJJI(viewHolder.getLayoutPosition());
        }
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C1334180kiL c1334180kiL;
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) viewHolder;
            liveViewHolder.h.a.removeObserver(liveViewHolder);
        } else if (viewHolder instanceof C1334180kiL) {
            C1DXG c1dxg = C1DXG.LIZ;
            int i = this.H;
            c1dxg.getClass();
            if (i == 2 && (c1334180kiL = this.N) != null) {
                View view = c1334180kiL.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.height = LLLLIL(this.N.itemView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        } else if (viewHolder instanceof CollectionTabFolderCoverViewHolder) {
            CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) viewHolder;
            Disposable disposable = collectionTabFolderCoverViewHolder.a;
            if (disposable != null) {
                disposable.dispose();
            }
            EventBusWrapper.unregister(collectionTabFolderCoverViewHolder);
        } else if (viewHolder instanceof DraftBoxViewHolder) {
            viewHolder.getClass();
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(this.H, this.G);
        if (interfaceC20123613hnLIZJ.LJI() && (viewHolder instanceof C1DXQ)) {
            interfaceC20123613hnLIZJ.LJIIJJI(viewHolder.getLayoutPosition());
        }
    }

    public final void LLZ(List<Aweme> list) {
        if (this.G && this.H == 0 && list != null) {
            int size = list.size();
            int awemeCount = AccountProxyService.userService().getCurUser().getAwemeCount();
            if (size > awemeCount) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, 1);
                eventMapBuilderNewBuilder.appendParam("num_des", size + Constants.ACCEPT_TIME_SEPARATOR_SERVER + awemeCount);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeAdapter", "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
            if (size == 0 && awemeCount == 1) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_TYPE, 2);
                eventMapBuilderNewBuilder2.appendParam("num_des", size + Constants.ACCEPT_TIME_SEPARATOR_SERVER + awemeCount);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeAdapter", "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
            if (!this.f4718J && size != awemeCount) {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam(PushMessageHelper.ERROR_TYPE, 3);
                eventMapBuilderNewBuilder3.appendParam("num_des", size + Constants.ACCEPT_TIME_SEPARATOR_SERVER + awemeCount);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeAdapter", "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
        }
    }

    public static Boolean LLLZIL(C2261661DXl c2261661DXl, MainPageExperimentService mainPageExperimentService) {
        boolean z;
        c2261661DXl.getClass();
        if (mainPageExperimentService.LIZLLL() && super.getBasicItemCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        RecyclerView.ViewHolder c0w47;
        if (i != 10) {
            if (i != 15) {
                if (i != 12) {
                    if (i != 13) {
                        if (i != 18) {
                            if (i == 19) {
                                c0w47 = new C10ME(viewGroup, new DmtStatusView(viewGroup.getContext()));
                            } else {
                                switch (i) {
                                    case 0:
                                        final C1DXQ c1dxq = new C1DXQ(PandaViewUtils.LJFF(this.K, this.G), this.W, this.D);
                                        c0w47 = c1dxq;
                                        if (C14F6.LIZJ(this.H, this.G).LJI()) {
                                            if (c1dxq.f == null) {
                                                c1dxq.f = new C874250YBg() { // from class: X.1DY0
                                                    @Override // X.C874250YBg, X.InterfaceC1893820zGz
                                                    public final void LIZIZ(SmartImageView smartImageView) {
                                                        C1DXQ c1dxq2 = c1dxq;
                                                        C14F6.LIZJ(c1dxq2.k, c1dxq2.o).LJ(c1dxq.getLayoutPosition());
                                                    }

                                                    @Override // X.InterfaceC1893820zGz
                                                    public final void LIZ(SmartImageView smartImageView, ImageInfo imageInfo) {
                                                        C1DXQ c1dxq2 = c1dxq;
                                                        C14F6.LIZJ(c1dxq2.k, c1dxq2.o).LJIIJ(c1dxq.getLayoutPosition());
                                                    }
                                                };
                                            }
                                            c1dxq.D.LIZLLL(c1dxq.f);
                                            c1dxq.C.LIZ(new DummyImageDisplayListener() { // from class: X.1DXq
                                                @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                                                public final void onRelease(Uri uri) {
                                                }

                                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                                public final void onFailed(Uri uri, View view, Throwable th) {
                                                    C1DXQ c1dxq2 = c1dxq;
                                                    C14F6.LIZJ(c1dxq2.k, c1dxq2.o).LJ(c1dxq.getLayoutPosition());
                                                }

                                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                                    C1DXQ c1dxq2 = c1dxq;
                                                    C14F6.LIZJ(c1dxq2.k, c1dxq2.o).LJIIJ(c1dxq.getLayoutPosition());
                                                }
                                            });
                                            c0w47 = c1dxq;
                                            break;
                                        }
                                        break;
                                    case 1:
                                        c0w47 = new DraftBoxViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2bcf, viewGroup, false), false);
                                        break;
                                    case 2:
                                        c0w47 = new C1DXN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b14, viewGroup, false), this.W, this.D);
                                        break;
                                    case 3:
                                        c0w47 = new LiveViewHolder(this.K, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b2d, viewGroup, false));
                                        break;
                                    case 4:
                                        if (this.F == null) {
                                            this.F = new C2263731DcG(this.K);
                                        }
                                        c0w47 = this.F.LIZIZ(viewGroup, null);
                                        break;
                                    case 5:
                                        c0w47 = new PostGuideViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b2e, viewGroup, false));
                                        break;
                                    case 6:
                                        c0w47 = C08ZH.LIZIZ(viewGroup);
                                        break;
                                    default:
                                        FragmentActivity fragmentActivity = this.K;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Unknown viewType: ");
                                        sb.append(i);
                                        throw new RuntimeException(StringBuilderCache.release(sb));
                                }
                            }
                        } else {
                            c0w47 = new C2261821DYb(new View(viewGroup.getContext()));
                        }
                    } else {
                        c0w47 = new C2261751DXu(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b38, viewGroup, false), "personal_homepage_shoot", false);
                    }
                } else {
                    c0w47 = new C562890Lvg(viewGroup, this.L, this.M);
                }
            } else {
                c0w47 = new CollectionTabFolderCoverViewHolder(viewGroup);
            }
        } else {
            c0w47 = new C0W47(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b13, viewGroup, false), this.H);
        }
        c0w47.itemView.setTag("talk_back_root_flag");
        return c0w47;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        String str;
        boolean z2;
        String strRelease;
        boolean z3;
        int i2;
        LongPressLayout longPressLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ConstraintLayout constraintLayout;
        int itemViewType = getItemViewType(i);
        LLLZLL(i - 1);
        ?? LLLZLL = LLLZLL(i);
        if (itemViewType != 10) {
            if (itemViewType != 15) {
                if (itemViewType != 12) {
                    if (itemViewType != 13) {
                        if (itemViewType != 18) {
                            if (itemViewType != 19) {
                                switch (itemViewType) {
                                    case 0:
                                        final C1DXQ c1dxq = (C1DXQ) viewHolder;
                                        c1dxq.s = null;
                                        c1dxq.p = null;
                                        c1dxq.getClass();
                                        boolean z4 = this.C;
                                        boolean z5 = this.G;
                                        int i3 = this.H;
                                        if (LLLZLL != 0) {
                                            c1dxq.h = false;
                                            c1dxq.a = LLLZLL;
                                            c1dxq.o = z5;
                                            c1dxq.k = i3;
                                            C1DXG.LIZ.getClass();
                                            c1dxq.l = C1DXG.LIZ(i3, LLLZLL, z5);
                                            if (z4) {
                                                c1dxq.p2();
                                                if (!((HashSet) C1DY8.LIZ().LIZIZ).contains(LLLZLL.getAid())) {
                                                    ((HashSet) C1DY8.LIZ().LIZIZ).add(LLLZLL.getAid());
                                                    C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                                                    Context context = c1dxq.i;
                                                    c2261691DXo.getClass();
                                                    C2261691DXo.LJIILJJIL(context, LLLZLL);
                                                }
                                            }
                                            c1dxq.b.setForeground(c1dxq.itemView.getContext().getDrawable(R.drawable.__res_0x7f084eeb));
                                            if (c1dxq.h && (constraintLayout = c1dxq.y) != null && (constraintLayout instanceof RadiusConstraintLayout)) {
                                                ((RadiusConstraintLayout) constraintLayout).setRadius(PostTabHolderHelper.LJI());
                                            }
                                            C1DXK c1dxk = c1dxq.w;
                                            c1dxk.LIZLLL = LLLZLL;
                                            ViewUtils.LJIILIIL(c1dxk.LJIJJLI, 8);
                                            if (LLLZLL.getAwemeRiskModel() != null && LLLZLL.getAwemeRiskModel().getWarnLevel() == 1) {
                                                if (c1dxk.LJIJJLI == null) {
                                                    c1dxk.LJIJJLI = (DmtTextView) c1dxk.LJJI.LIZ(R.id.u3l);
                                                }
                                                c1dxk.LJIJJLI.setVisibility(0);
                                                if (c1dxk.LJIL == null) {
                                                    c1dxk.LJIL = ContextCompat.getDrawable(c1dxk.LIZ, R.drawable.__res_0x7f08506c);
                                                    int iDip2Px = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(c1dxk.LIZ, 16.0f);
                                                    c1dxk.LJIL.setBounds(0, 0, iDip2Px, iDip2Px);
                                                }
                                                c1dxk.LJIJJLI.setCompoundDrawables(c1dxk.LJIL, null, null, null);
                                                c1dxk.LJIJJLI.setCompoundDrawablePadding(4);
                                                c1dxk.LJIJJLI.setText(LLLZLL.getAwemeRiskModel().getPostContent());
                                                c1dxk.LIZIZ.LJI = false;
                                            }
                                            if (LLLZLL.isNoRightAndShouldTell() && C16EO.LJJJJJL(LLLZLL)) {
                                                if (c1dxk.LJIJJLI == null) {
                                                    c1dxk.LJIJJLI = (DmtTextView) c1dxk.LJJI.LIZ(R.id.u3l);
                                                }
                                                c1dxk.LJIJJLI.setVisibility(0);
                                                if (c1dxk.LJJ == null) {
                                                    c1dxk.LJJ = ContextCompat.getDrawable(c1dxk.LIZ, R.drawable.__res_0x7f085027);
                                                }
                                                c1dxk.LJIJJLI.setCompoundDrawablesWithIntrinsicBounds(c1dxk.LJJ, (Drawable) null, (Drawable) null, (Drawable) null);
                                                c1dxk.LJIJJLI.setCompoundDrawablePadding(4);
                                                c1dxk.LJIJJLI.setText(R.string.__res_0x7f116f34);
                                                c1dxk.LIZIZ.LJI = false;
                                                if (LLLZLL.getMusic() != null) {
                                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                    eventMapBuilderNewBuilder.appendParam("group_id", LLLZLL.getAid());
                                                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                                                    eventMapBuilderNewBuilder.appendParam("music_id", LLLZLL.getMusic().getMid());
                                                    eventMapBuilderNewBuilder.appendParam("author_id", LLLZLL.authorUserId);
                                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("infringment_hint_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.deprecated.BottomLayer", "com.ss.android.ugc.aweme.profile.deprecated.BottomLayer", "bindProhibitLayer", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                                                }
                                            }
                                            if (LLLZLL.isSelfSeeAndShouldTell() && !PrivacyPermissionService.LIZIZ.LIZ(LLLZLL) && C16EO.LJJJJJL(LLLZLL)) {
                                                c1dxk.LIZIZ.LJI = false;
                                            }
                                            if (LLLZLL.isProhibitedAndShouldTell() && !PrivacyPermissionService.LIZIZ.LIZ(LLLZLL) && C16EO.LJJJJJL(LLLZLL)) {
                                                c1dxk.LIZIZ.LJI = false;
                                            }
                                            boolean z6 = !c1dxk.LIZ(i3, LLLZLL, z5);
                                            C1DY3 c1dy3 = c1dxq.v;
                                            c1dy3.LIZIZ = LLLZLL;
                                            C1DWZ c1dwz = c1dy3.LJI;
                                            c1dy3.LIZJ.getClass();
                                            if (LLLZLL.getIsTop() == 1 && i3 == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            int iLIZ = c1dwz.LIZ(i3, LLLZLL, z);
                                            Iterator it = ((LinkedHashMap) c1dxq.f4715t.LIZ).entrySet().iterator();
                                            boolean zLJJLIIIJILLIZJL = false;
                                            while (it.hasNext()) {
                                                zLJJLIIIJILLIZJL |= ((C1DY5) ((Map.Entry) it.next()).getValue()).LJJLIIIJILLIZJL(zLJJLIIIJILLIZJL, z5, LLLZLL, i3, c1dxq);
                                            }
                                            C2261651DXk c2261651DXk = c1dxq.u;
                                            c2261651DXk.getClass();
                                            String starRecommendTag = LLLZLL.getStarRecommendTag();
                                            if (!TextUtils.isEmpty(starRecommendTag)) {
                                                C1DY5 c1dy5 = (C1DY5) ((LinkedHashMap) c2261651DXk.LIZ.LIZ).get(LeftTopLabelType.HOT_SPOT);
                                                if (c1dy5 == null || !c1dy5.isVisible()) {
                                                    if (c2261651DXk.LJIIIIZZ == null) {
                                                        c2261651DXk.LJIIIIZZ = c2261651DXk.LJIIJ.LIZ(R.id.yxv);
                                                        c2261651DXk.LJIIIZ = (TextView) c2261651DXk.LJIIJ.LIZ(R.id.yxx);
                                                    }
                                                    c2261651DXk.LJIIIIZZ.setVisibility(0);
                                                    c2261651DXk.LJIIIZ.setText(starRecommendTag);
                                                }
                                            }
                                            c2261651DXk.LJI = true;
                                            ViewUtils.LJIILIIL(c2261651DXk.LJFF, 8);
                                            if (z6 && LLLZLL.isLiveReplay() && c2261651DXk.LJI && TextUtils.isEmpty(LLLZLL.getStarRecommendTag())) {
                                                if (c2261651DXk.LJFF == null) {
                                                    c2261651DXk.LJFF = (TextView) c2261651DXk.LJII.LIZ(R.id.zym);
                                                }
                                                c2261651DXk.LJFF.setVisibility(0);
                                                c2261651DXk.LJFF.setText(R.string.__res_0x7f110ad3);
                                            }
                                            ViewUtils.LJIILIIL(c2261651DXk.LIZIZ, 8);
                                            if (iLIZ != 1 && !LLLZLL.isMeteor() && C21629519e6.LJJJIL(LLLZLL)) {
                                                c2261651DXk.LIZIZ();
                                                c2261651DXk.LIZIZ.setVisibility(0);
                                                PhotosService.LIZIZ.LJJIJL(c2261651DXk.LIZIZ, LLLZLL);
                                            }
                                            if (C21629519e6.LJJIJIL(LLLZLL) && !C21629519e6.LJIILL(LLLZLL)) {
                                                c2261651DXk.LIZIZ();
                                                c2261651DXk.LIZIZ.setVisibility(0);
                                                PhotosService.LIZIZ.LJJJ().setLivePhotoIcon(c2261651DXk.LIZIZ, LLLZLL);
                                            }
                                            if (C21629519e6.LJJJJIZL(LLLZLL)) {
                                                c2261651DXk.LIZIZ();
                                                c2261651DXk.LIZIZ.setVisibility(0);
                                                c2261651DXk.LIZIZ.setImageResource(R.drawable.__res_0x7f085149);
                                            }
                                            if (C21629519e6.LJJLIIIJLLLLLLLZ(LLLZLL)) {
                                                c2261651DXk.LIZIZ();
                                                c2261651DXk.LIZIZ.setVisibility(0);
                                                c2261651DXk.LIZIZ.setImageResource(R.drawable.__res_0x7f085144);
                                            }
                                            ViewUtils.LJIILIIL(c2261651DXk.LIZLLL, 8);
                                            if (LLLZLL.isMeteor()) {
                                                if (c2261651DXk.LIZLLL == null) {
                                                    c2261651DXk.LIZLLL = (ImageView) c2261651DXk.LJ.LIZ(R.id.i_m_res_0x7f0a3f43);
                                                }
                                                c2261651DXk.LIZLLL.setVisibility(0);
                                                c2261651DXk.LIZLLL.setImageResource(R.drawable.__res_0x7f084fbf);
                                            }
                                            if (OtherProfileScrollOptExperiment.isOptOpened) {
                                                AwemePaasTargetUtilsKt.call(new AObjectS206S0200000_48(c2261651DXk, LLLZLL, 5));
                                            } else {
                                                c2261651DXk.LIZ(LLLZLL);
                                            }
                                            if (C21629519e6.LJJJIL(LLLZLL)) {
                                                str = "图文";
                                            } else {
                                                str = "视频";
                                            }
                                            if (C21629519e6.LJJLIIIJLLLLLLLZ(LLLZLL)) {
                                                str = "全景视频";
                                            }
                                            C1DY5 c1dy52 = (C1DY5) ((LinkedHashMap) c1dxq.f4715t.LIZ).get(LeftTopLabelType.AT_TOP);
                                            if (c1dy52 != null && c1dy52.isVisible()) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("置顶，");
                                                sb.append(str);
                                                sb.append("，");
                                                sb.append(LLLZLL.getDesc());
                                                sb.append("，");
                                                sb.append(c1dxq.w.LJIIIZ);
                                                strRelease = StringBuilderCache.release(sb);
                                            } else {
                                                c1dxq.v.getClass();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(str);
                                                sb2.append("，");
                                                sb2.append(LLLZLL.getDesc());
                                                sb2.append("，");
                                                sb2.append(c1dxq.w.LJIIIZ);
                                                strRelease = StringBuilderCache.release(sb2);
                                            }
                                            View view = c1dxq.n;
                                            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p23)) != null) {
                                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(strRelease);
                                            }
                                            User userLIZJ = C10HR.LIZ;
                                            if (userLIZJ == null) {
                                                userLIZJ = C10W6.LIZJ();
                                            }
                                            ToolsDetailService toolsDetailServiceLJJIJIIJI = ToolsDetailServiceImpl.LJJIJIIJI();
                                            if (c1dxq.o && toolsDetailServiceLJJIJIIJI != null && toolsDetailServiceLJJIJIIJI.LJJIFFI(userLIZJ) && (longPressLayout = c1dxq.r) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressLayout, null);
                                                LongPressLayout longPressLayout2 = c1dxq.r;
                                                longPressLayout2.setTimeInterval(LivePhotoEditExperiments.DEFAULT);
                                                longPressLayout2.setListener(new InterfaceC1312030k8c() { // from class: X.1DXe
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    @Override // X.InterfaceC1312030k8c
                                                    public final void LIZ(float f, float f2) {
                                                        C1DXQ c1dxq2 = c1dxq;
                                                        T t2 = c1dxq2.a;
                                                        if (t2 != 0 && !((Aweme) t2).isInReviewing() && !c1dxq2.l && NetworkUtils.isNetworkAvailable(c1dxq2.i) && c1dxq2.k == 0 && c1dxq2.o) {
                                                            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                                                            builder.LIZJ((Aweme) c1dxq2.a);
                                                            builder.LJII(c1dxq2.j);
                                                            builder.LJIIIIZZ("output_list");
                                                            builder.LJJLIIJ(C19292310Sw.LIZIZ(0));
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(OptionsDialogV2.newInstance(c1dxq2.i, new LongPressDialogConfig(builder)));
                                                        }
                                                    }
                                                });
                                                longPressLayout2.setTapListener(new ATListenerS652S0100000_48(c1dxq, 11));
                                            }
                                            C1DY3 c1dy32 = c1dxq.v;
                                            c1dy32.getClass();
                                            Aweme aweme = c1dy32.LIZIZ;
                                            if (aweme != null) {
                                                aweme.isMeteor();
                                            }
                                            if (!TextUtils.equals("", C21629519e6.LJFF(c1dy32.LIZIZ))) {
                                                C2319041FjH.LIZIZ.LJIIJ();
                                                z3 = false;
                                            } else {
                                                z3 = true;
                                            }
                                            TextUtils.equals(C21629519e6.LJFF(c1dy32.LIZIZ), "");
                                            if (z3) {
                                                i2 = 0;
                                            } else {
                                                i2 = 8;
                                            }
                                            c1dy32.LIZLLL.setVisibility(i2);
                                            if (c1dxq.itemView != null && LLLZLL.isRecentCollect() && C19283610Pn.LIZ) {
                                                TimonTransmit.android_view_View_postDelayed(c1dxq.itemView, new ARunnableS179S0200000_48(c1dxq, AnimationUtils.loadAnimation(c1dxq.i, R.anim.__res_0x7f010286), 5), 200L);
                                                C19283610Pn.LIZ = false;
                                            }
                                        }
                                        c1dxq.d = this.B;
                                        C1DY3 c1dy33 = c1dxq.v;
                                        c1dy33.LIZ = null;
                                        if (!TextUtils.isEmpty(null) && TextUtils.equals(null, c1dy33.LIZIZ.getAid()) && !TextUtils.isEmpty(null) && !ViewUtils.LJI(c1dy33.LIZLLL)) {
                                            throw null;
                                        }
                                        c1dy33.LJFF.setVisibility(8);
                                        int i4 = this.H;
                                        boolean z7 = this.I;
                                        if (i4 != 16 || !z7 || C1DYD.LIZIZ.LIZ() || LLLZLL == 0) {
                                            return;
                                        }
                                        C1DYD.LIZIZ.LIZIZ(LLLZLL);
                                        return;
                                    case 1:
                                        ((DraftBoxViewHolder) viewHolder).j2(null, i, this.K);
                                        return;
                                    case 2:
                                        C1DXN c1dxn = (C1DXN) viewHolder;
                                        c1dxn.w = false;
                                        c1dxn.p2(LLLZLL, i, this.C, this.W, this.G, this.H);
                                        c1dxn.s2(null);
                                        int i5 = this.H;
                                        boolean z8 = this.I;
                                        if (i5 != 16 || !z8 || C1DYD.LIZIZ.LIZ() || LLLZLL == 0) {
                                            return;
                                        }
                                        C1DYD.LIZIZ.LIZIZ(LLLZLL);
                                        return;
                                    case 3:
                                        ((LiveViewHolder) viewHolder).h2(null);
                                        throw null;
                                    case 4:
                                        C2263731DcG c2263731DcG = this.F;
                                        if (c2263731DcG == null) {
                                            return;
                                        }
                                        if (viewHolder != null) {
                                            ((MediaMixListViewHolder) viewHolder).n = false;
                                        }
                                        c2263731DcG.LIZ((MediaMixListViewHolder) viewHolder, i, null, null, null, null, this.W, this.H, this.L, this.M, null, this.K);
                                        return;
                                    case 5:
                                        ((PostGuideViewHolder) viewHolder).h2(null);
                                        throw null;
                                    case 6:
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("onBindBasicViewHolder TYPE_LIVE_REPLAY_COVER, position is ");
                                        sb3.append(i);
                                        sb3.append(", countBeforeLiveReplayCover is ");
                                        sb3.append(LLLZZ() ? 1 : 0);
                                        C1DZ7.LIZ(StringBuilderCache.release(sb3));
                                        C08ZH.LIZ(viewHolder, this.P.get(i - (LLLZZ() ? 1 : 0)));
                                        return;
                                    default:
                                        FragmentActivity fragmentActivity = this.K;
                                        return;
                                }
                            }
                            C10ME c10me = (C10ME) viewHolder;
                            this.S = c10me;
                            c10me.a.setStatus(this.f4721Y);
                            InterfaceC1512505pI interfaceC1512505pI = this.o;
                            if (!(interfaceC1512505pI instanceof InterfaceC1334200kiN)) {
                                return;
                            }
                            this.S.b = (InterfaceC1334200kiN) interfaceC1512505pI;
                            return;
                        }
                        return;
                    }
                    if (!(viewHolder instanceof C2261751DXu)) {
                        return;
                    }
                    ((C2261751DXu) viewHolder).h2(super.getBasicItemCount());
                    return;
                }
                return;
            }
            if (!(viewHolder instanceof CollectionTabFolderCoverViewHolder) || !this.Q) {
                return;
            }
            CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) viewHolder;
            collectionTabFolderCoverViewHolder.h2();
            collectionTabFolderCoverViewHolder.h = this;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        Aweme awemeLLLZLL;
        C1DXQ c1dxq;
        C1DXK c1dxk;
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i);
            return;
        }
        Object obj = list.get(0);
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1 && getItemViewType(i) == 0 && (awemeLLLZLL = LLLZLL(i)) != null && (c1dxk = (c1dxq = (C1DXQ) viewHolder).w) != null) {
            int i2 = c1dxq.k;
            TextView textView = c1dxk.LJFF;
            if (textView != null && textView.getVisibility() != 8) {
                c1dxk.LIZ(i2, awemeLLLZLL, true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1DYS] */
    public C2261661DXl(FragmentActivity fragmentActivity, boolean z, int i, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl interfaceC869940Xxl, String str, String str2, boolean z2) {
        String str3;
        super(false);
        this.B = true;
        this.I = true;
        this.f4718J = true;
        this.f4719O = Boolean.FALSE;
        this.P = new ArrayList<>();
        this.Q = false;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "OldAwemeAdapter_<init>_handler");
        this.R = weakHandler;
        this.T = new SparseIntArray(18);
        this.U = -1;
        this.V = true;
        this.f4720X = false;
        this.f4721Y = -1;
        this.Z = -1L;
        this.H0 = new RecyclerView.AdapterDataObserver() { // from class: X.1DYS
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LLLZLZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i2, int i3) {
                this.LIZ.LLLZLZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i2, int i3) {
                this.LIZ.LLLZLZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i2, int i3) {
                this.LIZ.LLLZLZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i2, int i3, Object obj) {
                this.LIZ.LLLZLZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i2, int i3, int i4) {
                this.LIZ.LLLZLZ();
            }
        };
        this.K = fragmentActivity;
        if (z) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        this.W = str3;
        this.D = interfaceC1477705jg;
        this.G = z;
        this.H = i;
        this.E = interfaceC869940Xxl;
        this.L = str;
        this.M = str2;
        this.C = z2;
    }
}
