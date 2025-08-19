package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchCommentSpanColorDarkModeFixSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.search.caption.MatchInfo;
import com.ss.android.ugc.aweme.search.caption.tag.SearchSuperscriptEnlargeSpan;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0dsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071220dsD {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(Context context, MentionTextView mentionTextView, Aweme aweme) {
        String desc;
        Drawable drawable;
        int i;
        int i2;
        String str;
        if (context != null && mentionTextView != null && aweme != null && (desc = aweme.getDesc()) != null && desc.length() != 0 && aweme.getLinkMatch() != null) {
            LinkMatch linkMatch = aweme.getLinkMatch();
            Intrinsics.checkNotNull(linkMatch);
            List<MatchInfo> matchInfoList = linkMatch.getMatchInfoList();
            if (matchInfoList == null || matchInfoList.isEmpty() || (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0855d8)) == null) {
                return;
            }
            int iSp2px = (int) UIUtils.sp2px(context, 16.0f);
            drawable.setBounds(0, 0, iSp2px, iSp2px);
            new SpannableStringBuilder().append(mentionTextView.getText());
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            String desc2 = aweme.getDesc();
            Intrinsics.checkNotNull(desc2);
            int length = desc2.length();
            ArrayList arrayList = new ArrayList();
            LinkMatch linkMatch2 = aweme.getLinkMatch();
            Intrinsics.checkNotNull(linkMatch2);
            List<MatchInfo> matchInfoList2 = linkMatch2.getMatchInfoList();
            Intrinsics.checkNotNull(matchInfoList2);
            for (MatchInfo matchInfo : matchInfoList2) {
                String str2 = matchInfo.query;
                if (str2 != null && str2.length() != 0 && (i = matchInfo.begin) <= (i2 = matchInfo.end) && i <= length && i2 <= length && (str = matchInfo.query) != null && i2 - i == str.length()) {
                    TextExtraStruct textExtraStruct = new TextExtraStruct();
                    textExtraStruct.setType(65285);
                    textExtraStruct.setCustomSpan(new C1110004Fr(drawable, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                    textExtraStruct.setStart(matchInfo.begin);
                    textExtraStruct.setEnd(matchInfo.end);
                    textExtraStruct.setSchema(matchInfo.link);
                    arrayList.add(textExtraStruct);
                }
            }
            mentionTextView.LJJIFFI(arrayList, null);
        }
    }

    @JvmStatic
    public static final void LIZ(Context context, CharSequence text, List<? extends TextExtraStruct> structs, boolean z, Map<String, String> map, boolean z2) {
        String str;
        SearchCommonMobParam searchCommonMobParamLIZ;
        int i;
        int iIndexOf$default;
        int length;
        int i2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) structs;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (5 == textExtraStruct.getType()) {
                textExtraStruct.setClickable(false);
                if (((ContextThemeWrapper) context).getResources().getConfiguration().orientation != 2) {
                    if (textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() >= textExtraStruct.getStart() && textExtraStruct.getEnd() <= text.length() && Intrinsics.areEqual(text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getSearchText())) {
                        iIndexOf$default = textExtraStruct.getStart();
                        i = 5;
                    } else {
                        String searchText = textExtraStruct.getSearchText();
                        if (searchText == null) {
                            searchText = "";
                        }
                        i = 5;
                        iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, searchText, 0, false, 6, (Object) null);
                    }
                    if (iIndexOf$default >= 0) {
                        String searchText2 = textExtraStruct.getSearchText();
                        if (searchText2 != null) {
                            length = searchText2.length();
                        } else {
                            length = 0;
                        }
                        int i3 = length + iIndexOf$default;
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                TextExtraStruct textExtraStruct2 = (TextExtraStruct) it2.next();
                                if (i == textExtraStruct2.getType() || Math.max(iIndexOf$default, textExtraStruct2.getStart()) >= Math.min(i3, textExtraStruct2.getEnd())) {
                                }
                            } else if (iIndexOf$default < i3 && iIndexOf$default < text.length() && i3 <= text.length()) {
                                if (textExtraStruct.isHideSearchWords()) {
                                    String searchText3 = textExtraStruct.getSearchText();
                                    if (searchText3 != null) {
                                        linkedHashSet.add(searchText3);
                                    }
                                    String str2 = textExtraStruct.searchExtra;
                                    if (str2 != null) {
                                        try {
                                            String strOptString = new JSONObject(str2).optString("vir_impression_extra_info");
                                            if (strOptString != null) {
                                                linkedHashSet2.add(strOptString);
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.cap1.sea206", "prcom1ent4", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                } else {
                                    try {
                                        if (((Boolean) SearchCommentSpanColorDarkModeFixSettings.LIZ.getValue()).booleanValue()) {
                                            if (!z) {
                                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFACE15");
                                            } else {
                                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF04498D");
                                            }
                                        } else {
                                            Resources resources = ((Activity) context).getResources();
                                            if (z) {
                                                i2 = R.color.__res_0x7f0601f4;
                                            } else {
                                                i2 = R.color.__res_0x7f0611ae;
                                            }
                                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2);
                                        }
                                        SearchSuperscriptEnlargeSpan searchSuperscriptEnlargeSpan = new SearchSuperscriptEnlargeSpan(context, z, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                                        textExtraStruct.setStart(iIndexOf$default);
                                        textExtraStruct.setEnd(i3);
                                        textExtraStruct.setClickable(true);
                                        textExtraStruct.setCustomSpan(searchSuperscriptEnlargeSpan);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.cap1.sea206", "prcom1ent4", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            if (z2) {
                if (SearchMaskMobConfig.LIZ()) {
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                        str = searchCommonMobParamLIZ.LIZ;
                    } else {
                        str = null;
                    }
                    if (SearchMaskMobConfig.LIZJ()) {
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("key_comment_entity_outer", linkedHashSet);
                    SearchMaskMobParams.LJIIIZ(str, linkedHashMap, false);
                    return;
                }
                return;
            }
            String str3 = (String) ((LinkedHashMap) map).get("group_id");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("keywords_comment_entity", linkedHashSet);
            linkedHashMap2.put("impression_extra_comment_entity", linkedHashSet2);
            SearchMaskMobParams.LJIIIIZZ(str3, linkedHashMap2, false);
        }
    }
}
