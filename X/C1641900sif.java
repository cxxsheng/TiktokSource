package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641900sif {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    public static final GiftExtraRepo LIZ() {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
        } else {
            objLJFF = null;
        }
        return (GiftExtraRepo) objLJFF;
    }

    public static final GiftDataStorageService LIZIZ() {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
        } else {
            objLJFF = null;
        }
        return (GiftDataStorageService) objLJFF;
    }

    public static final C1649250suW LIZJ() {
        Object objLJFF;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        } else {
            objLJFF = null;
        }
        return (C1649250suW) objLJFF;
    }

    @Deprecated(message = "请不要传入 scope", replaceWith = @ReplaceWith(expression = "getFacade()", imports = {}))
    public static final C1642720sjz LIZLLL() {
        Object objLJFF;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1642720sjz.class);
        } else {
            objLJFF = null;
        }
        return (C1642720sjz) objLJFF;
    }

    public static final C1642720sjz LJ() {
        Object objLJFF;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1642720sjz.class);
        } else {
            objLJFF = null;
        }
        return (C1642720sjz) objLJFF;
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1641900sif.class, "ENABLE_FIND_INNER_SCOPE_OPTIMIZE", "getENABLE_FIND_INNER_SCOPE_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("enable_find_inner_scope_optimize", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
