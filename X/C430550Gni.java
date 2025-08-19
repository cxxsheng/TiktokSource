package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430550Gni extends ViewModel {
    public final MutableLiveData<List<CoCreatorModel>> a;
    public final MutableLiveData b;

    public C430550Gni() {
        MutableLiveData<List<CoCreatorModel>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public final List<CoCreatorModel> cl1() {
        List list = (List) this.b.getValue();
        if (list != null && !list.isEmpty() && list.size() > 1) {
            return list.subList(1, list.size());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static int al1(int i, List roleList) {
        Intrinsics.checkNotNullParameter(roleList, "roleList");
        Iterator it = roleList.iterator();
        while (it.hasNext()) {
            CoCreatorRoleStruct coCreatorRoleStruct = (CoCreatorRoleStruct) it.next();
            if (coCreatorRoleStruct.LIZIZ() == i) {
                Integer numLIZJ = coCreatorRoleStruct.LIZJ();
                if (numLIZJ != null) {
                    return numLIZJ.intValue();
                }
                return -1;
            }
        }
        return -1;
    }

    public final int bl1(int i, List<CoCreatorRoleStruct> roleList) {
        Intrinsics.checkNotNullParameter(roleList, "roleList");
        int iAl1 = al1(i, roleList);
        if (iAl1 < 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List<CoCreatorModel> value = this.a.getValue();
        int i2 = 0;
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (((CoCreatorModel) it.next()).getRoleId() == i) {
                    i2++;
                }
            }
        }
        return iAl1 - i2;
    }

    public static boolean Zk1(List list, List list2) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CoCreatorModel coCreatorModel = (CoCreatorModel) it.next();
            Integer numValueOf = Integer.valueOf(coCreatorModel.getRoleId());
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(coCreatorModel.getRoleId()));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap.put(numValueOf, Integer.valueOf(iIntValue + 1));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                CoCreatorRoleStruct coCreatorRoleStruct = (CoCreatorRoleStruct) it2.next();
                if (coCreatorModel.getRoleId() == coCreatorRoleStruct.LIZIZ()) {
                    Integer numLIZJ = coCreatorRoleStruct.LIZJ();
                    if (numLIZJ != null) {
                        iIntValue2 = numLIZJ.intValue();
                    } else {
                        iIntValue2 = UserPublishActiveness.INVALID_VALUE;
                    }
                    Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(coCreatorModel.getRoleId()));
                    if (num2 != null) {
                        iIntValue3 = num2.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    if (iIntValue2 < iIntValue3) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void Yk1(List<CoCreatorModel> users, List<CoCreatorRoleStruct> roleList, Function0<Unit> failCallBack) {
        List<CoCreatorModel> arrayList;
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(roleList, "roleList");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        List<CoCreatorModel> value = this.a.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.addAll(users);
        if (!Zk1(arrayList, roleList)) {
            failCallBack.invoke();
        } else {
            this.a.setValue(arrayList);
        }
    }
}
