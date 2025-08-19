package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.Ordering;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0eJS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088110eJS {
    public static final Ordering<ShareChannelModel> LIZ;

    static {
        Ordering<ShareChannelModel> orderingFrom = Ordering.from(new Comparator<ShareChannelModel>() { // from class: X.0eJg
            @Override // java.util.Comparator
            public final int compare(ShareChannelModel shareChannelModel, ShareChannelModel shareChannelModel2) {
                ShareChannelModel lhs = shareChannelModel;
                ShareChannelModel rhs = shareChannelModel2;
                Intrinsics.checkNotNullParameter(lhs, "lhs");
                Intrinsics.checkNotNullParameter(rhs, "rhs");
                return lhs.LJJIFFI().getInt("priorityKey", 0) - rhs.LJJIFFI().getInt("priorityKey", 0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(orderingFrom, "from(...)");
        LIZ = orderingFrom;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C1086920eHX r15) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1088110eJS.LJ(X.0eHX):void");
    }

    public static void LIZIZ(List list, ShareChannelModel shareChannelModel) {
        if (list.contains(shareChannelModel)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeChannelInGroup: channelName=");
            sb.append(shareChannelModel.LJIIJ());
            CrashlyticsWrapper.log(4, "share-sort", StringBuilderCache.release(sb));
            list.remove(shareChannelModel);
        }
    }

    public static void LIZJ(List channelList, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Bundle bundleLJJIFFI = channel.LJJIFFI();
        String string = bundleLJJIFFI.getString("eventKey", "default");
        if (string != null) {
            int iHashCode = string.hashCode();
            int i = 0;
            if (iHashCode != -1392832198) {
                if (iHashCode != -1183792455) {
                    if (iHashCode == 3543443 && string.equals("swap")) {
                        if (bundleLJJIFFI.getBoolean("stableSwapKey", false) && ((ArrayList) channelList).size() < 6) {
                            return;
                        }
                        ArrayList arrayList = (ArrayList) channelList;
                        Iterator it = arrayList.iterator();
                        int i2 = bundleLJJIFFI.getInt("targetIndexKey", -1);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setChannelSwapPos: channelName=");
                        sb.append(channel.LJIIJ());
                        sb.append(" pos=");
                        sb.append(i2);
                        CrashlyticsWrapper.log(4, "share-sort", StringBuilderCache.release(sb));
                        while (it.hasNext()) {
                            i++;
                            if (Intrinsics.areEqual(it.next(), channel)) {
                                break;
                            }
                        }
                        if (i2 < 0 || arrayList.size() <= i2) {
                            return;
                        }
                        Collections.swap(channelList, i - 1, i2);
                        return;
                    }
                    return;
                }
                if (!string.equals("insert")) {
                    return;
                }
                LIZLLL(channelList, channel, bundleLJJIFFI);
                return;
            }
            if (!string.equals("behind")) {
                return;
            }
            ArrayList<String> stringArrayList = bundleLJJIFFI.getStringArrayList("relateChannelsKey");
            if (stringArrayList == null) {
                stringArrayList = new ArrayList<>();
            }
            boolean z = bundleLJJIFFI.getBoolean("useLastKey", false);
            ArrayList arrayList2 = (ArrayList) channelList;
            Iterator it2 = arrayList2.iterator();
            ShareChannelModel shareChannelModel = null;
            int i3 = 0;
            while (it2.hasNext()) {
                ShareChannelModel shareChannelModel2 = (ShareChannelModel) it2.next();
                i++;
                if (stringArrayList.contains(shareChannelModel2.LJIIJ().getValue())) {
                    i3 = i;
                    shareChannelModel = shareChannelModel2;
                    if (!z) {
                        break;
                    }
                }
            }
            int i4 = bundleLJJIFFI.getInt("targetIndexKey", -1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setChannelBehindPos: channelName=");
            sb2.append(channel.LJIIJ());
            sb2.append(",  pos=");
            sb2.append(i4);
            sb2.append(", channelNameList=");
            sb2.append(stringArrayList);
            CrashlyticsWrapper.log(4, "share-sort", StringBuilderCache.release(sb2));
            if (i4 >= 0) {
                if (shareChannelModel != null && i4 != 0) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("targetIndexKey", i4 - 1);
                    LIZLLL(channelList, shareChannelModel, bundle);
                }
                LIZLLL(channelList, channel, bundleLJJIFFI);
                return;
            }
            if (shareChannelModel == null || i3 == 0) {
                return;
            }
            Bundle bundle2 = new Bundle();
            if (arrayList2.indexOf(channel) < i3) {
                i3--;
            }
            bundle2.putInt("targetIndexKey", i3);
            LIZLLL(channelList, channel, bundle2);
        }
    }

    public static void LIZLLL(List channelList, ShareChannelModel channel, Bundle bundle) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        ArrayList arrayList = (ArrayList) channelList;
        arrayList.remove(channel);
        int i = bundle.getInt("targetIndexKey", -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setChannelToPos: channelName=");
        sb.append(channel.LJIIJ());
        sb.append(" pos=");
        sb.append(i);
        CrashlyticsWrapper.log(4, "share-sort", StringBuilderCache.release(sb));
        if (i < 0) {
            arrayList.add(RangesKt___RangesKt.coerceAtLeast(i + arrayList.size() + 1, 0), channel);
        } else if (arrayList.size() <= i) {
            arrayList.add(channel);
        } else {
            arrayList.add(i, channel);
        }
    }

    public static void LIZ(List list, Map map, Map map2, Map map3, Function2 function2) {
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List list2 = (List) map.get(obj);
            if (list2 != null && !list2.isEmpty()) {
                int i4 = 0;
                for (Object obj2 : list2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ShareChannelModel shareChannelModel = (ShareChannelModel) obj2;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i2), shareChannelModel);
                    }
                    Bundle bundleLJJIFFI = shareChannelModel.LJJIFFI();
                    String string = bundleLJJIFFI.getString("eventKey", "default");
                    int i6 = bundleLJJIFFI.getInt("targetIndexKey", -1);
                    if (Intrinsics.areEqual(string, "natural_insert") && i6 >= 0 && i6 < i2) {
                        map3.put(shareChannelModel, new Pair(Integer.valueOf(i2), Integer.valueOf(i6)));
                    }
                    map2.put(Integer.valueOf(i2), new Pair(Integer.valueOf(i), Integer.valueOf(i4)));
                    i2++;
                    i4 = i5;
                }
            }
            i = i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshChannelPos2d: naturalInsertMap=");
        sb.append(map3);
        CrashlyticsWrapper.log(4, "share-sort", StringBuilderCache.release(sb));
    }
}
