package X;

import Y.ACListenerS16S0200000_2;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsMediaMixList;
import com.ss.android.ugc.aweme.feedliveshare.screen.data.TogetherFeedEvent;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19271910La extends AbstractC1328450kZ6 {
    public final FlsFragmentTab B;
    public final AwemeListPanelParams C;
    public final AnonymousClass0582 D;
    public C1334180kiL E;
    public FlsMediaMixList F;
    public final SparseIntArray G;
    public boolean H;
    public final C19272610Lh I;

    public final void LLLZIL() {
        this.G.clear();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        boolean z = this.H;
        return (z ? 1 : 0) + super.getBasicItemCount();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        this.H = false;
        this.F = null;
        super.clearData();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int basicItemViewType = super.getBasicItemViewType(i);
        if (this.H && i == 0) {
            return 1;
        }
        return basicItemViewType;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.G.get(i, -1);
        if (-1 == i2) {
            int itemViewType = super.getItemViewType(i);
            this.G.put(i, itemViewType);
            return itemViewType;
        }
        return i2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        LLLZIL();
        registerAdapterDataObserver(this.I);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        LLLZIL();
        unregisterAdapterDataObserver(this.I);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        this.E = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113111);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        LLLLLIL(strLJFF);
        C1334180kiL c1334180kiL = this.E;
        if (c1334180kiL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            c1334180kiL = null;
        }
        View view = c1334180kiL.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        View statusView = ((DmtStatusView) view).getStatusView(1);
        Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) statusView;
        textView.setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060098));
        textView.setText(strLJFF);
        C1334180kiL c1334180kiL2 = this.E;
        if (c1334180kiL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            return null;
        }
        return c1334180kiL2;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i == 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C19272310Le(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.D);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown viewType: ");
            sb.append(i);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c3, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C19272010Lb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.C, this.B);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ?? r0;
        ScalingUtils.ScaleType scaleType;
        String uri;
        List<String> urls;
        String nickName;
        String strLJJII;
        String ownerUserIdString;
        String string;
        String str;
        IRoom liveRoom;
        IBaseUser owner;
        IBaseUser owner2;
        IImageModel avatarThumb;
        IBaseUser owner3;
        IImageModel avatarThumb2;
        ArrayList<TogetherFeedEvent> arrayList;
        int itemViewType = getItemViewType(i);
        int i2 = i - (this.H ? 1 : 0);
        List<T> list = this.mItems;
        String string2 = null;
        if (list != 0 && i2 >= 0 && i2 < list.size()) {
            r0 = (Aweme) this.mItems.get(i2);
        } else {
            r0 = 0;
        }
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.viewholder.FlsMediaMixListViewHolder");
                C19272310Le c19272310Le = (C19272310Le) viewHolder;
                FlsMediaMixList flsMediaMixList = this.F;
                c19272310Le.getClass();
                if (flsMediaMixList != null && flsMediaMixList.LJJLIIIJLJLI() != null) {
                    AnonymousClass0581 anonymousClass0581 = c19272310Le.b;
                    List<MixStruct> list2 = flsMediaMixList.LJJLIIIJLJLI();
                    anonymousClass0581.getClass();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    anonymousClass0581.b = list2;
                    anonymousClass0581.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.viewholder.FlsAwemeViewHolder");
        C19272010Lb c19272010Lb = (C19272010Lb) viewHolder;
        if (r0 == 0) {
            c19272010Lb.getClass();
        } else {
            c19272010Lb.a = r0;
            c19272010Lb.j2();
            if (((Aweme) c19272010Lb.a).getIsTop() == 1 && c19272010Lb.g == FlsFragmentTab.Publish) {
                C2193408bp.LIZIZ(c19272010Lb.l);
            } else {
                C2193408bp.LIZ(c19272010Lb.l);
            }
            if (C21629519e6.LJJJJI(r0)) {
                scaleType = C659670PnO.LIZ;
            } else {
                scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            }
            c19272010Lb.b.getHierarchy().setActualImageScaleType(scaleType);
            long diggCount = 0;
            if (c19272010Lb.g == FlsFragmentTab.Publish && TextUtils.equals(c19272010Lb.f.LIZ.getUid(), C19272510Lg.LIZ())) {
                AwemeStatistics statistics = r0.getStatistics();
                if (statistics != null) {
                    diggCount = statistics.getPlayCount();
                }
                c19272010Lb.j.setText(C1HGI.LIZ(diggCount));
                c19272010Lb.i.setBackgroundResource(R.drawable.__res_0x7f081fb6);
            } else {
                FlsFragmentTab flsFragmentTab = c19272010Lb.g;
                if (flsFragmentTab == FlsFragmentTab.Favorite) {
                    AwemeStatistics statistics2 = r0.getStatistics();
                    if (statistics2 != null) {
                        diggCount = statistics2.getDiggCount();
                    }
                    c19272010Lb.j.setText(C1HGI.LIZ(diggCount));
                    c19272010Lb.i.setBackgroundResource(R.drawable.__res_0x7f081fb5);
                } else {
                    FlsFragmentTab flsFragmentTab2 = FlsFragmentTab.Live;
                    if (flsFragmentTab == flsFragmentTab2) {
                        UrlModel urlModel = new UrlModel();
                        IRoom liveRoom2 = ((Aweme) c19272010Lb.a).getLiveRoom();
                        if (liveRoom2 != null && (owner3 = liveRoom2.getOwner()) != null && (avatarThumb2 = owner3.getAvatarThumb()) != null) {
                            uri = avatarThumb2.getUri();
                        } else {
                            uri = null;
                        }
                        urlModel.setUri(uri);
                        IRoom liveRoom3 = ((Aweme) c19272010Lb.a).getLiveRoom();
                        if (liveRoom3 != null && (owner2 = liveRoom3.getOwner()) != null && (avatarThumb = owner2.getAvatarThumb()) != null) {
                            urls = avatarThumb.getUrls();
                        } else {
                            urls = null;
                        }
                        urlModel.setUrlList(urls);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.into(c19272010Lb.n);
                        lightenImageRequestBuilderLoad.callerId("FlsAwemeViewHolder");
                        lightenImageRequestBuilderLoad.display();
                        DmtTextView dmtTextView = c19272010Lb.o;
                        IRoom liveRoom4 = ((Aweme) c19272010Lb.a).getLiveRoom();
                        if (liveRoom4 != null && (owner = liveRoom4.getOwner()) != null) {
                            nickName = owner.getNickName();
                        } else {
                            nickName = null;
                        }
                        dmtTextView.setText(nickName);
                        c19272010Lb.f3904m.setVisibility(0);
                        if (c19272010Lb.g == flsFragmentTab2) {
                            AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                            if (anonymousClass1478 != null) {
                                strLJJII = anonymousClass1478.LJJII();
                            } else {
                                strLJJII = null;
                            }
                            Aweme aweme = (Aweme) c19272010Lb.a;
                            if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                                ownerUserIdString = liveRoom.getOwnerUserIdString();
                            } else {
                                ownerUserIdString = null;
                            }
                            IRoom liveRoom5 = ((Aweme) c19272010Lb.a).getLiveRoom();
                            if (liveRoom5 != null) {
                                string = Long.valueOf(liveRoom5.getRoomId()).toString();
                            } else {
                                string = null;
                            }
                            Long l = c19272010Lb.f.LIZJ;
                            if (l != null) {
                                string2 = l.toString();
                            }
                            if (Intrinsics.areEqual(strLJJII, AccountProxyService.userService().getCurUserId())) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            C19273010Ll.LJII("share_tab", ownerUserIdString, string, string2, str);
                        }
                    }
                }
            }
            synchronized (C414120G5n.LIZ) {
                arrayList = C414120G5n.LIZIZ;
            }
            Iterator<TogetherFeedEvent> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TogetherFeedEvent next = it.next();
                if (Intrinsics.areEqual(next.getAweme_id(), r0.getAid())) {
                    if (next != null) {
                        c19272010Lb.p.setVisibility(0);
                    }
                }
            }
            c19272010Lb.p.setVisibility(8);
            C2193408bp.LIZ(c19272010Lb.k);
            c19272010Lb.q.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19272010Lb.h, new ACListenerS16S0200000_2(this, (Object) r0, 558));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.10Lh] */
    public C19271910La(FlsFragmentTab fragmentTab, AwemeListPanelParams params, AnonymousClass0582 listener) {
        Intrinsics.checkNotNullParameter(fragmentTab, "fragmentTab");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.B = fragmentTab;
        this.C = params;
        this.D = listener;
        this.G = new SparseIntArray(18);
        this.I = new RecyclerView.AdapterDataObserver() { // from class: X.10Lh
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LLLZIL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LLLZIL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.LLLZIL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LLLZIL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                this.LIZ.LLLZIL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LLLZIL();
            }
        };
    }
}
