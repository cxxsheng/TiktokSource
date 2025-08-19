package X;

import Y.AObjectS169S0100000_32;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598990rbS extends AbstractC1599010rbU<BusinessConfigure> {
    public LinkedList<BusinessConfigure> LIZJ;
    public MutableLiveData<Boolean> LIZLLL;
    public final AObjectS169S0100000_32 LJ;

    @Override // X.AbstractC1599010rbU
    public final Queue<BusinessConfigure> LJII() {
        LinkedList<BusinessConfigure> linkedList = this.LIZJ;
        if (linkedList == null) {
            return new LinkedList();
        }
        return linkedList;
    }

    @Override // X.AbstractC1599010rbU
    public final BusinessConfigure LJIIIZ() {
        LinkedList<BusinessConfigure> linkedList = this.LIZJ;
        if (linkedList != null) {
            return linkedList.pollFirst();
        }
        return null;
    }

    public final void LJIIJJI() {
        BusinessConfigure businessConfigurePollFirst;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        LinkedList<BusinessConfigure> linkedList = this.LIZJ;
        if (linkedList != null && !linkedList.isEmpty() && this.LIZ.LIZ()) {
            LinkedList<BusinessConfigure> linkedList2 = this.LIZJ;
            Long lValueOf = null;
            if (linkedList2 != null && (businessConfigurePollFirst = linkedList2.pollFirst()) != null) {
                this.LIZ.LIZIZ(businessConfigurePollFirst);
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                } else {
                    currentUserIdStr = null;
                }
                BusinessResourceConfigure businessResourceConfigure = businessConfigurePollFirst.resourceConfig;
                if (businessResourceConfigure != null && Long.valueOf(businessResourceConfigure.resourceId) != null) {
                    C651402Zh<String, Integer> c651402ZhLIZ = LivePluginProperties.BUSINESS_CONFIGURE_SHOW_TIME.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    if (currentUserIdStr == null) {
                        currentUserIdStr = "";
                    }
                    sb.append(currentUserIdStr);
                    sb.append('_');
                    BusinessResourceConfigure businessResourceConfigure2 = businessConfigurePollFirst.resourceConfig;
                    if (businessResourceConfigure2 != null) {
                        lValueOf = Long.valueOf(businessResourceConfigure2.resourceId);
                    }
                    sb.append(lValueOf);
                    c651402ZhLIZ.put(StringBuilderCache.release(sb), 1);
                }
                LJIIJJI();
            }
        }
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(BusinessConfigure danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        LinkedList<BusinessConfigure> linkedList = this.LIZJ;
        if (linkedList != null) {
            linkedList.addLast(danmaku);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598990rbS(C1598540raj danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LJ = new AObjectS169S0100000_32(this, 51);
    }
}
