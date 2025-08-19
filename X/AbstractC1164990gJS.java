package X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.RichSugInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0gJS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1164990gJS extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public final InterfaceC1164900gJJ a;
    public SearchSugEntity b;
    public int c;
    public String d;
    public final Context e;
    public final SearchEnterParam f;
    public final DmtTextView g;
    public final DmtTextView h;

    public abstract void i2(SugExtraInfo sugExtraInfo);

    public static boolean j2(DmtTextView dmtTextView, String str) {
        CharSequence charSequenceEllipsize = TextUtils.ellipsize(str, dmtTextView.getPaint(), dmtTextView.getWidth() - (dmtTextView.getTextSize() * 2), TextUtils.TruncateAt.END);
        Intrinsics.checkNotNullExpressionValue(charSequenceEllipsize, "ellipsize(...)");
        return StringsKt__StringsKt.endsWith$default(charSequenceEllipsize, (CharSequence) "…", false, 2, (Object) null);
    }

    public final void h2(TrendingWordsMobEvent baseMobEvent, SearchSugEntity searchSugEntity) {
        String poiLocationRecallLogId;
        SugExtraInfo sugExtraInfoLJ;
        Intrinsics.checkNotNullParameter(baseMobEvent, "baseMobEvent");
        baseMobEvent.LIZLLL("is_life_reach", ProfileManager.VERSION);
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (poiLocationRecallLogId = sugExtraInfoLJ.getPoiLocationRecallLogId()) == null) {
            poiLocationRecallLogId = "";
        }
        baseMobEvent.LIZLLL("location_log_id", poiLocationRecallLogId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1164990gJS(View itemView, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1164900gJJ;
        this.d = "";
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v9a);
        this.g = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v8__res_0x7f0a915d);
        this.h = dmtTextView2;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new AbstractC1070060dqL() { // from class: X.0gJH
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent motionEvent, View view) {
                final AbstractC1164990gJS abstractC1164990gJS;
                SearchSugEntity searchSugEntity;
                String id;
                String specialType;
                String tagText;
                String richSugId;
                String richSugTitle;
                String poiId;
                String richSugRouter;
                String targetTabName;
                String poiId2;
                SugExtraInfo sugExtraInfoLJ;
                SugExtraInfo sugExtraInfoLJ2;
                RichSugInfo richSugInfo;
                InterfaceC1164900gJJ interfaceC1164900gJJ2;
                InterfaceC1164900gJJ interfaceC1164900gJJ3;
                RichSugInfo richSugInfo2;
                if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && ViewCompat.isAttachedToWindow(view) && (searchSugEntity = (abstractC1164990gJS = this.b).b) != null) {
                    int i = abstractC1164990gJS.c;
                    Intrinsics.checkNotNull(searchSugEntity);
                    Word wordLJI = searchSugEntity.LJI();
                    if (wordLJI == null) {
                        id = "";
                    } else {
                        id = wordLJI.getId();
                    }
                    SugExtraInfo sugExtraInfoLJ3 = searchSugEntity.LJ();
                    String richSugTitle2 = null;
                    if (sugExtraInfoLJ3 != null) {
                        specialType = sugExtraInfoLJ3.getSpecialType();
                    } else {
                        specialType = null;
                    }
                    SugExtraInfo sugExtraInfoLJ4 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ4 != null) {
                        tagText = sugExtraInfoLJ4.getTagText();
                    } else {
                        tagText = null;
                    }
                    TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                    SugExtraInfo sugExtraInfoLJ5 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ5 != null) {
                        richSugId = sugExtraInfoLJ5.getRichSugId();
                    } else {
                        richSugId = null;
                    }
                    trendingWordsClickMobEvent.LJJIJIL(richSugId);
                    trendingWordsClickMobEvent.LJLLLLLL(id);
                    trendingWordsClickMobEvent.LLIIL("sug");
                    SugExtraInfo sugExtraInfoLJ6 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ6 != null) {
                        richSugTitle = sugExtraInfoLJ6.getRichSugTitle();
                    } else {
                        richSugTitle = null;
                    }
                    trendingWordsClickMobEvent.LLIIIZ(richSugTitle);
                    trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
                    trendingWordsClickMobEvent.LLF("poi_enrich_sug");
                    trendingWordsClickMobEvent.LLFZ(specialType);
                    trendingWordsClickMobEvent.LLIIIL(tagText);
                    SugExtraInfo sugExtraInfoLJ7 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ7 != null && (richSugInfo2 = sugExtraInfoLJ7.getRichSugInfo()) != null) {
                        poiId = richSugInfo2.getPoiId();
                    } else {
                        poiId = null;
                    }
                    trendingWordsClickMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                    trendingWordsClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
                    HashMap map = new HashMap();
                    map.put("search_position", "poi");
                    trendingWordsClickMobEvent.appendExtraParams(map);
                    TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
                    Intrinsics.checkNotNull(trendingWordsClickMobEvent2);
                    abstractC1164990gJS.h2(trendingWordsClickMobEvent2, abstractC1164990gJS.b);
                    trendingWordsClickMobEvent2.LJLJLJ();
                    trendingWordsClickMobEvent2.LJ("session_id", C1166270gLW.LIZ(), InterfaceC1992507kW.LIZ);
                    trendingWordsClickMobEvent2.post();
                    SugExtraInfo sugExtraInfoLJ8 = searchSugEntity.LJ();
                    if (sugExtraInfoLJ8 != null) {
                        richSugRouter = sugExtraInfoLJ8.getRichSugRouter();
                    } else {
                        richSugRouter = null;
                    }
                    SearchEnterParam searchEnterParam = abstractC1164990gJS.f;
                    if (searchEnterParam != null) {
                        targetTabName = searchEnterParam.getTargetTabName();
                    } else {
                        targetTabName = null;
                    }
                    if (!Intrinsics.areEqual(targetTabName, "general") && Intrinsics.areEqual(richSugRouter, "general")) {
                        richSugRouter = "poi";
                    } else if (richSugRouter == null) {
                        return;
                    }
                    int iHashCode = richSugRouter.hashCode();
                    if (iHashCode != -1335224239) {
                        if (iHashCode != -80148248) {
                            if (iHashCode == 111178 && richSugRouter.equals("poi") && (interfaceC1164900gJJ3 = abstractC1164990gJS.a) != null) {
                                String str = abstractC1164990gJS.d;
                                int i2 = abstractC1164990gJS.c;
                                ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(searchSugEntity, 27);
                                Long realClickTime = this.a;
                                Intrinsics.checkNotNullExpressionValue(realClickTime, "realClickTime");
                                interfaceC1164900gJJ3.Tp(searchSugEntity, str, i2, aLambdaS910S0100000_26, realClickTime.longValue(), null);
                                return;
                            }
                            return;
                        }
                        if (!richSugRouter.equals("general") || (interfaceC1164900gJJ2 = abstractC1164990gJS.a) == null) {
                            return;
                        }
                        String str2 = abstractC1164990gJS.d;
                        int i3 = abstractC1164990gJS.c;
                        ALambdaS910S0100000_26 aLambdaS910S0100000_262 = new ALambdaS910S0100000_26(searchSugEntity, 26);
                        Long realClickTime2 = this.a;
                        Intrinsics.checkNotNullExpressionValue(realClickTime2, "realClickTime");
                        interfaceC1164900gJJ2.Tp(searchSugEntity, str2, i3, aLambdaS910S0100000_262, realClickTime2.longValue(), null);
                        return;
                    }
                    if (!richSugRouter.equals("detail")) {
                        return;
                    }
                    Uri.Builder builderBuildUpon = Uri.parse("aweme://poi/detail?").buildUpon();
                    SearchSugEntity searchSugEntity2 = abstractC1164990gJS.b;
                    if (searchSugEntity2 != null && (sugExtraInfoLJ2 = searchSugEntity2.LJ()) != null && (richSugInfo = sugExtraInfoLJ2.getRichSugInfo()) != null) {
                        poiId2 = richSugInfo.getPoiId();
                    } else {
                        poiId2 = null;
                    }
                    builderBuildUpon.appendQueryParameter("id", poiId2);
                    builderBuildUpon.appendQueryParameter("enter_method", "click_enrich_search_sug");
                    builderBuildUpon.appendQueryParameter("enter_from", "search_sug");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("enter_from", "search_sug");
                    jsonObject.addProperty("search_id", "");
                    SearchSugEntity searchSugEntity3 = abstractC1164990gJS.b;
                    if (searchSugEntity3 != null && (sugExtraInfoLJ = searchSugEntity3.LJ()) != null) {
                        richSugTitle2 = sugExtraInfoLJ.getRichSugTitle();
                    }
                    jsonObject.addProperty("search_keyword", richSugTitle2);
                    jsonObject.addProperty("enter_method", "click_sug");
                    jsonObject.addProperty("list_result_type", "poi");
                    jsonObject.addProperty("token_type", "poi_shelf");
                    builderBuildUpon.appendQueryParameter("search_params", jsonObject.toString());
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(abstractC1164990gJS.e, builderBuildUpon.build().toString());
                    smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0gJI
                        @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                        public final void onSuccess() {
                            InterfaceC1164900gJJ interfaceC1164900gJJ4 = abstractC1164990gJS.a;
                            if (interfaceC1164900gJJ4 != null) {
                                interfaceC1164900gJJ4.B9();
                            }
                        }
                    });
                    smartRouteBuildRoute.open();
                }
            }
        });
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = context;
        if (context instanceof FragmentActivity) {
            this.f = C1168140gOX.LJIJJLI((FragmentActivity) context);
        }
        if (dmtTextView != null) {
            dmtTextView.setTextSize(2, 17.0f);
        }
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(2, 14.0f);
        }
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(final int i, final SearchSugEntity searchSugEntity, String str, String str2) {
        String richSugTitle;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String richSugSubTitle;
        if (searchSugEntity != null && searchSugEntity.LJ() != null) {
            this.b = searchSugEntity;
            this.c = i;
            if (str == null) {
                str = "";
            }
            this.d = str;
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            if (sugExtraInfoLJ != null) {
                sugExtraInfoLJ.getRichSugId();
            }
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            final String strReplace$default = null;
            if (sugExtraInfoLJ2 != null) {
                richSugTitle = sugExtraInfoLJ2.getRichSugTitle();
            } else {
                richSugTitle = null;
            }
            List<Position> listLIZLLL = searchSugEntity.LIZLLL();
            if (!C0Z8X.LIZ(this.itemView.getContext())) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.__res_0x7f061af1);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.__res_0x7f061af0);
            }
            SpannableString spannableStringLJ = C1345890l1E.LJ(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, richSugTitle, listLIZLLL);
            DmtTextView dmtTextView = this.g;
            if (dmtTextView != null) {
                dmtTextView.setText(spannableStringLJ);
            }
            final SugExtraInfo sugExtraInfoLJ3 = searchSugEntity.LJ();
            if (this.h != null) {
                if (sugExtraInfoLJ3 != null && (richSugSubTitle = sugExtraInfoLJ3.getRichSugSubTitle()) != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(richSugSubTitle, " ", "  ", false, 4, (Object) null);
                }
                C0YN2.LJIIIIZZ(this.g, new Runnable() { // from class: X.0gJT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strRelease;
                        DmtTextView dmtTextView2 = this.a.h;
                        Intrinsics.checkNotNull(dmtTextView2);
                        String str3 = strReplace$default;
                        Intrinsics.checkNotNull(str3);
                        if (AbstractC1164990gJS.j2(dmtTextView2, str3)) {
                            DmtTextView dmtTextView3 = this.a.h;
                            if (dmtTextView3 != null) {
                                Intrinsics.checkNotNull(dmtTextView3);
                                RichSugInfo richSugInfo = sugExtraInfoLJ3.getRichSugInfo();
                                Intrinsics.checkNotNull(richSugInfo);
                                RichSugInfo richSugInfo2 = sugExtraInfoLJ3.getRichSugInfo();
                                Intrinsics.checkNotNull(richSugInfo2);
                                RichSugInfo richSugInfo3 = sugExtraInfoLJ3.getRichSugInfo();
                                Intrinsics.checkNotNull(richSugInfo3);
                                RichSugInfo richSugInfo4 = sugExtraInfoLJ3.getRichSugInfo();
                                Intrinsics.checkNotNull(richSugInfo4);
                                String[] strArr = {richSugInfo.getInfoDistance(), richSugInfo2.getInfoType(), richSugInfo3.getInfoLocation(), richSugInfo4.getInfoCost()};
                                String str4 = "";
                                String str5 = "";
                                int i2 = 0;
                                int i3 = 0;
                                String str6 = "";
                                do {
                                    String text = strArr[i2];
                                    int i4 = i3 + 1;
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(text, " ", "  ", false, 4, (Object) null);
                                    if (i3 != 0) {
                                        if (i3 != 1) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(str5);
                                            sb.append("  ");
                                            sb.append(strReplace$default2);
                                            strReplace$default2 = StringBuilderCache.release(sb);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strReplace$default2);
                                            sb2.append("  ");
                                            sb2.append(str6);
                                            strRelease = StringBuilderCache.release(sb2);
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(strReplace$default2);
                                            sb3.append("  ");
                                            sb3.append(str6);
                                            strRelease = StringBuilderCache.release(sb3);
                                        }
                                        str5 = strReplace$default2;
                                        strReplace$default2 = strRelease;
                                    } else {
                                        str6 = strReplace$default2;
                                    }
                                    if (!AbstractC1164990gJS.j2(dmtTextView3, strReplace$default2)) {
                                        str4 = strReplace$default2;
                                    }
                                    i2++;
                                    i3 = i4;
                                } while (i2 < 4);
                                dmtTextView3.setText(str4);
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextView4 = this.a.h;
                        if (dmtTextView4 == null) {
                            return;
                        }
                        dmtTextView4.setText(strReplace$default);
                    }
                });
            }
            i2(searchSugEntity.LJ());
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0gJG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String id;
                    String specialType;
                    String tagText;
                    String richSugId;
                    String richSugTitle2;
                    RichSugInfo richSugInfo;
                    AbstractC1164990gJS abstractC1164990gJS = this.a;
                    int i2 = i;
                    SearchSugEntity searchSugEntity2 = searchSugEntity;
                    abstractC1164990gJS.getClass();
                    if (searchSugEntity2 != null && !searchSugEntity2.LJIIIIZZ()) {
                        searchSugEntity2.LJIIL(true);
                        Word wordLJI = searchSugEntity2.LJI();
                        if (wordLJI != null) {
                            id = wordLJI.getId();
                        } else {
                            id = "";
                        }
                        SugExtraInfo sugExtraInfoLJ4 = searchSugEntity2.LJ();
                        String poiId = null;
                        if (sugExtraInfoLJ4 != null) {
                            specialType = sugExtraInfoLJ4.getSpecialType();
                        } else {
                            specialType = null;
                        }
                        SugExtraInfo sugExtraInfoLJ5 = searchSugEntity2.LJ();
                        if (sugExtraInfoLJ5 != null) {
                            tagText = sugExtraInfoLJ5.getTagText();
                        } else {
                            tagText = null;
                        }
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        SugExtraInfo sugExtraInfoLJ6 = searchSugEntity2.LJ();
                        if (sugExtraInfoLJ6 != null) {
                            richSugId = sugExtraInfoLJ6.getRichSugId();
                        } else {
                            richSugId = null;
                        }
                        trendingWordsShowMobEvent.LJJIJIL(richSugId);
                        trendingWordsShowMobEvent.LJLLLLLL(id);
                        SugExtraInfo sugExtraInfoLJ7 = searchSugEntity2.LJ();
                        if (sugExtraInfoLJ7 != null) {
                            richSugTitle2 = sugExtraInfoLJ7.getRichSugTitle();
                        } else {
                            richSugTitle2 = null;
                        }
                        trendingWordsShowMobEvent.LLIIIZ(richSugTitle2);
                        trendingWordsShowMobEvent.LLIIL("sug");
                        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i2));
                        trendingWordsShowMobEvent.LLFZ(specialType);
                        trendingWordsShowMobEvent.LLIIIL(tagText);
                        SugExtraInfo sugExtraInfoLJ8 = searchSugEntity2.LJ();
                        if (sugExtraInfoLJ8 != null && (richSugInfo = sugExtraInfoLJ8.getRichSugInfo()) != null) {
                            poiId = richSugInfo.getPoiId();
                        }
                        trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                        trendingWordsShowMobEvent.LLF("poi_enrich_sug");
                        trendingWordsShowMobEvent.appendExtraParams(searchSugEntity2.LIZIZ());
                        HashMap map = new HashMap();
                        map.put("search_position", "poi");
                        trendingWordsShowMobEvent.appendExtraParams(map);
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
                        Intrinsics.checkNotNull(trendingWordsShowMobEvent2);
                        abstractC1164990gJS.h2(trendingWordsShowMobEvent2, abstractC1164990gJS.b);
                        trendingWordsShowMobEvent2.LJLJLJ();
                        trendingWordsShowMobEvent2.LJ("session_id", C1166270gLW.LIZ(), InterfaceC1992507kW.LIZ);
                        trendingWordsShowMobEvent2.post();
                    }
                }
            });
        }
    }
}
