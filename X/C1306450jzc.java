package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.commonfeed.model.DetailAlbumModel;
import com.ss.android.ugc.aweme.teen.commonfeed.model.FeedBottomDetailApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0jzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306450jzc extends AbstractC1334170kiK implements InterfaceC1304240jw3 {
    public final InterfaceC1306350jzS A;
    public boolean B;
    public RecyclerView C;
    public final ArrayList<AbstractC1306360jzT> D;
    public TeenAlbumInfo v;
    public final List<Aweme> w;
    public final String x;
    public final String y;
    public boolean z;

    public final int LLLLLZ() {
        return this.w.size();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return LLLLLZ();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.C = recyclerView;
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        Iterator<AbstractC1306360jzT> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(z);
        }
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 208, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!CollectionsKt___CollectionsKt.contains(this.D, holder) && (holder instanceof AbstractC1306360jzT)) {
            this.D.add(holder);
        }
        if (holder instanceof InterfaceC1306300jzN) {
            ((InterfaceC1306300jzN) holder).LLJILJIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (CollectionsKt___CollectionsKt.contains(this.D, holder) && (holder instanceof AbstractC1306360jzT)) {
            this.D.remove(holder);
        }
        if (holder instanceof InterfaceC1306300jzN) {
            ((InterfaceC1306300jzN) holder).onDetached();
        }
    }

    public final void LLLLLZIL(boolean z) {
        TeenAlbumInfo teenAlbumInfo;
        String albumId;
        int fakeAlbumType;
        if (!z) {
            showLoadMoreLoading();
        }
        if (!this.B && (teenAlbumInfo = this.v) != null && (albumId = teenAlbumInfo.getAlbumId()) != null) {
            this.B = true;
            FeedBottomDetailApi.API api = FeedBottomDetailApi.LIZ;
            int size = this.w.size();
            TeenAlbumInfo teenAlbumInfo2 = this.v;
            if (teenAlbumInfo2 != null) {
                fakeAlbumType = teenAlbumInfo2.getFakeAlbumType();
            } else {
                fakeAlbumType = 0;
            }
            FeedBottomDetailApi.LIZ.fetchAlbumFeed(albumId, size, 15, 2, fakeAlbumType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<DetailAlbumModel>() { // from class: X.0GoS
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.B = false;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    RecyclerView.LayoutManager layoutManager;
                    int right;
                    int width;
                    int iRoundToInt;
                    RecyclerView recyclerView;
                    Intrinsics.checkNotNullParameter(e, "e");
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
                    RecyclerView recyclerView2 = this.a.C;
                    LinearLayoutManager linearLayoutManager = null;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        linearLayoutManager = (LinearLayoutManager) layoutManager;
                    }
                    if (linearLayoutManager != null) {
                        C1306450jzc c1306450jzc = this.a;
                        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindLastVisibleItemPosition);
                        if (viewFindViewByPosition != null) {
                            right = viewFindViewByPosition.getRight();
                        } else {
                            right = 0;
                        }
                        RecyclerView recyclerView3 = c1306450jzc.C;
                        if (recyclerView3 != null) {
                            width = recyclerView3.getWidth();
                        } else {
                            width = 0;
                        }
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(right - width, 0);
                        if (iFindLastVisibleItemPosition > c1306450jzc.LLLLLZ() - 1) {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else if (iFindLastVisibleItemPosition == c1306450jzc.LLLLLZ() - 1) {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        int i = iRoundToInt - iCoerceAtLeast;
                        if (i > 0 && (recyclerView = c1306450jzc.C) != null) {
                            recyclerView.smoothScrollBy(-i, 0);
                        }
                    }
                    final C1306450jzc c1306450jzc2 = this.a;
                    RecyclerView recyclerView4 = c1306450jzc2.C;
                    if (recyclerView4 != null) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView4, new Runnable() { // from class: X.0GoT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1306450jzc2.LLLLL();
                            }
                        }, 300L);
                    }
                    this.a.B = false;
                }

                @Override // io.reactivex.Observer
                public final void onNext(DetailAlbumModel detailAlbumModel) {
                    String imprId;
                    DetailAlbumModel resp = detailAlbumModel;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    List<Aweme> items = resp.getItems();
                    if (items == null) {
                        items = CollectionsKt__CollectionsKt.emptyList();
                    }
                    for (Aweme aweme : items) {
                        LogPbBean logPb = resp.getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        } else {
                            imprId = null;
                        }
                        aweme.setRequestId(imprId);
                    }
                    int iLLLLLZ = this.a.LLLLLZ();
                    List<Aweme> list = this.a.w;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Aweme) it.next()).getAid());
                    }
                    C1306450jzc c1306450jzc = this.a;
                    boolean z2 = false;
                    int i = 0;
                    for (Aweme aweme2 : items) {
                        if (!arrayList.contains(aweme2.getAid())) {
                            i++;
                            c1306450jzc.w.add(aweme2);
                        }
                    }
                    C1306450jzc c1306450jzc2 = this.a;
                    Integer hasMore = resp.getHasMore();
                    if (hasMore != null && hasMore.intValue() == 1) {
                        z2 = true;
                    }
                    c1306450jzc2.z = z2;
                    this.a.notifyItemRangeInserted(iLLLLLZ, i);
                    C1306450jzc c1306450jzc3 = this.a;
                    c1306450jzc3.resetShowFooter(c1306450jzc3.z);
                    this.a.LLLLL();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1306430jza.k;
        TeenAlbumInfo teenAlbumInfo = this.v;
        InterfaceC1306350jzS fragmentContext = this.A;
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3612, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 208, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MarginLayoutParamsCompat.setMarginStart(marginLayoutParams, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1306430jza(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, teenAlbumInfo, fragmentContext);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        boolean z;
        UrlModel cover;
        long playCount;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        AwemeStatistics statistics;
        Video video;
        final Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this.w, i);
        if (viewHolder instanceof C1306430jza) {
            int i3 = 0;
            if (!this.z && i == LLLLLZ() - 1) {
                z = true;
            } else {
                z = false;
            }
            final C1306430jza c1306430jza = (C1306430jza) viewHolder;
            final String str = this.x;
            final String str2 = this.y;
            c1306430jza.e = aweme;
            c1306430jza.f = str;
            c1306430jza.g = str2;
            String desc = null;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(c1306430jza.h);
            lightenImageRequestBuilderLoad.display();
            DuxTextView duxTextView = c1306430jza.j;
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            duxTextView.setText(desc);
            DuxTextView duxTextView2 = c1306430jza.i;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                playCount = statistics.getPlayCount();
            } else {
                playCount = 0;
            }
            duxTextView2.setText(C1HGI.LIZ(playCount));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1306430jza.itemView, new View.OnClickListener() { // from class: X.0jzP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1306320jzP.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1306320jzP viewOnClickListenerC1306320jzP, View view) {
                    String simpleName;
                    TeenAlbumStatus teenAlbumStatus;
                    if (aweme != null && c1306430jza.d != null && !NoDoubleClickUtils.isDoubleClick(view)) {
                        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
                        c1311270k7OLJFF.LIZIZ = "Feed";
                        c1311270k7OLJFF.LIZJ = "Album";
                        c1311270k7OLJFF.LJIIJJI = 0;
                        TeenAlbumInfo teenAlbumInfo = c1306430jza.d;
                        if (teenAlbumInfo == null || (teenAlbumStatus = teenAlbumInfo.getStatus()) == null) {
                            teenAlbumStatus = new TeenAlbumStatus(0, 0, 0, 0L, 0L);
                            TeenAlbumInfo teenAlbumInfo2 = c1306430jza.d;
                            if (teenAlbumInfo2 != null) {
                                teenAlbumInfo2.setStatus(teenAlbumStatus);
                            }
                        }
                        int i4 = i + 1;
                        Integer recordEpisode = teenAlbumStatus.getRecordEpisode();
                        long jLongValue = 0;
                        if (recordEpisode != null && recordEpisode.intValue() == i4) {
                            Long recordProgress = teenAlbumStatus.getRecordProgress();
                            if (recordProgress != null) {
                                jLongValue = recordProgress.longValue();
                            }
                        } else {
                            teenAlbumStatus.setRecordProgress(0L);
                        }
                        teenAlbumStatus.setCurrentEpisode(Integer.valueOf(i4));
                        teenAlbumStatus.setRecordEpisode(Integer.valueOf(i4));
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//teen_mode_only/album_detail");
                        smartRouteBuildRoute.withParam("album_info", (Serializable) c1306430jza.d);
                        smartRouteBuildRoute.withParam("entrance_episode", i4);
                        smartRouteBuildRoute.withParam("entrance_progress", jLongValue);
                        smartRouteBuildRoute.withParam("enter_from", "explore");
                        smartRouteBuildRoute.withParam("rank", 0);
                        smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
                        smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "explore"), TuplesKt.to("enter_position", "last_viewed"), TuplesKt.to("channel_id", str), TuplesKt.to("channel_title", str2)));
                        smartRouteBuildRoute.open();
                        C1298460jmj.LIZ.onEvent("teen_video_card_click", c1306430jza.h2());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1306320jzP.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.ada.SingleVideoCardHolder$bind$4", "com_ss_android_ugc_aweme_teen_discovery_adapter_SingleVideoCardHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ViewGroup.LayoutParams layoutParams = c1306430jza.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (i == 0) {
                    i2 = C1306430jza.k;
                } else {
                    i2 = C1306430jza.l;
                }
                marginLayoutParams.setMarginStart(i2);
                if (z) {
                    i3 = C1306430jza.k;
                }
                marginLayoutParams.setMarginEnd(i3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1306430jza.itemView, marginLayoutParams);
            }
        }
        if (i == LLLLLZ() - 3 && this.z) {
            LLLLLZIL(true);
        }
    }

    public C1306450jzc(TeenAlbumInfo teenAlbumInfo, List<Aweme> awemeList, String str, String str2, boolean z, InterfaceC1306350jzS fragmentContext) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.v = teenAlbumInfo;
        this.w = awemeList;
        this.x = str;
        this.y = str2;
        this.z = z;
        this.A = fragmentContext;
        this.D = new ArrayList<>();
        this.o = new InterfaceC1512505pI() { // from class: X.0jze
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.LLLLLZIL(false);
            }
        };
        this.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (!this.z) {
            setShowFooter(false);
        }
    }
}
