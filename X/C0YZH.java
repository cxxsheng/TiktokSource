package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZH extends C0YZI<SearchMixFeed> {
    public String e;
    public final HashMap<String, List<SearchMixFeed>> d = new HashMap<>();
    public final ArrayList<SearchMixFeed> f = new ArrayList<>();
    public String g = "";
    public final HashMap<String, String> h = new HashMap<>();

    @Override // X.C0YZI
    public final void cl1() {
        if (!this.d.isEmpty()) {
            this.d.clear();
        }
        super.cl1();
    }

    @Override // X.C0YZI
    public final boolean el1() {
        String str;
        String str2 = this.g;
        boolean z = false;
        if ((str2 == null || str2.length() == 0) && (str = this.e) != null && str.length() != 0) {
            this.g = this.e;
        }
        List<SearchMixFeed> list = this.d.get(this.g);
        if (list == null || list.isEmpty()) {
            z = true;
        }
        return !z;
    }

    @Override // X.C0YZI
    public final List<SearchMixFeed> getItems() {
        String str;
        Integer numValueOf;
        String str2;
        String str3 = this.g;
        if ((str3 == null || str3.length() == 0) && (str = this.e) != null && str.length() != 0) {
            this.g = this.e;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get list ");
        sb.append(this.g);
        sb.append(' ');
        List<SearchMixFeed> list = this.d.get(this.g);
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if ((!this.d.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(this.g) && (str2 = this.g) != null) {
            List<SearchMixFeed> list2 = this.d.get(str2);
            if (list2 != null && !list2.isEmpty()) {
                return list2;
            }
            ArrayList arrayList = new ArrayList(this.f);
            this.d.put(str2, arrayList);
            return arrayList;
        }
        List<SearchMixFeed> list3 = (List) this.b.getValue();
        if (list3 == null) {
            return new ArrayList();
        }
        return list3;
    }

    @Override // X.C0YZI
    public final void dl1(String str) {
        if (!TextUtils.equals(str, "all_tab") && str != null && str.length() != 0) {
            List<SearchMixFeed> list = this.d.get(str);
            if (list != null) {
                list.clear();
                return;
            }
            return;
        }
        this.d.clear();
        this.h.clear();
        this.g = null;
        this.e = null;
        this.f.clear();
    }

    @Override // X.C0YZI
    public final void Yk1(Aweme aweme) {
        List list;
        String str = this.e;
        if (str != null) {
            List<SearchMixFeed> list2 = this.d.get(str);
            if (this.c && list2 != null && !list2.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(list2);
                linkedHashSet.add(aweme);
                list2.clear();
                list2.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set list append2 ");
                sb.append(list2.size());
                StringBuilderCache.release(sb);
            } else {
                String str2 = this.e;
                if (str2 != null) {
                    HashMap<String, List<SearchMixFeed>> map = this.d;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aweme);
                    map.put(str2, arrayList);
                }
            }
        }
        if (this.c) {
            HashSet hashSet = (HashSet) this.a.getValue();
            if (hashSet != null && hashSet.add(aweme) && (list = (List) this.b.getValue()) != null) {
                list.add(aweme);
                return;
            }
            return;
        }
        List list3 = (List) this.b.getValue();
        if (list3 == null) {
            return;
        }
        list3.add(aweme);
    }

    @Override // X.C0YZI
    public final void Zk1(String str, List list) {
        List list2;
        if (list == null || list.isEmpty() || bl1(str, list)) {
            return;
        }
        if (this.c) {
            for (Object obj : list) {
                HashSet hashSet = (HashSet) this.a.getValue();
                if (hashSet != null && hashSet.add(obj) && (list2 = (List) this.b.getValue()) != null) {
                    list2.add(obj);
                }
            }
            return;
        }
        List list3 = (List) this.b.getValue();
        if (list3 != null) {
            list3.addAll(list);
        }
    }

    @Override // X.C0YZI
    public final boolean bl1(String str, List list) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(list, "list");
        if (str == null) {
            return false;
        }
        int iGl1 = gl1(str, list, false);
        if (iGl1 != -1) {
            if (iGl1 < list.size()) {
                list = list.subList(iGl1, list.size());
            } else {
                list = new ArrayList();
            }
        }
        List<SearchMixFeed> list2 = this.d.get(str);
        if (list2 == null) {
            return false;
        }
        if (this.c) {
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(list2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add partial origin ");
            sb.append(str);
            sb.append(' ');
            List<SearchMixFeed> list3 = this.d.get(str);
            Integer numValueOf2 = null;
            if (list3 != null) {
                numValueOf = Integer.valueOf(list3.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(list.size());
            StringBuilderCache.release(sb);
            mutableSet.addAll(list);
            this.d.put(str, CollectionsKt___CollectionsKt.toMutableList((Collection) mutableSet));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add partial ");
            sb2.append(str);
            sb2.append(' ');
            List<SearchMixFeed> list4 = this.d.get(str);
            if (list4 != null) {
                numValueOf2 = Integer.valueOf(list4.size());
            }
            sb2.append(numValueOf2);
            StringBuilderCache.release(sb2);
            return true;
        }
        list2.addAll(list);
        return true;
    }

    @Override // X.C0YZI
    public final void fl1(String str, List list) {
        Integer numValueOf;
        List list2;
        List list3;
        int iGl1;
        String str2 = this.e;
        int i = 0;
        if (str2 == null || str2.length() == 0) {
            this.e = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set list ");
        sb.append(str);
        sb.append(' ');
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null && !list.isEmpty() && str != null && (iGl1 = gl1(str, list, true)) >= 0 && iGl1 != list.size()) {
            List listSubList = list.subList(iGl1, list.size());
            if (listSubList != null) {
                if (this.c) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(this.f);
                    int i2 = 0;
                    for (Object obj : listSubList) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (((BaseFlowFeed) obj).getFeedType() == 995) {
                            i = i3;
                        }
                        i2 = i3;
                    }
                    linkedHashSet.addAll(listSubList.subList(i, listSubList.size()));
                    if (this.d.get(str) == null) {
                        this.d.put(str, new ArrayList(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet)));
                    } else {
                        List<SearchMixFeed> list4 = this.d.get(str);
                        if (list4 != null) {
                            list4.clear();
                        }
                        List<SearchMixFeed> list5 = this.d.get(str);
                        if (list5 != null) {
                            list5.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet));
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set partial list ");
                    sb2.append(str);
                    sb2.append(' ');
                    sb2.append(listSubList.size());
                    sb2.append(' ');
                    List<SearchMixFeed> list6 = this.d.get(str);
                    if (list6 != null) {
                        numValueOf2 = Integer.valueOf(list6.size());
                    }
                    sb2.append(numValueOf2);
                    StringBuilderCache.release(sb2);
                    return;
                }
                if (this.d.get(str) == null) {
                    HashMap<String, List<SearchMixFeed>> map = this.d;
                    ArrayList arrayList = new ArrayList(this.f);
                    arrayList.addAll(listSubList);
                    map.put(str, arrayList);
                    return;
                }
                List<SearchMixFeed> list7 = this.d.get(str);
                if (list7 != null) {
                    list7.addAll(listSubList);
                    return;
                }
                return;
            }
            return;
        }
        if (this.c) {
            HashSet hashSet = (HashSet) this.a.getValue();
            if (hashSet != null) {
                hashSet.clear();
            }
            List list8 = (List) this.b.getValue();
            if (list8 != null) {
                list8.clear();
            }
            if (list != null && !list.isEmpty()) {
                AbstractCollection abstractCollection = (AbstractCollection) this.a.getValue();
                if (abstractCollection != null) {
                    abstractCollection.addAll(list);
                }
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) this.a.getValue();
                if (linkedHashSet2 != null && (list3 = (List) this.b.getValue()) != null) {
                    list3.addAll(new ArrayList(linkedHashSet2));
                    return;
                }
                return;
            }
            return;
        }
        this.d.clear();
        this.e = null;
        this.g = null;
        List list9 = (List) this.b.getValue();
        if (list9 != null) {
            list9.clear();
        }
        if (list == null || list.isEmpty() || (list2 = (List) this.b.getValue()) == null) {
            return;
        }
        list2.addAll(list);
    }

    public final int gl1(String subChannel, List list, boolean z) {
        Intrinsics.checkNotNullParameter(subChannel, "subChannel");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(this.f);
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj;
                mutableSet.add(baseFlowFeed);
                if (baseFlowFeed.getFeedType() == 995) {
                    this.f.clear();
                    this.f.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) mutableSet));
                    if (i2 == list.size()) {
                        this.d.put(subChannel, new ArrayList(this.f));
                    }
                    return i2;
                }
                i = i2;
            }
        }
        if (z) {
            this.f.clear();
            this.f.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) mutableSet));
            this.d.put(subChannel, new ArrayList(this.f));
            return -1;
        }
        return -1;
    }
}
