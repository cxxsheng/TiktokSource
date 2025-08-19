package X;

import Y.AComparatorS91S0000000_41;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.model.DataType;
import com.bytedance.sync.v4.process.flag.AbsDataMsgHandlerV4;
import com.bytedance.sync.v4.protocal.BsyncHeader;
import com.bytedance.sync.v4.protocal.BsyncPacket;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Flag;
import com.bytedance.sync.v4.protocal.TopicType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20334014ad extends AbsDataMsgHandlerV4 implements InterfaceC20335214ap<Flag> {
    public final Context e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20334014ad(Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.e = mContext;
        this.f = "[HistoryDataMsgHandlerV4] ";
    }

    @Override // X.InterfaceC20335214ap
    public final boolean LIZ(Flag obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj == Flag.Data) {
            return true;
        }
        return false;
    }

    public static String LJFF(C20334614aj c20334614aj) {
        try {
            String reqId = c20334614aj.LJIIL;
            if (!TextUtils.isEmpty(reqId)) {
                Intrinsics.checkNotNullExpressionValue(reqId, "reqId");
                Object[] array = new Regex(Constants.COLON_SEPARATOR).split(reqId, 0).toArray(new String[0]);
                if (array != null) {
                    return ((String[]) array)[r1.length - 1];
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "getCustomTopic", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJII(ArrayList<C20334614aj> arrayList) {
        try {
            C20334614aj c20334614aj = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(c20334614aj, "historySyncLogs[0]");
            C20334614aj c20334614aj2 = c20334614aj;
            long j = c20334614aj2.LJI;
            TopicType topicType = c20334614aj2.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(topicType, "syncHistoryLog.topicType");
            LJI(j, topicType, LJFF(c20334614aj2));
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(0, C20328114Zg.LIZJ(this.e).LIZIZ().LIZ());
            if (iCoerceAtMost <= 0) {
                return;
            }
            LIZLLL().LJJIII(arrayList);
            String strLJFF = LJFF(c20334614aj2);
            InterfaceC20333014aT interfaceC20333014aTLIZLLL = LIZLLL();
            TopicType topicType2 = c20334614aj2.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(topicType2, "syncLog.topicType");
            List<C20334614aj> listLJJLIIJ = interfaceC20333014aTLIZLLL.LJJLIIJ(topicType2, c20334614aj2.LJI, strLJFF, iCoerceAtMost);
            if (listLJJLIIJ != null && !listLJJLIIJ.isEmpty()) {
                LIZLLL().LJJJI(listLJJLIIJ);
                InterfaceC20333514aY interfaceC20333514aY = (InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class);
                for (C20334614aj c20334614aj3 : listLJJLIIJ) {
                    if (c20334614aj3.LJIIIIZZ == DataType.FILE_PATH) {
                        byte[] bArr = c20334614aj3.LJ;
                        Intrinsics.checkNotNullExpressionValue(bArr, "syncHistoryLog.data");
                        interfaceC20333514aY.deleteFile(new String(bArr, Charsets.UTF_8));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "handlerHistory", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJI(long j, TopicType topicType, String str) {
        try {
            int i = C20333414aX.LIZ[topicType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(topicType.getValue());
                        sb.append(':');
                        sb.append(j);
                        Object obj = ((HashMap) ((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIIJJI).get(sb.toString());
                        Intrinsics.checkNotNull(obj);
                        ((C20335414ar) obj).getClass();
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(topicType.getValue());
                sb2.append(':');
                sb2.append(j);
                sb2.append(':');
                sb2.append((Object) str);
                Object obj2 = ((HashMap) ((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIIJJI).get(sb2.toString());
                Intrinsics.checkNotNull(obj2);
                ((C20335414ar) obj2).getClass();
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(topicType.getValue());
            sb3.append(':');
            sb3.append(j);
            Object obj3 = ((HashMap) ((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIIJJI).get(sb3.toString());
            Intrinsics.checkNotNull(obj3);
            ((C20335414ar) obj3).getClass();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "getTopicHistoryLimit", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC20335214ap
    public final void LIZIZ(int i, BsyncHeader header, List<BsyncTopic> topics) {
        String str;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(topics, "topics");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (BsyncTopic bsyncTopic : topics) {
            Long l = bsyncTopic.sync_id;
            Object arrayList = linkedHashMap.get(l);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(l, arrayList);
            }
            ((List) arrayList).add(bsyncTopic);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "entry.key");
            long jLongValue = ((Number) key).longValue();
            List topics2 = (List) entry.getValue();
            Intrinsics.checkNotNullParameter(topics2, "topics");
            try {
                C20334314ag c20334314agLJIL = LIZLLL().LJIL(jLongValue);
                CollectionsKt___CollectionsKt.first((List<? extends Object>) topics2);
                if (c20334314agLJIL == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.f);
                    sb.append("can't be found in local db, ");
                    sb.append(jLongValue);
                    sb.append(' ');
                    C20332614aP.LIZIZ(StringBuilderCache.release(sb));
                } else if (!AbsDataMsgHandlerV4.LIZJ(jLongValue, header, c20334314agLJIL)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.f);
                    sb2.append(" info not match when handle ");
                    sb2.append(jLongValue);
                    sb2.append('.');
                    C20332614aP.LIZIZ(StringBuilderCache.release(sb2));
                } else {
                    List topics3 = CollectionsKt___CollectionsKt.sortedWith(topics2, new AComparatorS91S0000000_41(2));
                    Intrinsics.checkNotNullParameter(topics3, "topics");
                    ArrayList arrayList2 = new ArrayList();
                    for (BsyncTopic bsyncTopic2 : CollectionsKt___CollectionsKt.sortedWith(topics3, new AComparatorS91S0000000_41(3))) {
                        Long l2 = bsyncTopic2.ref_cursor;
                        Intrinsics.checkNotNullExpressionValue(l2, "it.ref_cursor");
                        if (l2.longValue() <= c20334314agLJIL.LJFF) {
                            List<BsyncPacket> list = bsyncTopic2.packets;
                            Intrinsics.checkNotNullExpressionValue(list, "it.packets");
                            arrayList2.addAll(list);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(this.f);
                            sb3.append(bsyncTopic2.ref_cursor);
                            sb3.append(" > ");
                            sb3.append(c20334314agLJIL.LJFF);
                            sb3.append(", server cursor > db cursor when patch syncId = ");
                            sb3.append(jLongValue);
                            C20332614aP.LIZIZ(StringBuilderCache.release(sb3));
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Long l3 = ((BsyncPacket) next).cursor.cursor;
                        Intrinsics.checkNotNullExpressionValue(l3, "it.cursor.cursor");
                        if (l3.longValue() > c20334314agLJIL.LJFF) {
                            arrayList3.add(next);
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        Integer num = ((BsyncPacket) next2).payload.business;
                        Object arrayList4 = linkedHashMap2.get(num);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            linkedHashMap2.put(num, arrayList4);
                        }
                        ((List) arrayList4).add(next2);
                    }
                    for (List list2 : linkedHashMap2.values()) {
                        BsyncTopic bsyncTopic3 = (BsyncTopic) CollectionsKt___CollectionsKt.first(topics3);
                        ArrayList<C20334614aj> arrayList5 = new ArrayList<>();
                        LIZLLL().LJ(((BsyncPacket) CollectionsKt___CollectionsKt.first(list2)).payload.business.intValue(), String.valueOf(jLongValue));
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj : list2) {
                            Long l4 = ((BsyncPacket) obj).cursor.cursor;
                            Intrinsics.checkNotNullExpressionValue(l4, "it.cursor.cursor");
                            if (l4.longValue() > c20334314agLJIL.LJFF) {
                                arrayList6.add(obj);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
                        if (mutableList.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS91S0000000_41(4));
                        }
                        Iterator it3 = mutableList.iterator();
                        while (it3.hasNext()) {
                            try {
                                long jIntValue = ((BsyncPacket) it3.next()).payload.business.intValue();
                                TopicType topicType = bsyncTopic3.topic_type;
                                Intrinsics.checkNotNullExpressionValue(topicType, "topic.topic_type");
                                String str2 = bsyncTopic3.req_id;
                                try {
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "getCustomTopic", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (!TextUtils.isEmpty(str2) && str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) != null) {
                                    str = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
                                } else {
                                    str = null;
                                }
                                LJI(jIntValue, topicType, str);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "packetIntercept", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        C20334314ag c20334314ag = new C20334314ag(c20334314agLJIL);
                        Long l5 = bsyncTopic3.new_cursor;
                        Intrinsics.checkNotNullExpressionValue(l5, "topic.new_cursor");
                        c20334314ag.LJFF = l5.longValue();
                        if (!arrayList5.isEmpty()) {
                            try {
                                C20332614aP.LIZ(this.f + "save history_sync_logs to db : " + c20334314ag + " + " + arrayList5);
                                LIZLLL().LJJIII(arrayList5);
                                LJII(arrayList5);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "handlerDataBase", "java/lang/Exception", ProfileManager.VERSION);
                                C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when handler history database");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sy.v4.pro3.flag.HistoryDataMsgHandlerV4", "dealWithTopic", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                C20329214Zr.LIZJ().ensureNotReachHere(e2, "execute sql failed when queryLocalSyncCursorInfo when receive data");
            }
        }
    }
}
