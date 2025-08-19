package X;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.SearchRichSugRecordHistorySetting;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165920gKx extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int l = 0;
    public final String a;
    public final InterfaceC1164900gJJ b;
    public SearchSugEntity c;
    public int d;
    public String e;
    public final Context f;
    public final SearchEnterParam g;
    public final SuggestViewModel h;
    public final boolean i;
    public final TextView j;
    public final SmartAvatarBorderView k;

    public final boolean i2() {
        if (C1165940gKz.LIZIZ && this.i) {
            return true;
        }
        return false;
    }

    public final int j2() {
        if (C0Z8X.LIZ(this.itemView.getContext())) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.__res_0x7f061af0);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.__res_0x7f061af1);
    }

    public static String k2(SearchSugEntity searchSugEntity) {
        Integer numValueOf;
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null && (numValueOf = Integer.valueOf(sugExtraInfoLJ.getMatchType())) != null) {
            if (numValueOf.intValue() == 0) {
                return "nick_name";
            }
            if (numValueOf.intValue() == 1) {
                return "aweme_name";
            }
            if (numValueOf.intValue() == 2) {
                return "remark_name";
            }
            return "";
        }
        return "";
    }

    public final CharSequence h2(String str) {
        if (str != null && i2() && C1165940gKz.LIZ.LIZJ() == 1) {
            SpannableString spannableString = new SpannableString(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 18);
            return spannableString;
        }
        return str;
    }

    public final void m2(SearchSugEntity searchSugEntity) {
        Integer value;
        String id;
        String relationType;
        Integer numValueOf;
        SugExtraInfo sugExtraInfoLJ;
        String richSugRemarkName;
        SugExtraInfo sugExtraInfoLJ2;
        SugExtraInfo sugExtraInfoLJ3;
        NextLiveData<Integer> nextLiveDataBl1;
        SugExtraInfo sugExtraInfoLJ4;
        String richSugUid;
        SugExtraInfo sugExtraInfoLJ5;
        String richSugSecUid;
        String strEncode;
        String richSugUid2;
        String richSugSecUid2;
        String richSugUid3;
        String relationType2;
        if (searchSugEntity != null && searchSugEntity.LJ() != null) {
            String strLIZ = "";
            String searchStyle = null;
            if (searchSugEntity.LJ() != null && (sugExtraInfoLJ4 = searchSugEntity.LJ()) != null && (richSugUid = sugExtraInfoLJ4.getRichSugUid()) != null && richSugUid.length() != 0 && (sugExtraInfoLJ5 = searchSugEntity.LJ()) != null && (richSugSecUid = sugExtraInfoLJ5.getRichSugSecUid()) != null && richSugSecUid.length() != 0) {
                try {
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("enter_method", "user_enrich_sug");
                    pairArr[1] = TuplesKt.to("enter_from", "search_sug");
                    pairArr[2] = TuplesKt.to("request_id", this.e);
                    SugExtraInfo sugExtraInfoLJ6 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ6 == null || (richSugUid3 = sugExtraInfoLJ6.getRichSugUid()) == null) {
                        richSugUid3 = "";
                    }
                    pairArr[3] = TuplesKt.to("to_user_id", richSugUid3);
                    SugExtraInfo sugExtraInfoLJ7 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ7 == null || (relationType2 = sugExtraInfoLJ7.getRelationType()) == null) {
                        relationType2 = "";
                    }
                    pairArr[4] = TuplesKt.to("user_tag", relationType2);
                    strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(pairArr))), "UTF-8");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.sea353", "tuspro", "java/lang/Exception", ProfileManager.VERSION);
                    strEncode = null;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), "aweme://user/profile/");
                SugExtraInfo sugExtraInfoLJ8 = searchSugEntity.LJ();
                if (sugExtraInfoLJ8 != null) {
                    richSugUid2 = sugExtraInfoLJ8.getRichSugUid();
                } else {
                    richSugUid2 = null;
                }
                smartRouteBuildRoute.withParam("uid", richSugUid2);
                SugExtraInfo sugExtraInfoLJ9 = searchSugEntity.LJ();
                if (sugExtraInfoLJ9 != null) {
                    richSugSecUid2 = sugExtraInfoLJ9.getRichSugSecUid();
                } else {
                    richSugSecUid2 = null;
                }
                smartRouteBuildRoute.withParam("sec_user_id", richSugSecUid2);
                smartRouteBuildRoute.withParam("enter_from", "search_sug");
                smartRouteBuildRoute.withParam("mob_report", strEncode);
                smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0gKw
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        C1181120gjT.LIZ("SearchRichSugToProfile", "rich sug to profile success");
                        InterfaceC1164900gJJ interfaceC1164900gJJ = this.LIZ.b;
                        if (interfaceC1164900gJJ != null) {
                            interfaceC1164900gJJ.B9();
                        }
                    }
                });
                smartRouteBuildRoute.open();
            }
            SuggestViewModel suggestViewModel = this.h;
            if (suggestViewModel != null && (nextLiveDataBl1 = suggestViewModel.bl1()) != null) {
                value = nextLiveDataBl1.getValue();
            } else {
                value = null;
            }
            String str = C1176270gbe.LJIJ;
            TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
            Word wordLJI = searchSugEntity.LJI();
            if (wordLJI != null) {
                id = wordLJI.getId();
            } else {
                id = null;
            }
            trendingWordsClickMobEvent.LJJIJIL(id);
            trendingWordsClickMobEvent.LLIIL("sug");
            trendingWordsClickMobEvent.LLIIIZ(searchSugEntity.LIZ());
            trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(this.d));
            trendingWordsClickMobEvent.LLF("user_enrich_sug");
            trendingWordsClickMobEvent.LJJI("query_type", k2(searchSugEntity));
            Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
            SugExtraInfo sugExtraInfoLJ10 = searchSugEntity.LJ();
            if (sugExtraInfoLJ10 != null) {
                relationType = sugExtraInfoLJ10.getRelationType();
            } else {
                relationType = null;
            }
            trendingWordsClickMobEvent.LLIIIL(relationType);
            trendingWordsClickMobEvent.LLD(value);
            trendingWordsClickMobEvent.LJLLL(str);
            trendingWordsClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
            TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
            trendingWordsClickMobEvent2.LJLJLJ();
            trendingWordsClickMobEvent2.LJ("session_id", C1166270gLW.LIZ(), InterfaceC1992507kW.LIZ);
            trendingWordsClickMobEvent2.post();
            if (((Boolean) SearchRichSugRecordHistorySetting.LIZ.getValue()).booleanValue()) {
                strLIZ = searchSugEntity.LIZ();
            } else {
                SugExtraInfo sugExtraInfoLJ11 = searchSugEntity.LJ();
                if (sugExtraInfoLJ11 != null && (numValueOf = Integer.valueOf(sugExtraInfoLJ11.getMatchType())) != null && (numValueOf.intValue() != 0 ? !(numValueOf.intValue() != 1 ? numValueOf.intValue() != 2 || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (richSugRemarkName = sugExtraInfoLJ.getRichSugRemarkName()) == null : (sugExtraInfoLJ2 = searchSugEntity.LJ()) == null || (richSugRemarkName = sugExtraInfoLJ2.getRichSugNickname()) == null) : !((sugExtraInfoLJ3 = searchSugEntity.LJ()) == null || (richSugRemarkName = sugExtraInfoLJ3.getRichSugNickname()) == null))) {
                    strLIZ = richSugRemarkName;
                }
            }
            SearchHistory searchHistory = new SearchHistory(strLIZ, 0);
            searchHistory.LJIJJLI("search_sug");
            String str2 = this.a;
            SearchEnterParam searchEnterParam = this.g;
            if (searchEnterParam != null) {
                searchStyle = searchEnterParam.getSearchStyle();
            }
            SearchHistoryManager.LJII(str2, searchStyle, this.g).LJI(searchHistory);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2(com.ss.android.ugc.aweme.discover.model.SearchSugEntity r12) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.settings.SearchSugRemarkNameSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 1
            r7 = 0
            r10 = 0
            if (r0 == 0) goto Lf5
            java.lang.String r0 = r12.LIZ()
            if (r0 == 0) goto Le9
            int r0 = r0.length()
            if (r0 == 0) goto Le9
            java.lang.String r3 = r12.LIZ()
        L21:
            android.view.View r1 = r11.itemView
            r0 = 2131400270(0x7f0a964e, float:1.842139E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.util.List r1 = r12.LIZLLL()
            int r0 = r11.j2()
            android.text.Spannable r0 = r11.l2(r7, r0, r3, r1)
            r2.setText(r0)
            android.widget.TextView r3 = r11.j
            com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r12.LJ()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getRichSugCertName()
            if (r0 == 0) goto L7d
            int r0 = r0.length()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r12.LJ()
            if (r0 == 0) goto L7b
            java.lang.String r0 = r0.getRichSugCertName()
        L59:
            r3.setText(r0)
            android.widget.TextView r2 = r11.j
            android.view.View r0 = r11.itemView
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L6d
            r0 = 2131851220(0x7f1177d4, float:1.9336024E38)
            java.lang.String r10 = r1.getString(r0)
        L6d:
            android.widget.TextView r0 = r11.j
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            X.C1199890hDk.LIZJ(r2, r10, r0)
            return
        L7b:
            r0 = r10
            goto L59
        L7d:
            boolean r0 = r11.i2()
            r5 = 2131823299(0x7f110ac3, float:1.9279394E38)
            if (r0 == 0) goto Lc9
            android.view.View r0 = r11.itemView
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r5 = r0.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r6 = "%1"
            r9 = 6
            r8 = r7
            int r2 = kotlin.text.StringsKt.indexOf$default(r5, r6, r7, r8, r9, r10)
            r0 = -1
            if (r2 != r0) goto La3
            r2 = 0
        La3:
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r12.LJ()
            if (r0 == 0) goto Lc7
            java.lang.String r0 = r0.getRichSugShortId()
        Laf:
            r1[r7] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r1 = java.lang.String.format(r5, r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r11.j2()
            android.text.Spannable r0 = r11.l2(r2, r0, r1, r10)
            goto L59
        Lc7:
            r0 = r10
            goto Laf
        Lc9:
            android.view.View r0 = r11.itemView
            android.content.Context r1 = r0.getContext()
            com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r12.LJ()
            if (r0 == 0) goto Le7
            java.lang.String r2 = r0.getRichSugShortId()
        Ld9:
            android.content.res.Resources r1 = r1.getResources()
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r7] = r2
            java.lang.String r0 = r1.getString(r5, r0)
            goto L59
        Le7:
            r2 = r10
            goto Ld9
        Le9:
            com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r12.LJ()
            if (r0 == 0) goto L101
            java.lang.String r3 = r0.getRichSugNickname()
            goto L21
        Lf5:
            com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r12.LJ()
            if (r0 == 0) goto L101
            java.lang.String r3 = r0.getRichSugNickname()
            goto L21
        L101:
            r3 = r10
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1165920gKx.o2(com.ss.android.ugc.aweme.discover.model.SearchSugEntity):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1165920gKx(View itemView, String str, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = str;
        this.b = interfaceC1164900gJJ;
        this.e = "";
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1q6_res_0x7f0ab473);
        this.j = textView;
        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.k = smartAvatarBorderView;
        smartAvatarBorderView.setBorderWidthPx(UnitUtils.dp2px(0.5d));
        smartAvatarBorderView.setBorderColor(R.color.__res_0x7f0600f2);
        smartAvatarBorderView.setRoundingParamsPadding(0.0f);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = context;
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            this.g = C1168140gOX.LJIJJLI(fragmentActivity);
            this.h = (SuggestViewModel) ViewModelProviders.of(fragmentActivity).get(SuggestViewModel.class);
        }
        boolean zLJIIJ = C1168140gOX.LJIIJ(context);
        this.i = zLJIIJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zij);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w0m);
        appCompatTextView.setTextSize(16.0f);
        if (i2() && C1165940gKz.LIZ.LIZJ() == 2) {
            appCompatTextView.setTypeface(appCompatTextView.getTypeface(), 1);
        }
        textView.setTextSize(14.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = (int) C938603ev.LIZ(70);
        if (zLJIIJ) {
            UIUtils.updateLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar), UnitUtils.dp2px(40.0d), UnitUtils.dp2px(40.0d));
            UIUtils.updateLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zij), -3, UnitUtils.dp2px(64.0d));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w0m)).setTextSize(2, 17.0f);
        }
        if (C1163720gHP.LIZIZ(context)) {
            int i = C2218508fs.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w0m);
                    if (textView2 != null) {
                        AnonymousClass0852.LIZIZ(textView2, 17, FeedFontMode.SCALE_130.getValue());
                    }
                    AnonymousClass0852.LIZIZ(textView, 14, FeedFontMode.SCALE_115.getValue());
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kf7);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        LayoutParamsExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (int) C938603ev.LIZ(5));
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w0m);
            if (textView3 != null) {
                AnonymousClass0852.LIZIZ(textView3, 17, FeedFontMode.SCALE_115.getValue());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kf7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            LayoutParamsExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (int) C938603ev.LIZ(4));
        }
    }

    public final Spannable l2(int i, int i2, String str, List list) {
        Spannable spannableLJ;
        if (i2() && C1165940gKz.LIZ.LIZJ() == 1) {
            spannableLJ = C296170BcS.LIZJ(i, i2, str, list);
        } else {
            spannableLJ = C1345890l1E.LJ(i, i2, str, list);
        }
        if (i2() && C1165940gKz.LIZ.LIZJ() == 2) {
            int iMax = Math.max(i, 0);
            if (spannableLJ != null && spannableLJ.length() != 0 && iMax < spannableLJ.length()) {
                spannableLJ.setSpan(new StyleSpan(1), iMax, spannableLJ.length(), 18);
            }
        }
        Intrinsics.checkNotNull(spannableLJ);
        return spannableLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0179  */
    @Override // X.InterfaceC1165160gJj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFZ(final int r19, final com.ss.android.ugc.aweme.discover.model.SearchSugEntity r20, java.lang.String r21, java.lang.String r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1165920gKx.LLFZ(int, com.ss.android.ugc.aweme.discover.model.SearchSugEntity, java.lang.String, java.lang.String):void");
    }
}
