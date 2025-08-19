package X;

import O.O;
import Y.AObserverS275S0100000_49;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.longvideoplus.highlights.LongVideoHighlightPanelSchema;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.1EID, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EID extends AbsFragment implements InterfaceC1121400fB9 {
    public static final /* synthetic */ int n = 0;
    public AnnieXLynxView c;
    public C20792916Ia d;
    public C1EIC e;
    public FrameLayout f;
    public View g;
    public String h;
    public List<EpisodeHighlight> j;
    public long k;
    public C0IR6 l = new C0IR6(-1, -1);

    /* renamed from: m, reason: collision with root package name */
    public final C1EIB f4778m = new JsEventSubscriber() { // from class: X.1EIB
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws Resources.NotFoundException {
            String string;
            C1EIC c1eic;
            C1EIC c1eic2;
            C1EIC c1eic3;
            XReadableMap params;
            String string2;
            Object next;
            Object objLJFF;
            String str;
            Aweme aweme;
            DuxToastLocation duxToastTopLocation;
            int width;
            C1EIC c1eic4;
            C1EIC c1eic5;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (string = params2.getString("container_id")) == null) {
                string = "";
            }
            if (!Intrinsics.areEqual(this.a.h, string)) {
            }
            String eventName = jsEvent.getEventName();
            switch (eventName.hashCode()) {
                case -1617994245:
                    if (eventName.equals("lvideo_highlight_like_click") && (c1eic5 = this.a.e) != null) {
                        c1eic5.LIZLLL();
                        break;
                    }
                    break;
                case 573269357:
                    if (eventName.equals("lvideo_highlight_share_click") && (c1eic4 = this.a.e) != null) {
                        c1eic4.share();
                        break;
                    }
                    break;
                case 1085493208:
                    if (eventName.equals("lvideo_highlight_play_click") && (params = jsEvent.getParams()) != null && (string2 = params.getString("highlight_episode_id")) != null) {
                        List<EpisodeHighlight> list = this.a.j;
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(String.valueOf(((EpisodeHighlight) next).highlightEpisodeId), string2)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            EpisodeHighlight episodeHighlight = (EpisodeHighlight) next;
                            if (episodeHighlight != null) {
                                C1EID c1eid = this.a;
                                int i = (int) c1eid.k;
                                long j = episodeHighlight.startTimeMillis;
                                if (i > 0 && j > 0) {
                                    float f = ((j + 1000) / i) * 100;
                                    C1EIC c1eic6 = c1eid.e;
                                    if (c1eic6 != null) {
                                        c1eic6.LJFF(c1eid.getAweme(), f);
                                    }
                                    C20792916Ia c20792916Ia = c1eid.d;
                                    if (c20792916Ia != null) {
                                        str = c20792916Ia.LIZIZ;
                                        aweme = c20792916Ia.LIZ;
                                    } else {
                                        str = null;
                                        aweme = null;
                                    }
                                    C1697090u9g.LJIILJJIL(str, "highlight_panel_click", null, aweme, null);
                                    C1EIC c1eic7 = c1eid.e;
                                    if (c1eic7 != null) {
                                        c1eic7.LJ(string2);
                                    }
                                    FragmentActivity activity = c1eid.getActivity();
                                    if ((activity instanceof Activity) && activity != null) {
                                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                        String string3 = c1eid.getResources().getString(R.string.__res_0x7f11550a, C568660MBx.LIZIZ(C568660MBx.LJ((int) j)));
                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                        DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(string3);
                                        C20792916Ia c20792916Ia2 = c1eid.d;
                                        if (c20792916Ia2 != null && c20792916Ia2.LIZJ) {
                                            View view = c1eid.getView();
                                            if (view != null) {
                                                width = view.getWidth();
                                            } else {
                                                width = 0;
                                            }
                                            duxToastTopLocation = new DuxToastCenterLocation((-width) / 2, 0);
                                        } else {
                                            duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        }
                                        objLJFF = duxToastV2.LJFF(activity, duxToastTextContent, null, duxToastTopLocation, 3000, true, false, false);
                                    }
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("time wrong when seek duration = ");
                                    sb.append(i);
                                    sb.append("  time = ");
                                    sb.append(j);
                                    ALog.e("HighlightAnnieXFragment", StringBuilderCache.release(sb));
                                    objLJFF = Unit.INSTANCE;
                                }
                                if (objLJFF != null) {
                                }
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("highlight not find when seek highlight episode id = ");
                        sb2.append(string2);
                        sb2.append(' ');
                        ALog.e("HighlightAnnieXFragment", StringBuilderCache.release(sb2));
                        break;
                    }
                    break;
                case 1255679661:
                    if (eventName.equals("lvideo_highlight_comment_click") && (c1eic3 = this.a.e) != null) {
                        c1eic3.LIZIZ();
                        break;
                    }
                    break;
                case 1298627702:
                    if (eventName.equals("lvideo_highlight_star_click") && (c1eic2 = this.a.e) != null) {
                        c1eic2.LIZ();
                        break;
                    }
                    break;
                case 1758545986:
                    if (eventName.equals("lvideo_highlight_panel_close") && (c1eic = this.a.e) != null) {
                        c1eic.close();
                        break;
                    }
                    break;
            }
        }
    };

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longvideoplus/highlights/HighlightAnnieXFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HighlightAnnieXFragment";
    }

    public final Aweme getAweme() {
        C20792916Ia c20792916Ia = this.d;
        if (c20792916Ia != null) {
            return c20792916Ia.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        EventCenter eventCenter = EventCenter.INSTANCE;
        EventCenter.unregisterJsEventSubscriber("lvideo_highlight_play_click", this.f4778m);
        EventCenter.unregisterJsEventSubscriber("lvideo_highlight_like_click", this.f4778m);
        EventCenter.unregisterJsEventSubscriber("lvideo_highlight_share_click", this.f4778m);
        EventCenter.unregisterJsEventSubscriber("lvideo_highlight_star_click", this.f4778m);
        EventCenter.unregisterJsEventSubscriber("lvideo_highlight_comment_click", this.f4778m);
        EventCenter.unregisterJsEventSubscriber("lvideo_highlight_panel_close", this.f4778m);
    }

    public final void wV() {
        C0IR6 c0ir6 = this.l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("start_time_ms", Long.valueOf(c0ir6.LIZ));
        linkedHashMap.put("mid_ad_duration_ms", Long.valueOf(c0ir6.LIZIZ));
        AnnieXLynxView annieXLynxView = this.c;
        if (annieXLynxView != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("mid_ad_info", linkedHashMap);
            annieXLynxView.updateData(linkedHashMap2);
        }
    }

    public final TemplateData uV() {
        String strLIZJ;
        JSONObject jSONObject;
        long diggCount;
        long collectCount;
        long commentCount;
        Aweme aweme;
        AwemeStatistics statistics;
        Aweme aweme2;
        AwemeStatistics statistics2;
        Aweme aweme3;
        AwemeStatistics statistics3;
        Aweme aweme4;
        AwemeStatistics statistics4;
        Aweme aweme5;
        try {
            JSONObject jSONObject2 = new JSONObject();
            C1EIC c1eic = this.e;
            if (c1eic == null || (strLIZJ = c1eic.LIZJ()) == null) {
                strLIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject2.put("active_highlight_id", strLIZJ);
            C20792916Ia c20792916Ia = this.d;
            if (c20792916Ia != null && (aweme5 = c20792916Ia.LIZ) != null) {
                jSONObject = FormatExtensionKtKt.toJSONObject(aweme5);
            } else {
                jSONObject = null;
            }
            jSONObject2.put("aweme", jSONObject);
            C20792916Ia c20792916Ia2 = this.d;
            long shareCount = 0;
            if (c20792916Ia2 != null && (aweme4 = c20792916Ia2.LIZ) != null && (statistics4 = aweme4.getStatistics()) != null) {
                diggCount = statistics4.getDiggCount();
            } else {
                diggCount = 0;
            }
            jSONObject2.put("digg_count_text", C1HGI.LIZIZ(diggCount));
            C20792916Ia c20792916Ia3 = this.d;
            if (c20792916Ia3 != null && (aweme3 = c20792916Ia3.LIZ) != null && (statistics3 = aweme3.getStatistics()) != null) {
                collectCount = statistics3.getCollectCount();
            } else {
                collectCount = 0;
            }
            jSONObject2.put("collect_count_text", C1HGI.LIZIZ(collectCount));
            C20792916Ia c20792916Ia4 = this.d;
            if (c20792916Ia4 != null && (aweme2 = c20792916Ia4.LIZ) != null && (statistics2 = aweme2.getStatistics()) != null) {
                commentCount = statistics2.getCommentCount();
            } else {
                commentCount = 0;
            }
            jSONObject2.put("comment_count_text", C1HGI.LIZIZ(commentCount));
            C20792916Ia c20792916Ia5 = this.d;
            if (c20792916Ia5 != null && (aweme = c20792916Ia5.LIZ) != null && (statistics = aweme.getStatistics()) != null) {
                shareCount = statistics.getShareCount();
            }
            jSONObject2.put("share_count_text", C1HGI.LIZIZ(shareCount));
            TemplateData templateDataFromString = TemplateData.fromString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
            return templateDataFromString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon11.highlights.HighlightAnnieXFragment", "gind", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ALog.e("HighlightAnnieXFragment", O.C("get init data error = ", thM1869exceptionOrNullimpl.getMessage()));
            }
            TemplateData templateDataEmpty = TemplateData.empty();
            Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty(...)");
            return templateDataEmpty;
        }
    }

    public final void vV() {
        Object objCreateFailure;
        JSONObject jSONObject;
        String strLIZJ;
        long diggCount;
        long collectCount;
        long commentCount;
        Aweme aweme;
        AwemeStatistics statistics;
        Aweme aweme2;
        AwemeStatistics statistics2;
        Aweme aweme3;
        AwemeStatistics statistics3;
        Aweme aweme4;
        AwemeStatistics statistics4;
        Aweme aweme5;
        try {
            JSONObject jSONObject2 = new JSONObject();
            C20792916Ia c20792916Ia = this.d;
            objCreateFailure = null;
            if (c20792916Ia != null && (aweme5 = c20792916Ia.LIZ) != null) {
                jSONObject = FormatExtensionKtKt.toJSONObject(aweme5);
            } else {
                jSONObject = null;
            }
            jSONObject2.put("aweme", jSONObject);
            C1EIC c1eic = this.e;
            if (c1eic == null || (strLIZJ = c1eic.LIZJ()) == null) {
                strLIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject2.put("active_highlight_id", strLIZJ);
            C20792916Ia c20792916Ia2 = this.d;
            long shareCount = 0;
            if (c20792916Ia2 != null && (aweme4 = c20792916Ia2.LIZ) != null && (statistics4 = aweme4.getStatistics()) != null) {
                diggCount = statistics4.getDiggCount();
            } else {
                diggCount = 0;
            }
            jSONObject2.put("digg_count_text", C1HGI.LIZIZ(diggCount));
            C20792916Ia c20792916Ia3 = this.d;
            if (c20792916Ia3 != null && (aweme3 = c20792916Ia3.LIZ) != null && (statistics3 = aweme3.getStatistics()) != null) {
                collectCount = statistics3.getCollectCount();
            } else {
                collectCount = 0;
            }
            jSONObject2.put("collect_count_text", C1HGI.LIZIZ(collectCount));
            C20792916Ia c20792916Ia4 = this.d;
            if (c20792916Ia4 != null && (aweme2 = c20792916Ia4.LIZ) != null && (statistics2 = aweme2.getStatistics()) != null) {
                commentCount = statistics2.getCommentCount();
            } else {
                commentCount = 0;
            }
            jSONObject2.put("comment_count_text", C1HGI.LIZIZ(commentCount));
            C20792916Ia c20792916Ia5 = this.d;
            if (c20792916Ia5 != null && (aweme = c20792916Ia5.LIZ) != null && (statistics = aweme.getStatistics()) != null) {
                shareCount = statistics.getShareCount();
            }
            jSONObject2.put("share_count_text", C1HGI.LIZIZ(shareCount));
            AnnieXLynxView annieXLynxView = this.c;
            if (annieXLynxView != null) {
                annieXLynxView.updateData(TemplateData.fromString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon11.highlights.HighlightAnnieXFragment", "uaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("HighlightAnnieXFragment", O.C("update aweme error = ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiggEvent(C788780Uq9 event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        C20792916Ia c20792916Ia = this.d;
        if (c20792916Ia != null && (aweme = c20792916Ia.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            vV();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
        String aid = null;
        if (iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getAid() != null) {
            String aid2 = iMFakeWriteAwemeShareCountEvent.getAid();
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (TextUtils.equals(aid2, aid)) {
                vV();
            }
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 c21629419e5) {
        String str;
        if (c21629419e5 != null && 14 == c21629419e5.LIZ) {
            Object obj = c21629419e5.LIZIZ;
            String aid = null;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!StringUtils.equal(aid, str)) {
                return;
            }
            vV();
        }
    }

    public final void xV(long j) {
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        Video video;
        Aweme aweme = getAweme();
        if (aweme != null && (videoInsertionAdConfig = aweme.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            long jLongValue = l.longValue();
            Aweme aweme2 = getAweme();
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                long duration = video.getDuration();
                long j2 = 1000;
                long j3 = duration / j2;
                long j4 = j / j2;
                long j5 = j - duration;
                Pair<List<EpisodeHighlight>, Long> pairLIZIZ = AnonymousClass1454.LIZIZ.LIZIZ(getAweme(), this.k, j);
                if (pairLIZIZ != null) {
                    if (j3 >= j4) {
                        this.l = new C0IR6(-1L, -1L);
                    } else {
                        this.l = new C0IR6(jLongValue, j5);
                    }
                    this.j = pairLIZIZ.getFirst();
                    this.k = pairLIZIZ.getSecond().longValue();
                    wV();
                }
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<EpisodeHighlight> list;
        String str;
        String str2;
        Aweme aweme;
        Application application;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p46);
        Aweme aweme2 = getAweme();
        long jCoerceAtLeast = 0;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(video.getDuration(), 0L);
        }
        this.k = jCoerceAtLeast;
        Aweme aweme3 = getAweme();
        Context applicationContext = null;
        if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            list = episodeInfoStructNew.highlights;
        } else {
            list = null;
        }
        this.j = list;
        AnnieXLynxView annieXLynxView = this.c;
        if (annieXLynxView == null) {
            final Context context = getContext();
            if (context != null) {
                Uri.Builder builderBuildUpon = Uri.parse((String) LongVideoHighlightPanelSchema.LIZ.getValue()).buildUpon();
                C20792916Ia c20792916Ia = this.d;
                if (c20792916Ia != null && c20792916Ia.LIZJ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                String string = builderBuildUpon.appendQueryParameter("isLandscape", str).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C20792916Ia c20792916Ia2 = this.d;
                if (c20792916Ia2 != null) {
                    str2 = c20792916Ia2.LIZIZ;
                } else {
                    str2 = null;
                }
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                if (c20792916Ia2 != null) {
                    aweme = c20792916Ia2.LIZ;
                } else {
                    aweme = null;
                }
                final String strLJJIFFI = C1697090u9g.LJJIFFI(string, str2, aweme, null, 60);
                Context context2 = getContext();
                if (context2 != null) {
                    applicationContext = context2.getApplicationContext();
                }
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    AnnieX.INSTANCE.getClass();
                    IAnnieXRedirectProcessor iAnnieXRedirectProcessorLJFF = AnnieX.LJFF(application);
                    if (strLJJIFFI != null) {
                        str3 = strLJJIFFI;
                    }
                    if (!iAnnieXRedirectProcessorLJFF.redirect(str3, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.12XV
                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onSuccess(String finalSchema) {
                            String str4;
                            Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                            AnnieX.INSTANCE.ensureLynxInitialized(context);
                            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", new LinkedHashMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Uri uri = Uri.parse(finalSchema);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            TemplateData templateDataUV = this.uV();
                            C20792916Ia c20792916Ia3 = this.d;
                            if (c20792916Ia3 == null || (str4 = c20792916Ia3.LIZIZ) == null) {
                                str4 = "";
                            }
                            AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateDataUV, null, str4);
                            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApi.INSTANCE.createLynxView(context, annieXLynxModelBuild);
                            if (annieXLynxViewCreateLynxView != null) {
                                annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModelBuild, Long.valueOf(jCurrentTimeMillis));
                                try {
                                    final C1EID c1eid = this;
                                    annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, new IAnnieXLifeCycle() { // from class: X.0YvM
                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onDataUpdated(AnnieXLynxView annieXLynxView2) {
                                            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageUpdate(AnnieXLynxView annieXLynxView2) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onRuntimeReady(AnnieXLynxView annieXLynxView2) {
                                            IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingSetup(Map<String, Object> map) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final String shouldRedirectImageUrl(String str5) {
                                            return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str5);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstScreen(AnnieXLynxView annieXLynxView2) {
                                            IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView2);
                                            c1eid.wV();
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView2, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFail(Uri uri2, Throwable th) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri2, th);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadStart(Uri uri2, AnnieXLynxView annieXLynxView2) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri2, annieXLynxView2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadUriSuccess(Uri uri2, AnnieXLynxView annieXLynxView2) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri2, annieXLynxView2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageStart(AnnieXLynxView annieXLynxView2, String str5) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView2, str5);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView2, String str5) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, str5);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateReady(String str5, boolean z) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str5, z);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView2, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView2, LynxError lynxError) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, lynxError);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFailed(AnnieXLynxView annieXLynxView2, String str5) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView2, str5);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("highlight lynx load error = ");
                                            sb.append(str5);
                                            ALog.e("HighlightAnnieXFragment", StringBuilderCache.release(sb));
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onModuleMethodInvoked(String str5, String str6, int i) {
                                            IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str5, str6, i);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str5) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str5);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void loadImage(Context context3, String str5, String str6, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                            IAnnieXLifeCycle.DefaultImpls.loadImage(this, context3, str5, str6, f, f2, transformer, completionHandler);
                                        }
                                    });
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.highlights.HighlightAnnieXFragment$initAnnieXLynxView$1$redirect$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("annie view load error = ");
                                    sb.append(e.getMessage());
                                    ALog.e("HighlightAnnieXFragment", StringBuilderCache.release(sb));
                                }
                            }
                            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                            if (annieXLynxViewCreateLynxView != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxViewCreateLynxView, layoutParams);
                            }
                            FrameLayout frameLayout = this.f;
                            if (frameLayout != null) {
                                frameLayout.addView(annieXLynxViewCreateLynxView);
                            }
                            this.h = annieXLynxViewCreateLynxView.getSessionId();
                            this.c = annieXLynxViewCreateLynxView;
                        }

                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onFail(int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("redirect fail code = ");
                            sb.append(i);
                            sb.append(" msg = ");
                            sb.append(msg);
                            sb.append(" for schema = ");
                            sb.append(strLJJIFFI);
                            ALog.e("HighlightAnnieXFragment", StringBuilderCache.release(sb));
                        }
                    })) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("redirect return false for schema = ");
                        sb.append(strLJJIFFI);
                        ALog.e("HighlightAnnieXFragment", StringBuilderCache.release(sb));
                    }
                }
            }
        } else {
            annieXLynxView.updateData(uV());
        }
        EventBusWrapper.register(this);
        AwemeCollectEventDispatcherServiceImp.LIZJ().LIZ(this, this);
        EventCenter eventCenter = EventCenter.INSTANCE;
        EventCenter.registerJsEventSubscriber("lvideo_highlight_play_click", this.f4778m);
        EventCenter.registerJsEventSubscriber("lvideo_highlight_like_click", this.f4778m);
        EventCenter.registerJsEventSubscriber("lvideo_highlight_share_click", this.f4778m);
        EventCenter.registerJsEventSubscriber("lvideo_highlight_star_click", this.f4778m);
        EventCenter.registerJsEventSubscriber("lvideo_highlight_comment_click", this.f4778m);
        EventCenter.registerJsEventSubscriber("lvideo_highlight_panel_close", this.f4778m);
        C1EIC c1eic = this.e;
        if (c1eic != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1eic.LJI(viewLifecycleOwner, new AObserverS275S0100000_49(this, 14));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.g == null) {
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d22e0, viewGroup, false);
        }
        View view = this.g;
        ViewParent parent = null;
        if (view != null && view.getParent() != null) {
            View view2 = this.g;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.g);
            }
        }
        return this.g;
    }

    @Override // X.InterfaceC1121400fB9
    public final void po(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
        String aid;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid2 = aweme.getAid();
        C20792916Ia c20792916Ia = this.d;
        if (c20792916Ia != null && (aweme2 = c20792916Ia.LIZ) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            vV();
        }
    }
}
