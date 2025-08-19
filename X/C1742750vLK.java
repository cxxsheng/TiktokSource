package X;

import Y.ACListenerS4S0202000_6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.StoreSearchSingleResultVh;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vLK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742750vLK extends BaseAdapter<C1742780vLN> {
    public int A;
    public C1742790vLO B;
    public final RecyclerView x;
    public final int y;
    public final C0BCD z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < this.mItems.size()) {
            return ((C1742780vLN) this.mItems.get(i)).LIZ;
        }
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1742730vLI) {
            C1742730vLI c1742730vLI = (C1742730vLI) holder;
            EmojiBusinessMobHelper.LJJIFFI(this.y, "search_page", c1742730vLI.i, c1742730vLI.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        List<? extends Emoji> list;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        RemoteImageView remoteImageView;
        Emoji emoji;
        boolean z;
        C1746130vQm c1746130vQmUserFrescoImCache;
        ViewGroup viewGroup2;
        final String str;
        View view;
        if (i >= 0 && i < this.mItems.size()) {
            if (viewHolder instanceof C1742730vLI) {
                Resources resources = ((C1742780vLN) this.mItems.get(i)).LIZIZ;
                if (resources != null) {
                    int i2 = C1742730vLI.j;
                    ((C1742730vLI) viewHolder).h2(i, resources, false);
                }
            } else if ((viewHolder instanceof StoreSearchSingleResultVh) && (list = ((C1742780vLN) this.mItems.get(i)).LIZJ) != null) {
                int iLIZLLL = (i - this.A) % EmojiColumnsHelper.LIZLLL(0, 0);
                StoreSearchSingleResultVh storeSearchSingleResultVh = (StoreSearchSingleResultVh) viewHolder;
                storeSearchSingleResultVh.getClass();
                storeSearchSingleResultVh.b = list;
                View view2 = storeSearchSingleResultVh.itemView;
                if ((view2 instanceof LinearLayout) && (viewGroup = (ViewGroup) view2) != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View view3 = storeSearchSingleResultVh.itemView;
                        if ((view3 instanceof LinearLayout) && (viewGroup2 = (ViewGroup) view3) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i3);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RemoteImageView) && (remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                            if (i3 < list.size() && (emoji = list.get(i3)) != null) {
                                remoteImageView.setVisibility(0);
                                LoadParams.Builder builder = new LoadParams.Builder(remoteImageView);
                                builder.LIZIZ.LIZLLL = remoteImageView.getWidth();
                                builder.LIZIZ.LJ = remoteImageView.getHeight();
                                UrlModel animateUrl = emoji.getAnimateUrl();
                                if (animateUrl == null) {
                                    animateUrl = emoji.getStaticUrl();
                                }
                                LoadParams loadParams = builder.LIZIZ;
                                loadParams.LIZIZ = animateUrl;
                                loadParams.LJI = false;
                                IIMInternalService.Companion.getClass();
                                IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
                                if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                builder.LIZIZ(z);
                                C1883590z0U.LIZIZ(builder.LIZ());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS4S0202000_6(storeSearchSingleResultVh, emoji, iLIZLLL, i3, 1));
                            } else {
                                remoteImageView.setVisibility(8);
                            }
                        }
                    }
                }
            }
            C1742790vLO c1742790vLO = this.B;
            if (c1742790vLO != null && !c1742790vLO.LIZIZ && (str = c1742790vLO.LIZ) != null && viewHolder != null && (view = viewHolder.itemView) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0vLL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayoutManager linearLayoutManager;
                        C1742790vLO c1742790vLO2;
                        String str2;
                        RecyclerView.LayoutManager layoutManager = this.a.x.getLayoutManager();
                        String str3 = null;
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            int i4 = i;
                            String str4 = str;
                            C1742750vLK c1742750vLK = this.a;
                            if (linearLayoutManager.findLastVisibleItemPosition() == i4) {
                                C1742790vLO c1742790vLO3 = c1742750vLK.B;
                                if (c1742790vLO3 != null) {
                                    str3 = c1742790vLO3.LIZ;
                                }
                                if (Intrinsics.areEqual(str4, str3) && (c1742790vLO2 = c1742750vLK.B) != null && !c1742790vLO2.LIZIZ) {
                                    c1742790vLO2.LIZIZ = true;
                                    if (c1742790vLO2 != null && (str2 = c1742790vLO2.LIZ) != null && Intrinsics.areEqual(str2, C1742810vLQ.LIZLLL.LIZ) && !C1742810vLQ.LIZLLL.LIZIZ) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        C1742810vLQ.LIZLLL.LIZIZ = true;
                                        InterfaceC1866720yZH mobEvent = PlatformAbility.LIZIZ.getMobEvent();
                                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                        c1849320y7D.LJIJJLI(C1742810vLQ.LIZIZ - C1742810vLQ.LIZ, "pre_search_cost");
                                        c1849320y7D.LJIJJLI(C1742810vLQ.LIZJ - C1742810vLQ.LIZIZ, "search_cost");
                                        c1849320y7D.LJIJJLI(jCurrentTimeMillis - C1742810vLQ.LIZJ, "search_render_cost");
                                        c1849320y7D.LJIJJLI(jCurrentTimeMillis - C1742810vLQ.LIZ, "total_duration");
                                        mobEvent.onEventV3("event_store_search_perf", c1849320y7D.builder());
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        int iDip2Px;
        int iIntValue;
        if (viewGroup != null) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        int i2 = C1362650lSG.a;
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return C1362640lSF.LIZ(context);
                    }
                    Lazy<Pair<Integer, Integer>> lazy = StoreSearchSingleResultVh.c;
                    Context context2 = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C0BCD itemClickListener = this.z;
                    Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
                    int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
                    LinearLayout linearLayout = new LinearLayout(context2);
                    linearLayout.setOrientation(0);
                    linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGPrimary));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
                    for (int i3 = 0; i3 < iLIZLLL; i3++) {
                        Integer[] numArr = StoreSearchSingleResultVh.d;
                        if (i3 >= numArr.length) {
                            break;
                        }
                        RemoteImageView remoteImageView = new RemoteImageView(context2);
                        remoteImageView.setId(numArr[i3].intValue());
                        SceneContextHookUtil.setViewInvokePoint(remoteImageView, "com.ss.android.ugc.aweme.emoji.store.store.search.ui.StoreSearchSingleResultVh$Companion.create()");
                        Lazy<Pair<Integer, Integer>> lazy2 = StoreSearchSingleResultVh.c;
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(lazy2.getValue().getFirst().intValue(), lazy2.getValue().getFirst().intValue());
                        layoutParams.topMargin = lazy2.getValue().getSecond().intValue();
                        if (i3 == 0) {
                            iDip2Px = (int) UIUtils.dip2Px(context2, 16.0f);
                        } else {
                            iDip2Px = 0;
                        }
                        layoutParams.leftMargin = iDip2Px;
                        if (i3 == iLIZLLL - 1) {
                            iIntValue = (int) UIUtils.dip2Px(context2, 16.0f);
                        } else {
                            iIntValue = lazy2.getValue().getSecond().intValue();
                        }
                        layoutParams.rightMargin = iIntValue;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        remoteImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                        remoteImageView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040);
                        linearLayout.addView(remoteImageView);
                    }
                    return new StoreSearchSingleResultVh(linearLayout, itemClickListener);
                }
                int i4 = C1362650lSG.a;
                Context context3 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                return C1362640lSF.LIZ(context3);
            }
            int i5 = C1742730vLI.j;
            return C0BI4.LIZ(viewGroup, this.z);
        }
        int i6 = C1362650lSG.a;
        Context contextLJ = C1740710vI2.LJ();
        if (contextLJ == null) {
            contextLJ = C1740710vI2.LIZJ();
        }
        return C1362640lSF.LIZ(contextLJ);
    }

    public C1742750vLK(RecyclerView rv, int i, C1740060vGz itemClickListener) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.x = rv;
        this.y = i;
        this.z = itemClickListener;
    }
}
