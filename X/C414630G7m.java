package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414630G7m implements InterfaceC414660G7p {
    public static final C414630G7m LIZ = new C414630G7m();
    public static String LIZIZ = "";
    public static final HashMap<String, List<C414640G7n>> LIZJ = new HashMap<>();
    public static final HashMap<String, Integer> LIZLLL = new HashMap<>();
    public static List<String> LJ = new ArrayList();
    public static final List<User> LJFF = new ArrayList();
    public static final Map<Observer<C2263708nA>, C285070Aze<Observer<C2263708nA>>> LJI = new LinkedHashMap();

    public static User LIZ(String uid) {
        Object next;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Iterator it = ((ArrayList) LJFF).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(uid, ((User) next).getUid())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        User user = (User) next;
        if (user == null) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("queryUserByUid &{uid} return null"));
        }
        return user;
    }

    @Override // X.InterfaceC414660G7p
    public final C414650G7o LJIIJJI(Aweme aweme) {
        String aid;
        final int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final int i = 0;
        if (!TextUtils.isEmpty(aweme.getAuthorUid())) {
            HashMap<String, List<C414640G7n>> map = LIZJ;
            if (map.get(aweme.getAuthorUid()) != null) {
                List<C414640G7n> list = map.get(aweme.getAuthorUid());
                Intrinsics.checkNotNull(list);
                if (list.isEmpty()) {
                    if (aweme.getAwemeType() == 5000) {
                        Iterator it = ((LinkedHashMap) LJI).entrySet().iterator();
                        while (it.hasNext()) {
                            androidx.lifecycle.Observer observer = (androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey();
                            final String authorUid = aweme.getAuthorUid();
                            final String aid2 = aweme.getAid();
                            observer.onChanged(new Object(authorUid, aid2, i) { // from class: X.08nA
                                public final String LIZ;
                                public final String LIZIZ;
                                public final int LIZJ;

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C2263708nA)) {
                                        return false;
                                    }
                                    C2263708nA c2263708nA = (C2263708nA) obj;
                                    return Intrinsics.areEqual(this.LIZ, c2263708nA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2263708nA.LIZIZ) && this.LIZJ == c2263708nA.LIZJ;
                                }

                                public final int hashCode() {
                                    String str = this.LIZ;
                                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                                    String str2 = this.LIZIZ;
                                    return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("RecentUpdateReadEvent(authorUid=");
                                    sb.append(this.LIZ);
                                    sb.append(", aid=");
                                    sb.append(this.LIZIZ);
                                    sb.append(", unreadCount=");
                                    sb.append(this.LIZJ);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = authorUid;
                                    this.LIZIZ = aid2;
                                    this.LIZJ = i;
                                }
                            });
                        }
                    }
                    return new C414650G7o(0);
                }
                List<C414640G7n> list2 = map.get(aweme.getAuthorUid());
                Intrinsics.checkNotNull(list2);
                List<C414640G7n> list3 = list2;
                int size = list3.size();
                int i2 = 0;
                int i3 = 0;
                for (Object obj : list3) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C414640G7n c414640G7n = (C414640G7n) obj;
                    String aid3 = aweme.getAid();
                    Aweme awemeLIZ = c414640G7n.LIZ();
                    if (awemeLIZ != null) {
                        aid = awemeLIZ.getAid();
                    } else {
                        aid = null;
                    }
                    if (TextUtils.equals(aid3, aid)) {
                        if (c414640G7n.LIZIZ()) {
                            HashMap<String, Integer> map2 = LIZLLL;
                            Integer num = map2.get(aweme.getAuthorUid());
                            if (num != null && (iIntValue2 = num.intValue()) > 0) {
                                map2.put(aweme.getAuthorUid(), Integer.valueOf(iIntValue2 - 1));
                            }
                            c414640G7n.LIZJ();
                        }
                        Iterator it2 = ((LinkedHashMap) LJI).entrySet().iterator();
                        while (it2.hasNext()) {
                            androidx.lifecycle.Observer observer2 = (androidx.lifecycle.Observer) ((Map.Entry) it2.next()).getKey();
                            final String authorUid2 = aweme.getAuthorUid();
                            final String aid4 = aweme.getAid();
                            Integer num2 = LIZLLL.get(aweme.getAuthorUid());
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            observer2.onChanged(new Object(authorUid2, aid4, iIntValue) { // from class: X.08nA
                                public final String LIZ;
                                public final String LIZIZ;
                                public final int LIZJ;

                                public final boolean equals(Object obj2) {
                                    if (this == obj2) {
                                        return true;
                                    }
                                    if (!(obj2 instanceof C2263708nA)) {
                                        return false;
                                    }
                                    C2263708nA c2263708nA = (C2263708nA) obj2;
                                    return Intrinsics.areEqual(this.LIZ, c2263708nA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2263708nA.LIZIZ) && this.LIZJ == c2263708nA.LIZJ;
                                }

                                public final int hashCode() {
                                    String str = this.LIZ;
                                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                                    String str2 = this.LIZIZ;
                                    return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("RecentUpdateReadEvent(authorUid=");
                                    sb.append(this.LIZ);
                                    sb.append(", aid=");
                                    sb.append(this.LIZIZ);
                                    sb.append(", unreadCount=");
                                    sb.append(this.LIZJ);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = authorUid2;
                                    this.LIZIZ = aid4;
                                    this.LIZJ = iIntValue;
                                }
                            });
                        }
                        i3 = i2;
                    }
                    i2 = i4;
                }
                if (aweme.getAwemeType() == 5000 || size == 0) {
                    Iterator it3 = ((LinkedHashMap) LJI).entrySet().iterator();
                    while (it3.hasNext()) {
                        androidx.lifecycle.Observer observer3 = (androidx.lifecycle.Observer) ((Map.Entry) it3.next()).getKey();
                        final String authorUid3 = aweme.getAuthorUid();
                        final String aid5 = aweme.getAid();
                        observer3.onChanged(new Object(authorUid3, aid5, i) { // from class: X.08nA
                            public final String LIZ;
                            public final String LIZIZ;
                            public final int LIZJ;

                            public final boolean equals(Object obj2) {
                                if (this == obj2) {
                                    return true;
                                }
                                if (!(obj2 instanceof C2263708nA)) {
                                    return false;
                                }
                                C2263708nA c2263708nA = (C2263708nA) obj2;
                                return Intrinsics.areEqual(this.LIZ, c2263708nA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2263708nA.LIZIZ) && this.LIZJ == c2263708nA.LIZJ;
                            }

                            public final int hashCode() {
                                String str = this.LIZ;
                                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                                String str2 = this.LIZIZ;
                                return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("RecentUpdateReadEvent(authorUid=");
                                sb.append(this.LIZ);
                                sb.append(", aid=");
                                sb.append(this.LIZIZ);
                                sb.append(", unreadCount=");
                                sb.append(this.LIZJ);
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }

                            {
                                this.LIZ = authorUid3;
                                this.LIZIZ = aid5;
                                this.LIZJ = i;
                            }
                        });
                    }
                }
                return new C414650G7o(LIZIZ, size, i3);
            }
        }
        return new C414650G7o(0);
    }
}
