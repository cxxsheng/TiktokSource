package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0srF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647220srF {
    public static final C971360bH9 LIZJ;
    public static final ReadOnlyProperty<Object, Boolean> LIZLLL;
    public static boolean LJ;
    public static final ConcurrentHashMap<String, String> LJFF;
    public final DataCenter LIZ;
    public final InterfaceC1530005s7 LIZIZ;

    static {
        C971360bH9 c971360bH9 = new C971360bH9();
        LIZJ = c971360bH9;
        C0Q60 c0q60 = new C0Q60("enable_gift_guest_user_json_cache", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        KProperty<?>[] kPropertyArr = C971360bH9.LIZ;
        ReadOnlyProperty<Object, Boolean> readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZLLL = readOnlyPropertyLIZ;
        LJ = readOnlyPropertyLIZ.getValue(c971360bH9, kPropertyArr[0]).booleanValue();
        LJFF = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x035a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            Method dump skipped, instructions count: 1782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1647220srF.LIZ():java.lang.String");
    }

    public final int LIZIZ(IBaseUser iBaseUser) {
        InterfaceC1530005s7 interfaceC1530005s7 = this.LIZIZ;
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) ScopeManager.LJFF(interfaceC1530005s7, GiftReceiverRepoService.class);
            if (giftReceiverRepoService != null) {
                if (C1641980sin.LJIIJJI(iBaseUser)) {
                    return 2;
                }
                if (giftReceiverRepoService.LJJI(4, iBaseUser)) {
                    return 3;
                }
                if (giftReceiverRepoService.LJJI(2, iBaseUser)) {
                    return 4;
                }
                if (giftReceiverRepoService.LJJI(1024, iBaseUser)) {
                    return 1;
                }
                if (giftReceiverRepoService.LJJI(8, iBaseUser)) {
                    return 5;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public C1647220srF(InterfaceC1530005s7 interfaceC1530005s7, DataCenter dataCenter) {
        this.LIZ = dataCenter;
        this.LIZIZ = interfaceC1530005s7;
    }
}
