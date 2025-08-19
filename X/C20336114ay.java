package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.protocal.BsyncCursor;
import com.bytedance.sync.v4.protocal.BsyncHeader;
import com.bytedance.sync.v4.protocal.BsyncPacket;
import com.bytedance.sync.v4.protocal.BsyncPayload;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.Ctrl;
import com.bytedance.sync.v4.protocal.Flag;
import com.bytedance.sync.v4.protocal.InfoKey;
import com.bytedance.sync.v4.protocal.Platform;
import com.bytedance.sync.v4.protocal.Reason;
import com.bytedance.sync.v4.protocal.TopicType;
import com.bytedance.sync.v4.protocal.Version;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.json.JSONObject;

/* renamed from: X.14ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20336114ay implements InterfaceC20315814Un {
    public final Context a;
    public final C14ZD b;
    public final String c;

    @Override // X.InterfaceC20315814Un
    public final boolean LIZLLL() {
        return this.b.LIZLLL();
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x003b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJJIIZI() {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "getCommonParamsJsonObject"
            java.lang.String r4 = "c.b.sy.v4.protocal.MsgSenderWrapperV4"
            java.lang.Class<com.bytedance.sync.ICommonParamProvider> r0 = com.bytedance.sync.ICommonParamProvider.class
            com.ss.android.ug.bus.IUgBusService r0 = X.C0HKM.LIZ(r0)
            com.bytedance.sync.ICommonParamProvider r0 = (com.bytedance.sync.ICommonParamProvider) r0
            java.util.Map r1 = r0.getCommonParams()
            if (r1 != 0) goto L1b
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L1b:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L24
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L24
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L24
            return r3
        L24:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5b
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5b
            r3.<init>()     // Catch: java.lang.Throwable -> L5b
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L5b
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> L5b
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L5b
        L37:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L64
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L5b
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L53
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L5b
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L5b
            goto L37
        L53:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            throw r1     // Catch: java.lang.Throwable -> L5b
        L5b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L64:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20336114ay.LJJIIZI():org.json.JSONObject");
    }

    @Override // X.InterfaceC20315814Un
    public final void LJJJLZIJ(List<? extends C20334514ai> syncLog) {
        Intrinsics.checkNotNullParameter(syncLog, "syncLog");
        if (syncLog.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20333014aT interfaceC20333014aT = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
        HashMap map = new HashMap();
        JSONObject jSONObjectLJJIIZI = LJJIIZI();
        Integer numValueOf = Integer.valueOf(InfoKey.Params.getValue());
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIZI));
        Intrinsics.checkNotNullExpressionValue(byteStringEncodeUtf8, "encodeUtf8(params.toString())");
        map.put(numValueOf, byteStringEncodeUtf8);
        BsyncHeader.Builder builder = new BsyncHeader.Builder();
        builder.version(Version.V4);
        builder.did(deviceInfo.LIZ);
        builder.uid(deviceInfo.LIZIZ);
        builder.ts(Long.valueOf(jCurrentTimeMillis));
        builder.sdk_version(GeckoXAdapter.INVALID_BUCKET_ID);
        builder.platform(Platform.android);
        builder.infos(map);
        BsyncHeader bsyncHeaderBuild = builder.build();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C20334514ai c20334514ai : syncLog) {
            String str = c20334514ai.LIZ;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(c20334514ai);
        }
        try {
            List<C20334314ag> listLJIIJJI = interfaceC20333014aT.LJIIJJI(CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet()));
            ArrayList arrayList2 = new ArrayList();
            for (C20334314ag c20334314ag : listLJIIJJI) {
                List<C20334514ai> list = (List) linkedHashMap.get(c20334314ag.LIZ);
                if (list != null) {
                    BsyncTopic.Builder builder2 = new BsyncTopic.Builder();
                    builder2.flag(Flag.FIN);
                    builder2.topic_type(c20334314ag.LIZLLL);
                    String str2 = c20334314ag.LIZ;
                    Intrinsics.checkNotNullExpressionValue(str2, "syncCursor.syncId");
                    builder2.sync_id(Long.valueOf(Long.parseLong(str2)));
                    builder2.ref_cursor(Long.valueOf(c20334314ag.LJFF));
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (C20334514ai c20334514ai2 : list) {
                        BsyncPacket.Builder builder3 = new BsyncPacket.Builder();
                        BsyncCursor.Builder builder4 = new BsyncCursor.Builder();
                        builder4.cursor(Long.valueOf(c20334514ai2.LIZLLL));
                        builder3.cursor(builder4.build());
                        BsyncPayload.Builder builder5 = new BsyncPayload.Builder();
                        builder5.business(Integer.valueOf((int) c20334514ai2.LJI));
                        builder5.consume_type(c20334514ai2.LJII);
                        builder5.data(ByteString.EMPTY);
                        builder3.payload(builder5.build());
                        builder3.ts(Long.valueOf(jCurrentTimeMillis));
                        arrayList3.add(builder3.build());
                    }
                    builder2.packets(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
                    arrayList2.add(builder2.build());
                }
            }
            BsyncProtocol.Builder builder6 = new BsyncProtocol.Builder();
            builder6.header(bsyncHeaderBuild);
            builder6.topics(arrayList2);
            BsyncProtocol bsyncProtocolBuild = builder6.build();
            C14Z7 c14z7 = new C14Z7();
            c14z7.LIZIZ = true;
            c14z7.LIZ = bsyncProtocolBuild;
            this.b.LJIILJJIL(c14z7);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.protocal.MsgSenderWrapperV4", "sendSyncLogFinMsg", "java/lang/Throwable", ProfileManager.VERSION);
            C20331914aI.LIZLLL(th, null);
        }
    }

    public C20336114ay(Context mContext, C14ZD mMsgSender) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mMsgSender, "mMsgSender");
        this.a = mContext;
        this.b = mMsgSender;
        this.c = "[MsgSenderWrapperV4] ";
    }

    @Override // X.InterfaceC20315814Un
    public final void LJJJJLL(int i, boolean z) {
        InterfaceC20333014aT interfaceC20333014aT = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
        try {
            Intrinsics.checkNotNullExpressionValue(deviceInfo, "deviceInfo");
            List<C20334314ag> listLJIIZILJ = interfaceC20333014aT.LJIIZILJ(deviceInfo);
            HashMap map = new HashMap();
            JSONObject jSONObjectLJJIIZI = LJJIIZI();
            Integer numValueOf = Integer.valueOf(InfoKey.Params.getValue());
            ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIZI));
            Intrinsics.checkNotNullExpressionValue(byteStringEncodeUtf8, "encodeUtf8(params.toString())");
            map.put(numValueOf, byteStringEncodeUtf8);
            BsyncHeader.Builder builder = new BsyncHeader.Builder();
            builder.version(Version.V4);
            builder.did(deviceInfo.LIZ);
            builder.uid(deviceInfo.LIZIZ);
            builder.ts(Long.valueOf(System.currentTimeMillis()));
            builder.sdk_version(GeckoXAdapter.INVALID_BUCKET_ID);
            builder.platform(Platform.android);
            builder.infos(map);
            if (i == Reason.Init.getValue() || i == Reason.Switch.getValue()) {
                builder.ctrl = Ctrl.NeedData;
            }
            builder.reason = Reason.fromValue(i);
            BsyncHeader bsyncHeaderBuild = builder.build();
            if (!C0H7W.LJII(this.a)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJIIZILJ) {
                    if (((C20334314ag) obj).LIZLLL == TopicType.SpecTopic) {
                        arrayList.add(obj);
                    }
                }
                listLJIIZILJ = arrayList;
            }
            if (listLJIIZILJ.isEmpty()) {
                C20334314ag c20334314ag = new C20334314ag();
                c20334314ag.LIZLLL = TopicType.SpecTopic;
                c20334314ag.LJ = Bucket.Device;
                c20334314ag.LIZ = "0";
                c20334314ag.LJFF = 0L;
                listLJIIZILJ = CollectionsKt__CollectionsJVMKt.listOf(c20334314ag);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIZILJ, 10));
            for (C20334314ag c20334314ag2 : listLJIIZILJ) {
                BsyncTopic.Builder builder2 = new BsyncTopic.Builder();
                builder2.flag(Flag.Poll);
                builder2.topic_type(c20334314ag2.LIZLLL);
                builder2.bucket(c20334314ag2.LJ);
                String str = c20334314ag2.LIZ;
                Intrinsics.checkNotNullExpressionValue(str, "it.syncId");
                builder2.sync_id(Long.valueOf(Long.parseLong(str)));
                builder2.ref_cursor(Long.valueOf(c20334314ag2.LJFF));
                arrayList2.add(builder2.build());
            }
            BsyncProtocol.Builder builder3 = new BsyncProtocol.Builder();
            builder3.header(bsyncHeaderBuild);
            builder3.topics(arrayList2);
            BsyncProtocol bsyncProtocolBuild = builder3.build();
            C14Z7 c14z7 = new C14Z7();
            c14z7.LIZIZ = !z;
            c14z7.LIZJ = z;
            c14z7.LIZ = bsyncProtocolBuild;
            c14z7.LJ = i;
            this.b.LJIILJJIL(c14z7);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.protocal.MsgSenderWrapperV4", "sendPollMsg", "java/lang/Throwable", ProfileManager.VERSION);
            C20331914aI.LIZLLL(th, null);
        }
    }

    @Override // X.InterfaceC20315814Un
    public final List<Pair<String, String>> LJIJJ(String syncId, List<C20334714ak> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(syncId, "syncId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (((ArrayList) dataList).isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append("payload is null or empty when send to server,syncId = ");
            sb.append(syncId);
            C20332614aP.LIZIZ(StringBuilderCache.release(sb));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
        HashMap map = new HashMap();
        JSONObject jSONObjectLJJIIZI = LJJIIZI();
        Integer numValueOf = Integer.valueOf(InfoKey.Params.getValue());
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIZI));
        Intrinsics.checkNotNullExpressionValue(byteStringEncodeUtf8, "encodeUtf8(params.toString())");
        map.put(numValueOf, byteStringEncodeUtf8);
        BsyncHeader.Builder builder = new BsyncHeader.Builder();
        builder.version(Version.V4);
        builder.did(deviceInfo.LIZ);
        builder.uid(deviceInfo.LIZIZ);
        builder.ts(Long.valueOf(jCurrentTimeMillis));
        builder.sdk_version(GeckoXAdapter.INVALID_BUCKET_ID);
        builder.platform(Platform.android);
        builder.infos(map);
        BsyncHeader bsyncHeaderBuild = builder.build();
        ArrayList arrayList = new ArrayList();
        BsyncTopic.Builder builder2 = new BsyncTopic.Builder();
        builder2.flag(Flag.Data);
        builder2.topic_type(TopicType.SpecTopic);
        builder2.sync_id(Long.valueOf(Long.parseLong(syncId)));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        for (C20334714ak c20334714ak : dataList) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            String strRelease = c20334714ak.LJIIIZ;
            if (strRelease == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c20334714ak.LIZLLL);
                sb2.append((Object) c20334714ak.LIZIZ);
                sb2.append(c20334714ak.LJI);
                strRelease = StringBuilderCache.release(sb2);
            }
            arrayList.add(TuplesKt.to(strRelease, string));
            BsyncPacket.Builder builder3 = new BsyncPacket.Builder();
            BsyncCursor.Builder builder4 = new BsyncCursor.Builder();
            builder4.cursor(Long.valueOf(c20334714ak.LJI));
            builder3.cursor(builder4.build());
            BsyncPayload.Builder builder5 = new BsyncPayload.Builder();
            builder5.business(Integer.valueOf((int) c20334714ak.LIZJ));
            byte[] bArr = c20334714ak.LJII;
            builder5.data(ByteString.of(bArr, 0, bArr.length));
            builder3.payload(builder5.build());
            builder3.ts(Long.valueOf(jCurrentTimeMillis));
            builder3.extra(MapsKt__MapsKt.mapOf(TuplesKt.to("msg_id", strRelease), TuplesKt.to("msg_req_id", string)));
            arrayList2.add(builder3.build());
        }
        builder2.packets(CollectionsKt___CollectionsKt.toList(arrayList2));
        BsyncTopic bsyncTopicBuild = builder2.build();
        BsyncProtocol.Builder builder6 = new BsyncProtocol.Builder();
        builder6.header(bsyncHeaderBuild);
        builder6.topics(CollectionsKt__CollectionsKt.arrayListOf(bsyncTopicBuild));
        BsyncProtocol bsyncProtocolBuild = builder6.build();
        C14Z7 c14z7 = new C14Z7();
        c14z7.LIZIZ = !z;
        c14z7.LIZ = bsyncProtocolBuild;
        c14z7.LIZJ = z;
        c14z7.LJ = 3;
        this.b.LJIILJJIL(c14z7);
        return arrayList;
    }
}
