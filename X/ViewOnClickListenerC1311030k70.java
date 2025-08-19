package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.util.Util;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.TeenBottomBar;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.AlbumEntranceViewProvider;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.WikiViewProvider;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnClickListenerC1311030k70 extends AbstractC1309630k4k implements View.OnClickListener {
    public AbstractC1311060k73 j;

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        AbstractC1311060k73 abstractC1311060k73 = this.j;
        if (abstractC1311060k73 != null) {
            abstractC1311060k73.LJ();
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJJI() {
        AbstractC1311060k73 abstractC1311060k73 = this.j;
        if (abstractC1311060k73 != null) {
            abstractC1311060k73.LJFF(this.i);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIL() {
        boolean zLJII;
        AbstractC1311060k73 abstractC1311060k73;
        this.i = true;
        AbstractC1311060k73 abstractC1311060k732 = this.j;
        if (abstractC1311060k732 != null) {
            zLJII = abstractC1311060k732.LJII();
            if (zLJII && (abstractC1311060k73 = this.j) != null) {
                abstractC1311060k73.LJI();
            }
        } else {
            zLJII = false;
        }
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.valueOf(zLJII), "feed_bottom_widget_has_lock");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1311030k70(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIILIIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1311030k70.class.getName());
            LJIILIIL(this, view);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        boolean zLIZ;
        Aweme aweme;
        TeenBottomBar teenBottomBar;
        AbstractC1311060k73 albumEntranceViewProvider;
        ViewGroup viewGroup;
        super.LJII(c1309640k4l);
        View view = this.c;
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        if (c1309640k4l != null && (aweme = c1309640k4l.LIZ) != null && (teenBottomBar = aweme.teenBottomBar) != null && teenBottomBar.getBarType() > 0 && Util.isLegalUrl(teenBottomBar.getSchema()) && AppContextManager.INSTANCE.getVersionCode() >= teenBottomBar.getSupportMinVersionCode()) {
            int barType = teenBottomBar.getBarType();
            if (barType != 2) {
                if (barType != 4) {
                    if (barType != 5) {
                        if (barType != 6) {
                            albumEntranceViewProvider = new AbstractC1311060k73(this) { // from class: X.0k6z
                                public Pair<String, String> LIZLLL;

                                @Override // X.AbstractC1311060k73
                                public final void LJ() {
                                }

                                @Override // X.AbstractC1311060k73
                                public final void LJI() {
                                    LJIIIZ("teen_video_button_bar_show", LJIIIIZZ());
                                }

                                @Override // X.AbstractC1311060k73
                                public final void LIZLLL() {
                                    String schema;
                                    TeenBottomBar teenBottomBar2;
                                    LJIIIZ("teen_video_button_bar_click", LJIIIIZZ());
                                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                                    if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                                        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
                                        return;
                                    }
                                    AbstractC1309630k4k abstractC1309630k4k = this.LIZ;
                                    Context context = abstractC1309630k4k.b;
                                    Aweme aweme2 = abstractC1309630k4k.d;
                                    if (aweme2 != null && (teenBottomBar2 = aweme2.teenBottomBar) != null) {
                                        schema = teenBottomBar2.getSchema();
                                    } else {
                                        schema = null;
                                    }
                                    SmartRouter.buildRoute(context, schema).open();
                                }

                                @Override // X.AbstractC1311060k73
                                public final boolean LJII() {
                                    TeenBottomBar teenBottomBar2;
                                    Integer numValueOf;
                                    Aweme aweme2 = this.LIZ.d;
                                    String first = null;
                                    if (aweme2 != null && (teenBottomBar2 = aweme2.teenBottomBar) != null && (numValueOf = Integer.valueOf(teenBottomBar2.getBarType())) != null && numValueOf.intValue() == 3) {
                                        Pair<String, String> pair = this.LIZLLL;
                                        if (pair != null) {
                                            first = pair.getFirst();
                                        }
                                        return StringUtilsKt.isNonNullOrEmpty(first);
                                    }
                                    return true;
                                }

                                @Override // X.AbstractC1311060k73
                                public final boolean LIZ() {
                                    TeenBottomBar teenBottomBar2;
                                    Integer numValueOf;
                                    TeenBottomBar teenBottomBar3;
                                    String schema;
                                    Aweme aweme2 = this.LIZ.d;
                                    Pair<String, String> pair = null;
                                    if (aweme2 != null && (teenBottomBar2 = aweme2.teenBottomBar) != null && (numValueOf = Integer.valueOf(teenBottomBar2.getBarType())) != null && numValueOf.intValue() == 3) {
                                        Aweme aweme3 = this.LIZ.d;
                                        if (aweme3 != null && (teenBottomBar3 = aweme3.teenBottomBar) != null && (schema = teenBottomBar3.getSchema()) != null) {
                                            try {
                                                Uri uri = Uri.parse(schema);
                                                pair = TuplesKt.to(uri.getQueryParameter("album_id"), uri.getQueryParameter(MiPushMessage.KEY_TITLE));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.com264", "paalbi", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                        this.LIZLLL = pair;
                                    }
                                    return super.LIZ();
                                }

                                public final HashMap<String, String> LJIIIIZZ() {
                                    TeenBottomBar teenBottomBar2;
                                    Integer numValueOf;
                                    String first;
                                    Aweme aweme2 = this.LIZ.d;
                                    String second = null;
                                    if (aweme2 == null || (teenBottomBar2 = aweme2.teenBottomBar) == null || (numValueOf = Integer.valueOf(teenBottomBar2.getBarType())) == null || numValueOf.intValue() != 3) {
                                        return null;
                                    }
                                    Pair[] pairArr = new Pair[2];
                                    Pair<String, String> pair = this.LIZLLL;
                                    if (pair != null) {
                                        first = pair.getFirst();
                                    } else {
                                        first = null;
                                    }
                                    pairArr[0] = TuplesKt.to("album_id", first);
                                    Pair<String, String> pair2 = this.LIZLLL;
                                    if (pair2 != null) {
                                        second = pair2.getSecond();
                                    }
                                    pairArr[1] = TuplesKt.to("album_title", second);
                                    return MapsKt__MapsKt.hashMapOf(pairArr);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this);
                                    Intrinsics.checkNotNullParameter(this, "widgetView");
                                }

                                @Override // X.AbstractC1311060k73
                                public final void LJFF(boolean z) {
                                    if (z) {
                                        LJIIIZ("teen_video_button_bar_show", LJIIIIZZ());
                                    }
                                }

                                public final void LJIIIZ(String str, HashMap<String, String> map) {
                                    String aid;
                                    String strLIZ;
                                    TeenBottomBar teenBottomBar2;
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.f);
                                    Aweme aweme2 = this.LIZ.d;
                                    Integer numValueOf = null;
                                    if (aweme2 != null) {
                                        aid = aweme2.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
                                    Aweme aweme3 = this.LIZ.d;
                                    if (aweme3 != null && (teenBottomBar2 = aweme3.teenBottomBar) != null) {
                                        numValueOf = Integer.valueOf(teenBottomBar2.getBarType());
                                    }
                                    eventMapBuilderNewBuilder.appendParam("show_type", numValueOf);
                                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
                                    Aweme aweme4 = this.LIZ.d;
                                    if (aweme4 != null && (strLIZ = C1309370k4K.LIZ(aweme4, "search_attach_info")) != null) {
                                        eventMapBuilderNewBuilder.appendParam("search_attach_info", strLIZ);
                                    }
                                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                    C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                                    Intrinsics.checkNotNull(mapBuilder);
                                    c1298460jmj.onEvent(str, mapBuilder);
                                }
                            };
                        } else {
                            albumEntranceViewProvider = new AbstractC1311060k73(this) { // from class: X.0k72
                                public Pair<String, String> LIZLLL;

                                @Override // X.AbstractC1311060k73
                                public final void LJ() {
                                }

                                @Override // X.AbstractC1311060k73
                                public final void LJI() {
                                    LJIIIIZZ("trending_words_show");
                                    LJIIIIZZ("trending_show");
                                }

                                @Override // X.AbstractC1311060k73
                                public final boolean LJII() {
                                    String second;
                                    Pair<String, String> pair = this.LIZLLL;
                                    if (pair != null) {
                                        second = pair.getSecond();
                                    } else {
                                        second = null;
                                    }
                                    return StringUtilsKt.isNonNullOrEmpty(second);
                                }

                                @Override // X.AbstractC1311060k73
                                public final boolean LIZ() {
                                    Pair<String, String> pair;
                                    TeenBottomBar teenBottomBar2;
                                    String schema;
                                    Aweme aweme2 = this.LIZ.d;
                                    if (aweme2 != null && (teenBottomBar2 = aweme2.teenBottomBar) != null && (schema = teenBottomBar2.getSchema()) != null) {
                                        try {
                                            Uri uri = Uri.parse(schema);
                                            pair = TuplesKt.to(uri.getQueryParameter("word_id"), uri.getQueryParameter("word"));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.rel36", "pawoi", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } else {
                                        pair = null;
                                    }
                                    this.LIZLLL = pair;
                                    return super.LIZ();
                                }

                                @Override // X.AbstractC1311060k73
                                public final void LIZLLL() {
                                    String second;
                                    String aid;
                                    String authorUid;
                                    String schema;
                                    String aid2;
                                    String authorUid2;
                                    TeenBottomBar teenBottomBar2;
                                    LJIIIIZZ("trending_words_click");
                                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                                    if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                                        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
                                        return;
                                    }
                                    Pair<String, String> pair = this.LIZLLL;
                                    String str = "";
                                    if (pair == null || (second = pair.getSecond()) == null) {
                                        second = "";
                                    }
                                    Aweme aweme2 = this.LIZ.d;
                                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                        aid = "";
                                    }
                                    Aweme aweme3 = this.LIZ.d;
                                    if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                                        authorUid = "";
                                    }
                                    TeenSearchRequestParam teenSearchRequestParam = new TeenSearchRequestParam("related_search", "related_search", second, aid, authorUid, "");
                                    AbstractC1309630k4k abstractC1309630k4k = this.LIZ;
                                    Context context = abstractC1309630k4k.b;
                                    Aweme aweme4 = abstractC1309630k4k.d;
                                    if (aweme4 != null && (teenBottomBar2 = aweme4.teenBottomBar) != null) {
                                        schema = teenBottomBar2.getSchema();
                                    } else {
                                        schema = null;
                                    }
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
                                    smartRouteBuildRoute.withParam("key_search_request_param", teenSearchRequestParam);
                                    smartRouteBuildRoute.withParam("key_search_from_bottom_bar", true);
                                    Pair[] pairArr = new Pair[3];
                                    String str2 = this.LIZ.f;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    pairArr[0] = TuplesKt.to("enter_from", str2);
                                    Aweme aweme5 = this.LIZ.d;
                                    if (aweme5 == null || (aid2 = aweme5.getAid()) == null) {
                                        aid2 = "";
                                    }
                                    pairArr[1] = TuplesKt.to("group_id", aid2);
                                    Aweme aweme6 = this.LIZ.d;
                                    if (aweme6 != null && (authorUid2 = aweme6.getAuthorUid()) != null) {
                                        str = authorUid2;
                                    }
                                    pairArr[2] = TuplesKt.to("author_id", str);
                                    smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(pairArr));
                                    smartRouteBuildRoute.open();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this);
                                    Intrinsics.checkNotNullParameter(this, "widgetView");
                                }

                                @Override // X.AbstractC1311060k73
                                public final void LJFF(boolean z) {
                                    if (z) {
                                        LJIIIIZZ("trending_words_show");
                                        LJIIIIZZ("trending_show");
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LJIIIIZZ(java.lang.String r5) {
                                    /*
                                        r4 = this;
                                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                                        X.0k4k r0 = r4.LIZ
                                        java.lang.String r1 = r0.f
                                        java.lang.String r0 = "enter_from"
                                        r3.appendParam(r0, r1)
                                        X.0k4k r0 = r4.LIZ
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                                        r1 = 0
                                        if (r0 == 0) goto Ld7
                                        java.lang.String r2 = r0.getAid()
                                    L18:
                                        java.lang.String r0 = "enter_group_id"
                                        r3.appendParam(r0, r2)
                                        X.0k4k r0 = r4.LIZ
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                                        if (r0 == 0) goto Ld4
                                        java.lang.String r2 = r0.getRequestId()
                                    L27:
                                        java.lang.String r0 = "impr_id"
                                        r3.appendParam(r0, r2)
                                        java.lang.String r2 = "words_source"
                                        java.lang.String r0 = "related_search"
                                        r3.appendParam(r2, r0)
                                        X.0k4k r0 = r4.LIZ
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                                        if (r0 == 0) goto Ld1
                                        int r0 = r0.getAwemeType()
                                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                    L41:
                                        java.lang.String r0 = "aweme_type"
                                        r3.appendParam(r0, r2)
                                        X.0k4k r0 = r4.LIZ
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                                        if (r0 == 0) goto Lcf
                                        java.lang.String r2 = r0.getAuthorUid()
                                    L50:
                                        java.lang.String r0 = "author_id"
                                        r3.appendParam(r0, r2)
                                        X.0Ycn r2 = X.C1972707hK.LIZ
                                        X.0k4k r0 = r4.LIZ
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                                        if (r0 == 0) goto Lcd
                                        java.lang.String r0 = r0.getRequestId()
                                    L61:
                                        java.lang.String r2 = r2.LJFF(r0)
                                        java.lang.String r0 = "log_pb"
                                        r3.appendParam(r0, r2)
                                        int r2 = r5.hashCode()
                                        r0 = -1696497107(0xffffffff9ae1822d, float:-9.326813E-23)
                                        if (r2 == r0) goto La3
                                        r0 = -1066466216(0xffffffffc06f0458, float:-3.7346401)
                                        if (r2 == r0) goto L9a
                                        r0 = 746302935(0x2c7badd7, float:3.5765746E-12)
                                        if (r2 != r0) goto L8b
                                        java.lang.String r0 = "trending_show"
                                        boolean r0 = r5.equals(r0)
                                        if (r0 == 0) goto L8b
                                        java.lang.String r1 = "words_num"
                                        r0 = 1
                                        r3.appendParam(r1, r0)
                                    L8b:
                                        X.0jmj r2 = X.C1298460jmj.LIZ
                                        java.util.Map r1 = r3.builder()
                                        java.lang.String r0 = "builder(...)"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                        r2.onEvent(r5, r1)
                                        return
                                    L9a:
                                        java.lang.String r0 = "trending_words_click"
                                        boolean r0 = r5.equals(r0)
                                        if (r0 != 0) goto Lac
                                        goto L8b
                                    La3:
                                        java.lang.String r0 = "trending_words_show"
                                        boolean r0 = r5.equals(r0)
                                        if (r0 != 0) goto Lac
                                        goto L8b
                                    Lac:
                                        kotlin.Pair<java.lang.String, java.lang.String> r0 = r4.LIZLLL
                                        if (r0 == 0) goto Lcb
                                        java.lang.Object r2 = r0.getSecond()
                                        java.lang.String r2 = (java.lang.String) r2
                                    Lb6:
                                        java.lang.String r0 = "words_content"
                                        r3.appendParam(r0, r2)
                                        kotlin.Pair<java.lang.String, java.lang.String> r0 = r4.LIZLLL
                                        if (r0 == 0) goto Lc5
                                        java.lang.Object r1 = r0.getFirst()
                                        java.lang.String r1 = (java.lang.String) r1
                                    Lc5:
                                        java.lang.String r0 = "group_id"
                                        r3.appendParam(r0, r1)
                                        goto L8b
                                    Lcb:
                                        r2 = r1
                                        goto Lb6
                                    Lcd:
                                        r0 = r1
                                        goto L61
                                    Lcf:
                                        r2 = r1
                                        goto L50
                                    Ld1:
                                        r2 = r1
                                        goto L41
                                    Ld4:
                                        r2 = r1
                                        goto L27
                                    Ld7:
                                        r2 = r1
                                        goto L18
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1311050k72.LJIIIIZZ(java.lang.String):void");
                                }
                            };
                        }
                    } else {
                        albumEntranceViewProvider = new WikiViewProvider(this);
                    }
                } else {
                    albumEntranceViewProvider = new AbstractC1311060k73(this) { // from class: X.0k71
                        public String LIZLLL;

                        @Override // X.AbstractC1311060k73
                        public final void LJ() {
                        }

                        @Override // X.AbstractC1311060k73
                        public final void LJI() {
                            LJIIIIZZ("teen_groot_entrance_show");
                        }

                        @Override // X.AbstractC1311060k73
                        public final boolean LJII() {
                            if (TeenCreationSettings.INSTANCE.isCreationEnable() && StringUtilsKt.isNonNullOrEmpty(this.LIZLLL)) {
                                return true;
                            }
                            return false;
                        }

                        @Override // X.AbstractC1311060k73
                        public final boolean LIZ() {
                            String queryParameter;
                            TeenBottomBar teenBottomBar2;
                            String schema;
                            Aweme aweme2 = this.LIZ.d;
                            if (aweme2 != null && (teenBottomBar2 = aweme2.teenBottomBar) != null && (schema = teenBottomBar2.getSchema()) != null) {
                                try {
                                    queryParameter = Uri.parse(schema).getQueryParameter("species_id");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.dou43", "paspe6id", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            } else {
                                queryParameter = null;
                            }
                            this.LIZLLL = queryParameter;
                            return super.LIZ();
                        }

                        @Override // X.AbstractC1311060k73
                        public final void LIZLLL() {
                            String aid;
                            TeenBottomBar teenBottomBar2;
                            String schema;
                            String authorUid;
                            LJIIIIZZ("teen_groot_entrance_click");
                            AppContextManager appContextManager = AppContextManager.INSTANCE;
                            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                                DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
                                return;
                            }
                            Pair[] pairArr = new Pair[6];
                            String str = this.LIZ.f;
                            String str2 = "";
                            if (str == null) {
                                str = "";
                            }
                            pairArr[0] = TuplesKt.to("enter_from", str);
                            pairArr[1] = TuplesKt.to("enter_position", "");
                            Aweme aweme2 = this.LIZ.d;
                            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                aid = "";
                            }
                            pairArr[2] = TuplesKt.to("from_group_id", aid);
                            String str3 = this.LIZLLL;
                            if (str3 == null) {
                                str3 = "";
                            }
                            pairArr[3] = TuplesKt.to("pedia_id", str3);
                            Aweme aweme3 = this.LIZ.d;
                            if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                                str2 = authorUid;
                            }
                            pairArr[4] = TuplesKt.to("author_id", str2);
                            pairArr[5] = TuplesKt.to("entrance_type", "groot_in_video_bottom");
                            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                            Aweme aweme4 = this.LIZ.d;
                            if (aweme4 != null && (teenBottomBar2 = aweme4.teenBottomBar) != null && (schema = teenBottomBar2.getSchema()) != null) {
                                for (Map.Entry entry : mapMapOf.entrySet()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(schema);
                                    sb.append('&');
                                    sb.append((String) entry.getKey());
                                    sb.append('=');
                                    sb.append((String) entry.getValue());
                                    schema = StringBuilderCache.release(sb);
                                }
                                if (TiktokSkinHelper.isNightMode()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(schema);
                                    sb2.append("&status_font_mode=dark");
                                    schema = StringBuilderCache.release(sb2);
                                }
                                if (schema != null) {
                                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                                    if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
                                        iBulletServiceCreateIBulletServicebyMonsterPlugin.open(this.LIZ.b, schema);
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Enter groot detail, schema: ");
                                    sb3.append(schema);
                                    CrashlyticsWrapper.log(4, "DouNatureViewProvider", StringBuilderCache.release(sb3));
                                }
                            }
                        }

                        @Override // X.AbstractC1311060k73
                        public final void LJFF(boolean z) {
                            if (z) {
                                LJIIIIZZ("teen_groot_entrance_show");
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this);
                            Intrinsics.checkNotNullParameter(this, "widgetView");
                        }

                        public final void LJIIIIZZ(String str) {
                            String str2;
                            String aid;
                            if (Intrinsics.areEqual(this.LIZ.f, "personal_homepage_favourite")) {
                                str2 = "favourite_video";
                            } else {
                                str2 = "";
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.f);
                            eventMapBuilderNewBuilder.appendParam("enter_position", str2);
                            Aweme aweme2 = this.LIZ.d;
                            String authorUid = null;
                            if (aweme2 != null) {
                                aid = aweme2.getAid();
                            } else {
                                aid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", aid);
                            Aweme aweme3 = this.LIZ.d;
                            if (aweme3 != null) {
                                authorUid = aweme3.getAuthorUid();
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                            eventMapBuilderNewBuilder.appendParam("pedia_id", this.LIZLLL);
                            eventMapBuilderNewBuilder.appendParam("entrance_type", "groot_in_video_bottom");
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                            Intrinsics.checkNotNull(mapBuilder);
                            c1298460jmj.onEvent(str, mapBuilder);
                        }
                    };
                }
            } else {
                albumEntranceViewProvider = new AlbumEntranceViewProvider(this);
            }
            this.j = albumEntranceViewProvider;
            zLIZ = albumEntranceViewProvider.LIZ();
        } else {
            this.j = null;
            zLIZ = false;
        }
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.valueOf(zLIZ), "feed_bottom_widget_has_lock");
        }
    }

    public static void LJIILIIL(ViewOnClickListenerC1311030k70 viewOnClickListenerC1311030k70, View view) {
        String simpleName;
        C1318760kJT c1318760kJT = viewOnClickListenerC1311030k70.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(view, "feed_bottom_on_click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1311030k70.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.TeenFeedBottomWidgetView", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_TeenFeedBottomWidgetView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
