package X;

import Y.AObjectS342S0200000_38;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.contact.api.ContactApi;
import com.ss.android.ugc.aweme.contact.bean.ContactFriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.10fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19344110fM extends AbstractC1023460cdB<User, ContactFriendList<User>> {
    public final ContactApi a;
    public final List<User> b = new ArrayList();
    public final String c;
    public final InterfaceC19328310co d;

    @Override // X.AbstractC1023460cdB
    public final List<User> getItems() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((ContactFriendList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        LJIILL(0, 20, 0);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    public final synchronized void LJIILIIL(List<User> list) {
        int size = ((ArrayList) this.b).size();
        if (list != null) {
            int i = size - 1;
            if (i >= 0) {
                size = i + 1;
            }
            ((ArrayList) this.b).addAll(size, list);
        }
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        this.d.LJIIL(this.c, "handleData", new AObjectS342S0200000_38(this, (ContactFriendList) obj, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        LJIILL(((ContactFriendList) this.mData).getCursor(), 20, ((ContactFriendList) this.mData).getType());
    }

    public C19344110fM(String str) {
        this.c = "";
        new CompositeDisposable();
        RelationService relationService = RelationService.INSTANCE;
        this.d = relationService.getRelationListPerformanceMonitor();
        relationService.getRelationListPerformanceImproveManager();
        this.a = ContactApi.CC.instance();
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public static void LJIIJJI(C19344110fM c19344110fM, ContactFriendList contactFriendList) {
        ?? r3;
        String imprId;
        c19344110fM.getClass();
        boolean z = true;
        if (SettingsManager.getInstance().getBooleanValue("contact_list_distinct_switch", true) && contactFriendList != 0 && contactFriendList.getFriends() != null) {
            List friends = contactFriendList.getFriends();
            HashSet hashSet = new HashSet();
            Iterator it = friends.iterator();
            while (it.hasNext()) {
                User user = (User) it.next();
                if (user != null && !hashSet.add(user.getUid())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("有重复 user, nickname=");
                    sb.append(user.getNickname());
                    sb.append(", uid=");
                    sb.append(user.getUid());
                    C780060Uc5.LIZ("ContactFriendModel", StringBuilderCache.release(sb));
                    it.remove();
                }
            }
            if (c19344110fM.mListQueryType == 4) {
                HashSet hashSet2 = new HashSet();
                Iterator it2 = ((ArrayList) c19344110fM.b).iterator();
                while (it2.hasNext()) {
                    User user2 = (User) it2.next();
                    if (user2 != null) {
                        hashSet2.add(user2.getUid());
                    }
                }
                Iterator it3 = contactFriendList.getFriends().iterator();
                while (it3.hasNext()) {
                    User user3 = (User) it3.next();
                    if (user3 != null && hashSet2.contains(user3.getUid())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("有重复 user, nickname=");
                        sb2.append(user3.getNickname());
                        sb2.append(", uid=");
                        sb2.append(user3.getUid());
                        C780060Uc5.LIZ("ContactFriendModel", StringBuilderCache.release(sb2));
                        it3.remove();
                    }
                }
            }
        }
        if (!C112O.LIZJ.getDisableUserListCheck() && contactFriendList != 0) {
            if (contactFriendList.getLogPbBean() != null) {
                imprId = contactFriendList.getLogPbBean().getImprId();
            } else {
                imprId = "";
            }
            C114F.LIZIZ.LIZ(contactFriendList.getFriends(), new C1758310vkQ(4, imprId));
        }
        if (contactFriendList != 0 && !CollectionUtils.isEmpty(contactFriendList.getFriends())) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        c19344110fM.mIsNewDataEmpty = r3;
        c19344110fM.d.LJIIJJI(new C784790Uji(c19344110fM.c, 1, r3));
        if (c19344110fM.mIsNewDataEmpty) {
            T t2 = c19344110fM.mData;
            if (t2 != 0) {
                ((ContactFriendList) t2).setHasMore(false);
                return;
            }
            return;
        }
        int i = c19344110fM.mListQueryType;
        if (i != 1) {
            if (i != 4) {
                return;
            }
            ((ContactFriendList) c19344110fM.mData).getFriends().addAll(contactFriendList.getFriends());
            c19344110fM.LJIILIIL(contactFriendList.getFriends());
            ((ContactFriendList) c19344110fM.mData).setCursor(contactFriendList.getCursor());
            ((ContactFriendList) c19344110fM.mData).setType(contactFriendList.getType());
            ContactFriendList contactFriendList2 = (ContactFriendList) c19344110fM.mData;
            if (!contactFriendList2.isHasMore() || !contactFriendList.isHasMore()) {
                z = false;
            }
            contactFriendList2.setHasMore(z);
            return;
        }
        c19344110fM.mData = contactFriendList;
        ((ArrayList) c19344110fM.b).clear();
        c19344110fM.LJIILIIL(contactFriendList.getFriends());
    }

    public final void LJIILL(int i, int i2, int i3) {
        ContactApi contactApi = this.a;
        int i4 = 1;
        if (C19317410b3.LIZ() != 1 && C19317410b3.LIZ() != 3) {
            i4 = 0;
        }
        contactApi.queryContactsFriends(i, 20, i3, i4).onSuccess(new Continuation() { // from class: X.10fN
            @Override // bolts.Continuation
            public final Object then(Task task) {
                return task.getResult();
            }
        }).continueWith(new C888750Yn0(this.mHandler, 0));
    }
}
