package X;

import Y.AConsumerS276S0200000_19;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchTouchActionView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Xs1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866380Xs1 extends LinearLayout implements h {
    public SearchVideoView A;
    public FrameLayout B;
    public SmartImageView C;
    public SearchTouchActionView D;
    public ImageView E;
    public ImageView F;
    public ImageView G;
    public MusicTimeView H;
    public LinearLayout I;

    /* renamed from: J, reason: collision with root package name */
    public FrameLayout f2468J;
    public VideoPlayerProgressbar K;
    public RelativeLayout L;
    public FrameLayout M;
    public ViewGroup N;

    /* renamed from: O, reason: collision with root package name */
    public ImageView f2469O;
    public C865800Xr5 P;
    public FollowFeedCommentLayout Q;
    public C1074360dxH a;
    public C1073260dvV b;
    public C0YU2 c;
    public AConsumerS276S0200000_19 d;
    public C872770Y5o e;
    public Function0<Unit> f;
    public CollectView g;
    public Aweme h;
    public TopicVideoCardStruct i;
    public AbstractC900410ZDw j;
    public long k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2470m;
    public final Lazy n;
    public String o;
    public int p;
    public ItemMobParam q;
    public C873710Y9e r;
    public SearchSlidesPhotosAlbum s;

    /* renamed from: t, reason: collision with root package name */
    public C1660070tBy f2471t;
    public RelativeLayout u;
    public DmtTextView v;
    public CircleImageView w;
    public LinearLayout x;
    public LinearLayout y;
    public LinearLayout z;

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void oZ(Exception exc, Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
    }

    public final C873710Y9e getActionHelper() {
        return this.r;
    }

    public final String getEnterFrom() {
        return this.o;
    }

    public final ItemMobParam getItemMobParams() {
        return this.q;
    }

    public final int getPageType() {
        return this.p;
    }

    public final SearchSlidesPhotosAlbum getSearchSlidesPhotosAlbum() {
        return this.s;
    }

    public final C1660070tBy getSearchSlidesPhotosAlbumNew() {
        return this.f2471t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[PHI: r11
      0x008f: PHI (r11v17 java.lang.String) = (r11v1 java.lang.String), (r11v0 java.lang.String) binds: [B:27:0x008d, B:19:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x086d  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0881 A[PHI: r11
      0x0881: PHI (r11v4 java.lang.String) = (r11v1 java.lang.String), (r11v2 java.lang.String), (r11v17 java.lang.String) binds: [B:27:0x008d, B:393:0x0880, B:29:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.fragment.app.Fragment r23, com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct r24, X.C1074360dxH r25, X.C1073260dvV r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C866380Xs1.LIZ(androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct, X.0dxH, X.0dvV):void");
    }

    private final IAwemeCollectEventDispatcher getMAwemeCollectDispatcher() {
        return (IAwemeCollectEventDispatcher) this.f2470m.getValue();
    }

    private final int getMMaxDuration() {
        return ((Number) this.n.getValue()).intValue();
    }

    public final IAwemeService getMAwemeService() {
        return (IAwemeService) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final boolean isViewValid() {
        AbstractC900410ZDw abstractC900410ZDw = this.j;
        if (abstractC900410ZDw != null && abstractC900410ZDw.isViewValid() && getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC900410ZDw abstractC900410ZDw;
        FragmentActivity activity;
        super.onAttachedToWindow();
        this.k = System.currentTimeMillis();
        final Aweme aweme = this.h;
        if (aweme != null && (abstractC900410ZDw = this.j) != null && (activity = abstractC900410ZDw.getActivity()) != null) {
            IAwemeCollectEventDispatcher mAwemeCollectDispatcher = getMAwemeCollectDispatcher();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            this.f = mAwemeCollectDispatcher.LIZIZ(aid, new C1EIE() { // from class: X.0Xs0
                @Override // X.C1EIE
                public final void K(String awemeId, boolean z) {
                    long collectCount;
                    Aweme awemeById;
                    AwemeStatistics statistics;
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                    IAwemeService mAwemeService = this.getMAwemeService();
                    if (mAwemeService != null && (awemeById = mAwemeService.getAwemeById(aweme.getAid())) != null && (statistics = awemeById.getStatistics()) != null) {
                        collectCount = statistics.getCollectCount();
                    } else {
                        collectCount = 0;
                    }
                    CollectView collectView = this.g;
                    if (collectView != null) {
                        collectView.LIZ(collectCount, z, true);
                    }
                }
            }, activity);
        }
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k = -1L;
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
        VideoPlayerProgressbar videoPlayerProgressbar = this.K;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.setVisibility(8);
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.s;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIIIZZ();
        }
        C1660070tBy c1660070tBy = this.f2471t;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIIZ();
        }
        EventBusWrapper.unregister(this);
    }

    public final void setActionHelper(C873710Y9e c873710Y9e) {
        this.r = c873710Y9e;
    }

    public final void setEnterFrom(String str) {
        this.o = str;
    }

    public final void setItemMobParams(ItemMobParam itemMobParam) {
        this.q = itemMobParam;
    }

    public final void setPageType(int i) {
        this.p = i;
    }

    public final void setSearchSlidesPhotosAlbum(SearchSlidesPhotosAlbum searchSlidesPhotosAlbum) {
        this.s = searchSlidesPhotosAlbum;
    }

    public final void setSearchSlidesPhotosAlbumNew(C1660070tBy c1660070tBy) {
        this.f2471t = c1660070tBy;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public void setPresenter(C1074340dxF c1074340dxF) {
        C1074360dxH c1074360dxH;
        if (c1074340dxF instanceof C1074360dxH) {
            c1074360dxH = (C1074360dxH) c1074340dxF;
        } else {
            c1074360dxH = null;
        }
        this.a = c1074360dxH;
    }

    public final void LIZIZ(Aweme aweme) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1y6_res_0x7f0ab5b5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String strLIZ = C877450YNo.LIZ(aweme);
        if (strLIZ != null && strLIZ.length() != 0) {
            textView.setText(strLIZ);
        }
    }

    public final void LJFF(C871930Y2i c871930Y2i) {
        int duration;
        MusicTimeView musicTimeView;
        Video video;
        VideoPlayerProgressbar videoPlayerProgressbar = this.K;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.LIZ((int) c871930Y2i.LIZ, c871930Y2i);
        }
        Aweme aweme = this.h;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        if (duration > getMMaxDuration() * 1000 && (musicTimeView = this.H) != null) {
            musicTimeView.LJIL((int) c871930Y2i.LIZ, c871930Y2i);
        }
    }

    @Subscribe
    public final void onShareCompleteEvent(ShareCompleteEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.aid;
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已私信分享给 ");
            sb.append(event.contact.getDisplayName());
            DmtToast.makeNeutralToast(applicationContext, StringBuilderCache.release(sb)).show();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ui.v.TopicSingleCardView", "com_ss_android_ugc_aweme_topic_ui_view_TopicSingleCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getVisibility() == 0 && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            Aweme aweme = this.h;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(obj, aid)) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid2);
                if (awemeById == null) {
                    return;
                }
                this.h = awemeById;
                C872770Y5o c872770Y5o = this.e;
                if (c872770Y5o != null) {
                    c872770Y5o.LIZIZ(awemeById);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object[]] */
    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        ?? r6;
        CommentEventDiggParam commentEventDiggParam;
        String str;
        TopicVideoCardStruct topicVideoCardStruct;
        List commentList;
        List<Comment> commentList2;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getVisibility() != 0) {
            return;
        }
        Object obj = event.LIZIZ;
        String aid = null;
        if ((obj instanceof Object[]) && (r6 = (Object[]) obj) != 0 && r6.length >= 2) {
            int i = event.LIZ;
            String str4 = "";
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ?? r2 = r6[0];
                        if (!(r2 instanceof String) || (str2 = (String) r2) == null) {
                            str2 = "";
                        }
                        ?? r1 = r6[1];
                        if ((r1 instanceof String) && (str3 = (String) r1) != null) {
                            str4 = str3;
                        }
                        LIZLLL(str2, str4);
                        return;
                    }
                    return;
                }
                ?? r12 = r6[0];
                if ((r12 instanceof String) && r12 != 0) {
                    str4 = r12;
                }
                ?? r3 = r6[1];
                if (!(r3 instanceof Comment) || r3 == 0) {
                    return;
                }
                Aweme aweme = this.h;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (!Intrinsics.areEqual(str4, aid)) {
                    return;
                }
                TopicVideoCardStruct topicVideoCardStruct2 = this.i;
                if ((topicVideoCardStruct2 == null || topicVideoCardStruct2.getCommentList() == null) && (topicVideoCardStruct = this.i) != null) {
                    topicVideoCardStruct.setCommentList(new ArrayList());
                }
                TopicVideoCardStruct topicVideoCardStruct3 = this.i;
                if (topicVideoCardStruct3 != null && (commentList2 = topicVideoCardStruct3.getCommentList()) != null && commentList2.contains(r3)) {
                    return;
                }
                TopicVideoCardStruct topicVideoCardStruct4 = this.i;
                if (topicVideoCardStruct4 != null && (commentList = topicVideoCardStruct4.getCommentList()) != null) {
                    commentList.add(0, r3);
                }
                FollowFeedCommentLayout followFeedCommentLayout = this.Q;
                if (followFeedCommentLayout != null) {
                    followFeedCommentLayout.LJFF();
                }
                Aweme aweme2 = this.h;
                if (aweme2 == null) {
                    return;
                }
                AwemeStatistics statistics = aweme2.getStatistics();
                if (statistics != null && statistics.getCommentCount() >= 0) {
                    statistics.setCommentCount(statistics.getCommentCount() + 1);
                }
                LIZIZ(aweme2);
                return;
            }
            ?? r32 = r6[1];
            if (!(r32 instanceof CommentEventDiggParam) || (commentEventDiggParam = (CommentEventDiggParam) r32) == null) {
                return;
            }
            ?? r22 = r6[0];
            if (!(r22 instanceof String) || (str = (String) r22) == null) {
                str = "";
            }
            String cid = commentEventDiggParam.getCid();
            if (cid != null) {
                str4 = cid;
            }
            LJ(commentEventDiggParam.getDiggCount(), str, Boolean.valueOf(commentEventDiggParam.isUserDigged()), str4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C866380Xs1(Context context) throws Throwable {
        TextView textView;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = -1L;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(585));
        this.f2470m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(584));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(586));
        this.o = "";
        this.p = -1;
        setOrientation(1);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary));
        setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d31f5, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d31f4, this, true);
        this.u = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q1z);
        this.v = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_user_name);
        this.w = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.user_avatar);
        this.A = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4aw_res_0x7f0ac4cc);
        this.C = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cover);
        this.D = (SearchTouchActionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u4);
        this.E = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_play);
        this.F = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.naa);
        this.G = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kf__res_0x7f0a4712);
        this.H = (MusicTimeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ruu);
        this.I = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.od7);
        this.f2468J = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.od9);
        this.x = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oa8);
        this.y = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oac);
        this.z = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ohf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rd1);
        this.K = (VideoPlayerProgressbar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4hu_res_0x7f0ac5e5);
        this.L = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rd3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vvg);
        this.M = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_o_res_0x7f0aa50a);
        FollowFeedCommentLayout followFeedCommentLayout = (FollowFeedCommentLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ocf);
        this.Q = followFeedCommentLayout;
        if (followFeedCommentLayout != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedCommentLayout, R.id.content)) != null) {
            textView.setMaxLines(5);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lk0);
        this.B = frameLayout;
        if (frameLayout != null) {
            this.P = new C865800Xr5(frameLayout, null, null, null);
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0705dd);
        FrameLayout frameLayout2 = this.B;
        if (frameLayout2 != null) {
            frameLayout2.setOutlineProvider(new C10838045p(dimensionPixelOffset));
            frameLayout2.setClipToOutline(true);
        }
        SmartImageView smartImageView = this.C;
        if (smartImageView != null) {
            smartImageView.setOutlineProvider(new C10838045p(dimensionPixelOffset));
            smartImageView.setClipToOutline(true);
        }
        SearchTouchActionView searchTouchActionView = this.D;
        if (searchTouchActionView != null) {
            searchTouchActionView.LIZ(new InterfaceC871300Xzx() { // from class: X.0Xs2
                @Override // X.InterfaceC871300Xzx
                public final void LIZIZ(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // X.InterfaceC871300Xzx
                public final void LIZ(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C866380Xs1 c866380Xs1 = this.LIZ;
                    C873710Y9e c873710Y9e = c866380Xs1.r;
                    if (c873710Y9e != null) {
                        c873710Y9e.LIZJ();
                    }
                    Aweme aweme = c866380Xs1.h;
                    if (aweme != null && aweme.isMultiImage()) {
                        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = c866380Xs1.s;
                        if (searchSlidesPhotosAlbum != null) {
                            searchSlidesPhotosAlbum.LJIIIIZZ();
                        }
                        C1660070tBy c1660070tBy = c866380Xs1.f2471t;
                        if (c1660070tBy != null) {
                            c1660070tBy.LJIIIZ();
                        }
                    }
                }

                @Override // X.InterfaceC871300Xzx
                public final void LIZJ(float f, float f2, View view) {
                    long jCurrentTimeMillis;
                    Intrinsics.checkNotNullParameter(view, "view");
                    C866380Xs1 c866380Xs1 = this.LIZ;
                    c866380Xs1.getClass();
                    ((DiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f6p)).LIZIZ(f, f2);
                    C872770Y5o c872770Y5o = c866380Xs1.e;
                    if (c872770Y5o != null && c872770Y5o.LJIILIIL) {
                        return;
                    }
                    if (c866380Xs1.k != -1) {
                        jCurrentTimeMillis = System.currentTimeMillis() - c866380Xs1.k;
                    } else {
                        jCurrentTimeMillis = 0;
                    }
                    C872770Y5o c872770Y5o2 = c866380Xs1.e;
                    if (c872770Y5o2 == null) {
                        return;
                    }
                    String str = c866380Xs1.o;
                    if (str == null) {
                        str = "";
                    }
                    c872770Y5o2.LJI(jCurrentTimeMillis, str);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C866380Xs1.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZLLL(String aid, String cid) {
        String aid2;
        List<Comment> commentList;
        List<Comment> commentList2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Aweme aweme = this.h;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            return;
        }
        TopicVideoCardStruct topicVideoCardStruct = this.i;
        int i = -1;
        if (topicVideoCardStruct != null && (commentList = topicVideoCardStruct.getCommentList()) != null) {
            int i2 = 0;
            for (Object obj : commentList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((Comment) obj).getCid(), cid)) {
                    i = i2;
                }
                i2 = i3;
            }
            if (i >= 0) {
                TopicVideoCardStruct topicVideoCardStruct2 = this.i;
                if (topicVideoCardStruct2 != null && (commentList2 = topicVideoCardStruct2.getCommentList()) != null) {
                    commentList2.remove(i);
                }
                FollowFeedCommentLayout followFeedCommentLayout = this.Q;
                if (followFeedCommentLayout != null) {
                    followFeedCommentLayout.LJ(i);
                }
            }
        }
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            AwemeStatistics statistics = aweme2.getStatistics();
            if (statistics != null && statistics.getCommentCount() > 0) {
                statistics.setCommentCount(statistics.getCommentCount() - 1);
            }
            LIZIZ(aweme2);
        }
    }

    public final void LJ(int i, String aid, Boolean bool, String cid) {
        String aid2;
        TopicVideoCardStruct topicVideoCardStruct;
        List<Comment> commentList;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Aweme aweme = this.h;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2) && (topicVideoCardStruct = this.i) != null && (commentList = topicVideoCardStruct.getCommentList()) != null) {
            int i2 = 0;
            for (Object obj : commentList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Comment comment = (Comment) obj;
                if (Intrinsics.areEqual(comment.getCid(), cid) && !Intrinsics.areEqual(bool, Boolean.valueOf(comment.isUserDigged()))) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    Aweme aweme2 = this.h;
                    if (aweme2 != null) {
                        aweme2.getAuthorUid();
                    }
                    commentServiceLLLL.LLLII(comment);
                    if (i > 0) {
                        comment.setDiggCount(i);
                    }
                    FollowFeedCommentLayout followFeedCommentLayout = this.Q;
                    if (followFeedCommentLayout != null) {
                        followFeedCommentLayout.LIZLLL(i2, bool);
                    }
                }
                i2 = i3;
            }
        }
    }
}
