package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.GroupDetailApi;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.EnterGroupLimitParams;
import com.ss.android.ugc.aweme.im.service.model.MenuItem;
import com.ss.android.ugc.aweme.im.service.model.SwitchType;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832920xgl extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<GroupSettingsMenuResponse> b = new MutableLiveData<>();
    public EnterGroupLimitParams c;

    public final String al1(String str) {
        GroupSettingsMenuResponse value;
        List<C1832960xgp> menuList;
        if (str == null || (value = this.b.getValue()) == null || (menuList = value.getMenuList()) == null) {
            return null;
        }
        for (C1832960xgp c1832960xgp : menuList) {
            if (Intrinsics.areEqual(c1832960xgp.LJ(), str)) {
                String strLIZ = c1832960xgp.LIZ();
                if (strLIZ == null) {
                    return c1832960xgp.LIZIZ();
                }
                return strLIZ;
            }
            List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
            if (listLIZJ != null) {
                for (C1832960xgp c1832960xgp2 : listLIZJ) {
                    if (Intrinsics.areEqual(c1832960xgp2.LJ(), str)) {
                        String strLIZ2 = c1832960xgp2.LIZ();
                        if (strLIZ2 != null) {
                            return strLIZ2;
                        }
                        return c1832960xgp2.LIZIZ();
                    }
                }
            }
        }
        return null;
    }

    public final void bl1(String str, String str2) {
        List<C1832960xgp> menuList;
        GroupSettingsMenuResponse value = this.b.getValue();
        if (value != null && (menuList = value.getMenuList()) != null) {
            for (C1832960xgp c1832960xgp : menuList) {
                if (Intrinsics.areEqual(c1832960xgp.LJ(), str)) {
                    c1832960xgp.LJIILIIL(str2);
                    return;
                }
                List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
                if (listLIZJ != null) {
                    for (C1832960xgp c1832960xgp2 : listLIZJ) {
                        if (Intrinsics.areEqual(c1832960xgp2.LJ(), str)) {
                            c1832960xgp2.LJIILIIL(str2);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void cl1(String str, List list) {
        List<C1832960xgp> menuList;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(list, "list");
        GroupSettingsMenuResponse value = this.b.getValue();
        if (value != null && (menuList = value.getMenuList()) != null) {
            Iterator<T> it = menuList.iterator();
            loop0: while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1832960xgp c1832960xgp = (C1832960xgp) next;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(c1832960xgp.LJ(), ((Pair) it2.next()).getFirst())) {
                            break loop0;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1832960xgp c1832960xgp2 = (C1832960xgp) next;
            if (c1832960xgp2 != null) {
                C1833040xgx c1833040xgxLJIIIZ = c1832960xgp2.LJIIIZ();
                if (c1833040xgxLJIIIZ != null) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        Object first = pair.getFirst();
                        String str2 = (String) pair.getSecond();
                        List<C1832960xgp> listLJ = c1833040xgxLJIIIZ.LJ();
                        if (listLJ != null) {
                            Iterator<T> it4 = listLJ.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next2 = it4.next();
                                    if (Intrinsics.areEqual(((C1832960xgp) next2).LJ(), first)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            C1832960xgp c1832960xgp3 = (C1832960xgp) next2;
                            if (c1832960xgp3 != null) {
                                c1832960xgp3.LJIILIIL(str2);
                            }
                        }
                    }
                }
                c1832960xgp2.LJIILIIL(str);
            }
        }
    }

    public final void Yk1(int i, final long j, String str) {
        Integer numValueOf;
        String strLJJLIIIJLLLLLLLZ;
        Long lSafeToLong;
        int iLongValue;
        this.a.setValue(Boolean.TRUE);
        final Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        if (str != null) {
            iLongValue = Integer.parseInt(str);
        } else if (conversationLJI != null && (strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJI)) != null && (lSafeToLong = IMExtKt.safeToLong(strLJJLIIIJLLLLLLLZ)) != null) {
            iLongValue = (int) lSafeToLong.longValue();
        } else {
            numValueOf = null;
            GroupDetailApi.LIZ.getClass();
            C1831510xeU.LIZJ(GroupDetailApi.Companion.LIZIZ.getValue().getGroupSettingsMenuResponse(j, i, numValueOf).retryWhen(new C1358480lLX()), new ApiObserver<GroupSettingsMenuResponse>() { // from class: X.0xgn
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    this.d.a.setValue(Boolean.FALSE);
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(GroupSettingsMenuResponse groupSettingsMenuResponse) {
                    ArrayList arrayList;
                    boolean z;
                    HashSet<MenuItem> selectItemSet;
                    HashSet<MenuItem> selectItemSet2;
                    List<C1832960xgp> menuList;
                    GroupSettingsMenuResponse groupSettingsMenuResponse2 = groupSettingsMenuResponse;
                    EnterGroupLimitParams enterGroupLimitParams = this.d.c;
                    boolean z2 = false;
                    if (enterGroupLimitParams != null && (selectItemSet2 = enterGroupLimitParams.getSelectItemSet()) != null) {
                        Iterator<MenuItem> it = selectItemSet2.iterator();
                        while (it.hasNext()) {
                            MenuItem next = it.next();
                            if (groupSettingsMenuResponse2 != null && (menuList = groupSettingsMenuResponse2.getMenuList()) != null) {
                                int i2 = 0;
                                for (Object obj : menuList) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    C1832960xgp c1832960xgp = (C1832960xgp) obj;
                                    if (Intrinsics.areEqual(next.getKey(), c1832960xgp.LJ())) {
                                        c1832960xgp.LJIILIIL(next.getValue());
                                    }
                                    List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
                                    if (listLIZJ != null) {
                                        int i4 = 0;
                                        for (Object obj2 : listLIZJ) {
                                            int i5 = i4 + 1;
                                            if (i4 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            C1832960xgp c1832960xgp2 = (C1832960xgp) obj2;
                                            if (Intrinsics.areEqual(next.getKey(), c1832960xgp2.LJ())) {
                                                c1832960xgp2.LJIILIIL(next.getValue());
                                            }
                                            i4 = i5;
                                        }
                                    }
                                    i2 = i3;
                                }
                            }
                        }
                    }
                    EnterGroupLimitParams enterGroupLimitParams2 = this.d.c;
                    if (enterGroupLimitParams2 != null && (selectItemSet = enterGroupLimitParams2.getSelectItemSet()) != null) {
                        selectItemSet.clear();
                    }
                    long j2 = j;
                    Conversation conversation = conversationLJI;
                    ArrayList arrayList2 = new ArrayList();
                    GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                    if (GroupConfigsManager.LLFF(conversation)) {
                        C1832970xgq c1832970xgq = new C1832970xgq();
                        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                        String strValueOf = String.valueOf(j2);
                        Keva keva = c1754050vdYLJ.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_disable_adv_join");
                        sb.append(strValueOf);
                        if (keva.getInt(StringBuilderCache.release(sb), -1) == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1832970xgq.LJFF = z;
                        c1832970xgq.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f1140f2));
                        c1832970xgq.LJI = SwitchType.DISABLE_ADV;
                        arrayList2.add(c1832970xgq);
                    }
                    if (GroupConfigsManager.LLFFF(conversation)) {
                        C1832970xgq c1832970xgq2 = new C1832970xgq();
                        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                        String strValueOf2 = String.valueOf(j2);
                        Keva keva2 = c1754050vdYLJ2.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("key_disable_hufen_join");
                        sb2.append(strValueOf2);
                        if (keva2.getInt(StringBuilderCache.release(sb2), -1) == 0) {
                            z2 = true;
                        }
                        c1832970xgq2.LJFF = z2;
                        c1832970xgq2.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f1140f3));
                        String strLIZ = C0FEA.LIZ(R.string.__res_0x7f1140f4);
                        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                        c1832970xgq2.LJ = strLIZ;
                        c1832970xgq2.LJI = SwitchType.DISABLE_HUFEN;
                        arrayList2.add(c1832970xgq2);
                    }
                    if (!arrayList2.isEmpty()) {
                        List<C1832960xgp> menuList2 = null;
                        if (groupSettingsMenuResponse2 != null) {
                            menuList2 = groupSettingsMenuResponse2.getMenuList();
                        }
                        if ((menuList2 instanceof ArrayList) && (arrayList = (ArrayList) menuList2) != null) {
                            C1832960xgp c1832960xgp3 = new C1832960xgp();
                            c1832960xgp3.LJIIZILJ(arrayList2);
                            c1832960xgp3.LJIILLIIL();
                            c1832960xgp3.LJIILL(C0FEA.LIZ(R.string.__res_0x7f1140f5));
                            arrayList.add(c1832960xgp3);
                        }
                    }
                    this.d.b.setValue(groupSettingsMenuResponse2);
                    this.d.a.setValue(Boolean.FALSE);
                }
            }, null);
        }
        numValueOf = Integer.valueOf(iLongValue);
        GroupDetailApi.LIZ.getClass();
        C1831510xeU.LIZJ(GroupDetailApi.Companion.LIZIZ.getValue().getGroupSettingsMenuResponse(j, i, numValueOf).retryWhen(new C1358480lLX()), new ApiObserver<GroupSettingsMenuResponse>() { // from class: X.0xgn
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                this.d.a.setValue(Boolean.FALSE);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupSettingsMenuResponse groupSettingsMenuResponse) {
                ArrayList arrayList;
                boolean z;
                HashSet<MenuItem> selectItemSet;
                HashSet<MenuItem> selectItemSet2;
                List<C1832960xgp> menuList;
                GroupSettingsMenuResponse groupSettingsMenuResponse2 = groupSettingsMenuResponse;
                EnterGroupLimitParams enterGroupLimitParams = this.d.c;
                boolean z2 = false;
                if (enterGroupLimitParams != null && (selectItemSet2 = enterGroupLimitParams.getSelectItemSet()) != null) {
                    Iterator<MenuItem> it = selectItemSet2.iterator();
                    while (it.hasNext()) {
                        MenuItem next = it.next();
                        if (groupSettingsMenuResponse2 != null && (menuList = groupSettingsMenuResponse2.getMenuList()) != null) {
                            int i2 = 0;
                            for (Object obj : menuList) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1832960xgp c1832960xgp = (C1832960xgp) obj;
                                if (Intrinsics.areEqual(next.getKey(), c1832960xgp.LJ())) {
                                    c1832960xgp.LJIILIIL(next.getValue());
                                }
                                List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
                                if (listLIZJ != null) {
                                    int i4 = 0;
                                    for (Object obj2 : listLIZJ) {
                                        int i5 = i4 + 1;
                                        if (i4 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        C1832960xgp c1832960xgp2 = (C1832960xgp) obj2;
                                        if (Intrinsics.areEqual(next.getKey(), c1832960xgp2.LJ())) {
                                            c1832960xgp2.LJIILIIL(next.getValue());
                                        }
                                        i4 = i5;
                                    }
                                }
                                i2 = i3;
                            }
                        }
                    }
                }
                EnterGroupLimitParams enterGroupLimitParams2 = this.d.c;
                if (enterGroupLimitParams2 != null && (selectItemSet = enterGroupLimitParams2.getSelectItemSet()) != null) {
                    selectItemSet.clear();
                }
                long j2 = j;
                Conversation conversation = conversationLJI;
                ArrayList arrayList2 = new ArrayList();
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LLFF(conversation)) {
                    C1832970xgq c1832970xgq = new C1832970xgq();
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    String strValueOf = String.valueOf(j2);
                    Keva keva = c1754050vdYLJ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_disable_adv_join");
                    sb.append(strValueOf);
                    if (keva.getInt(StringBuilderCache.release(sb), -1) == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1832970xgq.LJFF = z;
                    c1832970xgq.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f1140f2));
                    c1832970xgq.LJI = SwitchType.DISABLE_ADV;
                    arrayList2.add(c1832970xgq);
                }
                if (GroupConfigsManager.LLFFF(conversation)) {
                    C1832970xgq c1832970xgq2 = new C1832970xgq();
                    C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                    String strValueOf2 = String.valueOf(j2);
                    Keva keva2 = c1754050vdYLJ2.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key_disable_hufen_join");
                    sb2.append(strValueOf2);
                    if (keva2.getInt(StringBuilderCache.release(sb2), -1) == 0) {
                        z2 = true;
                    }
                    c1832970xgq2.LJFF = z2;
                    c1832970xgq2.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f1140f3));
                    String strLIZ = C0FEA.LIZ(R.string.__res_0x7f1140f4);
                    Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                    c1832970xgq2.LJ = strLIZ;
                    c1832970xgq2.LJI = SwitchType.DISABLE_HUFEN;
                    arrayList2.add(c1832970xgq2);
                }
                if (!arrayList2.isEmpty()) {
                    List<C1832960xgp> menuList2 = null;
                    if (groupSettingsMenuResponse2 != null) {
                        menuList2 = groupSettingsMenuResponse2.getMenuList();
                    }
                    if ((menuList2 instanceof ArrayList) && (arrayList = (ArrayList) menuList2) != null) {
                        C1832960xgp c1832960xgp3 = new C1832960xgp();
                        c1832960xgp3.LJIIZILJ(arrayList2);
                        c1832960xgp3.LJIILLIIL();
                        c1832960xgp3.LJIILL(C0FEA.LIZ(R.string.__res_0x7f1140f5));
                        arrayList.add(c1832960xgp3);
                    }
                }
                this.d.b.setValue(groupSettingsMenuResponse2);
                this.d.a.setValue(Boolean.FALSE);
            }
        }, null);
    }
}
