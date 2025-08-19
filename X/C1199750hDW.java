package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.mob.SearchMobEvent;
import com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0hDW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199750hDW {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1128.b00907.", "a1128.b87438."});
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b7365.", "a1128.b0438."});
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b0715.", "a1.b513901.", "a1128.b83869.", "a1128.b3295.", "a1128.b7947.", "a1128.b45237."});

    public static String LIZIZ(Fragment fragment) {
        String pageBtm;
        if (fragment == null) {
            return "a1128.b00907.c0.d0";
        }
        BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(PageFinder.via(fragment));
        if (btmPageInfo == null || (pageBtm = btmPageInfo.getPageBtm()) == null) {
            pageBtm = "";
        }
        if (StringsKt__StringsKt.isBlank(pageBtm)) {
            return LIZIZ(fragment.getParentFragment());
        }
        return pageBtm;
    }

    public static List LIZ(BcmRawChain bcmRawChain) {
        ArrayList arrayList = new ArrayList();
        List<BcmRawChain.Item> list = bcmRawChain.getList();
        if (list != null) {
            int i = -1;
            for (BcmRawChain.Item item : list) {
                i++;
                for (String str : LIZ) {
                    String btm = item.getBtm();
                    if (btm != null && StringsKt__StringsJVMKt.startsWith$default(btm, str, false, 2, null)) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
            }
        }
        return arrayList;
    }

    public static String LIZJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            try {
                if (activity instanceof CommoditySearchActivity) {
                    PhotoEnterModel photoEnterModel = C0YNI.LIZIZ(activity).a;
                    if (photoEnterModel != null) {
                        return photoEnterModel.getSourceBtmToken();
                    }
                    return null;
                }
                PhotoEnterModel photoEnterModel2 = ((C1189180gwT) ViewModelProviders.of(fragment.requireParentFragment()).get(C1189180gwT.class)).a;
                if (photoEnterModel2 != null) {
                    return photoEnterModel2.getSourceBtmToken();
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.BtmHelper", "gsobtmtok", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static void LIZLLL(SearchMobEvent searchMobEvent, Fragment fragment) {
        BcmRawChain.Item item;
        BcmParams unit;
        BcmParams unit2;
        if (fragment == null) {
            return;
        }
        try {
            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(fragment), 20, false);
            String strOptString$default = null;
            if (bcmChainByFinder != null) {
                List listLIZ = LIZ(bcmChainByFinder);
                if (((ArrayList) listLIZ).isEmpty()) {
                    return;
                }
                Iterator it = ((ArrayList) listLIZ).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    List<BcmRawChain.Item> list = bcmChainByFinder.getList();
                    if (list != null && (item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue + 1)) != null) {
                        for (String str : LIZJ) {
                            String btm = item.getBtm();
                            if (btm != null && StringsKt__StringsJVMKt.startsWith$default(btm, str, false, 2, null)) {
                                BcmRawChain.Item.Content content = item.getContent();
                                if (content != null && (unit2 = content.getUnit()) != null) {
                                    strOptString$default = BcmParams.optString$default(unit2, "live_guide_search", null, 2, null);
                                }
                                searchMobEvent.LIZLLL("live_guide_search", strOptString$default);
                                return;
                            }
                        }
                        for (String str2 : LIZIZ) {
                            String btm2 = item.getBtm();
                            if (btm2 != null && StringsKt__StringsJVMKt.startsWith$default(btm2, str2, false, 2, null)) {
                                BcmRawChain.Item.Content content2 = item.getContent();
                                if (content2 != null && (unit = content2.getUnit()) != null) {
                                    strOptString$default = BcmParams.optString$default(unit, "video_guide_search", null, 2, null);
                                }
                                searchMobEvent.LIZLLL("video_guide_search", strOptString$default);
                                return;
                            }
                        }
                    }
                }
            } else {
                bcmChainByFinder = null;
            }
            Result.m1866constructorimpl(bcmChainByFinder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.uti.BtmHelper", "getVideoOrLiveParmasFromBcm", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
