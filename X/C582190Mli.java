package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMMsgFoldConfigSettings;
import com.ss.android.ugc.aweme.im.abtest.FillingType;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.fold.FoldStatus;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C582190Mli extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public volatile String c;
    public volatile ListLogicApi d;
    public volatile int f;
    public final CopyOnWriteArrayList<Pair<Message, List<Message>>> a = new CopyOnWriteArrayList<>();
    public final HashMap<String, Long> b = new HashMap<>();
    public final C1715080uch e = new InterfaceC1714660uc1() { // from class: X.0uch
        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void newMessageArrive(List list, int i) {
        }

        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void onLoadOlderMessage(List list) {
        }

        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void onLoading() {
        }

        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void onSendMessage(Message message) {
        }

        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        }

        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void onUpdateMessage(List list) {
        }

        @Override // X.InterfaceC1714660uc1
        public final /* synthetic */ void queryMessage(List list, String str) {
        }

        @Override // X.InterfaceC1714660uc1
        public final void onDelMessage(Message message) {
            this.a.Yk1(message);
        }

        @Override // X.InterfaceC1714660uc1
        public final void onRecallMessage(Message message) {
            this.a.Yk1(message);
        }
    };

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
        this.f = 0;
        this.c = null;
        super.onCleared();
    }

    public final void Yk1(Message message) {
        Pair<Message, List<Message>> next;
        Iterator<Pair<Message, List<Message>>> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (CollectionsKt___CollectionsKt.contains(next.getSecond(), message)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair<Message, List<Message>> pair = next;
        if (pair == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.FOLD_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrCreateFoldMessage checkNeedRefresh: ");
        sb.append(message);
        sb.append(", hitCache");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.a.remove(pair);
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(pair.getFirst());
        arrayListArrayListOf.addAll(pair.getSecond());
        ListLogicApi listLogicApi = this.d;
        if (listLogicApi != null) {
            listLogicApi.refresh(arrayListArrayListOf, 4, "IMMsgFoldViewModel");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0158 A[EDGE_INSN: B:126:0x0158->B:73:0x0158 BREAK  A[LOOP:4: B:61:0x0127->B:72:0x0156], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104 A[EDGE_INSN: B:119:0x0104->B:52:0x0104 BREAK  A[LOOP:2: B:40:0x00d2->B:121:?]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List al1(java.lang.String r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C582190Mli.al1(java.lang.String, java.util.List):java.util.List");
    }

    public static Message Zk1(Message message, String str, List list) {
        long jCurrentTimeMillis;
        String value;
        C785050Uk8 c785050Uk8;
        String string;
        String str2;
        String string2;
        String str3;
        String string3;
        GroupNoticeContent groupNoticeContent;
        List<IMUser> passiveUsers;
        IMModuleTag iMModuleTag = IMModuleTag.FOLD_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFoldMsg conversationId = ");
        sb.append(str);
        sb.append(", cacheList: ");
        sb.append(list);
        SystemContent systemContent = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            systemContent = new SystemContent();
            systemContent.setType(10001);
            C319750CYo c319750CYo = ABIMMsgFoldConfigSettings.LIZ;
            Message msg = (Message) CollectionsKt___CollectionsKt.first(list);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C785040Uk7 c785040Uk7LJ = ABIMMsgFoldConfigSettings.LJ(msg);
            if (c785040Uk7LJ == null || (c785050Uk8 = c785040Uk7LJ.LJI()) == null) {
                c785050Uk8 = new C785050Uk8(" %s 条折叠消息", FillingType.COUNT.getValue(), 3);
            }
            Boolean boolLIZIZ = ABIMMsgFoldConfigSettings.LIZIZ((Message) CollectionsKt___CollectionsKt.first(list), str);
            String strLIZ = c785050Uk8.LIZ();
            String strRelease = "";
            String str4 = "等 %s 位新成员加入了群聊";
            if (Intrinsics.areEqual(strLIZ, FillingType.PASSIVE_USER.getValue())) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Message message2 = (Message) it.next();
                    if (message2.getMsgType() == 1001 && (groupNoticeContent = (GroupNoticeContent) CommonExtKt.LJJJZ(message2, GroupNoticeContent.class, true)) != null && (passiveUsers = groupNoticeContent.getPassiveUsers()) != null) {
                        arrayList3.addAll(passiveUsers);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (hashSet.add(((IMUser) next).getUid())) {
                        arrayList4.add(next);
                    }
                }
                List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList4);
                int i = 0;
                for (Object obj : listReversed) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    IMUser iMUser = (IMUser) obj;
                    if (i < c785050Uk8.LIZJ()) {
                        SystemContent.Key key = new SystemContent.Key();
                        key.setAction(12);
                        key.setLink("msg_fold_btn");
                        key.setKey(String.valueOf(i));
                        key.setName(iMUser.getDisplayName());
                        key.setExtra(MapsKt__MapsKt.mapOf(TuplesKt.to("uid", iMUser.getUid()), TuplesKt.to("sec_uid", iMUser.getSecUid()), TuplesKt.to("name", iMUser.getDisplayName())));
                        arrayList2.add(key);
                        arrayList2.add(key);
                        if (strRelease.length() == 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("{{");
                            sb2.append(i);
                            sb2.append("}}");
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append("、{{");
                            sb3.append(i);
                            sb3.append("}}");
                            strRelease = StringBuilderCache.release(sb3);
                        }
                    }
                    i = i2;
                }
                if (listReversed.size() > c785050Uk8.LIZJ()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(" 等");
                    strRelease = StringBuilderCache.release(sb4);
                }
                SystemContent.Key key2 = new SystemContent.Key();
                key2.setAction(37);
                key2.setLink("msg_fold_btn");
                key2.setKey("1000");
                if (Intrinsics.areEqual(boolLIZIZ, Boolean.TRUE)) {
                    string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144cb);
                } else {
                    string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144cc);
                }
                key2.setName(string3);
                arrayList2.add(key2);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                String strLIZIZ = c785050Uk8.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "等 %s 位新成员加入了群聊";
                }
                String str5 = String.format(strLIZIZ, Arrays.copyOf(new Object[]{Integer.valueOf(listReversed.size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                sb5.append(str5);
                sb5.append(" {{1000}}");
                systemContent.setTips(StringBuilderCache.release(sb5));
                systemContent.setTemplate((SystemContent.Key[]) arrayList2.toArray(new SystemContent.Key[0]));
            } else if (Intrinsics.areEqual(strLIZ, FillingType.SENDER.getValue())) {
                ArrayList arrayList5 = new ArrayList();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : list) {
                    if (hashSet2.add(Long.valueOf(((Message) obj2).getSender()))) {
                        arrayList6.add(obj2);
                    }
                }
                List listReversed2 = CollectionsKt___CollectionsKt.reversed(arrayList6);
                int i3 = 0;
                for (Object obj3 : listReversed2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Message message3 = (Message) obj3;
                    if (i3 < c785050Uk8.LIZJ()) {
                        SystemContent.Key key3 = new SystemContent.Key();
                        key3.setAction(12);
                        key3.setLink("msg_fold_btn");
                        key3.setKey(String.valueOf(i3));
                        String secSender = message3.getSecSender();
                        secSender.toString();
                        key3.setExtra(MapsKt__MapsKt.mapOf(TuplesKt.to("uid", String.valueOf(message3.getSender())), TuplesKt.to("sec_uid", secSender)));
                        arrayList5.add(key3);
                        if (strRelease.length() == 0) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("{{");
                            sb6.append(i3);
                            sb6.append("}}");
                            strRelease = StringBuilderCache.release(sb6);
                        } else {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append(strRelease);
                            sb7.append("、{{");
                            sb7.append(i3);
                            sb7.append("}}");
                            strRelease = StringBuilderCache.release(sb7);
                        }
                    }
                    i3 = i4;
                }
                if (listReversed2.size() > c785050Uk8.LIZJ()) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease);
                    sb8.append(" 等");
                    strRelease = StringBuilderCache.release(sb8);
                }
                SystemContent.Key key4 = new SystemContent.Key();
                key4.setAction(37);
                key4.setLink("msg_fold_btn");
                key4.setKey("1000");
                if (Intrinsics.areEqual(boolLIZIZ, Boolean.TRUE)) {
                    string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144cb);
                } else {
                    string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144cc);
                }
                key4.setName(string2);
                arrayList5.add(key4);
                try {
                    String strLIZIZ2 = c785050Uk8.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "等 %s 位新成员加入了群聊";
                    }
                    str3 = String.format(strLIZIZ2, Arrays.copyOf(new Object[]{Integer.valueOf(arrayList.size())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.vie1.IMMsgFoldViewModel", "configTipsAndTemplate", "java/lang/Exception", ProfileManager.VERSION);
                    String strLIZIZ3 = c785050Uk8.LIZIZ();
                    if (strLIZIZ3 != null) {
                        str4 = strLIZIZ3;
                    }
                    str3 = str4;
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(strRelease);
                sb9.append(str3);
                sb9.append(" {{1000}}");
                systemContent.setTips(StringBuilderCache.release(sb9));
                systemContent.setTemplate((SystemContent.Key[]) arrayList5.toArray(new SystemContent.Key[0]));
            } else {
                ArrayList arrayList7 = new ArrayList();
                SystemContent.Key key5 = new SystemContent.Key();
                key5.setAction(37);
                key5.setLink("msg_fold_btn");
                key5.setKey("1000");
                if (Intrinsics.areEqual(boolLIZIZ, Boolean.TRUE)) {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144cb);
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144cc);
                }
                key5.setName(string);
                arrayList7.add(key5);
                try {
                    String strLIZIZ4 = c785050Uk8.LIZIZ();
                    if (strLIZIZ4 == null) {
                        strLIZIZ4 = "等 %s 位新成员加入了群聊";
                    }
                    str2 = String.format(strLIZIZ4, Arrays.copyOf(new Object[]{Integer.valueOf(arrayList.size())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.vie1.IMMsgFoldViewModel", "configTipsAndTemplate", "java/lang/Exception", ProfileManager.VERSION);
                    String strLIZIZ5 = c785050Uk8.LIZIZ();
                    if (strLIZIZ5 != null) {
                        str4 = strLIZIZ5;
                    }
                    str2 = str4;
                }
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(str2);
                sb10.append(" {{1000}}");
                systemContent.setTips(StringBuilderCache.release(sb10));
                systemContent.setTemplate((SystemContent.Key[]) arrayList7.toArray(new SystemContent.Key[0]));
            }
        }
        C319750CYo c319750CYo2 = ABIMMsgFoldConfigSettings.LIZ;
        Boolean boolLIZIZ2 = ABIMMsgFoldConfigSettings.LIZIZ((Message) CollectionsKt___CollectionsKt.first(list), str);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversationLJII);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
        builderLIZ.msgType(1);
        Message messageBuild = builderLIZ.build();
        Message message4 = (Message) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (message4 != null) {
            jCurrentTimeMillis = message4.getCreatedAt();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        messageBuild.setCreatedAt(jCurrentTimeMillis);
        messageBuild.setMsgStatus(5);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList8.add(Long.valueOf(((Message) it3.next()).getMsgId()));
        }
        messageBuild.addExt("relative_msg_id", new C01NY(arrayList8).toString());
        messageBuild.addExt("fold_msg_count", String.valueOf(arrayList.size()));
        if (message == null || (value = message.getExtValue("fold_status")) == null || value.length() == 0) {
            if (Intrinsics.areEqual(boolLIZIZ2, Boolean.TRUE)) {
                value = FoldStatus.FOLD.getValue();
            } else {
                value = FoldStatus.EXPAND.getValue();
            }
        }
        messageBuild.addExt("fold_status", value);
        Intrinsics.checkNotNull(messageBuild);
        return messageBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bl1(java.util.List<com.bytedance.im.core.model.Message> r12, java.lang.String r13, X.C582190Mli r14, java.util.List<com.bytedance.im.core.model.Message> r15) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C582190Mli.bl1(java.util.List, java.lang.String, X.0Mli, java.util.List):void");
    }
}
