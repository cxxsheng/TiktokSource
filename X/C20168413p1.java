package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.feed.api.FeedOrderShowCardApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.model.FeedOrderPublishSchemaInfo;
import com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.model.FeedOrderShowSchemaResponse;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20168413p1 extends ViewModel {
    public final MutableLiveData<C809590Vic> a = new MutableLiveData<>();
    public Aweme b;

    public final void Zk1(Aweme aweme, boolean z) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C405210Fnw.LIZ.put(aid, Boolean.TRUE);
            C405210Fnw.LIZIZ.put(aid, Boolean.valueOf(z));
        }
    }

    public final void Yk1(Aweme aweme, final InterfaceC1670280tSR listener) {
        SimplePromotion promotion;
        String strOptString;
        String string;
        String string2;
        Object objFirstOrNull;
        String originUri;
        String str;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        UrlModel originCover;
        List<String> urlList;
        VideoUrlModel playAddr;
        List<String> urlList2;
        VideoUrlModel playAddr2;
        List<String> urlList3;
        VideoUrlModel playAddr3;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = aweme;
        if (aweme != null && (promotion = aweme.getPromotion()) != null) {
            String str3 = "";
            if (C405210Fnw.LIZIZ(aweme)) {
                String anchorContent = promotion.getAnchorContent();
                if (anchorContent == null || anchorContent.length() <= 0 || (jSONObjectOptJSONObject = new JSONObject(anchorContent).optJSONObject("post_info")) == null) {
                    strOptString = "";
                } else {
                    strOptString = jSONObjectOptJSONObject.optString("order_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                }
                String desc = aweme.getDesc();
                if (desc == null) {
                    desc = "";
                }
                if (aweme.getAwemeType() == 68) {
                    string = "";
                } else {
                    ArrayList arrayList = new ArrayList();
                    Video video = aweme.getVideo();
                    String str4 = null;
                    if (video != null && (playAddr3 = video.getPlayAddr()) != null) {
                        originUri = playAddr3.getOriginUri();
                    } else {
                        originUri = null;
                    }
                    Video video2 = aweme.getVideo();
                    if (video2 != null && (playAddr2 = video2.getPlayAddr()) != null && (urlList3 = playAddr2.getUrlList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3);
                    } else {
                        str = null;
                    }
                    Video video3 = aweme.getVideo();
                    if (video3 == null || (playAddr = video3.getPlayAddr()) == null || (urlList2 = playAddr.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 1)) == null) {
                        str2 = "";
                    }
                    Video video4 = aweme.getVideo();
                    if (video4 != null) {
                        numValueOf = Integer.valueOf(video4.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    Video video5 = aweme.getVideo();
                    if (video5 != null) {
                        numValueOf2 = Integer.valueOf(video5.getHeight());
                    } else {
                        numValueOf2 = null;
                    }
                    Video video6 = aweme.getVideo();
                    if (video6 != null) {
                        numValueOf3 = Integer.valueOf(video6.getDuration());
                    } else {
                        numValueOf3 = null;
                    }
                    Video video7 = aweme.getVideo();
                    if (video7 != null && (originCover = video7.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
                        str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                    }
                    arrayList.add(new C20168513p2(originUri, str, str2, numValueOf, numValueOf2, numValueOf3, str4));
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C20168513p2 c20168513p2 = (C20168513p2) it.next();
                        Intrinsics.checkNotNullParameter(c20168513p2, "<this>");
                        HashMap map = new HashMap();
                        String strLJFF = c20168513p2.LJFF();
                        Intrinsics.checkNotNull(strLJFF, "null cannot be cast to non-null type kotlin.Any");
                        map.put("vid", strLJFF);
                        String strLIZLLL = c20168513p2.LIZLLL();
                        Intrinsics.checkNotNull(strLIZLLL, "null cannot be cast to non-null type kotlin.Any");
                        map.put("main_url", strLIZLLL);
                        String strLIZ = c20168513p2.LIZ();
                        Intrinsics.checkNotNull(strLIZ, "null cannot be cast to non-null type kotlin.Any");
                        map.put("backup_url", strLIZ);
                        Integer numLJI = c20168513p2.LJI();
                        Intrinsics.checkNotNull(numLJI, "null cannot be cast to non-null type kotlin.Any");
                        map.put("width", numLJI);
                        Integer numLIZJ = c20168513p2.LIZJ();
                        Intrinsics.checkNotNull(numLIZJ, "null cannot be cast to non-null type kotlin.Any");
                        map.put("height", numLIZJ);
                        Integer numLIZIZ = c20168513p2.LIZIZ();
                        Intrinsics.checkNotNull(numLIZIZ, "null cannot be cast to non-null type kotlin.Any");
                        map.put("duration", numLIZIZ);
                        String strLJ = c20168513p2.LJ();
                        Intrinsics.checkNotNull(strLJ, "null cannot be cast to non-null type kotlin.Any");
                        map.put("post_url", strLJ);
                        jSONArray.put(new JSONObject(map));
                    }
                    string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                if (aweme.getAwemeType() != 68) {
                    string2 = "";
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    List<ImageUrlStruct> list = aweme.images;
                    if (list != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            List<String> list2 = ((ImageUrlStruct) it2.next()).urlList;
                            if (list2 == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) == null) {
                                objFirstOrNull = "";
                            }
                            arrayList2.add(objFirstOrNull);
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("[");
                    if (!arrayList2.isEmpty()) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            StringBuilder sb2 = new StringBuilder("\"");
                            String strValueOf = String.valueOf(next);
                            StringBuilder sb3 = new StringBuilder();
                            int length = strValueOf.length();
                            for (int i = 0; i < length; i++) {
                                char cCharAt = strValueOf.charAt(i);
                                if (cCharAt != '\f') {
                                    if (cCharAt != '\r') {
                                        if (cCharAt != '\"') {
                                            if (cCharAt != '/') {
                                                if (cCharAt != '\\') {
                                                    switch (cCharAt) {
                                                        case '\b':
                                                            sb3.append("\\b");
                                                            break;
                                                        case '\t':
                                                            sb3.append("\\t");
                                                            break;
                                                        case '\n':
                                                            sb3.append("\\n");
                                                            break;
                                                        default:
                                                            if (Intrinsics.compare((int) cCharAt, 0) >= 0 && Intrinsics.compare((int) cCharAt, 31) <= 0) {
                                                                String hexString = Integer.toHexString(cCharAt);
                                                                sb3.append("\\u");
                                                                for (int i2 = 0; i2 < 4 - hexString.length(); i2++) {
                                                                    sb3.append('0');
                                                                }
                                                                Intrinsics.checkNotNull(hexString);
                                                                Locale ROOT = Locale.ROOT;
                                                                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                                                String upperCase = hexString.toUpperCase(ROOT);
                                                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                                                sb3.append(upperCase);
                                                                break;
                                                            } else {
                                                                sb3.append(cCharAt);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    sb3.append("\\\\");
                                                }
                                            } else {
                                                sb3.append("\\/");
                                            }
                                        } else {
                                            sb3.append("\\\"");
                                        }
                                    } else {
                                        sb3.append("\\r");
                                    }
                                } else {
                                    sb3.append("\\f");
                                }
                            }
                            String string3 = sb3.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            sb2.append(string3);
                            sb2.append("\"");
                            String string4 = sb2.toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                            sb.append(string4);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.setCharAt(sb.length() - 1, ']');
                    } else {
                        sb.append("]");
                    }
                    string2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                }
                FeedOrderShowCardApi.LIZ.getClass();
                C20168613p3.LIZIZ.getCommentPublishSchema(desc, strOptString, string, string2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FeedOrderShowSchemaResponse>() { // from class: X.12nq
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(FeedOrderShowSchemaResponse feedOrderShowSchemaResponse) {
                        Map<String, String> schema;
                        FeedOrderShowSchemaResponse result = feedOrderShowSchemaResponse;
                        Intrinsics.checkNotNullParameter(result, "result");
                        Integer status = result.getStatus();
                        if (status != null && status.intValue() == 0) {
                            MutableLiveData<C809590Vic> mutableLiveData = this.a.a;
                            FeedOrderPublishSchemaInfo cardInfo = result.getCardInfo();
                            String cardTitle = null;
                            if (cardInfo != null) {
                                schema = cardInfo.getSchema();
                            } else {
                                schema = null;
                            }
                            FeedOrderPublishSchemaInfo cardInfo2 = result.getCardInfo();
                            if (cardInfo2 != null) {
                                cardTitle = cardInfo2.getCardTitle();
                            }
                            mutableLiveData.postValue(new C809590Vic(schema, cardTitle));
                            InterfaceC1670280tSR interfaceC1670280tSR = listener;
                            if (interfaceC1670280tSR != null) {
                                interfaceC1670280tSR.LIZIZ();
                            }
                        }
                    }
                });
            }
            Map<String, Boolean> map2 = C405210Fnw.LIZIZ;
            String aid = aweme.getAid();
            if (aid != null) {
                str3 = aid;
            }
            Boolean bool = (Boolean) ((LinkedHashMap) map2).get(str3);
            if (bool != null && bool.booleanValue()) {
                listener.LIZ();
            }
        }
    }
}
