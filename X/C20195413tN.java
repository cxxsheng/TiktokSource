package X;

import android.app.Activity;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.play.ListenAwemePlaylistVM$initPlayingListPanelContent$adapter$1;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.RoundImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.13tN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20195413tN extends C14CV<C1326500kVx> implements InterfaceC20195813tR<C1326500kVx>, InterfaceC20195613tP {
    public final ListenAwemeNewPlayer b;
    public final C08QB c;
    public final ListenAwemeFragmentVM d;
    public final RecyclerView e;
    public final List<InterfaceC1324110kS6> f;
    public int g;
    public C20140813kZ h;
    public int i;
    public List<? extends C20140813kZ> j;
    public List<C20140813kZ> k;
    public final C20195213tL l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.k.size();
    }

    @Override // X.InterfaceC20195613tP
    public final void LJL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC20195613tP
    public final void p1(List<String> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
    }

    @Override // X.InterfaceC20195613tP
    public final void LJLIIIL(final Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final C20140813kZ c20140813kZLIZ = C20193913t8.LIZ(aweme, 0, false, 7);
        if (c20140813kZLIZ == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.13kd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioPlayMode value;
                AbstractC20195513tO abstractC20195513tO;
                AbstractC20195513tO abstractC20195513tO2;
                MutableLiveData<AudioPlayMode> mutableLiveData;
                AudioPlayMode value2;
                int i;
                String aid;
                C20140813kZ c20140813kZYk1;
                Aweme aweme2;
                AbstractC20195513tO abstractC20195513tO3;
                AbstractC20195513tO abstractC20195513tO4;
                String aid2;
                C20140813kZ c20140813kZYk12;
                Aweme aweme3;
                MutableLiveData<AudioPlayMode> mutableLiveData2;
                C20195413tN c20195413tN = this.a;
                Aweme aweme4 = aweme;
                C20140813kZ c20140813kZ = c20140813kZLIZ;
                try {
                    Unit unit = null;
                    if (!c20195413tN.k.isEmpty()) {
                        ListenAwemeFragmentVM listenAwemeFragmentVM = c20195413tN.d;
                        if (listenAwemeFragmentVM != null && (mutableLiveData2 = listenAwemeFragmentVM.r) != null) {
                            value2 = mutableLiveData2.getValue();
                        } else {
                            value2 = null;
                        }
                        if (value2 == AudioPlayMode.PLAY_IN_REVERSE) {
                            Iterator<C20140813kZ> it = c20195413tN.k.iterator();
                            i = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    String aid3 = it.next().getAweme().getAid();
                                    ListenAwemeFragmentVM listenAwemeFragmentVM2 = c20195413tN.d;
                                    if (listenAwemeFragmentVM2 != null && (c20140813kZYk12 = listenAwemeFragmentVM2.Yk1()) != null && (aweme3 = c20140813kZYk12.getAweme()) != null) {
                                        aid2 = aweme3.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    if (Intrinsics.areEqual(aid3, aid2)) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                } else {
                                    i = -1;
                                    break;
                                }
                            }
                        } else {
                            Iterator<C20140813kZ> it2 = c20195413tN.k.iterator();
                            int i2 = 0;
                            while (true) {
                                if (it2.hasNext()) {
                                    String aid4 = it2.next().getAweme().getAid();
                                    ListenAwemeFragmentVM listenAwemeFragmentVM3 = c20195413tN.d;
                                    if (listenAwemeFragmentVM3 != null && (c20140813kZYk1 = listenAwemeFragmentVM3.Yk1()) != null && (aweme2 = c20140813kZYk1.getAweme()) != null) {
                                        aid = aweme2.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    if (Intrinsics.areEqual(aid4, aid)) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    i2 = -1;
                                    break;
                                }
                            }
                            i = i2 + 1;
                        }
                        Iterator<C20140813kZ> it3 = c20195413tN.k.iterator();
                        int i3 = 0;
                        while (true) {
                            if (it3.hasNext()) {
                                if (Intrinsics.areEqual(it3.next().getAweme().getAid(), c20140813kZ.getAweme().getAid())) {
                                    break;
                                } else {
                                    i3++;
                                }
                            } else {
                                i3 = -1;
                                break;
                            }
                        }
                        if (i <= c20195413tN.k.size() && i3 < c20195413tN.k.size()) {
                            if (i3 >= 0) {
                                if (i3 + 1 == i) {
                                    return;
                                }
                                c20195413tN.k.add(i, c20140813kZ);
                                c20195413tN.k.remove(i3);
                                c20195413tN.notifyItemMoved(i3, i);
                                ListenAwemeFragmentVM listenAwemeFragmentVM4 = c20195413tN.d;
                                if (listenAwemeFragmentVM4 != null && (abstractC20195513tO4 = listenAwemeFragmentVM4.c) != null) {
                                    abstractC20195513tO4.vl1(i3, i);
                                    unit = Unit.INSTANCE;
                                }
                            } else {
                                c20195413tN.k.add(i, c20140813kZ);
                                c20195413tN.notifyItemInserted(i);
                                ListenAwemeFragmentVM listenAwemeFragmentVM5 = c20195413tN.d;
                                if (listenAwemeFragmentVM5 != null && (abstractC20195513tO3 = listenAwemeFragmentVM5.c) != null) {
                                    abstractC20195513tO3.ul1(i, CollectionsKt__CollectionsKt.mutableListOf(c20140813kZ));
                                    unit = Unit.INSTANCE;
                                }
                            }
                        } else {
                            LocalAddPlayingListCacheManager.LIZIZ(aweme4);
                            return;
                        }
                    } else {
                        ListenAwemeFragmentVM listenAwemeFragmentVM6 = c20195413tN.d;
                        if (listenAwemeFragmentVM6 != null && (mutableLiveData = listenAwemeFragmentVM6.r) != null) {
                            value = mutableLiveData.getValue();
                        } else {
                            value = null;
                        }
                        if (value == AudioPlayMode.PLAY_IN_REVERSE) {
                            c20195413tN.k.add(0, c20140813kZ);
                            c20195413tN.notifyItemInserted(0);
                            ListenAwemeFragmentVM listenAwemeFragmentVM7 = c20195413tN.d;
                            if (listenAwemeFragmentVM7 != null && (abstractC20195513tO2 = listenAwemeFragmentVM7.c) != null) {
                                abstractC20195513tO2.ul1(0, CollectionsKt__CollectionsKt.mutableListOf(c20140813kZ));
                                unit = Unit.INSTANCE;
                            }
                        } else {
                            List<C20140813kZ> list = c20195413tN.k;
                            list.add(list.size(), c20140813kZ);
                            c20195413tN.notifyItemInserted(c20195413tN.k.size());
                            ListenAwemeFragmentVM listenAwemeFragmentVM8 = c20195413tN.d;
                            if (listenAwemeFragmentVM8 != null && (abstractC20195513tO = listenAwemeFragmentVM8.c) != null) {
                                abstractC20195513tO.ul1(c20195413tN.k.size(), CollectionsKt__CollectionsKt.mutableListOf(c20140813kZ));
                                unit = Unit.INSTANCE;
                            }
                        }
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.lis.ListenAwemeListAdapter$onDataAdd$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        MutableLiveData<PlayingItemInfo> mutableLiveData;
        C1326500kVx holder = (C1326500kVx) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ListenAwemeFragmentVM listenAwemeFragmentVM = holder.c;
        if (listenAwemeFragmentVM != null && (mutableLiveData = listenAwemeFragmentVM.f) != null) {
            mutableLiveData.removeObserver(holder);
        }
        holder.a.LJIIJ(holder);
    }

    @Override // X.InterfaceC20195813tR
    public final void LLILLIZIL(RecyclerView.ViewHolder viewHolder) {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        String aid;
        Aweme aweme;
        C1326500kVx c1326500kVx = (C1326500kVx) viewHolder;
        if (c1326500kVx != null) {
            c1326500kVx.h = false;
            View view = c1326500kVx.itemView;
            if (view != null) {
                view.setTranslationZ(0.0f);
            }
        }
        int i = this.g;
        InterfaceC20195813tR.c4.getClass();
        if (i != -1) {
            if (this.g == 0 && (listenAwemeFragmentVM = this.d) != null) {
                C20140813kZ c20140813kZ = this.h;
                EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVM, null);
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderLJIIIZ.appendParam("drag_group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("drag_listen_list", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "dragListenList", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/datasource/ListenFeedItem;)V", ProfileManager.VERSION);
            }
            this.g = -1;
            this.h = null;
            this.i = -1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MutableLiveData<PlayingItemInfo> mutableLiveData;
        C1326500kVx holder = (C1326500kVx) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C20140813kZ item = this.k.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        holder.j2(item);
        Activity activity = ViewUtils.getActivity(holder.itemView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ComponentActivity componentActivity = (ComponentActivity) activity;
        ListenAwemeFragmentVM listenAwemeFragmentVM = holder.c;
        if (listenAwemeFragmentVM != null && (mutableLiveData = listenAwemeFragmentVM.f) != null) {
            mutableLiveData.observe(componentActivity, holder);
        }
        holder.a.LIZ(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d21cd, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final ListenAwemeNewPlayer listenAwemeNewPlayer = this.b;
        final C08QB c08qb = this.c;
        final ListenAwemeFragmentVM listenAwemeFragmentVM = this.d;
        C1326500kVx c1326500kVx = new C1326500kVx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listenAwemeNewPlayer, c08qb, listenAwemeFragmentVM) { // from class: X.0l6u
            public final RoundImageView j;
            public final DuxTextView k;
            public final DuxTextView l;

            /* renamed from: m, reason: collision with root package name */
            public final DuxTextView f3255m;
            public final DuxTextView n;
            public final DuxImageView o;
            public final LinearLayout p;
            public final LottieAnimationView q;
            public final DuxImageView r;

            @Override // X.C1326500kVx, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                String aid;
                Aweme aweme = this.e;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid) && this.i) {
                    this.q.pauseAnimation();
                }
            }

            @Override // X.C1326500kVx, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                String aid;
                Aweme aweme = this.e;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid) && this.i) {
                    this.q.playAnimation();
                }
            }

            @Override // X.C1326500kVx
            public final void setSelected(boolean z) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                super.setSelected(z);
                LinearLayout linearLayout = this.p;
                if (z) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f06001d);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060121);
                }
                linearLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                if (z) {
                    this.r.setVisibility(0);
                    this.q.playAnimation();
                    this.q.setVisibility(0);
                } else {
                    this.r.setVisibility(8);
                    this.q.pauseAnimation();
                    this.q.setVisibility(8);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x0277  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x028e  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x02ab  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x02af  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x02c6  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x02e1  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00b1 A[PHI: r1
              0x00b1: PHI (r1v22 java.lang.Integer) = (r1v15 java.lang.Integer), (r1v23 java.lang.Integer) binds: [B:127:0x02bf, B:28:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
            @Override // X.C1326500kVx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void j2(final X.C20140813kZ r19) {
                /*
                    Method dump skipped, instructions count: 757
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1349410l6u.j2(X.13kZ):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listenAwemeNewPlayer, c08qb, listenAwemeFragmentVM);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                Intrinsics.checkNotNullParameter(listenAwemeNewPlayer, "player");
                Intrinsics.checkNotNullParameter(c08qb, "callback");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zd_);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                RoundImageView roundImageView = (RoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.j = roundImageView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zkr);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                this.k = duxTextView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l9v);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                this.l = duxTextView2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.me2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                this.f3255m = duxTextView3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.me7);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                DuxTextView duxTextView4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                this.n = duxTextView4;
                DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_d);
                this.o = duxImageView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wb_);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                this.p = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4eb_res_0x7f0ac558);
                this.q = lottieAnimationView;
                this.r = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ea_res_0x7f0ac557);
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                roundImageView.LIZJ(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
                ListenAwemeCommonExtKt.LJI(duxTextView, null, null);
                ListenAwemeCommonExtKt.LJI(duxTextView2, null, null);
                ListenAwemeCommonExtKt.LJI(duxTextView4, null, null);
                ListenAwemeCommonExtKt.LJI(duxTextView3, null, null);
                if (duxImageView != null) {
                    ListenAwemeCommonExtKt.LJ(duxImageView, null, null, null);
                    duxImageView.setVisibility(0);
                }
                lottieAnimationView.setAnimation("soundwave.json");
            }
        };
        ((ArrayList) this.f).add(c1326500kVx);
        return c1326500kVx;
    }

    @Override // X.InterfaceC20195813tR
    public final void LLLLII(int i, RecyclerView.ViewHolder viewHolder) {
        AbstractC20195513tO abstractC20195513tO;
        if (!this.k.isEmpty()) {
            try {
                C20140813kZ c20140813kZRemove = this.k.remove(i);
                if (c20140813kZRemove != null) {
                    this.h = c20140813kZRemove;
                    notifyItemRemoved(i);
                    ListenAwemeFragmentVM listenAwemeFragmentVM = this.d;
                    if (listenAwemeFragmentVM != null) {
                        C20139813kP.LJII(listenAwemeFragmentVM, this.h);
                    }
                    ListenAwemeFragmentVM listenAwemeFragmentVM2 = this.d;
                    if (listenAwemeFragmentVM2 != null && (abstractC20195513tO = listenAwemeFragmentVM2.c) != null) {
                        C554370Lhw<C20140813kZ> value = abstractC20195513tO.ol1().getValue();
                        if (value != null) {
                            value.LIZIZ(new C554340Lht(i), "flow_reset");
                        }
                        abstractC20195513tO.tl1();
                    }
                    InterfaceC20195813tR.c4.getClass();
                    this.g = 1;
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    Result.m1866constructorimpl(DuxToastV2.makeShowSystemToast$default(duxToastV2, appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f1150ed), null, null, 0, true, null, false, 220, null));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.lis.ListenAwemeListAdapter", "onItemSwiped", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.InterfaceC20195813tR
    public final void LLLILZLLLI(RecyclerView.ViewHolder viewHolder, int i, int i2) {
        AbstractC20195513tO abstractC20195513tO;
        if (!this.k.isEmpty()) {
            try {
                C20140813kZ c20140813kZRemove = this.k.remove(i);
                if (this.i == -1) {
                    this.i = i;
                }
                this.h = c20140813kZRemove;
                this.k.add(i2, c20140813kZRemove);
                notifyItemMoved(i, i2);
                ListenAwemeFragmentVM listenAwemeFragmentVM = this.d;
                if (listenAwemeFragmentVM != null && (abstractC20195513tO = listenAwemeFragmentVM.c) != null) {
                    abstractC20195513tO.vl1(i, i2);
                }
                C559490LqC.LIZIZ(30L);
                if (this.i == i2) {
                    InterfaceC20195813tR.c4.getClass();
                    this.g = -1;
                } else {
                    InterfaceC20195813tR.c4.getClass();
                    this.g = 0;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.lis.ListenAwemeListAdapter", "onItemMove", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.13tL] */
    public C20195413tN(ListenAwemeNewPlayer player, ListenAwemePlaylistVM$initPlayingListPanelContent$adapter$1 callback, ListenAwemeFragmentVM listenAwemeFragmentVM, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.b = player;
        this.c = callback;
        this.d = listenAwemeFragmentVM;
        this.e = recyclerView;
        this.f = new ArrayList();
        InterfaceC20195813tR.c4.getClass();
        this.g = -1;
        this.i = -1;
        this.j = CollectionsKt__CollectionsKt.emptyList();
        this.k = new ArrayList();
        this.l = new DiffUtil.Callback() { // from class: X.13tL
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.k.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.j.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.a.k, i2);
                C20140813kZ c20140813kZ2 = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.a.j, i);
                if (c20140813kZ != null && c20140813kZ2 != null) {
                    String aid = c20140813kZ.getAweme().getAid();
                    String aid2 = c20140813kZ2.getAweme().getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    return Intrinsics.areEqual(aid, aid2);
                }
                return false;
            }
        };
    }
}
