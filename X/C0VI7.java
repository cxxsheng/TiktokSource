package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.service.IVerificationService;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VI7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VI7 implements IVerificationService, InterfaceC796550V6k, ByteXGenericLifecycleObserver {
    public LifecycleOwner a;
    public C0VI9 b;

    @Override // com.ss.android.ugc.aweme.account.service.IVerificationService
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC796550V6k
    public final void LLJ(int i, String str) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleHelpersKt.LIZJ(this.a, this);
        this.a = null;
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IVerificationService
    public final boolean LIZJ() {
        Boolean enableHighRiskRebindAlert;
        try {
            enableHighRiskRebindAlert = C01Z8.LIZIZ.LIZ.getEnableHighRiskRebindAlert();
            Intrinsics.checkNotNull(enableHighRiskRebindAlert);
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.set15", "genahigrisreb3ale", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        if (enableHighRiskRebindAlert.booleanValue()) {
            if (LIZLLL(null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IVerificationService
    public final boolean LIZLLL(String str) {
        List<String> listEmptyList;
        if ((str == null || str.length() <= 0) && ((str = C800460VLl.LIZ().getPhoneCountryCode()) == null || str.length() <= 0)) {
            str = "";
        }
        String str2 = String.format("+%s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        if (str.length() > 0 && str2.length() > 0) {
            try {
                listEmptyList = C01Z8.LIZIZ.LIZ.getAwemeHighRiskAreaCode();
                Intrinsics.checkNotNull(listEmptyList);
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.set15", "ghigrisarecod", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.contains(str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0117  */
    @Override // com.ss.android.ugc.aweme.account.service.IVerificationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C0VI8 r12) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VI7.LIZ(X.0VI8):void");
    }

    public final void LJ(int i, int i2, Bundle data) {
        C0VI9 c0vi9;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 16 && (c0vi9 = this.b) != null) {
            if (i2 == 1) {
                c0vi9.LIZ(data);
            } else {
                c0vi9.LIZIZ(data, data.getString(PushMessageHelper.ERROR_MESSAGE));
            }
        }
    }
}
