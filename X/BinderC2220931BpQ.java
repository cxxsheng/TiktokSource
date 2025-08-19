package X;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.storage.service.ExtendSystemCleanService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class BinderC2220931BpQ extends AbstractBinderC2220961BpT {
    public final /* synthetic */ ExtendSystemCleanService a;

    public BinderC2220931BpQ(ExtendSystemCleanService extendSystemCleanService) {
        this.a = extendSystemCleanService;
    }

    @Override // X.AbstractBinderC2220961BpT, android.os.Binder
    public final boolean onTransact(int i, Parcel data, Parcel parcel, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 1598968902) {
            ExtendSystemCleanService extendSystemCleanService = this.a;
            extendSystemCleanService.getClass();
            try {
                int callingUid = Binder.getCallingUid();
                Context context = extendSystemCleanService.a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                if (!ExtendSystemCleanService.LIZIZ(context.getPackageManager().getNameForUid(callingUid))) {
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.se.ext19", "chpac", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return super.onTransact(i, data, parcel, i2);
    }
}
