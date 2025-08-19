package X;

import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.base.CreateChatGroupResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311450C2q extends AbstractC311460C2r<C311470C2s, CreateChatGroupResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Object next;
        C311470C2s params = (C311470C2s) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ALogger.i("LiveCreateChatGroupMethod", "invoke");
        Integer numLIZ = params.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke ktv group,type=");
            sb.append(params.LIZIZ());
            ALogger.i("LiveCreateChatGroupMethod", StringBuilderCache.release(sb));
            Integer numLIZIZ = params.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iKtvService.createKtvGroup(context2);
                return;
            }
            Integer numLIZIZ2 = params.LIZIZ();
            if (numLIZIZ2 == null || numLIZIZ2.intValue() != 2) {
                return;
            }
            List<? extends ILinkmicSetting> value = IInteractService.linkMicSettings.getValue();
            Integer numValueOf = null;
            if (value != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ILinkmicSetting) next).getKey() == 56) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) next;
                if (iLinkmicSetting != null) {
                    numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
                }
            }
            CreateChatGroupResultModel createChatGroupResultModel = new CreateChatGroupResultModel();
            createChatGroupResultModel.LIZ(String.valueOf(numValueOf));
            finishWithResult(createChatGroupResultModel);
        }
    }
}
