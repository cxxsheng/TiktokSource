package X;

import Y.ACListenerS58S0100000_21;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.alading.live.SearchLiveItemViewHolder;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y87, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y87 extends SearchMultiVideoItemViewHolder implements C0YBO {
    public static final /* synthetic */ int z = 0;
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2543m;
    public Aweme n;
    public final SmartCircleImageView o;
    public final TextView p;
    public final SearchVideoView q;
    public final C0YC1 r;
    public final FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f2544t;
    public SearchLynxViewHolder u;
    public SearchLynxViewHolder v;
    public InterfaceC549410LZw w;
    public final SearchLiveCoreOld x;
    public final SearchLiveItemViewHolder y;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final InterfaceC873080Y6t k2() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.q;
    }

    @Override // X.C0YBO
    public final void J1() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", "ended");
        SearchLynxViewHolder searchLynxViewHolder = this.u;
        if (searchLynxViewHolder != null) {
            searchLynxViewHolder.LJI("liveStatusChange", jSONObject);
        }
        SearchLynxViewHolder searchLynxViewHolder2 = this.v;
        if (searchLynxViewHolder2 != null) {
            searchLynxViewHolder2.LJI("liveStatusChange", jSONObject);
        }
    }

    @Subscribe
    public final void onEvent(C0Y8A event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme aweme = this.n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && Intrinsics.areEqual(event.LIZIZ, "horizontal_list")) {
            C0Y88 c0y88 = new C0Y88("click_info", event, 111);
            try {
                String strOptString = event.LIZLLL.optString("search_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                c0y88.LIZ = strOptString;
                String strOptString2 = event.LIZLLL.optString("search_result_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                c0y88.LIZIZ = strOptString2;
                String strOptString3 = event.LIZLLL.optString("button_type");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                c0y88.LJ = strOptString3;
                String strOptString4 = event.LIZLLL.optString("token_type");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                c0y88.LJI = strOptString4;
                String strOptString5 = event.LIZLLL.optString("list_item_id");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                c0y88.LIZJ = strOptString5;
                String strOptString6 = event.LIZLLL.optString("is_aladdin");
                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                c0y88.LIZLLL = strOptString6;
                String strOptString7 = event.LIZLLL.optString("aladdin_button_type");
                Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                c0y88.LJFF = strOptString7;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xs.hor1.sea282", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            }
            InterfaceC871950Y2k interfaceC871950Y2kLJJJJL = LJJJJL();
            if (interfaceC871950Y2kLJJJJL != null) {
                interfaceC871950Y2kLJJJJL.LIZIZ(c0y88);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0YB7] */
    public C0Y87(View itemView, InterfaceC872300Y3t mContainerStatusProvider, a0 scrollManager, C0Y11 mPlayVideoObserver, View parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Room room;
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2543m = parent;
        this.o = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_avatar);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        this.r = new C0YC1(itemView);
        this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b2e);
        this.f2544t = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b8s);
        final SearchLiveCoreOld searchLiveCoreOld = new SearchLiveCoreOld();
        this.x = searchLiveCoreOld;
        this.y = new SearchLiveItemViewHolder(searchLiveCoreOld);
        LJJLL(new C0Y86(itemView));
        searchLiveCoreOld.e = scrollManager;
        searchLiveCoreOld.c = mContainerStatusProvider;
        searchLiveCoreOld.d = mPlayVideoObserver;
        searchLiveCoreOld.f = LLJL();
        searchLiveCoreOld.g = LJJJJL();
        searchLiveCoreOld.h = this;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y89
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                SearchLiveCoreOld searchLiveCoreOld2 = searchLiveCoreOld;
                searchLiveCoreOld2.getClass();
                searchLiveCoreOld2.k = false;
                searchLiveCoreOld2.l = true;
                searchLiveCoreOld2.LJIIJ();
                a0 a0Var = searchLiveCoreOld2.e;
                if (a0Var != null) {
                    a0Var.LJIJJ(searchLiveCoreOld2.f);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                InterfaceC909240Zex interfaceC909240Zex;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchLiveCoreOld searchLiveCoreOld2 = searchLiveCoreOld;
                searchLiveCoreOld2.getClass();
                searchLiveCoreOld2.k = true;
                a0 a0Var = searchLiveCoreOld2.e;
                if (a0Var != null) {
                    a0Var.LJIJI(searchLiveCoreOld2.f);
                }
                searchLiveCoreOld2.C = System.currentTimeMillis();
                Room room2 = searchLiveCoreOld2.D;
                if (room2 != null && (interfaceC909240Zex = searchLiveCoreOld2.f9429t) != null) {
                    interfaceC909240Zex.LJJIJIIJI(room2, searchLiveCoreOld2.y);
                }
            }
        });
        searchLiveCoreOld.a = itemView;
        searchLiveCoreOld.k = true;
        searchLiveCoreOld.y = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        View view = searchLiveCoreOld.a;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        searchLiveCoreOld.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        searchLiveCoreOld.x = new Runnable() { // from class: X.0YB7
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x00a3  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00c3 A[LOOP:0: B:22:0x00bd->B:24:0x00c3, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 348
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0YB7.run():void");
            }
        };
        LivePlayHelper livePlayHelperLJZI = LiveOuterService.LLLLLLIL().LJZI(searchLiveCoreOld.x);
        Intrinsics.checkNotNullExpressionValue(livePlayHelperLJZI, "generateLivePlayHelper(...)");
        searchLiveCoreOld.f9429t = livePlayHelperLJZI;
        if (searchLiveCoreOld.u == null && (room = searchLiveCoreOld.D) != null && room.isPaidRoom()) {
            searchLiveCoreOld.u = LiveOuterService.LLLLLLIL().LJIL();
        }
        searchLiveCoreOld.LJI();
        View view2 = searchLiveCoreOld.a;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS58S0100000_21(searchLiveCoreOld, 32));
        }
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y84
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                View view3;
                Intrinsics.checkNotNullParameter(v, "v");
                if (SearchItemParamsWeakMapRemoveOpt.LIZ() && (view3 = this.a.x.a) != null) {
                    C1184410gom.LIZJ(view3);
                }
                EventBusWrapper.unregister(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                SearchVideoDataProvider searchVideoDataProviderT0;
                ItemMobParam itemMobParam;
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
                if (SearchItemParamsWeakMapRemoveOpt.LIZ()) {
                    C0Y87 c0y87 = this.a;
                    View view3 = c0y87.x.a;
                    if (view3 != null && (searchVideoDataProviderT0 = c0y87.T0()) != null && (itemMobParam = searchVideoDataProviderT0.x) != null) {
                        C1184410gom.LIZIZ(view3, itemMobParam);
                    }
                }
            }
        });
    }
}
