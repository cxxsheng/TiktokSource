package Y;

import X.C0MPB;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1849540y7Z;
import X.C1857240yJz;
import X.C560040Lr5;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SupportSearchRelationModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AOSubscribeS84S1100000_13 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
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
        }
    }

    public static final void subscribe$1(AOSubscribeS84S1100000_13 aOSubscribeS84S1100000_13, ObservableEmitter source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C560040Lr5 c560040Lr5 = new C560040Lr5();
        List listLIZLLL = C1754270vdu.LIZJ().LIZLLL(aOSubscribeS84S1100000_13.s0, (List) aOSubscribeS84S1100000_13.l1);
        Intrinsics.checkNotNullExpressionValue(listLIZLLL, "searchIMContact(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            IMContact iMContact = (IMContact) obj;
            Intrinsics.checkNotNull(iMContact);
            if (c560040Lr5.LIZ(iMContact)) {
                arrayList.add(obj);
            }
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        source.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS84S1100000_13 aOSubscribeS84S1100000_13, ObservableEmitter source) {
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(source, "source");
        C560040Lr5 c560040Lr5 = new C560040Lr5();
        List listLJ = C1849540y7Z.LJ(aOSubscribeS84S1100000_13.s0, false, false, false, 30);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMUser iMUser = ((C1857240yJz) next).LJI;
            if (iMUser != null) {
                Intrinsics.checkNotNull(iMUser);
                if (c560040Lr5.LIZ(iMUser)) {
                    arrayList.add(next);
                }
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
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(aOSubscribeS84S1100000_13.s0);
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
        Collection collectionPlus = arrayList4;
        if (!((SupportSearchRelationModel) aOSubscribeS84S1100000_13.l1).b.LJ) {
            collectionPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4);
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList(collectionPlus));
        source.onComplete();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$2(Y.AOSubscribeS84S1100000_13 r9, io.reactivex.ObservableEmitter r10) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS84S1100000_13.subscribe$2(Y.AOSubscribeS84S1100000_13, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS84S1100000_13(Object obj, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
