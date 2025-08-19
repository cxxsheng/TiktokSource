package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.LiveTypeForMultiLink;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663980PuL extends C0XF0<C664550PvG, C664050PuS> {
    public final LiveTypeForMultiLink b;
    public final InterfaceC664060PuT c;
    public boolean d;

    @Override // X.C0XF0
    public final long LIZ(C664550PvG c664550PvG) {
        C664550PvG item = c664550PvG;
        Intrinsics.checkNotNullParameter(item, "item");
        return item.LIZ;
    }

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        C664050PuS holder = (C664050PuS) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.onDetach();
    }

    public C663980PuL(LiveTypeForMultiLink liveTypeForMultiLink, C664350Puw linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(liveTypeForMultiLink, "liveTypeForMultiLink");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.b = liveTypeForMultiLink;
        this.c = linkSeatAbilityProvider;
    }

    @Override // X.C0XF0
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C664050PuS holder, C664550PvG item) {
        int i;
        C664030PuQ c664030PuQ;
        int itemCount;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.a.LIZIZ(item.LIZ, item);
        C663830Pu6<C664550PvG> c663830Pu6 = holder.a;
        int i2 = 0;
        if (item.LJIIIZ) {
            i = 0;
        } else {
            i = 4;
        }
        c663830Pu6.LJJ(i);
        if (!this.d) {
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
            }
            List<?> list = this.a.a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            Iterator it = CollectionsKt___CollectionsKt.reversed(list).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!(it.next() instanceof C663070Pss)) {
                    if (i2 >= 0 && (itemCount = (this.a.getItemCount() - 1) - i2) >= 0 && holder.getLayoutPosition() == itemCount) {
                        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
                        if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
                            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ2, "guest_seat_render", 0L, 2, null);
                        }
                        this.d = true;
                    }
                } else {
                    i2++;
                }
            }
        }
        InterfaceC667920Q1r interfaceC667920Q1rLIZLLL = C309840ByV.LIZLLL();
        if ((interfaceC667920Q1rLIZLLL instanceof C664030PuQ) && (c664030PuQ = (C664030PuQ) interfaceC667920Q1rLIZLLL) != null && !c664030PuQ.LIZ && holder.getLayoutPosition() == this.a.getItemCount() - 1 && c664030PuQ != null) {
            c664030PuQ.LIZIZ(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0Pu7, X.0PuX] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Pu7, X.0PuX, X.0PvV] */
    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        C663830Pu6 c663830Pu6LJI;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.c.getLinkWindowLayoutConfig();
        linkWindowLayoutConfig.getClass();
        int iLJIJJ = linkWindowLayoutConfig.LJIJJ();
        LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.c.getLinkWindowLayoutConfig();
        if (this.b == LiveTypeForMultiLink.Audio) {
            C666630Pyc audioFeedLayerUIConfig = this.c.getAudioFeedLayerUIConfig();
            if (iLJIJJ != 21) {
                if (iLJIJJ != 22) {
                    if (iLJIJJ != 24) {
                        if (iLJIJJ != 28) {
                            if (iLJIJJ != 30) {
                                if (C311630C3i.LJ(iLJIJJ)) {
                                    c663830Pu6LJI = C663990PuM.LJI(parent, MicSeatScene.VIDEO_LINK_EQUAL, this.c);
                                } else {
                                    c663830Pu6LJI = C663990PuM.LIZJ(parent, MicSeatScene.AUDIO_LINK, audioFeedLayerUIConfig, linkWindowLayoutConfig2, this.c);
                                }
                            } else {
                                c663830Pu6LJI = C663990PuM.LIZJ(parent, MicSeatScene.AUDIO_LINK_STAGE_ENLARGE, audioFeedLayerUIConfig, linkWindowLayoutConfig2, this.c);
                            }
                        } else {
                            c663830Pu6LJI = C663990PuM.LIZJ(parent, MicSeatScene.AUDIO_LINK_HAMLET_AVATAR, audioFeedLayerUIConfig, linkWindowLayoutConfig2, this.c);
                        }
                    } else {
                        c663830Pu6LJI = C663990PuM.LIZJ(parent, MicSeatScene.AUDIO_LINK_DYNAMIC_ISLAND, audioFeedLayerUIConfig, linkWindowLayoutConfig2, this.c);
                    }
                } else {
                    c663830Pu6LJI = C663990PuM.LIZJ(parent, MicSeatScene.AUDIO_LINK_LARGE, audioFeedLayerUIConfig, linkWindowLayoutConfig2, this.c);
                }
            } else {
                c663830Pu6LJI = C663990PuM.LIZJ(parent, MicSeatScene.AUDIO_LINK, audioFeedLayerUIConfig, linkWindowLayoutConfig2, this.c);
            }
        } else if (iLJIJJ != 4) {
            if (iLJIJJ != 15) {
                if (iLJIJJ != 21 && iLJIJJ != 109 && iLJIJJ != 111 && iLJIJJ != 112) {
                    if (C311630C3i.LJ(iLJIJJ)) {
                        c663830Pu6LJI = C663990PuM.LJI(parent, MicSeatScene.VIDEO_LINK_EQUAL, this.c);
                    } else {
                        c663830Pu6LJI = C663990PuM.LJI(parent, MicSeatScene.VIDEO_LINK_EQUAL, this.c);
                    }
                } else {
                    final MicSeatScene scene = MicSeatScene.VIDEO_LINK_EQUAL;
                    final InterfaceC664060PuT linkSeatAbilityProvider = this.c;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                    final ?? r2 = new C664700PvV(scene, linkSeatAbilityProvider) { // from class: X.0PuX
                        @Override // X.C664700PvV, X.AbstractC663290PtE
                        public final int LJIILIIL() {
                            return R.layout.__res_0x7f0d3dd8;
                        }

                        @Override // X.C664700PvV, X.AbstractC663290PtE
                        public final String LJIILL() {
                            return "MultiLinkFloatWindow1v8SmallGuestBasicLayer";
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(scene, linkSeatAbilityProvider);
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                        }
                    };
                    C664580PvJ c664580PvJ = new C664580PvJ(scene, r2, linkSeatAbilityProvider) { // from class: X.0PuY
                        public final C664100PuX k;

                        @Override // X.C664580PvJ, X.AbstractC663290PtE
                        public final int LJIILIIL() {
                            return R.layout.__res_0x7f0d3dd7;
                        }

                        @Override // X.C664580PvJ, X.AbstractC663290PtE
                        public final String LJIILL() {
                            return "MultiLinkFloatWindow1v8SmallGuestStatusLayer";
                        }

                        @Override // X.C664490PvA
                        public final void LJIJI() {
                            View viewLJIIJJI = LJIIJJI(R.id.amm);
                            Intrinsics.checkNotNull(viewLJIIJJI, "null cannot be cast to non-null type android.widget.TextView");
                            this.e = (TextView) viewLJIIJJI;
                            View viewLJIIJJI2 = LJIIJJI(R.id._1bo_res_0x7f0ab204);
                            Intrinsics.checkNotNull(viewLJIIJJI2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.view.PositionNameTv");
                            this.f = (PositionNameTv) viewLJIIJJI2;
                            View viewLJIIJJI3 = LJIIJJI(R.id._1dq_res_0x7f0ab256);
                            Intrinsics.checkNotNull(viewLJIIJJI3, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView");
                            this.g = (SeatPosTagLabelTextView) viewLJIIJJI3;
                            View viewLJIIJJI4 = LJIIJJI(R.id._1aj_res_0x7f0ab1d7);
                            Intrinsics.checkNotNull(viewLJIIJJI4, "null cannot be cast to non-null type android.widget.TextView");
                            this.h = (TextView) viewLJIIJJI4;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(scene, linkSeatAbilityProvider);
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            Intrinsics.checkNotNullParameter(r2, "basicLayer");
                            Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                            this.k = r2;
                        }
                    };
                    C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                    c663830Pu6.LJ(r2);
                    c663830Pu6.LJ(new C664250Pum(r2, scene, linkSeatAbilityProvider));
                    c663830Pu6.LJ(c664580PvJ);
                    boolean z = C0BST.LIZ;
                    c663830Pu6.LJ(new C663430PtS(r2, linkSeatAbilityProvider));
                    c663830Pu6.LJ(new C664530PvE(scene, c664580PvJ, r2, linkSeatAbilityProvider));
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c663830Pu6.LIZ(context);
                    c663830Pu6LJI = c663830Pu6;
                }
            } else {
                final MicSeatScene scene2 = MicSeatScene.VIDEO_LINK_EQUAL;
                final InterfaceC664060PuT linkSeatAbilityProvider2 = this.c;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                final ?? r1 = new C664700PvV(scene2, linkSeatAbilityProvider2) { // from class: X.0PuX
                    @Override // X.C664700PvV, X.AbstractC663290PtE
                    public final int LJIILIIL() {
                        return R.layout.__res_0x7f0d3dd8;
                    }

                    @Override // X.C664700PvV, X.AbstractC663290PtE
                    public final String LJIILL() {
                        return "MultiLinkFloatWindow1v8SmallGuestBasicLayer";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scene2, linkSeatAbilityProvider2);
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                    }
                };
                C663830Pu6 c663830Pu62 = new C663830Pu6(parent);
                c663830Pu62.LJ(r1);
                c663830Pu62.LJ(new AbstractC662910Psc<C664550PvG>(scene2, r1, linkSeatAbilityProvider2) { // from class: X.0Psb
                    public final C664100PuX d;
                    public View e;
                    public TextView f;
                    public boolean g;
                    public boolean h;
                    public C664550PvG i;

                    @Override // X.AbstractC662910Psc
                    public final int LJ() {
                        return R.layout.__res_0x7f0d3cac;
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void onDetach() {
                    }

                    public final void LJIIIIZZ() {
                        String nickName;
                        C0CI6 c0ci6;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
                        IBaseUser user;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ensureVisibility user: ");
                        C664550PvG c664550PvG = this.i;
                        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            nickName = user.getNickName();
                        } else {
                            nickName = null;
                        }
                        sb.append(nickName);
                        sb.append(", isShowingScore:");
                        sb.append(this.g);
                        sb.append(", isWatchingGame: ");
                        sb.append(this.h);
                        ALogger.d("MultiLinkGameGuestBusinessLayer", StringBuilderCache.release(sb));
                        if (this.g) {
                            UIUtils.setViewVisibility(this.e, 8);
                            UIUtils.setViewVisibility(this.f, 0);
                        } else if (this.h) {
                            UIUtils.setViewVisibility(this.e, 8);
                            UIUtils.setViewVisibility(this.f, 0);
                        } else {
                            UIUtils.setViewVisibility(this.e, 0);
                            UIUtils.setViewVisibility(this.f, 8);
                        }
                    }

                    public final void LJIIJJI() {
                        List<C2579309wy> list;
                        String nickName;
                        C0CI6 c0ci6;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
                        IBaseUser user;
                        Object next;
                        String idString;
                        C0CI6 c0ci62;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
                        IBaseUser user2;
                        C651630PaQ.f.getClass();
                        C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
                        CharSequence text = null;
                        if (c651630PaQLIZ != null) {
                            list = c651630PaQLIZ.c;
                        } else {
                            list = null;
                        }
                        if (C651620PaP.LJ() && list != null && (!list.isEmpty())) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    String str = ((C2579309wy) next).a;
                                    C664550PvG c664550PvG = this.i;
                                    if (c664550PvG != null && (c0ci62 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
                                        idString = user2.getIdString();
                                    } else {
                                        idString = null;
                                    }
                                    if (Intrinsics.areEqual(str, idString)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C2579309wy c2579309wy = (C2579309wy) next;
                            if (c2579309wy != null && !(!c2579309wy.b)) {
                                TextView textView = this.f;
                                if (textView != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("积分 ");
                                    sb.append(c2579309wy.c);
                                    textView.setText(StringBuilderCache.release(sb));
                                }
                                this.g = true;
                                this.h = false;
                            } else {
                                TextView textView2 = this.f;
                                if (textView2 != null) {
                                    textView2.setText("观战中");
                                }
                                this.g = false;
                                this.h = true;
                            }
                        } else {
                            this.g = false;
                            this.h = false;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateGameScore user: ");
                        C664550PvG c664550PvG2 = this.i;
                        if (c664550PvG2 != null && (c0ci6 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            nickName = user.getNickName();
                        } else {
                            nickName = null;
                        }
                        sb2.append(nickName);
                        sb2.append(", isShowingScore:");
                        sb2.append(this.g);
                        sb2.append(", isWatchingGame: ");
                        sb2.append(this.h);
                        sb2.append(", score: ");
                        TextView textView3 = this.f;
                        if (textView3 != null) {
                            text = textView3.getText();
                        }
                        sb2.append((Object) text);
                        ALogger.d("MultiLinkGameGuestBusinessLayer", StringBuilderCache.release(sb2));
                        LJIIIIZZ();
                    }

                    @Override // X.AbstractC662910Psc, X.InterfaceC663840Pu7
                    public final void LIZ(Context context2) throws Throwable {
                        TextView textView;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        super.LIZ(context2);
                        this.e = LJIIJJI(R.id._0_8_res_0x7f0ab178);
                        ViewGroup viewGroup = this.b;
                        final ViewGroup viewGroup2 = null;
                        if (viewGroup != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0___res_0x7f0ab17a);
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("root");
                            textView = null;
                        }
                        this.f = textView;
                        ViewGroup viewGroup3 = this.b;
                        if (viewGroup3 != null) {
                            viewGroup2 = viewGroup3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("root");
                        }
                        final TextView textView2 = this.f;
                        if (viewGroup2 != null && textView2 != null) {
                            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.06iM
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int width = viewGroup2.getWidth();
                                    ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    int marginStart = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
                                    ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    int marginEnd = marginStart + ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("parentWidth:");
                                    sb.append(width);
                                    sb.append(", margins: ");
                                    sb.append(marginEnd);
                                    ALogger.d("MultiLinkGameGuestBusinessLayer", StringBuilderCache.release(sb));
                                    textView2.setMaxWidth(width - marginEnd);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void LIZIZ(Object obj, int i) {
                        String nickName;
                        C0CI6 c0ci6;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
                        IBaseUser user;
                        C664550PvG itemData = (C664550PvG) obj;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        this.i = itemData;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onBind user: ");
                        C664550PvG c664550PvG = this.i;
                        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            nickName = user.getNickName();
                        } else {
                            nickName = null;
                        }
                        sb.append(nickName);
                        ALogger.d("MultiLinkGameGuestBusinessLayer", StringBuilderCache.release(sb));
                        C651630PaQ.f.getClass();
                        if (C651620PaP.LJ() && this.c == 0) {
                            LJIIJJI();
                        } else {
                            UIUtils.setViewVisibility(this.f, 8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(linkSeatAbilityProvider2);
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        Intrinsics.checkNotNullParameter(r1, "basicLayer");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                        this.d = r1;
                    }

                    @Override // X.AbstractC662910Psc, X.InterfaceC662920Psd
                    public final void LJIIJ(int i, C0CAT action, Object obj) {
                        String nickName;
                        C0CI6 c0ci6;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
                        IBaseUser user;
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (Intrinsics.areEqual(action, C663870PuA.LIZIZ)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("UpdateGameScore user: ");
                            C664550PvG c664550PvG = this.i;
                            if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                                nickName = user.getNickName();
                            } else {
                                nickName = null;
                            }
                            sb.append(nickName);
                            ALogger.d("MultiLinkGameGuestBusinessLayer", StringBuilderCache.release(sb));
                            LJIIJJI();
                        }
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void LJIIIZ(Object obj, int i, Bundle payload) {
                        String nickName;
                        C0CI6 c0ci6;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
                        IBaseUser user;
                        C664550PvG itemData = (C664550PvG) obj;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        Intrinsics.checkNotNullParameter(payload, "payload");
                        this.i = itemData;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onBindPayload user: ");
                        C664550PvG c664550PvG = this.i;
                        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            nickName = user.getNickName();
                        } else {
                            nickName = null;
                        }
                        sb.append(nickName);
                        ALogger.d("MultiLinkGameGuestBusinessLayer", StringBuilderCache.release(sb));
                        C651630PaQ.f.getClass();
                        if (C651620PaP.LJ() && this.c == 0) {
                            LJIIIIZZ();
                        }
                    }
                });
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c663830Pu62.LIZ(context2);
                c663830Pu6LJI = c663830Pu62;
            }
        } else {
            c663830Pu6LJI = C663990PuM.LJI(parent, MicSeatScene.VIDEO_LINK_EQUAL, this.c);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        return new C664050PuS(c663830Pu6LJI);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Bundle bundle;
        int i;
        C664050PuS holder = (C664050PuS) viewHolder;
        C664550PvG item = (C664550PvG) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LIZIZ(holder, item);
            return;
        }
        for (Object obj2 : payloads) {
            if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class")) {
                    holder.getClass();
                    holder.a.LJIIIZ(item, item.LIZ, bundle);
                    if (bundle.containsKey("payload_key_is_visible")) {
                        C663830Pu6<C664550PvG> c663830Pu6 = holder.a;
                        if (item.LJIIIZ) {
                            i = 0;
                        } else {
                            i = 4;
                        }
                        c663830Pu6.LJJ(i);
                    } else if (bundle.containsKey("payload_key_update_for_show_from")) {
                        holder.a.LIZIZ(item.LIZ, item);
                    }
                } else {
                    LIZIZ(holder, item);
                }
            }
        }
    }
}
