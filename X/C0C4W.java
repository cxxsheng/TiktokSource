package X;

import Y.AObjectS146S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* renamed from: X.0C4W, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C4W extends C04YA implements C0B5Z, View.OnClickListener {
    public static final String r;
    public boolean c;
    public C311850C4e d;
    public VideoTab e;
    public C0C4G f;
    public View g;
    public HSImageView h;
    public View j;
    public LiveDoubleColorBallAnimationView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f1431m;
    public C849740XEz n;
    public C0C4Y o;
    public boolean p;
    public VideoTab q;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/awemeplay/view/LiveVideoCommentSelectPanelAwemeListFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveVideoCommentSelectPanelAwemeListFragment";
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_video_comment_empty_list_image.png");
        r = StringBuilderCache.release(sb);
    }

    public final void hideLoading() {
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.k;
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.stopAnimate();
        }
    }

    @Override // X.C0B5Z
    public final C0C4H providerSelectedVideo() {
        MutableLiveData<C0C4H> mutableLiveData;
        C0C4G c0c4g = this.f;
        if (c0c4g != null && (mutableLiveData = c0c4g.b) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // X.C0B5Z
    public final void ju(C0C4H c0c4h) {
        MutableLiveData<C0C4H> mutableLiveData;
        C0C4G c0c4g = this.f;
        if (c0c4g != null && (mutableLiveData = c0c4g.b) != null) {
            mutableLiveData.setValue(c0c4h);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, C0C4W.class.getName());
            uV(this, view);
        }
    }

    public final void removeLoadingMoreFooter(boolean z) {
        List<?> list;
        C849740XEz c849740XEz;
        C0C4Y c0c4y = this.o;
        if (c0c4y != null) {
            c0c4y.d = 0;
        }
        C849740XEz c849740XEz2 = this.n;
        if (c849740XEz2 != null) {
            list = c849740XEz2.a;
        } else {
            list = null;
        }
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
        List listAsMutableList = TypeIntrinsics.asMutableList(list);
        if (listAsMutableList != null && listAsMutableList.size() > 0) {
            int size = listAsMutableList.size() - 1;
            if (listAsMutableList.get(size) instanceof C311910C4k) {
                listAsMutableList.remove(size);
                if (z && (c849740XEz = this.n) != null) {
                    c849740XEz.notifyItemRemoved(size);
                }
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        final int iIntValue;
        MutableLiveData<AbstractC311820C4b> mutableLiveData;
        Integer type;
        MutableLiveData<VideoTab> mutableLiveData2;
        MutableLiveData<C0C4H> mutableLiveData3;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        VideoTab videoTab = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("arg_video_tab");
        } else {
            serializable = null;
        }
        if (serializable instanceof VideoTab) {
            videoTab = (VideoTab) serializable;
        }
        this.e = videoTab;
        C0C4G c0c4g = this.f;
        if (c0c4g != null && (mutableLiveData3 = c0c4g.b) != null) {
            mutableLiveData3.observe(this, new AObjectS146S0100000_6(this, 8));
        }
        C0C4G c0c4g2 = this.f;
        if (c0c4g2 != null && (mutableLiveData2 = c0c4g2.c) != null) {
            mutableLiveData2.observe(this, new AObjectS146S0100000_6(this, 9));
        }
        VideoTab videoTab2 = this.e;
        if (videoTab2 != null && (type = videoTab2.getType()) != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        C311850C4e c311850C4e = (C311850C4e) ViewModelProviders.of(this, new ViewModelProvider.Factory(iIntValue) { // from class: X.0C4Z
            public final int a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                this.a = iIntValue;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C311850C4e(this.a);
            }
        }).get(C311850C4e.class);
        this.d = c311850C4e;
        if (c311850C4e != null && (mutableLiveData = c311850C4e.b) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 10));
        }
    }

    public final void vV(VideoTab videoTab) {
        final String ownerUserIdString;
        Long lValueOf;
        Integer type;
        IRoom value;
        IRoom value2;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            ownerUserIdString = value2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        if (ownerUserIdString != null && lValueOf != null && videoTab != null) {
            final long jLongValue = lValueOf.longValue();
            final Integer type2 = videoTab.getType();
            if (type2 != null) {
                Integer type3 = videoTab.getType();
                VideoTab videoTab2 = this.e;
                if (videoTab2 != null) {
                    type = videoTab2.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type3, type)) {
                    View view = this.g;
                    if (view != null && view.getVisibility() == 0) {
                        C303080Bnb.LIZ(type2.intValue(), 0, jLongValue, ownerUserIdString);
                    } else {
                        View view2 = this.l;
                        if (view2 != null && view2.getVisibility() == 0) {
                            C303080Bnb.LIZ(type2.intValue(), 0, jLongValue, ownerUserIdString);
                        } else {
                            RecyclerView recyclerView = this.f1431m;
                            if (recyclerView != null) {
                                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0C4X
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        RecyclerView.LayoutManager layoutManager;
                                        LinearLayoutManager linearLayoutManager;
                                        int iFindFirstVisibleItemPosition;
                                        int iFindLastVisibleItemPosition;
                                        List<?> list;
                                        LinearLayoutManager linearLayoutManager2;
                                        RecyclerView recyclerView2 = this.a.f1431m;
                                        RecyclerView.LayoutManager layoutManager2 = null;
                                        if (recyclerView2 != null) {
                                            layoutManager = recyclerView2.getLayoutManager();
                                        } else {
                                            layoutManager = null;
                                        }
                                        if (layoutManager instanceof GridLayoutManager) {
                                            linearLayoutManager = (LinearLayoutManager) layoutManager;
                                        } else {
                                            linearLayoutManager = null;
                                        }
                                        int i = 0;
                                        if (linearLayoutManager != null) {
                                            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                                        } else {
                                            iFindFirstVisibleItemPosition = 0;
                                        }
                                        RecyclerView recyclerView3 = this.a.f1431m;
                                        if (recyclerView3 != null) {
                                            layoutManager2 = recyclerView3.getLayoutManager();
                                        }
                                        if ((layoutManager2 instanceof GridLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
                                            iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                                        } else {
                                            iFindLastVisibleItemPosition = 0;
                                        }
                                        C849740XEz c849740XEz = this.a.n;
                                        if (c849740XEz != null && (list = c849740XEz.a) != null && (!list.isEmpty()) && iFindLastVisibleItemPosition >= 0 && iFindLastVisibleItemPosition < list.size() && (list.get(iFindLastVisibleItemPosition) instanceof C311910C4k)) {
                                            iFindLastVisibleItemPosition--;
                                        }
                                        int i2 = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
                                        if (i2 >= 0) {
                                            i = i2;
                                        }
                                        C303080Bnb.LIZ(type2.intValue(), i, jLongValue, ownerUserIdString);
                                    }
                                });
                            }
                        }
                    }
                }
            }
        }
        this.q = null;
    }

    public static void uV(C0C4W c0c4w, View view) {
        Integer numValueOf;
        C311850C4e c311850C4e;
        c0c4w.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id._1f7_res_0x7f0ab2b7 && (c311850C4e = c0c4w.d) != null) {
            c311850C4e.Yk1(new C311890C4i(true, false));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0c4w.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.awemeplay.v.LiveVideoCommentSelectPanelAwemeListFragment", "com_bytedance_android_live_liveinteract_awemeplay_view_LiveVideoCommentSelectPanelAwemeListFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1f3_res_0x7f0ab2b3);
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1f4_res_0x7f0ab2b4);
        this.h = hSImageView;
        ImageLoader.LJIIJ(hSImageView, r);
        HSImageView hSImageView2 = this.h;
        if (hSImageView2 != null && (hierarchy = hSImageView2.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f087262);
        }
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1f6_res_0x7f0ab2b6);
        this.k = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1f5_res_0x7f0ab2b5);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1f8_res_0x7f0ab2b8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1f7_res_0x7f0ab2b7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        this.f1431m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gx_res_0x7f0ac5c0);
        C849740XEz c849740XEz = new C849740XEz();
        this.n = c849740XEz;
        c849740XEz.a = new ArrayList();
        C849740XEz c849740XEz2 = this.n;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(C0C4H.class, new C0BAE(this.c, this));
        }
        C849740XEz c849740XEz3 = this.n;
        if (c849740XEz3 != null) {
            c849740XEz3.LLLLJI(C311910C4k.class, new C0XF0<C311910C4k, C311930C4m>() { // from class: X.0C4l
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) {
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
                    C311930C4m holder = (C311930C4m) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder.c == 1 && (liveDoubleColorBallAnimationView = holder.a) != null) {
                        liveDoubleColorBallAnimationView.startAnimate();
                    }
                }

                @Override // X.C0XF0
                public final void LJFF(RecyclerView.ViewHolder viewHolder) {
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
                    C311930C4m holder = (C311930C4m) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder.c == 1 && (liveDoubleColorBallAnimationView = holder.a) != null) {
                        liveDoubleColorBallAnimationView.stopAnimate();
                    }
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d41e9, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C311930C4m(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C311910C4k c311910C4k) {
                    C311930C4m holder = (C311930C4m) viewHolder;
                    C311910C4k item = c311910C4k;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    int i = item.LIZ;
                    holder.c = i;
                    if (i == 1) {
                        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = holder.a;
                        if (liveDoubleColorBallAnimationView != null) {
                            liveDoubleColorBallAnimationView.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    TextView textView = holder.b;
                    if (textView == null) {
                        return;
                    }
                    textView.setVisibility(0);
                }
            });
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0C4a
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                List arrayList;
                C849740XEz c849740XEz4 = this.LIZ.n;
                if (c849740XEz4 == null || (arrayList = c849740XEz4.a) == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.size() > 0 && i < arrayList.size() && (arrayList.get(i) instanceof C311910C4k)) {
                    return 3;
                }
                return 1;
            }
        });
        RecyclerView recyclerView = this.f1431m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerView2 = this.f1431m;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLU
                /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void getItemOffsets(android.graphics.Rect r4, android.view.View r5, androidx.recyclerview.widget.RecyclerView r6, androidx.recyclerview.widget.RecyclerView.State r7) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "outRect"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        java.lang.String r0 = "parent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "state"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        int r2 = r6.getChildAdapterPosition(r5)
                        r1 = 0
                        if (r2 < 0) goto L37
                        float r0 = X.C0BAE.d
                        int r0 = X.C0BAE.e
                        if (r2 >= r0) goto L37
                        r4.top = r1
                    L23:
                        float r0 = X.C0BAE.d
                        int r0 = X.C0BAE.e
                        int r2 = r2 % r0
                        if (r2 != 0) goto L31
                        r4.left = r1
                    L2c:
                        r4.right = r1
                        r4.bottom = r1
                        return
                    L31:
                        float r0 = X.C0BAE.d
                        int r0 = (int) r0
                        r4.left = r0
                        goto L2c
                    L37:
                        float r0 = X.C0BAE.d
                        float r0 = X.C0BAE.d
                        int r0 = (int) r0
                        r4.top = r0
                        goto L23
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BLU.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                }
            });
        }
        RecyclerView recyclerView3 = this.f1431m;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.n);
        }
        C0C4Y c0c4y = new C0C4Y(gridLayoutManager, new ALambdaS837S0100000_6(this, 69));
        this.o = c0c4y;
        RecyclerView recyclerView4 = this.f1431m;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(c0c4y);
        }
        C311850C4e c311850C4e = this.d;
        if (c311850C4e != null) {
            c311850C4e.Yk1(new C311890C4i(true, true));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d41e8, viewGroup, false);
    }
}
