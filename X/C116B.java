package X;

import Y.AObjectS175S0100000_38;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116B, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116B {
    public final LifecycleOwner LIZ;
    public final MutableLiveData<List<UserLiteStruct>> LIZIZ = new MutableLiveData<>();
    public final LinkedHashMap<UserLiteStruct, Boolean> LIZJ = new LinkedHashMap<>();

    public final void LIZIZ() {
        LinkedHashMap<UserLiteStruct, Boolean> linkedHashMap = this.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<UserLiteStruct, Boolean> entry : linkedHashMap.entrySet()) {
            if (!entry.getValue().booleanValue()) {
                arrayList.add(entry.getKey());
            }
        }
        this.LIZIZ.postValue(arrayList);
    }

    public C116B(Fragment fragment) {
        this.LIZ = fragment;
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 247));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, new AObjectS175S0100000_38(this, 23));
        iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 248)), new AObjectS175S0100000_38(this, 24));
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS922S0100000_38(this, 249)), new AObjectS175S0100000_38(this, 25));
    }

    public final void LIZJ(Map.Entry<UserLiteStruct, Boolean> entry) {
        UserLiteStruct key = entry.getKey();
        boolean z = false;
        if ((key.getFollowStatus() != 1 && key.getFollowStatus() != 2) || StringExtKt.isNotNullOrEmpty(entry.getKey().getRemarkName()) || entry.getKey().isBlock) {
            z = true;
        }
        if (entry.getValue().booleanValue() != z) {
            entry.setValue(Boolean.valueOf(z));
            LIZIZ();
        }
    }

    public static Map.Entry LIZ(String str, LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (Intrinsics.areEqual(((User) entry.getKey()).getUid(), str)) {
                return entry;
            }
        }
        return null;
    }
}
