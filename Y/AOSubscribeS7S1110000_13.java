package Y;

import X.C1723450uqC;
import X.C1857240yJz;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AOSubscribeS7S1110000_13 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<IMContact>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS7S1110000_13 aOSubscribeS7S1110000_13, ObservableEmitter source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        String str = aOSubscribeS7S1110000_13.s0;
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
        Collection collectionPlus = arrayList2;
        if (!aOSubscribeS7S1110000_13.z2) {
            ContactSelectHelper contactSelectHelper2 = ContactSelectHelper.LIZ;
            String str2 = aOSubscribeS7S1110000_13.s0;
            contactSelectHelper2.getClass();
            List listLJIIIZ = ContactSelectHelper.LJIIIZ(str2, list);
            EnterRelationParams.GroupTypeFilter groupTypeFilter = (EnterRelationParams.GroupTypeFilter) aOSubscribeS7S1110000_13.l1;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listLJIIIZ) {
                IMConversation iMConversation = (IMConversation) obj2;
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                if (iMConversation.getConversationType() > 0 && (groupTypeFilter == null || (groupTypeFilter.isCurrentTypeSupport(String.valueOf(iMConversation.getGroupType())) && groupTypeFilter.isSupportGroupCategory(ConversationExtKt.LJJJI(conversationLJII))))) {
                    arrayList3.add(obj2);
                }
            }
            collectionPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList(collectionPlus));
        source.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS7S1110000_13 aOSubscribeS7S1110000_13, ObservableEmitter source) {
        boolean z;
        Collection collectionPlus;
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage((SharePackage) aOSubscribeS7S1110000_13.l1);
        if (awemeExtractAwemeFromSharePackage != null && awemeExtractAwemeFromSharePackage.isNormalVideo()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        String str = aOSubscribeS7S1110000_13.s0;
        contactSelectHelper.getClass();
        Pair pairLJII = ContactSelectHelper.LJII(str, z2);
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
        String str2 = aOSubscribeS7S1110000_13.s0;
        if (arrayList2.isEmpty()) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_SEARCH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keyword=");
            sb.append(str2);
            sb.append(" found user is empty");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        if (!aOSubscribeS7S1110000_13.z2) {
            ContactSelectHelper contactSelectHelper2 = ContactSelectHelper.LIZ;
            String str3 = aOSubscribeS7S1110000_13.s0;
            contactSelectHelper2.getClass();
            List listLJIIIZ = ContactSelectHelper.LJIIIZ(str3, list);
            String str4 = aOSubscribeS7S1110000_13.s0;
            if (listLJIIIZ.isEmpty()) {
                IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_SEARCH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("keyword=");
                sb2.append(str4);
                sb2.append(" found group is empty");
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            }
            collectionPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) listLJIIIZ);
        } else {
            IMModuleTag iMModuleTag3 = IMModuleTag.SHARE_SEARCH;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("keyword=");
            sb3.append(aOSubscribeS7S1110000_13.s0);
            sb3.append(": noGroupShow=true");
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            collectionPlus = arrayList2;
        }
        source.onNext(CollectionsKt___CollectionsKt.toMutableList(collectionPlus));
        source.onComplete();
    }

    public AOSubscribeS7S1110000_13(Object obj, String str, boolean z, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
