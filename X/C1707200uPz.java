package X;

import Y.AComparatorS72S0000000_19;
import Y.AComparatorS813S0100000_34;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMFastEmojiGuideExp;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.room.DataType;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.0uPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707200uPz extends AbstractC1707130uPs {
    public final Map<String, List<C1707120uPr>> LJIIJJI;
    public final Map<String, C1707120uPr> LJIIL;

    @Override // X.AbstractC1707130uPs
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1707130uPs
    public final void LIZJ() {
    }

    @Override // X.AbstractC1707130uPs
    public final void LJII() {
        super.LJII();
        this.LJIIJ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1707130uPs
    public final C0UVH LIZ() {
        String uuid;
        String conversationId;
        List listEmptyList;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJIIJJI;
        int size = 0;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.LJIIL;
        List list = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.toSet(CollectionsKt__IterablesKt.flatten(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new Set[]{linkedHashMap.keySet(), linkedHashMap2.keySet()}))));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            Object obj2 = linkedHashMap2.get(obj);
            if (obj2 == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(obj2)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            linkedHashMap3.put(obj, CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.toSet(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__IterablesKt.flatten(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new List[]{linkedHashMap.get(obj), listEmptyList})), new AComparatorS813S0100000_34(this, 3)))));
        }
        Sequence<Map.Entry> sequenceSortedWith = SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(linkedHashMap3), AFLambdaS353S0000000_1.get$arr$(310)), new AComparatorS72S0000000_19(41));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry : sequenceSortedWith) {
            Pair pair = new Pair(entry.getKey(), entry.getValue());
            linkedHashMap4.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap4);
        if (((Boolean) IMFastEmojiGuideExp.LIZ.getValue()).booleanValue() && (!mutableMap.isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fast_guide_");
            Message message = this.LIZIZ;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            sb.append(uuid);
            C1707210uQ0 c1707210uQ0 = new C1707210uQ0(StringBuilderCache.release(sb));
            Conversation conversation = this.LIZJ;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            mutableMap.put("im_fast_guide", CollectionsKt__CollectionsJVMKt.listOf(new C1707120uPr(null, -1L, c1707210uQ0, conversationId, "")));
        }
        Iterator it = mutableMap.entrySet().iterator();
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        C0UVH c0uvh = new C0UVH(DataType.MAP, mutableMap, size);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HadesRoomV3->getData():   map->");
        sb2.append(c0uvh.LIZ());
        sb2.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb2));
        return c0uvh;
    }

    @Override // X.AbstractC1707130uPs
    public final boolean LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (((LinkedHashMap) this.LJIIL).get(C1712640uYl.LIZ(key)) != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1707130uPs
    public final boolean LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (((LinkedHashMap) this.LJIIL).get(C1712640uYl.LIZ(key)) == null) {
            if (((LinkedHashMap) this.LJIIJJI).get(C1712640uYl.LIZ(key)) == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707200uPz(Context context, InterfaceC1702430uII likePresenter) {
        super(context, likePresenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(likePresenter, "likePresenter");
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1707130uPs
    public final void LJFF(Message msg, RunnableC1707150uPu callback) {
        int size;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HRV3,,, parseData, itemsMapFromSelf size = ");
        sb.append(this.LJIIL.size());
        sb.append(", this is ");
        sb.append(this);
        IMLog.LIZIZ("guyan", StringBuilderCache.release(sb));
        ((LinkedHashMap) this.LJIIL).clear();
        ((LinkedHashMap) this.LJIIJJI).clear();
        final C1707190uPy c1707190uPy = new C1707190uPy(callback);
        Map<String, List<LocalPropertyItem>> propertyItemListMap = msg.getPropertyItemListMap();
        if (propertyItemListMap == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<LocalPropertyItem>> entry : propertyItemListMap.entrySet()) {
            if (C1712640uYl.LIZIZ(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ((LinkedHashMap) c1707190uPy.LIZIZ).clear();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Map<String, Integer> map = c1707190uPy.LIZIZ;
            Object key = entry2.getKey();
            List list = (List) entry2.getValue();
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            map.put(key, Integer.valueOf(size));
        }
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            List<LocalPropertyItem> list2 = (List) entry3.getValue();
            Object key2 = entry3.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
            final String str = (String) key2;
            if (list2 != null) {
                for (final LocalPropertyItem localPropertyItem : list2) {
                    C0FF8 c0ff8 = new C0FF8();
                    String string = localPropertyItem.uid.toString();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZ = string;
                    userRequestParam.LIZIZ = localPropertyItem.sec_uid;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    UserRequestParam userRequestParam2 = c0ff8.LIZ;
                    userRequestParam2.LJ = "CommonDmLikePanel-onBind";
                    IMUserRepository.LJIILJJIL(userRequestParam2, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.readedpage.hades.room.HadesRoomV3$parsePropertyItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.service.model.IMUser r15) {
                            /*
                                Method dump skipped, instructions count: 273
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.readedpage.hades.room.HadesRoomV3$parsePropertyItem$1$1.invoke(java.lang.Object):java.lang.Object");
                        }
                    });
                }
            }
        }
        IMLog.LIZIZ("guyan", "HRV3,,, parseData, after itemsMapFromSelf size = " + this.LJIIL.size());
    }

    public final void LJIIIIZZ(Message message, String targetEmojiKey, String str) {
        OPERATION_TYPE operation_type;
        String str2;
        Intrinsics.checkNotNullParameter(targetEmojiKey, "targetEmojiKey");
        if (message == null) {
            return;
        }
        String strLIZ = C1712640uYl.LIZ(targetEmojiKey);
        boolean z = !this.LJIIL.containsKey(strLIZ);
        this.LJIIJ = z;
        C1707170uPw c1707170uPw = this.LJ;
        if (c1707170uPw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (!z) {
                str2 = "已取消回复";
            } else {
                str2 = "已回复";
            }
            sb.append(str2);
            sb.append(strLIZ);
            sb.append("表情");
            c1707170uPw.LIZLLL(StringBuilderCache.release(sb));
        }
        if (z) {
            operation_type = OPERATION_TYPE.ADD_PROPERTY_ITEM;
        } else {
            operation_type = OPERATION_TYPE.REMOVE_PROPERTY_ITEM;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HRV3,,, ImHadesGroupView....refresh LikePanelCell modifyToServer itemsMapFromSelf size = ");
        sb2.append(this.LJIIL.size());
        sb2.append(", toDigg = ");
        sb2.append(z);
        sb2.append(", emojiKey = ");
        sb2.append(strLIZ);
        sb2.append(", this is ");
        sb2.append(this);
        IMLog.LIZIZ("guyan", StringBuilderCache.release(sb2));
        C1712620uYj.LIZJ(operation_type, strLIZ, message, "chat", str, null);
    }
}
