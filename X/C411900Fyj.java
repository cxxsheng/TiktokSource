package X;

import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.juggle.color.BitmapService$BitmapFetcher$doFetchAndFill$1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONObject;

/* renamed from: X.0Fyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411900Fyj {
    public static final Map<Integer, InterfaceC411910Fyk<?>> LIZ = new LinkedHashMap();

    static {
        LIZIZ(new InterfaceC411910Fyk<C2309681FMd>() { // from class: X.1FMZ
            @Override // X.InterfaceC411910Fyk
            public final int type() {
                return 4;
            }

            @Override // X.InterfaceC411910Fyk
            public final C2309681FMd LIZ(List source) {
                C2309651FMa c2309651FMa;
                C1FIR c1fir;
                VideoItemParams videoItemParams;
                Aweme aweme;
                Video video;
                VideoItemParams videoItemParams2;
                BaseFeedPlayerView baseFeedPlayerView;
                Function0<? extends View> function0;
                View viewInvoke;
                View view;
                VideoItemParams videoItemParams3;
                String eventType;
                C2309741FMj c2309741FMj;
                Intrinsics.checkNotNullParameter(source, "source");
                if (source.size() < 2) {
                    return null;
                }
                Object obj = source.get(0);
                if (!(obj instanceof C2309651FMa) || (c2309651FMa = (C2309651FMa) obj) == null) {
                    return null;
                }
                Object obj2 = source.get(1);
                if (!(obj2 instanceof C1FIR) || (c1fir = (C1FIR) obj2) == null || (videoItemParams = c2309651FMa.LIZJ) == null || (aweme = videoItemParams.getAweme()) == null || (video = aweme.getVideo()) == null || video.getWidth() >= video.getHeight() || (videoItemParams2 = c2309651FMa.LIZJ) == null || (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) == null) {
                    return null;
                }
                boolean zLJIIL = baseFeedPlayerView.LJIIL();
                if (c1fir.LIZ <= 0 || c1fir.LIZIZ <= 0 || c1fir.LIZJ < 0 || c1fir.LIZLLL < 0 || c1fir.LJ < 0 || c1fir.LJFF < 0 || (function0 = c2309651FMa.LIZIZ) == null || (viewInvoke = function0.invoke()) == null || (view = c2309651FMa.LIZLLL) == null || (videoItemParams3 = c2309651FMa.LIZJ) == null || (eventType = videoItemParams3.getEventType()) == null) {
                    return null;
                }
                boolean zLJI = FeedScreenAdaptVn.LJII.LJI(aweme, eventType);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewInvoke, iArr);
                if (zLJIIL) {
                    iArr[0] = iArr[0] - ((int) viewInvoke.getTranslationX());
                }
                double d = iArr[0];
                double d2 = iArr[1];
                C2309741FMj c2309741FMj2 = new C2309741FMj(d, viewInvoke.getWidth() + d, d2, d2 + viewInvoke.getHeight());
                double d3 = C20279914Gs.LIZLLL;
                double height = ((video.getHeight() * 1.0d) / video.getWidth()) * d3;
                double height2 = iArr[1] + ((viewInvoke.getHeight() - height) / 2);
                double d4 = c1fir.LIZ;
                double d5 = (c1fir.LIZJ * 1.0d) / d4;
                double d6 = c1fir.LIZIZ;
                C2309741FMj c2309741FMj3 = new C2309741FMj(d5 * d3, ((c1fir.LJ * 1.0d) / d4) * d3, (((c1fir.LIZLLL * 1.0d) / d6) * height) + height2, (((c1fir.LJFF * 1.0d) / d6) * height) + height2);
                if (zLJI) {
                    c2309741FMj = c2309741FMj3;
                } else {
                    c2309741FMj = new C2309741FMj((d5 * viewInvoke.getWidth()) + iArr[0], (((c1fir.LJ * 1.0d) / c1fir.LIZ) * viewInvoke.getWidth()) + iArr[0], (((c1fir.LIZLLL * 1.0d) / c1fir.LIZIZ) * viewInvoke.getHeight()) + iArr[1], (((c1fir.LJFF * 1.0d) / c1fir.LIZIZ) * viewInvoke.getHeight()) + iArr[1]);
                }
                return new C2309681FMd(view, c2309741FMj, c2309741FMj3, c2309741FMj2);
            }
        });
        LIZIZ(new InterfaceC411910Fyk<C1FIR>() { // from class: X.1FIQ
            @Override // X.InterfaceC411910Fyk
            public final int type() {
                return 2;
            }

            @Override // X.InterfaceC411910Fyk
            public final C1FIR LIZ(List source) {
                JSONObject jSONObject;
                String strOptString;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                Intrinsics.checkNotNullParameter(source, "source");
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) source);
                if ((objFirstOrNull instanceof JSONObject) && (jSONObject = (JSONObject) objFirstOrNull) != null && (strOptString = jSONObject.optString("hv_text_ocr_info")) != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("union_text_rect");
                        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("left_top")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("right_down")) != null) {
                            C1FIR c1fir = new C1FIR();
                            c1fir.LIZ = jSONObject2.optInt("width");
                            c1fir.LIZIZ = jSONObject2.optInt("height");
                            c1fir.LIZJ = jSONObjectOptJSONObject.optInt("x", -1);
                            c1fir.LIZLLL = jSONObjectOptJSONObject.optInt("y", -1);
                            c1fir.LJ = jSONObjectOptJSONObject2.optInt("x", -1);
                            c1fir.LJFF = jSONObjectOptJSONObject2.optInt("y", -1);
                            return c1fir;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.jug.met9.ocr7", "fet", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return null;
            }
        });
        LIZIZ(new InterfaceC411910Fyk<JSONObject>() { // from class: X.0Fyh
            @Override // X.InterfaceC411910Fyk
            public final int type() {
                return 1;
            }

            @Override // X.InterfaceC411910Fyk
            public final JSONObject LIZ(List source) {
                Aweme aweme;
                Video video;
                String meta;
                boolean z;
                Intrinsics.checkNotNullParameter(source, "source");
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) source);
                if (objFirstOrNull instanceof Aweme) {
                    aweme = (Aweme) objFirstOrNull;
                } else {
                    aweme = null;
                }
                if (aweme != null && (video = aweme.getVideo()) != null && (meta = video.getMeta()) != null) {
                    if (meta.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        try {
                            return new JSONObject(meta);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.jug.met9.met29", "fet", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                return null;
            }
        });
        LIZIZ(new InterfaceC411910Fyk<JSONObject>() { // from class: X.0Fyi
            @Override // X.InterfaceC411910Fyk
            public final int type() {
                return 3;
            }

            @Override // X.InterfaceC411910Fyk
            public final JSONObject LIZ(List source) {
                JSONObject jSONObject;
                String strOptString;
                Intrinsics.checkNotNullParameter(source, "source");
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) source);
                if (objFirstOrNull instanceof JSONObject) {
                    jSONObject = (JSONObject) objFirstOrNull;
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null && (strOptString = jSONObject.optString("frame_select_info")) != null) {
                    try {
                        return new JSONObject(strOptString);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.jug.met9.col36", "fet", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return null;
            }
        });
        LIZIZ(new InterfaceC411910Fyk<Bitmap>() { // from class: X.090a
            @Override // X.InterfaceC411910Fyk
            public final int type() {
                return 6;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [android.graphics.Bitmap, java.lang.Object] */
            @Override // X.InterfaceC411910Fyk
            public final Bitmap LIZ(List source) {
                Aweme aweme;
                Video video;
                C2226908hE c2226908hE;
                Intrinsics.checkNotNullParameter(source, "source");
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) source);
                if (!(objFirstOrNull instanceof Aweme) || (aweme = (Aweme) objFirstOrNull) == null || (video = aweme.getVideo()) == null) {
                    return null;
                }
                UrlModel originCover = video.getOriginCover();
                if (originCover == null) {
                    c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
                } else {
                    c2226908hE = new C2226908hE(originCover.getUri(), originCover.getUrlList());
                }
                return BuildersKt__BuildersKt.runBlocking$default(null, new BitmapService$BitmapFetcher$doFetchAndFill$1(c2226908hE, null), 1, null);
            }
        });
    }

    public static void LIZIZ(InterfaceC411910Fyk fetcherService) {
        Intrinsics.checkNotNullParameter(fetcherService, "fetcherService");
        LIZ.put(Integer.valueOf(fetcherService.type()), fetcherService);
    }

    public static Object LIZ(int i, List source) {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC411910Fyk interfaceC411910Fyk = (InterfaceC411910Fyk) ((LinkedHashMap) LIZ).get(Integer.valueOf(i));
        if (interfaceC411910Fyk == null || (objLIZ = interfaceC411910Fyk.LIZ(source)) == null) {
            return null;
        }
        return objLIZ;
    }
}
