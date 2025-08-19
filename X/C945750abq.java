package X;

import com.bytedance.android.live.profile.api.IProfileService;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0abq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945750abq {
    public static final Set<InterfaceC945740abp> LIZ;

    static {
        InterfaceC945740abp commentJsFactory;
        InterfaceC945740abp rechargeJsFactory;
        HashSet hashSet = new HashSet();
        LIZ = hashSet;
        IRechargeServiceExternal iRechargeServiceExternal = (IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class);
        if (iRechargeServiceExternal != null && (rechargeJsFactory = iRechargeServiceExternal.getRechargeJsFactory()) != null) {
            hashSet.add(rechargeJsFactory);
        }
        ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
        if (iCommentService != null && (commentJsFactory = iCommentService.getCommentJsFactory()) != null) {
            hashSet.add(commentJsFactory);
        }
        hashSet.add(((IProfileService) ServiceManager.LJIIJ(IProfileService.class)).getLiveProfileJsFactory());
    }
}
