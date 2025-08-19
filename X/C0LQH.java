package X;

import Y.AComparatorS67S0000000_13;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.C2CardInsertHelper$mobResult$1;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0LQH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LQH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(List list) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(list, "list");
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
            Integer numLIZ = C547450LSi.LIZ(nearbyC2CardData);
            if (numLIZ == null) {
                Aweme aweme = nearbyC2CardData.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme2 = nearbyC2CardData.getAweme();
                if (aweme2 != null) {
                    numValueOf = Integer.valueOf(aweme2.getAwemeType());
                }
                C5662022n.LIZ(numValueOf, aid, null, "null_index", false, null);
            } else {
                if (map.containsKey(numLIZ)) {
                    Aweme aweme3 = nearbyC2CardData.getAweme();
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    Aweme aweme4 = nearbyC2CardData.getAweme();
                    if (aweme4 != null) {
                        numValueOf = Integer.valueOf(aweme4.getAwemeType());
                    }
                    C5662022n.LIZ(numValueOf, aid2, null, "duplicate_index", false, null);
                }
                map.put(numLIZ, nearbyC2CardData);
            }
        }
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS67S0000000_13(4));
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2CardInsertHelper$mobResult$1(new ArrayList(list), "client_update", null), 2, null);
    }

    public static void LIZ(int i, List list) {
        Object objCreateFailure;
        String aid;
        Integer numValueOf;
        String aid2;
        Integer numValueOf2;
        String aid3;
        Integer numValueOf3;
        Intrinsics.checkNotNullParameter(list, "list");
        if (i >= 0) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.c2c2", "reindcarafins", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (i < list.size() - 1) {
                int i2 = i + 1;
                if (C547450LSi.LIZIZ((NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(list, i2))) {
                    List listSubList = list.subList(i2, list.size());
                    Iterator it = listSubList.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (!(!C547450LSi.LIZIZ((NearbyC2CardData) it.next()))) {
                                i3++;
                            } else {
                                for (int i4 = 0; i4 < i3; i4++) {
                                    NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) listSubList.get(i4);
                                    if (C547450LSi.LIZIZ(nearbyC2CardData)) {
                                        Aweme aweme = nearbyC2CardData.getAweme();
                                        if (aweme != null) {
                                            aid3 = aweme.getAid();
                                        } else {
                                            aid3 = null;
                                        }
                                        Aweme aweme2 = nearbyC2CardData.getAweme();
                                        if (aweme2 != null) {
                                            numValueOf3 = Integer.valueOf(aweme2.getAwemeType());
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        C5662022n.LIZ(numValueOf3, aid3, C547450LSi.LIZ(nearbyC2CardData), "style_switch", false, Integer.valueOf(i + i4 + 1));
                                    }
                                    C547450LSi.LIZJ(i + i4 + 1, nearbyC2CardData);
                                }
                            }
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    int size = listSubList.size();
                    while (i3 < size) {
                        if (!C547450LSi.LIZIZ((NearbyC2CardData) listSubList.get(i3))) {
                            if (i3 < listSubList.size() - 1) {
                                int size2 = listSubList.size();
                                int i5 = 0;
                                for (int i6 = i3 + 1; i6 < size2 && C547450LSi.LIZIZ((NearbyC2CardData) listSubList.get(i6)); i6++) {
                                    Aweme aweme3 = ((NearbyC2CardData) listSubList.get(i6)).getAweme();
                                    if (aweme3 != null) {
                                        aid2 = aweme3.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    Aweme aweme4 = ((NearbyC2CardData) listSubList.get(i6)).getAweme();
                                    if (aweme4 != null) {
                                        numValueOf2 = Integer.valueOf(aweme4.getAwemeType());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    C5662022n.LIZ(numValueOf2, aid2, C547450LSi.LIZ((NearbyC2CardData) listSubList.get(i6)), null, true, null);
                                    i5++;
                                }
                                C547450LSi.LIZJ(i + i3 + 1 + i5, (NearbyC2CardData) listSubList.get(i3));
                            } else {
                                C547450LSi.LIZJ(i + i3 + 1, (NearbyC2CardData) listSubList.get(i3));
                            }
                        }
                        i3++;
                    }
                } else {
                    List listSubList2 = list.subList(i2, list.size());
                    int i7 = 0;
                    for (Object obj : listSubList2) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) obj;
                        if (!C547450LSi.LIZIZ(nearbyC2CardData2)) {
                            if (i7 < listSubList2.size() - 1) {
                                int size3 = listSubList2.size();
                                int i9 = 0;
                                for (int i10 = i8; i10 < size3 && C547450LSi.LIZIZ((NearbyC2CardData) listSubList2.get(i10)); i10++) {
                                    Aweme aweme5 = ((NearbyC2CardData) listSubList2.get(i10)).getAweme();
                                    if (aweme5 != null) {
                                        aid = aweme5.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    Aweme aweme6 = ((NearbyC2CardData) listSubList2.get(i10)).getAweme();
                                    if (aweme6 != null) {
                                        numValueOf = Integer.valueOf(aweme6.getAwemeType());
                                    } else {
                                        numValueOf = null;
                                    }
                                    C5662022n.LIZ(numValueOf, aid, C547450LSi.LIZ((NearbyC2CardData) listSubList2.get(i10)), null, true, null);
                                    i9++;
                                }
                                C547450LSi.LIZJ(i7 + i + 1 + i9, nearbyC2CardData2);
                            } else {
                                C547450LSi.LIZJ(i7 + i + 1, nearbyC2CardData2);
                            }
                        }
                        i7 = i8;
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1873isSuccessimpl(objCreateFailure) && list.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS67S0000000_13(3));
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reIndexCardAfterInsert fail --> insertIndex: ");
                    sb.append(i);
                    sb.append("  size  ");
                    sb.append(list.size());
                    sb.append("  msg: ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    sb.append("{}");
                    CrashlyticsWrapper.log(4, "C2CardInsertHelper", StringBuilderCache.release(sb));
                    C5662022n.LIZ(null, null, null, thM1869exceptionOrNullimpl.getMessage(), false, null);
                }
            }
        }
    }
}
