package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.BulletContainerWithDataViewModel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZP {
    public static final Object LIZ(ImDynamicPatch imDynamicPatch, FragmentActivity fragmentActivity, String conversationId, String messageId) {
        Intrinsics.checkNotNullParameter(imDynamicPatch, "<this>");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (fragmentActivity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity is null, get fail! cid: ");
            sb.append(conversationId);
            sb.append(", mid: ");
            sb.append(messageId);
            IMLog.i(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get: activity: ");
        sb2.append(fragmentActivity);
        sb2.append(", cid:");
        sb2.append(conversationId);
        sb2.append(", mid: ");
        sb2.append(messageId);
        IMLog.i(StringBuilderCache.release(sb2));
        BulletContainerWithDataViewModel bulletContainerWithDataViewModel = (BulletContainerWithDataViewModel) IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService().LJIIIIZZ(fragmentActivity).get(BulletContainerWithDataViewModel.class);
        bulletContainerWithDataViewModel.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mid: ");
        sb3.append(messageId);
        IMLog.i("withData", StringBuilderCache.release(sb3));
        return ((HashMap) bulletContainerWithDataViewModel.a.getValue()).get(messageId);
    }

    public static final void LIZIZ(ImDynamicPatch imDynamicPatch, FragmentActivity fragmentActivity, String conversationId, String messageId, InterfaceC1095170eUq withData) {
        Intrinsics.checkNotNullParameter(imDynamicPatch, "<this>");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(withData, "withData");
        if (fragmentActivity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity is null, set fail! cid: ");
            sb.append(conversationId);
            sb.append(", mid: ");
            sb.append(messageId);
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set: activity: ");
        sb2.append(fragmentActivity);
        sb2.append(", cid:");
        sb2.append(conversationId);
        sb2.append(", mid: ");
        sb2.append(messageId);
        IMLog.i(StringBuilderCache.release(sb2));
        BulletContainerWithDataViewModel bulletContainerWithDataViewModel = (BulletContainerWithDataViewModel) IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService().LJIIIIZZ(fragmentActivity).get(BulletContainerWithDataViewModel.class);
        bulletContainerWithDataViewModel.getClass();
        ((HashMap) bulletContainerWithDataViewModel.a.getValue()).put(messageId, withData);
    }
}
