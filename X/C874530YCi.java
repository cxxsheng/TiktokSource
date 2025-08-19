package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0YCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874530YCi {
    public static LynxContext LIZIZ(OpenDetailData openDetailData) {
        Integer sessionId;
        Context context;
        WeakReference<View> weakReference;
        View view;
        if (openDetailData == null || (sessionId = openDetailData.getSessionId()) == null) {
            return null;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(sessionId.intValue());
        if (c0yd0LIZIZ != null && (weakReference = c0yd0LIZIZ.LJ) != null && (view = weakReference.get()) != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof LynxContext)) {
            return null;
        }
        return (LynxContext) context;
    }

    public static C892520Yt5 LIZLLL(InterfaceC874540YCj interfaceC874540YCj) {
        IContextProvider provider;
        C892520Yt5 c892520Yt5 = (C892520Yt5) C524630Kb4.LIZ(interfaceC874540YCj.LIZLLL(), C892520Yt5.class);
        if (c892520Yt5 == null) {
            ContextProviderFactory contextProviderFactory = interfaceC874540YCj.getContextProviderFactory();
            if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(C892520Yt5.class)) != null) {
                return (C892520Yt5) provider.provideInstance();
            }
            return null;
        }
        return c892520Yt5;
    }

    public static void LJI(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        if (completionBlock != null) {
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0YDN.class)), null, 2, null);
        } else {
            if (interfaceC537170KvI == null) {
                return;
            }
            interfaceC537170KvI.onSuccess(new JSONObject());
        }
    }

    public static Context LIZ(InterfaceC874540YCj interfaceC874540YCj, OpenDetailData detailData) {
        Integer sessionId;
        C0YD0 c0yd0LIZIZ;
        WeakReference<View> weakReference;
        View view;
        Intrinsics.checkNotNullParameter(detailData, "detailData");
        Context context = (Context) C524630Kb4.LIZ(interfaceC874540YCj.LIZLLL(), Context.class);
        if (context == null) {
            ContextProviderFactory contextProviderFactory = interfaceC874540YCj.getContextProviderFactory();
            if (contextProviderFactory != null) {
                context = (Context) contextProviderFactory.provideInstance(Context.class);
            } else {
                context = null;
            }
        }
        if ((context instanceof Activity) || (context instanceof C1572290quO)) {
            return context;
        }
        C892520Yt5 c892520Yt5LIZ = interfaceC874540YCj.LIZ();
        if (c892520Yt5LIZ != null) {
            sessionId = Integer.valueOf(c892520Yt5LIZ.LIZIZ);
        } else {
            sessionId = detailData.getSessionId();
        }
        if (sessionId == null || (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(sessionId.intValue())) == null || (weakReference = c0yd0LIZIZ.LJ) == null || (view = weakReference.get()) == null) {
            return null;
        }
        return view.getContext();
    }

    public static void LJ(String msg, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (completionBlock != null) {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, msg, null, 4, null);
        } else {
            if (interfaceC537170KvI == null) {
                return;
            }
            interfaceC537170KvI.onFailed(0, msg);
        }
    }
}
