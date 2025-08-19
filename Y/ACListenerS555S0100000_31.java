package Y;

import X.C1507740pEH;
import X.InterfaceC1503550p7W;
import X.InterfaceC1503590p7a;
import X.InterfaceC1503670p7i;
import X.InterfaceC1503770p7s;
import X.InterfaceC1504170p8W;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.AlertMethod;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.results.XShowModalMethodResultModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class ACListenerS555S0100000_31 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS555S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$10(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS555S0100000_31.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$2(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aCListenerS555S0100000_31.l0;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onFailed(0, "cancel");
        }
    }

    public static final void onClick$0(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        AlertMethod alertMethod = (AlertMethod) aCListenerS555S0100000_31.l0;
        alertMethod.getClass();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        alertMethod.finishWithResult(new C1507740pEH(true, AlertMethod.ActionType.CONFIRM));
    }

    public static final void onClick$1(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        AlertMethod alertMethod = (AlertMethod) aCListenerS555S0100000_31.l0;
        alertMethod.getClass();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        alertMethod.finishWithResult(new C1507740pEH(false, AlertMethod.ActionType.CANCEL));
    }

    public static final void onClick$11(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        CompletionBlock completionBlock = (CompletionBlock) aCListenerS555S0100000_31.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503550p7W.class));
        ((InterfaceC1503550p7W) xBaseModelCreateXModel).setAction("cancel");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public static final void onClick$12(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        CompletionBlock completionBlock = (CompletionBlock) aCListenerS555S0100000_31.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503550p7W.class));
        ((InterfaceC1503550p7W) xBaseModelCreateXModel).setAction("confirm");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public static final void onClick$13(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        InterfaceC1503770p7s interfaceC1503770p7s = (InterfaceC1503770p7s) aCListenerS555S0100000_31.l0;
        XShowModalMethodResultModel xShowModalMethodResultModel = new XShowModalMethodResultModel();
        xShowModalMethodResultModel.LIZ = "cancel";
        interfaceC1503770p7s.LIZ(xShowModalMethodResultModel, "");
    }

    public static final void onClick$14(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        InterfaceC1503770p7s interfaceC1503770p7s = (InterfaceC1503770p7s) aCListenerS555S0100000_31.l0;
        XShowModalMethodResultModel xShowModalMethodResultModel = new XShowModalMethodResultModel();
        xShowModalMethodResultModel.LIZ = "confirm";
        interfaceC1503770p7s.LIZ(xShowModalMethodResultModel, "");
    }

    public static final void onClick$4(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        InterfaceC1503670p7i interfaceC1503670p7i = (InterfaceC1503670p7i) aCListenerS555S0100000_31.l0;
        com.bytedance.ies.xbridge.ui.model.XShowModalMethodResultModel xShowModalMethodResultModel = new com.bytedance.ies.xbridge.ui.model.XShowModalMethodResultModel();
        xShowModalMethodResultModel.LIZ = "cancel";
        interfaceC1503670p7i.LIZ(xShowModalMethodResultModel, "");
    }

    public static final void onClick$5(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        InterfaceC1503670p7i interfaceC1503670p7i = (InterfaceC1503670p7i) aCListenerS555S0100000_31.l0;
        com.bytedance.ies.xbridge.ui.model.XShowModalMethodResultModel xShowModalMethodResultModel = new com.bytedance.ies.xbridge.ui.model.XShowModalMethodResultModel();
        xShowModalMethodResultModel.LIZ = "confirm";
        interfaceC1503670p7i.LIZ(xShowModalMethodResultModel, "");
    }

    public static final void onClick$6(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        com.bytedance.ies.xbridge.model.idl.CompletionBlock completionBlock = (com.bytedance.ies.xbridge.model.idl.CompletionBlock) aCListenerS555S0100000_31.l0;
        com.bytedance.ies.xbridge.model.idl.XBaseModel xBaseModelCreateXModel = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel((KClass<com.bytedance.ies.xbridge.model.idl.XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503590p7a.class));
        ((InterfaceC1503590p7a) xBaseModelCreateXModel).setAction("cancel");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public static final void onClick$7(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        com.bytedance.ies.xbridge.model.idl.CompletionBlock completionBlock = (com.bytedance.ies.xbridge.model.idl.CompletionBlock) aCListenerS555S0100000_31.l0;
        com.bytedance.ies.xbridge.model.idl.XBaseModel xBaseModelCreateXModel = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel((KClass<com.bytedance.ies.xbridge.model.idl.XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503590p7a.class));
        ((InterfaceC1503590p7a) xBaseModelCreateXModel).setAction("confirm");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public static final void onClick$8(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock completionBlock = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aCListenerS555S0100000_31.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1504170p8W.class);
        ((InterfaceC1504170p8W) xBaseModelCreateXModel).setAction("confirm");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public static final void onClick$9(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock completionBlock = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aCListenerS555S0100000_31.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1504170p8W.class);
        ((InterfaceC1504170p8W) xBaseModelCreateXModel).setAction("cancel");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public static final void onClick$3(ACListenerS555S0100000_31 aCListenerS555S0100000_31, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(((ContextWrapper) ((LivePoiDialogForAnchor) aCListenerS555S0100000_31.l0).getMContext()).getPackageName());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) ((LivePoiDialogForAnchor) aCListenerS555S0100000_31.l0).getMContext(), new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb))));
    }
}
