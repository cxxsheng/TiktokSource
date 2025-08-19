package X;

import android.content.Context;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Tdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755570Tdg {
    public static final Map<String, C755560Tdf> LIZ = new LinkedHashMap();
    public static final Map<String, HotSpotInfo> LIZIZ = new LinkedHashMap();

    @JvmStatic
    public static final Typeface LIZLLL(Context context) {
        if (context == null) {
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            return DEFAULT;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync == null) {
            Typeface DEFAULT2 = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
            return DEFAULT2;
        }
        return fontSync;
    }

    public static void LIZ(AVChallenge aVChallenge, boolean z) {
        String str;
        if (aVChallenge != null && (str = aVChallenge.challengeName) != null) {
            LIZ.put(str, new C755560Tdf(aVChallenge.isCommerce, z));
        }
    }

    public static void LIZIZ(String tag, HotSpotInfo info) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        Map<String, HotSpotInfo> map = LIZIZ;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = tag.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, info);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder, java.lang.Object] */
    public static void LIZJ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x dataProvider) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(dataProvider.mo15if(), 9, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null) {
            EmptyList = new ArrayList();
            Iterator it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                HashtagStruct hashtagInfo = ((InteractStickerStruct) it.next()).getHashtagInfo();
                if (hashtagInfo != null) {
                    EmptyList.add(hashtagInfo);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : EmptyList) {
            if (StringExtKt.isNotNullOrEmpty(((HashtagStruct) obj).getHashtagId())) {
                arrayList3.add(obj);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            HashtagStruct hashtagStruct = (HashtagStruct) it2.next();
            String hashtagId = hashtagStruct.getHashtagId();
            Intrinsics.checkNotNullExpressionValue(hashtagId, "getHashtagId(...)");
            arrayList.add(hashtagId);
            String str2 = hashtagStruct.inspirationId;
            if (str2 != null) {
                str = str2;
            }
            arrayList2.add(str);
        }
        List<TextExtraStruct> textExtra = dataProvider.getPublishModel().getTextExtra();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : textExtra) {
            if (StringExtKt.isNotNullOrEmpty(((TextExtraStruct) obj2).getCid())) {
                arrayList4.add(obj2);
            }
        }
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it3.next();
            String cid = textExtraStruct.getCid();
            if (cid == null) {
                cid = "";
            }
            arrayList.add(cid);
            String str3 = textExtraStruct.inspireId;
            if (str3 == null) {
                str3 = "";
            }
            arrayList2.add(str3);
        }
        eventMapBuilder.appendParam("hashtag_id_list", arrayList);
        eventMapBuilder.appendParam("inspiration_id_list", arrayList2);
    }

    public static void LJ(EventMapBuilder eventMapBuilder, String enterFrom, String shootWay, String hashTagNameStr) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(hashTagNameStr, "hashTagNameStr");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) hashTagNameStr, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        int i = 1;
        if (!listSplit$default.isEmpty()) {
            Iterator it = listSplit$default.iterator();
            while (true) {
                if (it.hasNext()) {
                    C755560Tdf c755560Tdf = (C755560Tdf) ((LinkedHashMap) LIZ).get(it.next());
                    if (c755560Tdf != null && c755560Tdf.LIZ) {
                        break;
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            eventMapBuilder.appendParam("is_commercial_tag", i);
            if (i != 0) {
                JSONObject jSONObject = new JSONObject();
                for (String str2 : listSplit$default) {
                    C755560Tdf c755560Tdf2 = (C755560Tdf) ((LinkedHashMap) LIZ).get(str2);
                    if (c755560Tdf2 != null && c755560Tdf2.LIZIZ) {
                        jSONObject.put(str2, "user_click");
                    } else {
                        if (Intrinsics.areEqual(shootWay, "task_platform")) {
                            str = "task_detail";
                        } else {
                            str = "challenge";
                            if (!Intrinsics.areEqual(shootWay, "challenge")) {
                                str = "prop_detail";
                                if (!Intrinsics.areEqual(enterFrom, "prop_detail")) {
                                    str = "music_detail";
                                    if (!Intrinsics.areEqual(enterFrom, "music_detail")) {
                                        str = "others";
                                    }
                                }
                            }
                        }
                        jSONObject.put(str2, str);
                    }
                }
                eventMapBuilder.appendParam("hashtag_from", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }
}
