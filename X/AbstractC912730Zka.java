package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceError;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC912730Zka implements InterfaceC912680ZkV {
    public volatile ServiceState a = ServiceState.UNINITIALIZED;
    public final C638730Oui b = new C638730Oui();
    public String c;

    public int LJJ() {
        return 5;
    }

    public abstract String LJJI();

    public abstract boolean LJJII();

    public abstract boolean LJJIII();

    public abstract boolean LJJIIJ();

    public abstract boolean LJJIIJZLJL();

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0GvR] */
    @Override // X.InterfaceC912680ZkV
    public final C435340GvR getServiceId() {
        final String strLJJI = LJJI();
        return new Object(strLJJI) { // from class: X.0GvR
            public final String LIZ;
            public final String LIZIZ;
            public final String LIZJ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C435340GvR)) {
                    return false;
                }
                C435340GvR c435340GvR = (C435340GvR) obj;
                return Intrinsics.areEqual(this.LIZ, c435340GvR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c435340GvR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c435340GvR.LIZJ);
            }

            public final int hashCode() {
                return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append('_');
                sb.append(this.LIZIZ);
                sb.append('_');
                sb.append(this.LIZJ);
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(strLJJI, "type");
                this.LIZ = strLJJI;
                this.LIZIZ = "1.0";
                this.LIZJ = "default";
            }
        };
    }

    @Override // X.InterfaceC912680ZkV
    public final void LIZLLL(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ServiceState serviceState = ServiceState.ACTIVATING;
        if (!LJIL(serviceState)) {
            ServiceError serviceError = ServiceError.INVALID_STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot activate service from state: ");
            sb.append(this.a);
            callback.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb), null));
            return;
        }
        this.a = serviceState;
        try {
            if (LJJII()) {
                this.a = ServiceState.ACTIVE;
                callback.invoke(new C912740Zkb("Service activated successfully", 2));
            } else {
                this.a = ServiceState.INITIALIZED;
                callback.invoke(new C912690ZkW(ServiceError.ACTIVATION_FAILED, "Service activation implementation failed", null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.BaseAnchorService", "act13", "java/lang/Exception", ProfileManager.VERSION);
            this.a = ServiceState.ERROR;
            ServiceError serviceError2 = ServiceError.ACTIVATION_FAILED;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception during service activation: ");
            sb2.append(e.getMessage());
            callback.invoke(new C912690ZkW(serviceError2, StringBuilderCache.release(sb2), e));
        }
    }

    @Override // X.InterfaceC912680ZkV
    public final void LJIIJ(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ServiceState serviceState = ServiceState.DEACTIVATING;
        if (!LJIL(serviceState)) {
            ServiceError serviceError = ServiceError.INVALID_STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot deactivate service from state: ");
            sb.append(this.a);
            callback.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb), null));
            return;
        }
        this.a = serviceState;
        try {
            if (LJJIII()) {
                this.a = ServiceState.DEACTIVATED;
                callback.invoke(new C912740Zkb("Service deactivated successfully", 2));
            } else {
                this.a = ServiceState.ACTIVE;
                callback.invoke(new C912690ZkW(ServiceError.DEACTIVATION_FAILED, "Service deactivation implementation failed", null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.BaseAnchorService", "deactivate", "java/lang/Exception", ProfileManager.VERSION);
            this.a = ServiceState.ERROR;
            ServiceError serviceError2 = ServiceError.DEACTIVATION_FAILED;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception during service deactivation: ");
            sb2.append(e.getMessage());
            callback.invoke(new C912690ZkW(serviceError2, StringBuilderCache.release(sb2), e));
        }
    }

    @Override // X.InterfaceC912680ZkV
    public final void LJIILIIL(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ServiceState serviceState = ServiceState.DESTROYING;
        if (!LJIL(serviceState)) {
            ServiceError serviceError = ServiceError.INVALID_STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot destroy service from state: ");
            sb.append(this.a);
            callback.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb), null));
            return;
        }
        this.a = serviceState;
        try {
            if (LJJIIJ()) {
                this.a = ServiceState.DESTROYED;
                callback.invoke(new C912740Zkb("Service destroyed successfully", 2));
            } else {
                this.a = ServiceState.ERROR;
                callback.invoke(new C912690ZkW(ServiceError.DESTRUCTION_FAILED, "Service destruction implementation failed", null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.BaseAnchorService", "des", "java/lang/Exception", ProfileManager.VERSION);
            this.a = ServiceState.ERROR;
            ServiceError serviceError2 = ServiceError.DESTRUCTION_FAILED;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception during service destruction: ");
            sb2.append(e.getMessage());
            callback.invoke(new C912690ZkW(serviceError2, StringBuilderCache.release(sb2), e));
        }
    }

    public final boolean LJIL(ServiceState targetState) {
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        switch (C912720ZkZ.LIZ[this.a.ordinal()]) {
            case 1:
                if (targetState == ServiceState.INITIALIZING) {
                    return true;
                }
                return false;
            case 2:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.INITIALIZED, ServiceState.ERROR}).contains(targetState);
            case 3:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.ACTIVATING, ServiceState.DESTROYING}).contains(targetState);
            case 4:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.ACTIVE, ServiceState.ERROR, ServiceState.INITIALIZED}).contains(targetState);
            case 5:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.DEACTIVATING, ServiceState.DESTROYING}).contains(targetState);
            case 6:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.DEACTIVATED, ServiceState.ERROR, ServiceState.ACTIVE}).contains(targetState);
            case 7:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.ACTIVATING, ServiceState.DESTROYING}).contains(targetState);
            case 8:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.DESTROYED, ServiceState.ERROR}).contains(targetState);
            case 9:
                return false;
            case 10:
                return SetsKt__SetsKt.setOf((Object[]) new ServiceState[]{ServiceState.DESTROYING, ServiceState.INITIALIZING}).contains(targetState);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Pair<Boolean, String> LJJIFFI(byte[] compressedStream) {
        int i;
        String strLIZ;
        Intrinsics.checkNotNullParameter(compressedStream, "compressedStream");
        System.currentTimeMillis();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        boolean zLIZIZ = true;
        options2.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(compressedStream, 0, compressedStream.length, options2);
        Pair pair = TuplesKt.to(Integer.valueOf(options2.outHeight), Integer.valueOf(options2.outWidth));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (iIntValue <= 8 && iIntValue2 <= 8) {
            i = 1;
        } else {
            int i2 = iIntValue / 2;
            int i3 = iIntValue2 / 2;
            i = 1;
            while (i2 / i >= 8 && i3 / i >= 8) {
                i *= 2;
            }
        }
        options.inSampleSize = i;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(compressedStream, 0, compressedStream.length, options);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
            strLIZ = null;
        } else {
            strLIZ = C0LBL.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
        }
        String str = this.c;
        if (str != null && strLIZ != null) {
            Intrinsics.checkNotNull(str);
            zLIZIZ = C0LBL.LIZIZ(LJJ(), str, strLIZ);
        }
        return new Pair<>(Boolean.valueOf(zLIZIZ), strLIZ);
    }

    @Override // X.InterfaceC912680ZkV
    public final void initialize(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ServiceState serviceState = ServiceState.INITIALIZING;
        if (!LJIL(serviceState)) {
            ServiceError serviceError = ServiceError.INVALID_STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot initialize service from state: ");
            sb.append(this.a);
            callback.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb), null));
            return;
        }
        this.a = serviceState;
        try {
            if (LJJIIJZLJL()) {
                this.a = ServiceState.INITIALIZED;
                callback.invoke(new C912740Zkb("Service initialized successfully", 2));
            } else {
                this.a = ServiceState.ERROR;
                callback.invoke(new C912690ZkW(ServiceError.INITIALIZATION_FAILED, "Service initialization implementation failed", null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.BaseAnchorService", "ini", "java/lang/Exception", ProfileManager.VERSION);
            this.a = ServiceState.ERROR;
            ServiceError serviceError2 = ServiceError.INITIALIZATION_FAILED;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception during service initialization: ");
            sb2.append(e.getMessage());
            callback.invoke(new C912690ZkW(serviceError2, StringBuilderCache.release(sb2), e));
        }
    }
}
