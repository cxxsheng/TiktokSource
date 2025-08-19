package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.longvideo.MetaInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.09GF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09GF {
    public static final Map<String, C09GN> LIZ;

    static {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C09GN[]{new C09GN() { // from class: X.09FQ
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/meta/";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                MetaInfo metaInfo;
                String str;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof MetaInfo) && (metaInfo = (MetaInfo) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    if (metaInfo.LJJLIIIJLJLI() == null) {
                        arrayList.add("album_info");
                    } else {
                        AlbumInfoStruct albumInfoStructLJJLIIIJLJLI = metaInfo.LJJLIIIJLJLI();
                        if (albumInfoStructLJJLIIIJLJLI == null || (str = albumInfoStructLJJLIIIJLJLI.intro) == null || str.length() == 0) {
                            arrayList.add("intro");
                        }
                    }
                    List<EpisodeInfoStructNew> episodeList = metaInfo.getEpisodeList();
                    if (episodeList == null || episodeList.isEmpty()) {
                        arrayList.add("episode_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09GO
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/aweme/";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                FeedItemList feedItemList;
                boolean z;
                Aweme aweme;
                Video video;
                int iOptInt;
                String strOptString;
                String strOptString2;
                Video video2;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                DashVideoInfo dashVideoInfo = null;
                if (objBody instanceof FeedItemList) {
                    feedItemList = (FeedItemList) objBody;
                } else {
                    feedItemList = null;
                }
                if (feedItemList != null) {
                    ArrayList arrayList = new ArrayList();
                    List<Aweme> items = feedItemList.getItems();
                    int iOptInt2 = 1;
                    if (items != null && !items.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        arrayList.add("aweme_list");
                    } else {
                        List<Aweme> items2 = feedItemList.getItems();
                        if (items2 != null) {
                            aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items2);
                        } else {
                            aweme = null;
                        }
                        if (aweme != null) {
                            video = aweme.getVideo();
                        } else {
                            video = null;
                        }
                        if (video == null) {
                            arrayList.add(UGCMonitor.TYPE_VIDEO);
                        }
                        if (aweme != null && (video2 = aweme.getVideo()) != null) {
                            dashVideoInfo = video2.getDashVideoInfo();
                        }
                        if (dashVideoInfo != null && dashVideoInfo.isValid()) {
                            try {
                                if (dashVideoInfo.hasDashBitrate()) {
                                    if (!dashVideoInfo.getVideoBitrates().isEmpty() && !dashVideoInfo.getAudioBitrates().isEmpty()) {
                                        strOptString = "";
                                        strOptString2 = "";
                                        iOptInt2 = 0;
                                        iOptInt = 10;
                                    } else {
                                        strOptString = "dash video size " + dashVideoInfo.getVideoBitrates().size() + " audio size " + dashVideoInfo.getAudioBitrates();
                                        strOptString2 = dashVideoInfo.getVideoId();
                                        Intrinsics.checkNotNullExpressionValue(strOptString2, "getVideoId(...)");
                                        iOptInt = -1;
                                    }
                                } else {
                                    JSONObject jSONObject = new JSONObject(dashVideoInfo.getVideoModelStrDirectly());
                                    iOptInt = jSONObject.optInt("status");
                                    strOptString = jSONObject.optString("message");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    strOptString2 = jSONObject.optString("video_id");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    iOptInt2 = jSONObject.optInt("version");
                                }
                                if (iOptInt != 10) {
                                    arrayList.add("error dashJson:[status=" + iOptInt + ",msg=" + strOptString + ",vid=" + strOptString2 + ",version=" + iOptInt2 + ']');
                                    return arrayList;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.api.vid174", "chvista", "java/lang/Exception", ProfileManager.VERSION);
                                arrayList.add("error dashJson: " + e);
                                return arrayList;
                            }
                        } else {
                            arrayList.add("video_model");
                            return arrayList;
                        }
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09FT
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v2/medium_related/feed/";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return StringUtilsKt.isNonNullOrEmpty(Uri.parse(request.getUrl()).getQueryParameter("album_id"));
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                FeedItemList feedItemList;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof FeedItemList) && (feedItemList = (FeedItemList) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<Aweme> items = feedItemList.getItems();
                    if (items == null || items.isEmpty()) {
                        arrayList.add("aweme_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09GH
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/aweme/detail/";
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return Intrinsics.areEqual("related_long_video", Uri.parse(request.getUrl()).getQueryParameter("origin_type"));
            }
        }, new C09GN() { // from class: X.09GJ
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/lvideo/submit/history/";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((C09GN) obj).LIZ(), obj);
        }
        LIZ = linkedHashMap;
    }
}
