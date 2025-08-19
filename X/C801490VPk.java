package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0VPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801490VPk extends C0VG2 {
    public final /* synthetic */ C0VPV c;
    public final /* synthetic */ C801500VPl d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ C0VQK f;
    public final /* synthetic */ Context g;
    public final /* synthetic */ Bundle h;

    @Override // X.AbstractC795540V2n
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final void LJFF(C795340V1t c795340V1t) throws JSONException {
        C810030VjK afterUser;
        C0VPV c0vpv = this.c;
        if (c0vpv.LIZLLL) {
            c0vpv.LIZIZ = System.currentTimeMillis();
        }
        AccountLog.LIZJ("AccountSwitcher", "switchVcdAccount onSuccess");
        AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
        String strLJIIIZ = this.d.LJIIIZ();
        accountSwitcher.getClass();
        AccountSwitcher.LJI(strLJIIIZ);
        C800370VLc.LIZJ(c795340V1t, this.e, this.f);
        C0VQ1.LIZ.LIZIZ("switch account successfully");
        C801640VPz.LIZIZ(0, this.d.LIZ(), 0, "", this.e.getString("enter_from"));
        if (c795340V1t != null) {
            afterUser = c795340V1t.LIZ;
        } else {
            afterUser = null;
        }
        if (afterUser instanceof C810030VjK) {
            MultiAccountsDataManager multiAccountsDataManager = MultiAccountsDataManager.LIZ;
            Intrinsics.checkNotNullParameter(afterUser, "afterUser");
            C801500VPl c801500VPlLIZ = C0VQS.LIZ(afterUser);
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) MultiAccountsDataManager.LIZJ);
            mutableList.remove(c801500VPlLIZ.LJIIIZ());
            mutableList.add(0, c801500VPlLIZ.LJIIIZ());
            C801500VPl c801500VPl = (C801500VPl) ((LinkedHashMap) MultiAccountsDataManager.LIZLLL).get(c801500VPlLIZ.LJIIIZ());
            if (c801500VPl != null) {
                c801500VPlLIZ.LJIJ(c801500VPl.LJIIJ());
                c801500VPlLIZ.LJIIZILJ(c801500VPl.LJI());
                c801500VPlLIZ.LJIILIIL(c801500VPl.LIZIZ());
            }
            MultiAccountsDataManager.LIZLLL.put(String.valueOf(afterUser.LIZ), c801500VPlLIZ);
            MultiAccountsDataManager.LIZJ = mutableList;
            MultiAccountsDataManager.LIZ.getClass();
            MultiAccountsDataManager.LJIIIZ(c801500VPlLIZ);
            MultiAccountsDataManager.LJIIIIZZ(MultiAccountsDataManager.LIZJ);
        }
        EventBusWrapper.post(new C0VQN());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013f  */
    @Override // X.AbstractC795540V2n
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C795340V1t r10, int r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C801490VPk.LIZLLL(X.0V1t, int):void");
    }

    public C801490VPk(C0VPV c0vpv, C801500VPl c801500VPl, Bundle bundle, C801520VPn c801520VPn, Context context, Bundle bundle2) {
        this.c = c0vpv;
        this.d = c801500VPl;
        this.e = bundle;
        this.f = c801520VPn;
        this.g = context;
        this.h = bundle2;
    }
}
