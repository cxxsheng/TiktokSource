package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WH3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WH3 extends ViewModel {
    public final IPermissionKeeperBusinessService a;
    public final MutableLiveData<List<C824490WFw>> b;
    public final MutableLiveData c;
    public final ArrayList<C824490WFw> d;
    public final String e;

    public C0WH3(String str) {
        this.e = str;
        IPermissionKeeperBusinessService iPermissionKeeperBusinessServiceLIZ = PermissionKeeperBusinessService.LIZ();
        Intrinsics.checkExpressionValueIsNotNull(iPermissionKeeperBusinessServiceLIZ, "ServiceManager.get().get…inessService::class.java)");
        this.a = iPermissionKeeperBusinessServiceLIZ;
        MutableLiveData<List<C824490WFw>> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.d = new ArrayList<>();
    }
}
