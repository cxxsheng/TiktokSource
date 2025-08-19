package Y;

import X.C0FQE;
import X.C0MPB;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C1849540y7Z;
import X.C1857240yJz;
import X.C20716815vH;
import X.C559890Lqq;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AOSubscribeS34S1000000_13 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<IMContact>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
            case 10:
                subscribe$10(this, observableEmitter);
                break;
            case 11:
                subscribe$11(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS34S1000000_13(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$11(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> list = C20716815vH.LIZ;
        it.onNext(C20716815vH.LIZIZ(aOSubscribeS34S1000000_13.s0));
        it.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> list = C20716815vH.LIZ;
        it.onNext(C20716815vH.LIZIZ(aOSubscribeS34S1000000_13.s0));
        it.onComplete();
    }

    public static final void subscribe$10(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMUser iMUser = ((C1857240yJz) next).LJI;
            if (iMUser != null && !iMUser.isBlock()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1857240yJz c1857240yJz = (C1857240yJz) it2.next();
            IMUser iMUser2 = c1857240yJz.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        source.onComplete();
    }

    public static final void subscribe$8(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMUser iMUser = ((C1857240yJz) next).LJI;
            if (iMUser != null && !iMUser.isBlock()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1857240yJz c1857240yJz = (C1857240yJz) it2.next();
            IMUser iMUser2 = c1857240yJz.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        source.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        int i;
        IMUser iMUser;
        String uid;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1857240yJz c1857240yJz = (C1857240yJz) next;
            IMUser iMUser2 = c1857240yJz.LJI;
            if (iMUser2 != null && !iMUser2.isBlock()) {
                IMUser iMUser3 = c1857240yJz.LJI;
                String uid2 = null;
                if (iMUser3 != null) {
                    uid2 = iMUser3.getUid();
                }
                if (!Intrinsics.areEqual(uid2, C0FQE.LIZ()) && (iMUser = c1857240yJz.LJI) != null && (uid = iMUser.getUid()) != null && uid.length() != 0) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1857240yJz c1857240yJz2 = (C1857240yJz) it2.next();
            IMUser iMUser4 = c1857240yJz2.LJI;
            Intrinsics.checkNotNull(iMUser4);
            int i2 = c1857240yJz2.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser4.setSearchType(i);
            arrayList2.add(iMUser4);
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        source.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMUser iMUser = ((C1857240yJz) next).LJI;
            if (iMUser != null && !iMUser.isBlock()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1857240yJz c1857240yJz = (C1857240yJz) it2.next();
            IMUser iMUser2 = c1857240yJz.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (((IMUser) next2).getFollowStatus() == 2) {
                arrayList3.add(next2);
            }
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
        source.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (true) {
            int i = -1;
            if (!it.hasNext()) {
                break;
            }
            C1857240yJz c1857240yJz = (C1857240yJz) it.next();
            IMUser iMUser = c1857240yJz.LJI;
            if (iMUser != null && (!iMUser.isBlock())) {
                int i2 = c1857240yJz.LJFF;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            i = 1;
                        }
                    } else {
                        i = 3;
                    }
                } else {
                    i = 5;
                }
                iMUser.setSearchType(i);
                arrayList.add(iMUser);
            }
        }
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(aOSubscribeS34S1000000_13.s0);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listLIZ.iterator();
        while (it2.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ConversationCoreInfo) it2.next()).getConversationId());
            if (conversationLJII != null && conversationLJII.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationLJII.getConversationId())) {
                iMConversation = ConversationExtKt.LLLF(conversationLJII);
            } else {
                iMConversation = new IMConversation();
                iMConversation.setConversationType(-1);
            }
            if (iMConversation.getConversationType() > 0) {
                arrayList2.add(iMConversation);
            }
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2)));
        source.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        String str = aOSubscribeS34S1000000_13.s0;
        contactSelectHelper.getClass();
        Pair pairLJII = ContactSelectHelper.LJII(str, true);
        List list = (List) pairLJII.getFirst();
        List list2 = (List) pairLJII.getSecond();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            IMUser iMUser = ((C1857240yJz) obj).LJI;
            if (iMUser != null && !iMUser.isBlock()) {
                arrayList.add(obj);
            }
        }
        List<C1857240yJz> listLJI = ContactSelectHelper.LJI(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
        for (C1857240yJz c1857240yJz : listLJI) {
            IMUser iMUser2 = c1857240yJz.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        ContactSelectHelper contactSelectHelper2 = ContactSelectHelper.LIZ;
        String str2 = aOSubscribeS34S1000000_13.s0;
        contactSelectHelper2.getClass();
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) ContactSelectHelper.LJIIIZ(str2, list))));
        source.onComplete();
    }

    public static final void subscribe$5(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMUser iMUser = ((C1857240yJz) next).LJI;
            if (iMUser != null && !iMUser.isBlock()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            int i = -1;
            if (!it2.hasNext()) {
                break;
            }
            C1857240yJz c1857240yJz = (C1857240yJz) it2.next();
            IMUser iMUser2 = c1857240yJz.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(aOSubscribeS34S1000000_13.s0);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it3 = listLIZ.iterator();
        while (it3.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ConversationCoreInfo) it3.next()).getConversationId());
            if (conversationLJII != null && conversationLJII.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationLJII.getConversationId())) {
                iMConversation = ConversationExtKt.LLLF(conversationLJII);
            } else {
                iMConversation = new IMConversation();
                iMConversation.setConversationType(-1);
            }
            arrayList3.add(iMConversation);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (((IMConversation) next2).getConversationType() > 0) {
                arrayList4.add(next2);
            }
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4)));
        source.onComplete();
    }

    public static final void subscribe$6(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1857240yJz c1857240yJz = (C1857240yJz) next;
            IMUser iMUser = c1857240yJz.LJI;
            if (iMUser != null && !iMUser.isBlock() && (!IMAbAIChatFoundationSetting.LIZ() || !ConversationExtKt.LLJJJIL(c1857240yJz.LJI))) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            int i = -1;
            if (!it2.hasNext()) {
                break;
            }
            C1857240yJz c1857240yJz2 = (C1857240yJz) it2.next();
            IMUser iMUser2 = c1857240yJz2.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz2.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(aOSubscribeS34S1000000_13.s0);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it3 = listLIZ.iterator();
        while (it3.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ConversationCoreInfo) it3.next()).getConversationId());
            if (conversationLJII != null && conversationLJII.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationLJII.getConversationId())) {
                iMConversation = ConversationExtKt.LLLF(conversationLJII);
            } else {
                iMConversation = new IMConversation();
                iMConversation.setConversationType(-1);
            }
            arrayList3.add(iMConversation);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (((IMConversation) next2).getConversationType() > 0) {
                arrayList4.add(next2);
            }
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4)));
        source.onComplete();
    }

    public static final void subscribe$7(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        String str = aOSubscribeS34S1000000_13.s0;
        contactSelectHelper.getClass();
        Pair pairLJII = ContactSelectHelper.LJII(str, true);
        List list = (List) pairLJII.getFirst();
        List list2 = (List) pairLJII.getSecond();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            C1857240yJz c1857240yJz = (C1857240yJz) obj;
            IMUser iMUser = c1857240yJz.LJI;
            if (iMUser != null && !iMUser.isBlock() && (!IMAbAIChatFoundationSetting.LIZ() || !ConversationExtKt.LLJJJIL(c1857240yJz.LJI))) {
                arrayList.add(obj);
            }
        }
        List<C1857240yJz> listLJI = ContactSelectHelper.LJI(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
        for (C1857240yJz c1857240yJz2 : listLJI) {
            IMUser iMUser2 = c1857240yJz2.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz2.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        ContactSelectHelper contactSelectHelper2 = ContactSelectHelper.LIZ;
        String str2 = aOSubscribeS34S1000000_13.s0;
        contactSelectHelper2.getClass();
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) ContactSelectHelper.LJIIIZ(str2, list))));
        source.onComplete();
    }

    public static final void subscribe$9(AOSubscribeS34S1000000_13 aOSubscribeS34S1000000_13, ObservableEmitter source) {
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(source, "source");
        List listLJ = C1849540y7Z.LJ(aOSubscribeS34S1000000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1857240yJz c1857240yJz = (C1857240yJz) next;
            IMUser iMUser = c1857240yJz.LJI;
            if (iMUser != null && !iMUser.isBlock() && (!IMAbAIChatFoundationSetting.LIZ() || !ConversationExtKt.LLJJJIL(c1857240yJz.LJI))) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            int i = -1;
            if (!it2.hasNext()) {
                break;
            }
            C1857240yJz c1857240yJz2 = (C1857240yJz) it2.next();
            IMUser iMUser2 = c1857240yJz2.LJI;
            Intrinsics.checkNotNull(iMUser2);
            int i2 = c1857240yJz2.LJFF;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 5;
            }
            iMUser2.setSearchType(i);
            arrayList2.add(iMUser2);
        }
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(aOSubscribeS34S1000000_13.s0);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it3 = listLIZ.iterator();
        while (it3.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ConversationCoreInfo) it3.next()).getConversationId());
            if (conversationLJII != null && conversationLJII.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationLJII.getConversationId())) {
                iMConversation = ConversationExtKt.LLLF(conversationLJII);
            } else {
                iMConversation = new IMConversation();
                iMConversation.setConversationType(-1);
            }
            arrayList3.add(iMConversation);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (((IMConversation) next2).getConversationType() > 0) {
                arrayList4.add(next2);
            }
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4)));
        source.onComplete();
    }

    public AOSubscribeS34S1000000_13(String str, C559890Lqq c559890Lqq, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
