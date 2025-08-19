package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdBaseService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.18MW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18MW implements InterfaceC21574319Oo {
    public final /* synthetic */ C18MY LIZ;
    public final /* synthetic */ CompletionBlock<C18MU> LIZIZ;

    @Override // X.InterfaceC21574319Oo
    public final void LIZ(C969820bEf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IDrawRewardAdBaseService iDrawRewardAdBaseService = this.LIZ.d;
        if (iDrawRewardAdBaseService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Draw onError result: ");
            sb.append(params);
            iDrawRewardAdBaseService.LIZJ(StringBuilderCache.release(sb));
        }
        CompletionBlock<C18MU> completionBlock = this.LIZIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C18MU.class));
        C18MU c18mu = (C18MU) xBaseModelCreateXModel;
        c18mu.setErrorCode(params.LIZ);
        c18mu.setErrorMsg(params.LIZIZ);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    @Override // X.InterfaceC21574319Oo
    public final void LIZJ(C969820bEf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IDrawRewardAdBaseService iDrawRewardAdBaseService = this.LIZ.d;
        if (iDrawRewardAdBaseService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Draw onClose result: ");
            sb.append(params);
            iDrawRewardAdBaseService.LIZJ(StringBuilderCache.release(sb));
        }
        CompletionBlock<C18MU> completionBlock = this.LIZIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C18MU.class));
        C18MU c18mu = (C18MU) xBaseModelCreateXModel;
        c18mu.setErrorCode(params.LIZ);
        c18mu.setErrorMsg(params.LIZIZ);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public C18MW(C18MY c18my, CompletionBlock<C18MU> completionBlock) {
        this.LIZ = c18my;
        this.LIZIZ = completionBlock;
    }

    @Override // X.InterfaceC21574319Oo
    public final void LIZIZ(boolean z, C969820bEf params) throws Resources.NotFoundException {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        IDrawRewardAdBaseService iDrawRewardAdBaseService = this.LIZ.d;
        if (iDrawRewardAdBaseService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Draw onReward result: ");
            sb.append(params);
            iDrawRewardAdBaseService.LIZJ(StringBuilderCache.release(sb));
        }
        if (!z) {
            XBridgeMethodHelper xBridgeMethodHelper = XBridgeMethodHelper.INSTANCE;
            XContextProviderFactory contextProviderFactory = this.LIZ.getContextProviderFactory();
            if (contextProviderFactory != null) {
                context = (Context) contextProviderFactory.provideInstance(Context.class);
            } else {
                context = null;
            }
            xBridgeMethodHelper.getClass();
            Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
            if (activityLIZ != null || (activityLIZ = ActivityStack.getTopActivity()) != null) {
                String string = activityLIZ.getApplicationContext().getResources().getString(R.string.__res_0x7f1126b0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DmtToast.makeNeutralToast(activityLIZ.getApplicationContext(), string).show();
            }
        }
        CompletionBlock<C18MU> completionBlock = this.LIZIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C18MU.class));
        C18MU c18mu = (C18MU) xBaseModelCreateXModel;
        c18mu.setErrorCode(params.LIZ);
        c18mu.setErrorMsg(params.LIZIZ);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }
}
