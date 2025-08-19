package X;

import android.content.Context;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0br5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993640br5 {
    public static final C993640br5 LIZ = new C993640br5();
    public static final Map<String, List<C981320bXD>> LIZIZ = new LinkedHashMap();
    public static final Map<Context, WeakReference<Object>> LIZJ = new LinkedHashMap();

    public static String LIZJ() {
        Map<String, C970380bFZ> linkedHashMap;
        C390001Wt c390001Wt = (C390001Wt) SettingsManager.getInstance().getValueSafely("poi_biz_enter_id_config", C390001Wt.class, null);
        if (c390001Wt == null || (linkedHashMap = c390001Wt.LIZ()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C970380bFZ c970380bFZ = linkedHashMap.get("a2552.b735718");
        if (c970380bFZ == null) {
            return null;
        }
        return c970380bFZ.LIZLLL();
    }

    public static Map LIZ() {
        String str;
        BcmParams page;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (List list : ((LinkedHashMap) LIZIZ).values()) {
            C981320bXD c981320bXD = (C981320bXD) CollectionsKt___CollectionsKt.firstOrNull(list);
            if (c981320bXD != null && c981320bXD.LIZIZ == null) {
                BcmRawChain.Item.Content content = c981320bXD.LIZJ.getContent();
                Object objOpt = null;
                if (content != null && (page = content.getPage()) != null) {
                    objOpt = page.opt("life_enter_id");
                }
                if ((objOpt instanceof String) && (str = (String) objOpt) != null) {
                    linkedHashMap.put(((C981320bXD) CollectionsKt___CollectionsKt.first(list)).LIZ, StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "Enter_", "", false, 4, (Object) null), "Exit_", "", false, 4, (Object) null));
                }
            }
        }
        return linkedHashMap;
    }

    public final synchronized void LIZLLL(String btm) {
        Object objOpt;
        String str;
        LinkedHashMap linkedHashMap;
        List<BcmRawChain.Item> list;
        Object objOpt2;
        String str2;
        BcmParams page;
        BcmParams page2;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Object currentResumedPage = BtmSDK.INSTANCE.getCurrentResumedPage();
        if (currentResumedPage == null && (currentResumedPage = ActivityStack.getTopActivity()) == null) {
            return;
        }
        BcmRawChain bcmRawChainLJII = C1008860cFd.LJII(5, 4, currentResumedPage);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maskEnterIdCache BTM: ");
        sb.append(btm);
        sb.append(" == ");
        sb.append(FormatExtensionKtKt.toJSONString(bcmRawChainLJII));
        C981310bXC.LIZ(StringBuilderCache.release(sb));
        List<C981320bXD> list2 = (List) ((LinkedHashMap) LIZIZ).get(btm);
        if (list2 == null) {
            return;
        }
        try {
            ListIterator<C981320bXD> listIterator = list2.listIterator();
            boolean z = false;
            while (listIterator.hasNext()) {
                C981320bXD next = listIterator.next();
                BcmRawChain.Item item = next.LIZJ;
                BcmRawChain.Item.Content content = item.getContent();
                if (content != null && (page2 = content.getPage()) != null) {
                    objOpt = page2.opt("life_enter_id");
                } else {
                    objOpt = null;
                }
                if ((objOpt instanceof String) && (str = (String) objOpt) != null && str.length() != 0) {
                    if (bcmRawChainLJII != null && (list = bcmRawChainLJII.getList()) != null) {
                        linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                        for (BcmRawChain.Item item2 : list) {
                            String btm2 = item2.getBtm();
                            BcmRawChain.Item.Content content2 = item2.getContent();
                            if (content2 != null && (page = content2.getPage()) != null) {
                                objOpt2 = page.opt("life_enter_id");
                            } else {
                                objOpt2 = null;
                            }
                            if (objOpt2 instanceof String) {
                                str2 = (String) objOpt2;
                            } else {
                                str2 = null;
                            }
                            Pair pair = TuplesKt.to(btm2, str2);
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                    } else {
                        linkedHashMap = new LinkedHashMap();
                    }
                    if (!linkedHashMap.containsKey(item.getBtm()) && !z) {
                        listIterator.remove();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("maskEnterIdCache no value remove: ");
                        sb2.append(next);
                        C981310bXC.LIZ(StringBuilderCache.release(sb2));
                        z = true;
                    } else if (Intrinsics.areEqual(StringsKt__StringsJVMKt.replace$default(str, "Enter_", "Exit_", false, 4, (Object) null), linkedHashMap.get(item.getBtm()))) {
                        listIterator.remove();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("maskEnterIdCache change tab remove: ");
                        sb3.append(next);
                        C981310bXC.LIZ(StringBuilderCache.release(sb3));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.mob.ev.enterid.EnterIdManager", "maskEnterIdCache", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("maskEnterIdCache error: ");
            sb4.append(e);
            C981310bXC.LIZ(StringBuilderCache.release(sb4));
        }
        Map<String, List<C981320bXD>> map = LIZIZ;
        map.put(btm, list2);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("maskEnterIdCache End: ");
        sb5.append(map);
        C981310bXC.LIZ(StringBuilderCache.release(sb5));
    }

    public static String LIZIZ(String str, int i) {
        boolean z;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append(System.currentTimeMillis());
            str = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Enter_");
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        Intrinsics.checkNotNull(str);
        return str;
    }
}
