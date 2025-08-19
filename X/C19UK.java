package X;

import X.C19UD;
import X.C19UK;
import X.C855730Xaq;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.RecommendChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19UK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UK implements InterfaceC2264271Dd8 {
    public static Aweme LJIIIZ;
    public final InterfaceC550250LbI LIZ;
    public final Context LIZIZ;
    public InterfaceC1079990e6M LIZJ;
    public final String LIZLLL;
    public final C19UL LJ;
    public final C19UH LJFF;
    public final C19UI LJI;
    public final C19UM LJII;
    public final AObjectS166S0100000_29 LJIIIIZZ;

    @Override // X.InterfaceC2264271Dd8
    public final void LIZIZ() throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("event", "click_close");
        EventCenter.enqueueEvent(new Event("event_show_chapter_close_alert", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // X.InterfaceC2264271Dd8
    public final void onDestroyView() {
        QPlayVM qPlayVM;
        C1680020ti9 c1680020ti9;
        EventCenter.unregisterJsEventSubscriber("event_chapter_video_play_seek", this.LJ);
        EventCenter.unregisterJsEventSubscriber("event_chapter_panel_action", this.LJFF);
        EventCenter.unregisterJsEventSubscriber("event_chapter_close_alert_action", this.LJII);
        EventCenter.unregisterJsEventSubscriber("event_chapter_auto_apply_popup_show", this.LJI);
        BaseListFragmentPanel baseListFragmentPanelD8 = this.LIZ.D8();
        if (baseListFragmentPanelD8 != null && (qPlayVM = baseListFragmentPanelD8.getQPlayVM()) != null && (c1680020ti9 = qPlayVM.h) != null) {
            c1680020ti9.removeObserver(this.LJIIIIZZ);
        }
    }

    @Override // X.InterfaceC2264271Dd8
    public final boolean LIZ() {
        Aweme aweme;
        RecommendChapterInfo recommendChapterInfo;
        boolean z;
        int size;
        Integer numValueOf;
        RecommendChapterInfo recommendChapterInfo2;
        List<ChapterInfo> list;
        List<ChapterInfo> list2;
        RecommendChapterInfo recommendChapterInfo3;
        List<ChapterInfo> list3;
        VideoItemParams value = this.LIZ.getViewModel().c.getValue();
        List<ChapterInfo> list4 = null;
        if (value != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canClosePanel >>> result = ");
        if (aweme != null) {
            recommendChapterInfo = aweme.recommendChapterInfo;
        } else {
            recommendChapterInfo = null;
        }
        if (recommendChapterInfo == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" , aweme?.recommendChapterInfo.size = ");
        if (aweme != null && (recommendChapterInfo3 = aweme.recommendChapterInfo) != null && (list3 = recommendChapterInfo3.recommendChapterList) != null) {
            size = list3.size();
        } else {
            size = -1;
        }
        sb.append(size);
        sb.append(" ， aweme chapter list = ");
        if (aweme != null && (list2 = aweme.chapterList) != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (aweme == null || (recommendChapterInfo2 = aweme.recommendChapterInfo) == null || (list = recommendChapterInfo2.recommendChapterList) == null || list.isEmpty()) {
            return true;
        }
        if (aweme != null) {
            list4 = aweme.chapterList;
        }
        if (C1748690vUu.LIZIZ(list4)) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(InterfaceC1079990e6M listener) {
        QPlayVM qPlayVM;
        C1680020ti9 c1680020ti9;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        EventCenter.registerJsEventSubscriber("event_chapter_video_play_seek", this.LJ);
        EventCenter.registerJsEventSubscriber("event_chapter_panel_action", this.LJFF);
        EventCenter.registerJsEventSubscriber("event_chapter_close_alert_action", this.LJII);
        EventCenter.registerJsEventSubscriber("event_chapter_auto_apply_popup_show", this.LJI);
        BaseListFragmentPanel baseListFragmentPanelD8 = this.LIZ.D8();
        if (baseListFragmentPanelD8 != null && (qPlayVM = baseListFragmentPanelD8.getQPlayVM()) != null && (c1680020ti9 = qPlayVM.h) != null) {
            c1680020ti9.observe(baseListFragmentPanelD8.getFragment(), this.LJIIIIZZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.19UL] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.19UH] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19UI] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19UM] */
    public C19UK(InterfaceC550250LbI mManagerContext, Context context) {
        Intrinsics.checkNotNullParameter(mManagerContext, "mManagerContext");
        this.LIZ = mManagerContext;
        this.LIZIZ = context;
        this.LIZLLL = "章节要点已应用";
        this.LJ = new JsEventSubscriber() { // from class: X.19UL
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                float f;
                Aweme aweme;
                Video video;
                FeedPlayerContext feedPlayerContext;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    f = (float) params.getDouble("progress");
                } else {
                    f = 0.0f;
                }
                VideoItemParams value = this.a.LIZ.getViewModel().c.getValue();
                if (value != null && (aweme = value.getAweme()) != null && (video = aweme.getVideo()) != null) {
                    int duration = video.getDuration();
                    float f2 = (f / duration) * 100;
                    BaseListFragmentPanel baseListFragmentPanelD8 = this.a.LIZ.D8();
                    if (baseListFragmentPanelD8 != null && (feedPlayerContext = baseListFragmentPanelD8.feedPlayerContext()) != null) {
                        feedPlayerContext.seek(aweme, f2);
                    }
                    C19UK c19uk = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("chapterSeekEventSubscriber >> jsEvent = ");
                    sb.append(jsEvent.getEventName());
                    sb.append(" , progress = ");
                    sb.append(f);
                    sb.append(" , video duration = ");
                    sb.append(duration);
                    sb.append(" , seekProgress = ");
                    sb.append(f2);
                    StringBuilderCache.release(sb);
                    c19uk.getClass();
                }
            }
        };
        this.LJFF = new JsEventSubscriber() { // from class: X.19UH
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                final int i;
                final Aweme aweme;
                RecommendChapterInfo recommendChapterInfo;
                String str;
                Aweme aweme2;
                List<ChapterInfo> list;
                List<ChapterInfo> arrayList;
                RecommendChapterInfo recommendChapterInfo2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("action");
                } else {
                    string = null;
                }
                C19UK c19uk = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openChapterEditPage >> jsEvent = ");
                sb.append(jsEvent.getEventName());
                sb.append(" , action ");
                sb.append(string);
                StringBuilderCache.release(sb);
                c19uk.getClass();
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    i = params2.getInt("chapter_auto_apply");
                } else {
                    i = -1;
                }
                String str2 = "";
                if (Intrinsics.areEqual(string, "edit")) {
                    VideoItemParams value = this.a.LIZ.getViewModel().c.getValue();
                    if (value != null && (aweme2 = value.getAweme()) != null) {
                        final C19UK c19uk2 = this.a;
                        c19uk2.getClass();
                        RecommendChapterInfo recommendChapterInfo3 = aweme2.recommendChapterInfo;
                        if (recommendChapterInfo3 != null) {
                            list = recommendChapterInfo3.recommendChapterList;
                        } else {
                            list = null;
                        }
                        if (C1748690vUu.LIZIZ(list)) {
                            RecommendChapterInfo recommendChapterInfo4 = aweme2.recommendChapterInfo;
                            if (recommendChapterInfo4 != null) {
                                arrayList = recommendChapterInfo4.recommendChapterList;
                            } else {
                                arrayList = null;
                            }
                        } else {
                            arrayList = aweme2.chapterList;
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        String str3 = aweme2.chapterAbstract;
                        if (str3 == null && ((recommendChapterInfo2 = aweme2.recommendChapterInfo) == null || (str3 = recommendChapterInfo2.chapterAbstract) == null)) {
                            str3 = "";
                        }
                        Integer numValueOf = Integer.valueOf(ObjectExtKt.toInt(C778150UXq.LIZ(aweme2.getAid())));
                        RecommendChapterInfo recommendChapterInfo5 = aweme2.recommendChapterInfo;
                        if (recommendChapterInfo5 != null) {
                            if (recommendChapterInfo5.chapterRecommendSource == 1 && recommendChapterInfo5.generationStatus == 1) {
                                str2 = ProfileManager.VERSION;
                            } else if (recommendChapterInfo5.chapterRecommendSource == 2 && recommendChapterInfo5.generationStatus == 1) {
                                str2 = "2";
                            }
                        }
                        ChapterLaunchConfig chapterLaunchConfig = new ChapterLaunchConfig(arrayList, "chapter", "personal_homepage", str3, false, numValueOf, str2);
                        if (c19uk2.LIZIZ != null) {
                            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().startEditAwemeChapterPage(C1280360jJX.LIZIZ(c19uk2.LIZIZ), chapterLaunchConfig, aweme2, new IAVPublishService.ReeditChapterCallback() { // from class: X.19UJ
                                @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.ReeditChapterCallback
                                public final void onReedit(List<ChapterInfo> list2, String str4, Integer num, List<ChapterBarColorInfo> list3, int i2) {
                                    Aweme aweme3;
                                    IFeedViewHolder currentViewHolderP;
                                    FeedItemFragmentVM feedVM;
                                    QLiveData<Boolean> qLiveData;
                                    List<ChapterBarColorInfo> mutableList;
                                    if (i2 == -1 && list2 != null && !list2.isEmpty()) {
                                        C19UK c19uk3 = c19uk2;
                                        VideoItemParams value2 = c19uk3.LIZ.getViewModel().c.getValue();
                                        if (value2 != null) {
                                            aweme3 = value2.getAweme();
                                            if (aweme3 != null) {
                                                aweme3.chapterList = list2;
                                                aweme3.chapterAbstract = str4;
                                                Intrinsics.checkNotNull(num);
                                                aweme3.chapterType = num.intValue();
                                                if (list3 != null) {
                                                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3);
                                                } else {
                                                    mutableList = null;
                                                }
                                                aweme3.chapterBarColor = mutableList;
                                                aweme3.recommendChapterInfo = null;
                                            }
                                        } else {
                                            aweme3 = null;
                                        }
                                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                        if (iAwemeServiceLJIJI != null) {
                                            iAwemeServiceLJIJI.LLIIIZ(aweme3);
                                        }
                                        if (aweme3 != null) {
                                            Disposable disposable = ChapterUtil.LIZ;
                                            ChapterUtil.LJI(1, 1, aweme3);
                                            BaseListFragmentPanel baseListFragmentPanelD8 = c19uk3.LIZ.D8();
                                            if (baseListFragmentPanelD8 != null && (currentViewHolderP = baseListFragmentPanelD8.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.t6) != null) {
                                                qLiveData.postValue(Boolean.TRUE);
                                            }
                                        }
                                        c19uk3.LIZJ("2", ProfileManager.VERSION);
                                        InterfaceC1079990e6M interfaceC1079990e6M = c19uk3.LIZJ;
                                        if (interfaceC1079990e6M != null) {
                                            interfaceC1079990e6M.closePanel();
                                        }
                                        C19UD c19ud = C19UD.LIZ;
                                        int i3 = i;
                                        c19ud.getClass();
                                        C855730Xaq.LIZJ.LIZLLL(i3, "chapter_auto_apply");
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(string, "use_recommend")) {
                    return;
                }
                final C19UK c19uk3 = this.a;
                VideoItemParams value2 = c19uk3.LIZ.getViewModel().c.getValue();
                if (value2 == null || (aweme = value2.getAweme()) == null || (recommendChapterInfo = aweme.recommendChapterInfo) == null) {
                    return;
                }
                Disposable disposable = ChapterUtil.LIZ;
                List listLIZ = ChapterUtil.LIZ(aweme, recommendChapterInfo.recommendChapterList);
                final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator it = ((ArrayList) listLIZ).iterator();
                while (it.hasNext()) {
                    C19UQ c19uq = (C19UQ) it.next();
                    ChapterInfo chapterInfo = new ChapterInfo();
                    chapterInfo.desc = c19uq.LJ;
                    chapterInfo.timestamp = c19uq.LJFF;
                    chapterInfo.url = c19uq.LJII;
                    chapterInfo.detail = c19uq.LJIIIIZZ;
                    chapterInfo.points = c19uq.LJIIIZ;
                    arrayList2.add(chapterInfo);
                }
                Disposable disposable2 = ChapterUtil.LIZ;
                String aid = aweme.getAid();
                RecommendChapterInfo recommendChapterInfo6 = aweme.recommendChapterInfo;
                if (recommendChapterInfo6 == null || (str = recommendChapterInfo6.chapterAbstract) == null) {
                    str = "";
                }
                Integer numValueOf2 = Integer.valueOf(aweme.chapterType);
                String json = GsonUtil.toJson(aweme.chapterBarColor);
                if (json != null) {
                    str2 = json;
                }
                ChapterUtil.LJIIIIZZ(aid, arrayList2, str, numValueOf2, str2, new Function2<Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.ChapterJsEventManager$useRecommendChapterDirectly$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num) throws JSONException {
                        String str4;
                        Aweme aweme3;
                        IFeedViewHolder currentViewHolderP;
                        FeedItemFragmentVM feedVM;
                        QLiveData<Boolean> qLiveData;
                        String str5;
                        List<ChapterBarColorInfo> list2;
                        boolean zBooleanValue = bool.booleanValue();
                        int iIntValue = num.intValue();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        List<ChapterInfo> list3 = arrayList2;
                        Aweme aweme4 = aweme;
                        jSONObject.putOpt("result_source", "recommend");
                        jSONObject.putOpt("use_recommend_chapter_result", Integer.valueOf(ObjectExtKt.toInt(zBooleanValue)));
                        jSONObject.putOpt("status_code", Integer.valueOf(iIntValue));
                        jSONObject.putOpt("chapter_info_list", GsonUtil.toJson(list3));
                        RecommendChapterInfo recommendChapterInfo7 = aweme4.recommendChapterInfo;
                        String str6 = "";
                        if (recommendChapterInfo7 == null || (str4 = recommendChapterInfo7.chapterAbstract) == null) {
                            str4 = "";
                        }
                        jSONObject.putOpt("chapter_abstract", str4);
                        jSONObject.putOpt("chapter_type", Integer.valueOf(aweme4.chapterType));
                        String json2 = GsonUtil.toJson(aweme4.chapterBarColor);
                        if (json2 != null) {
                            str6 = json2;
                        }
                        jSONObject.putOpt("chapter_bar_color", str6);
                        EventCenter.enqueueEvent(new Event("onChapterEditResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        if (zBooleanValue) {
                            C19UK c19uk4 = c19uk3;
                            List<ChapterInfo> list4 = arrayList2;
                            VideoItemParams value3 = c19uk4.LIZ.getViewModel().c.getValue();
                            if (value3 != null) {
                                aweme3 = value3.getAweme();
                                if (aweme3 != null) {
                                    aweme3.chapterList = list4;
                                    RecommendChapterInfo recommendChapterInfo8 = aweme3.recommendChapterInfo;
                                    if (recommendChapterInfo8 != null) {
                                        str5 = recommendChapterInfo8.chapterAbstract;
                                    } else {
                                        str5 = null;
                                    }
                                    aweme3.chapterAbstract = str5;
                                    RecommendChapterInfo recommendChapterInfo9 = aweme3.recommendChapterInfo;
                                    if (recommendChapterInfo9 != null) {
                                        list2 = recommendChapterInfo9.chapterBarColor;
                                    } else {
                                        list2 = null;
                                    }
                                    aweme3.chapterBarColor = list2;
                                    aweme3.recommendChapterInfo = null;
                                }
                            } else {
                                aweme3 = null;
                            }
                            if (aweme3 != null) {
                                aweme3.chapterReviewStatus = 1;
                            }
                            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                            if (iAwemeServiceLJIJI != null) {
                                iAwemeServiceLJIJI.LLIIIZ(aweme3);
                            }
                            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), c19uk4.LIZLLL);
                            if (aweme3 != null) {
                                Disposable disposable3 = ChapterUtil.LIZ;
                                ChapterUtil.LJI(1, 1, aweme3);
                                BaseListFragmentPanel baseListFragmentPanelD8 = c19uk4.LIZ.D8();
                                if (baseListFragmentPanelD8 != null && (currentViewHolderP = baseListFragmentPanelD8.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.t6) != null) {
                                    qLiveData.postValue(Boolean.TRUE);
                                }
                            }
                            c19uk4.LIZJ(ProfileManager.VERSION, "2");
                            C19UD c19ud = C19UD.LIZ;
                            int i2 = i;
                            c19ud.getClass();
                            C855730Xaq.LIZJ.LIZLLL(i2, "chapter_auto_apply");
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        this.LJI = new JsEventSubscriber() { // from class: X.19UI
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                Aweme aweme = null;
                if (params != null) {
                    string = params.getString("action");
                } else {
                    string = null;
                }
                C19UK c19uk = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openAutoApplyGrantDialog >> jsEvent = ");
                sb.append(jsEvent.getEventName());
                sb.append(" , action ");
                sb.append(string);
                StringBuilderCache.release(sb);
                c19uk.getClass();
                VideoItemParams value = this.a.LIZ.getViewModel().c.getValue();
                if (value != null) {
                    aweme = value.getAweme();
                }
                C19UD c19ud = C19UD.LIZ;
                Context context2 = this.a.LIZIZ;
                C08IR c08ir = new Runnable() { // from class: X.08IR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EventCenter.enqueueEvent(new Event("chapterAutoApplyPopupDismissed", System.currentTimeMillis(), null));
                    }
                };
                c19ud.getClass();
                C19UD.LJIIIIZZ(context2, aweme, "", true, c08ir);
            }
        };
        this.LJII = new JsEventSubscriber() { // from class: X.19UM
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C19UK c19uk = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("closePanel >> jsEvent = ");
                sb.append(jsEvent.getEventName());
                sb.append(" , action = ");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("action");
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(' ');
                StringBuilderCache.release(sb);
                c19uk.getClass();
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string2 = params2.getString("action");
                } else {
                    string2 = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(string2, "close", false, 2, null)) {
                    this.a.LIZ.getViewModel().c.getValue();
                    InterfaceC1079990e6M interfaceC1079990e6M = this.a.LIZJ;
                    if (interfaceC1079990e6M != null) {
                        interfaceC1079990e6M.closePanel();
                    }
                }
            }
        };
        this.LJIIIIZZ = new AObjectS166S0100000_29(this, 235);
    }

    public final void LIZJ(String str, String str2) {
        Aweme aweme;
        VideoItemParams value = this.LIZ.getViewModel().c.getValue();
        String aid = null;
        if (value != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("chapter_type", str2);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", String.valueOf(aid));
        eventMapBuilderNewBuilder.appendParam("toast_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_add_success_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.ChapterJsEventManager", "com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.ChapterJsEventManager", "chapterUpdateEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
