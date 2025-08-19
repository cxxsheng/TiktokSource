package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce.AwemeEnterpriseInfo;
import com.ss.android.ugc.aweme.commerce.AwemeEnterpriseTagInfo;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.PostTabWeakRefreshExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.profile.interfaces.WeakItemDataType;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakItem;
import com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakPostManager;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1DXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261691DXo {
    public static final C2261691DXo LIZ = new C2261691DXo();
    public static final Rect LIZIZ = new Rect();

    public static String LJIIJ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 10 ? i != 16 ? "" : "collect" : "private" : "like" : "dynamic" : "post";
    }

    public static String LIZLLL(Aweme aweme) {
        AwemeEnterpriseInfo enterpriseInfo;
        List<AwemeEnterpriseTagInfo> tagInfos;
        AwemeEnterpriseTagInfo awemeEnterpriseTagInfo;
        if (aweme != null && (enterpriseInfo = aweme.getEnterpriseInfo()) != null && (tagInfos = enterpriseInfo.getTagInfos()) != null && (awemeEnterpriseTagInfo = tagInfos.get(0)) != null) {
            return awemeEnterpriseTagInfo.getText();
        }
        return null;
    }

    public static boolean LJIILIIL(View view) {
        if (view == null) {
            return false;
        }
        View view2 = view;
        while (true) {
            Object parent = view2.getParent();
            if (parent == null) {
                return false;
            }
            if (!(parent instanceof View)) {
                Rect rect = LIZIZ;
                rect.setEmpty();
                return view.getGlobalVisibleRect(rect);
            }
            view2 = (View) parent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(RecyclerView recyclerView) {
        RecyclerView.ViewHolder childViewHolder;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != 0 && childViewHolder.getItemViewType() == 0) {
                    ((InterfaceC1332560kfj) childViewHolder).w0();
                }
            }
        }
    }

    public static boolean LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Point point = new Point();
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        Rect rect = new Rect(0, 0, point.x, point.y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, new int[2]);
        return view.getLocalVisibleRect(rect);
    }

    public static String LJII(Aweme aweme) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C21629519e6.LJJLIIIJLJLI(aweme)) {
            String aid = aweme.getAid();
            if (aid != null) {
                boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) aid, (CharSequence) "story_", false, 2, (Object) null));
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    return null;
                }
                return StringsKt__StringsJVMKt.replace$default(aid2, "story_", "", false, 4, (Object) null);
            }
        }
        return aweme.getAid();
    }

    public static void LJIILL(RecyclerView recyclerView) {
        ProfileAwemeHolder profileAwemeHolder;
        if (recyclerView == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            Context context = recyclerView.getContext();
            Aweme aweme = null;
            if ((viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) && (profileAwemeHolder = (ProfileAwemeHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                aweme = profileAwemeHolder.e;
            }
            LJIILJJIL(context, aweme);
        }
    }

    @JvmStatic
    public static final LinkedHashMap<String, Integer> LJ(List<? extends Aweme> list) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        if (list != null && !list.isEmpty()) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (i < PostTabWeakRefreshExperiment.LIZLLL) {
                    LIZ.getClass();
                    String strLJII = LJII(aweme);
                    if (strLJII != null && strLJII.length() > 0) {
                        linkedHashMap.put(strLJII, Integer.valueOf(i));
                    }
                }
                i = i2;
            }
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final JsonObject LJFF(List<? extends Aweme> list) {
        CFGroupStruct cFGroupStruct;
        List<CFIdStruct> list2;
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i = 0;
        if (list != null && !list.isEmpty()) {
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (C21629519e6.LJIILLIIL(aweme) && (storyGroup = aweme.getStoryGroup()) != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
                    Iterator<T> it = storyIdList.iterator();
                    while (it.hasNext()) {
                        String storyId = ((StoryIdStruct) it.next()).getStoryId();
                        if (storyId != null) {
                            linkedHashSet.add(storyId);
                        }
                    }
                }
                if (C21629519e6.LJIJI(aweme) && (cFGroupStruct = aweme.cfGroup) != null && (list2 = cFGroupStruct.cfIdList) != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        String str = ((CFIdStruct) it2.next()).id;
                        if (str != null) {
                            linkedHashSet2.add(str);
                        }
                    }
                }
                i = i2;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("story_item_list_id", FormatExtensionKtKt.toJSONString(linkedHashSet));
            jsonObject.addProperty("moment_item_list_id", FormatExtensionKtKt.toJSONString(linkedHashSet2));
            return jsonObject;
        }
        return new JsonObject();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final LinkedHashMap<WeakItem, Integer> LJIIJJI(List<? extends Aweme> list) {
        CFGroupStruct cFGroupStruct;
        List<CFIdStruct> list2;
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        LinkedHashMap<WeakItem, Integer> linkedHashMap = new LinkedHashMap<>();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i = 0;
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (i2 < PostTabWeakRefreshExperiment.LIZLLL) {
                    LIZ.getClass();
                    String strLJII = LJII(aweme);
                    if (strLJII != null && strLJII.length() > 0) {
                        linkedHashMap2.put(new WeakItem(strLJII, C399840FfH.LIZ(aweme) | WeakItemDataType.RECORD.getValue() | WeakItemDataType.NOTICE.getValue(), WeakItem.PostType.NORMAL.getValue()), Integer.valueOf(i2));
                    }
                }
                i2 = i3;
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int i4 = 0;
            for (Object obj2 : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme2 = (Aweme) obj2;
                if (C21629519e6.LJIILLIIL(aweme2) && (storyGroup = aweme2.getStoryGroup()) != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
                    Iterator<T> it = storyIdList.iterator();
                    while (it.hasNext()) {
                        String storyId = ((StoryIdStruct) it.next()).getStoryId();
                        if (storyId != null) {
                            int iLIZ = C399840FfH.LIZ(aweme2);
                            LIZ.getClass();
                            arrayList.add(new WeakItem(storyId, iLIZ | WeakItemDataType.RECORD.getValue() | WeakItemDataType.NOTICE.getValue(), WeakItem.PostType.STORY.getValue()));
                        }
                    }
                }
                i4 = i5;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            linkedHashMap.put(it2.next(), -1);
        }
        ArrayList arrayList2 = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (Object obj3 : list) {
                int i6 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme3 = (Aweme) obj3;
                if (C21629519e6.LJIJI(aweme3) && (cFGroupStruct = aweme3.cfGroup) != null && (list2 = cFGroupStruct.cfIdList) != null) {
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        String str = ((CFIdStruct) it3.next()).id;
                        if (str != null) {
                            int iLIZ2 = C399840FfH.LIZ(aweme3);
                            LIZ.getClass();
                            arrayList2.add(new WeakItem(str, iLIZ2 | WeakItemDataType.RECORD.getValue() | WeakItemDataType.NOTICE.getValue(), WeakItem.PostType.MOMENT.getValue()));
                        }
                    }
                }
                i = i6;
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            linkedHashMap.put(it4.next(), -1);
        }
        return linkedHashMap;
    }

    public static void LJIILJJIL(Context context, Aweme aweme) {
        if (aweme != null && C1DY8.LIZ().LIZJ && aweme.getStarRecommendTag() != null) {
            FeedRawAdLogServiceImpl.LJLLI().LJJL(context, aweme.getAdOrderId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.ies.dmt.ui.widget.DmtTextView] */
    public static DmtTextView LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LIZ.getClass();
            callResult.value = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120a45));
        }
        DmtTextView dmtTextView = (DmtTextView) callScope.getCallResult().value;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.ies.dmt.ui.widget.DmtTextView] */
    public static DmtTextView LIZIZ(Context context, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LIZ.getClass();
            callResult.value = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120a45));
        }
        DmtTextView dmtTextView = (DmtTextView) callScope.getCallResult().value;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(charSequence);
        return dmtTextView;
    }

    public static Integer LJIIIIZZ(String aid, List list) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (C0LPM.LIZJ(aweme)) {
                zAreEqual = C0LPM.LIZ(aweme).contains(aid);
            } else {
                zAreEqual = Intrinsics.areEqual(aweme.getAid(), aid);
            }
            if (zAreEqual) {
                if (i >= 0 && i < list.size()) {
                    return Integer.valueOf(i);
                }
                return null;
            }
            i++;
        }
        return null;
    }

    public static String LJIIIZ(Context context, Aweme aweme) {
        AwemeStarAtlas starAtlasInfo;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C10HR.LIZ(aweme) || (starAtlasInfo = aweme.getStarAtlasInfo()) == null) {
            return null;
        }
        int reviewStatus = starAtlasInfo.getReviewStatus();
        if (reviewStatus != 1) {
            if (reviewStatus != 2) {
                if (reviewStatus != 3) {
                    if (reviewStatus != 4) {
                        if (reviewStatus != 6) {
                            if (reviewStatus != 7) {
                                return "";
                            }
                            String string = context.getString(R.string.__res_0x7f1185ad);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }
                        String string2 = context.getString(R.string.__res_0x7f1185a9);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        return string2;
                    }
                    String string3 = context.getString(R.string.__res_0x7f1185ab);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    return string3;
                }
                String string4 = context.getString(R.string.__res_0x7f1185bd);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            }
            String string5 = context.getString(R.string.__res_0x7f1185bf);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        String string6 = context.getString(R.string.__res_0x7f1185b4);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    public static boolean LJIILLIIL(RecyclerView listView, int i) {
        int screenHeight;
        Intrinsics.checkNotNullParameter(listView, "listView");
        RecyclerView.LayoutManager layoutManager = listView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        View viewFindViewByPosition = layoutManager.findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            return true;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, iArr);
        Context context = listView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (activity != null) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            screenHeight = displayMetrics.heightPixels;
        } else {
            screenHeight = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        }
        int i2 = screenHeight - iArr[1];
        if (viewFindViewByPosition.getHeight() <= 0 || (i2 * 1.0f) / viewFindViewByPosition.getHeight() <= 0.4f) {
            return true;
        }
        return false;
    }

    public static void LJIIZILJ(AbstractC1328450kZ6 adapter, List list, int i) {
        String aid;
        long playCount;
        long diggCount;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C407650Frs c407650Frs = (C407650Frs) it.next();
                Aweme aweme = c407650Frs.LIZ;
                if (ProfileWeakPostManager.LIZ.LIZ(c407650Frs.LIZIZ, WeakItemDataType.ALL)) {
                    List<T> list2 = adapter.mItems;
                    if (list2 != 0 && (aid = aweme.getAid()) != null) {
                        LIZ.getClass();
                        Integer numLJIIIIZZ = LJIIIIZZ(aid, list2);
                        if (numLJIIIIZZ != null) {
                            int iIntValue = numLJIIIIZZ.intValue();
                            list2.set(iIntValue, aweme);
                            adapter.notifyItemChanged(iIntValue + i);
                        }
                    }
                } else {
                    List<Aweme> data = adapter.getData();
                    if (data != null) {
                        int i2 = 0;
                        for (Object obj : data) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Aweme aweme2 = (Aweme) obj;
                            if (Intrinsics.areEqual(aweme2.getAid(), aweme.getAid())) {
                                ProfileWeakPostManager profileWeakPostManager = ProfileWeakPostManager.LIZ;
                                if (profileWeakPostManager.LIZ(c407650Frs.LIZIZ, WeakItemDataType.RECORD)) {
                                    aweme2.setDesc(aweme.getDesc());
                                    AwemeStatistics statistics = aweme2.getStatistics();
                                    if (statistics != null) {
                                        AwemeStatistics statistics2 = aweme.getStatistics();
                                        if (statistics2 != null) {
                                            playCount = statistics2.getPlayCount();
                                        } else {
                                            playCount = statistics.getPlayCount();
                                        }
                                        statistics.setPlayCount(playCount);
                                        AwemeStatistics statistics3 = aweme.getStatistics();
                                        if (statistics3 != null) {
                                            diggCount = statistics3.getDiggCount();
                                        } else {
                                            diggCount = statistics.getDiggCount();
                                        }
                                        statistics.setDiggCount(diggCount);
                                    }
                                }
                                if (profileWeakPostManager.LIZ(c407650Frs.LIZIZ, WeakItemDataType.POST_REACH)) {
                                    Intrinsics.checkNotNull(aweme2);
                                    ProfileAwemeExtKt.LIZ(aweme2, aweme);
                                    aweme2.postReachModule = aweme.postReachModule;
                                    aweme2.creatorDiagnose = aweme.creatorDiagnose;
                                }
                            }
                            adapter.notifyItemChanged(i2 + i);
                            i2 = i3;
                        }
                    }
                }
            }
        }
    }

    public static boolean LJIJ(Aweme aweme, View view, TextView textView, Context context) {
        AwemeStarAtlas starAtlasInfo;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        ViewUtils.LJIILIIL(view, 8);
        String strLJIIIZ = LJIIIZ(context, aweme);
        if (TextUtils.isEmpty(strLJIIIZ) || (starAtlasInfo = aweme.getStarAtlasInfo()) == null) {
            return false;
        }
        int reviewStatus = starAtlasInfo.getReviewStatus();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("tag_label", AdDataUtilsServiceImpl.LJJ().LIZLLL(reviewStatus));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("starmap_cover_review_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ProfileTabUtils", "com.ss.android.ugc.aweme.profile.tab.ProfileTabUtils", "setStarStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/view/View;Landroid/widget/TextView;Landroid/content/Context;)Z", "0");
        if (view != null) {
            view.setVisibility(0);
        }
        if (textView != null) {
            textView.setText(strLJIIIZ);
            return true;
        }
        return true;
    }

    public static void LJIIL(Fragment fragment, int i, String str, String str2, boolean z, Bundle arguments) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        arguments.putInt("type", i);
        arguments.putString("uid", str);
        arguments.putString("sec_user_id", str2);
        arguments.putBoolean("is_my_profile", z);
        arguments.putBoolean("should_refresh_on_init_data", false);
        fragment.setArguments(arguments);
    }
}
