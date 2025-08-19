package Y;

import X.C0VNK;
import X.C0VNL;
import X.C0VO9;
import X.InterfaceC800920VNf;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* loaded from: classes13.dex */
public class AContinuationS93S1100000_19 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS93S1100000_19 aContinuationS93S1100000_19, Task task) {
        C0VNK c0vnk = (C0VNK) aContinuationS93S1100000_19.l1;
        c0vnk.f2335t = false;
        String str = aContinuationS93S1100000_19.s0;
        InterfaceC800920VNf interfaceC800920VNf = c0vnk.b;
        if (interfaceC800920VNf != null) {
            interfaceC800920VNf.onSuccess(str);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS93S1100000_19 aContinuationS93S1100000_19, Task task) {
        C0VNL c0vnl = (C0VNL) aContinuationS93S1100000_19.l1;
        c0vnl.o = false;
        String str = aContinuationS93S1100000_19.s0;
        InterfaceC800920VNf interfaceC800920VNf = c0vnl.b;
        if (interfaceC800920VNf != null) {
            interfaceC800920VNf.onSuccess(str);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS93S1100000_19 aContinuationS93S1100000_19, Task task) {
        PhoneLoginMethod phoneLoginMethod;
        if (C0VO9.LJ(task) && (!LoginMethodManager.LIZJ.isEmpty())) {
            List<BaseLoginMethod> list = LoginMethodManager.LIZJ;
            String str = aContinuationS93S1100000_19.s0;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                BaseLoginMethod baseLoginMethod = (BaseLoginMethod) obj;
                if (TextUtils.equals(baseLoginMethod.getUid(), str) && (baseLoginMethod instanceof PhoneLoginMethod)) {
                    arrayList.add(obj);
                }
            }
            PhoneNumberUtil.PhoneNumber phoneNumber = (PhoneNumberUtil.PhoneNumber) aContinuationS93S1100000_19.l1;
            String str2 = aContinuationS93S1100000_19.s0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BaseLoginMethod baseLoginMethod2 = (BaseLoginMethod) it.next();
                if ((baseLoginMethod2 instanceof PhoneLoginMethod) && (phoneLoginMethod = (PhoneLoginMethod) baseLoginMethod2) != null) {
                    phoneLoginMethod.updatePhoneNumber(phoneNumber);
                    ((ConcurrentHashMap) LoginMethodManager.LIZLLL).put(str2, phoneNumber);
                }
            }
            LoginMethodManager.LIZ.getClass();
            LoginMethodManager.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public AContinuationS93S1100000_19(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
