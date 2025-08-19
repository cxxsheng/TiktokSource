package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1DtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274311DtK extends LogicComponent<InterfaceC383470Ety> implements InterfaceC429750GmQ, InterfaceC429680GmJ, InterfaceC383470Ety, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C2274311DtK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public final Activity getActivity() {
        return (Activity) this.e.getValue(this, f[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2274311DtK.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C2274311DtK.class, "context", "getContext()Landroid/content/Context;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C2274311DtK.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        Intent intent = (Intent) this.a.LJII(null, Intent.class);
        String stringExtra = intent.getStringExtra("backurl");
        if (intent.getSerializableExtra("micro_app_info") != null) {
            Serializable serializableExtra = intent.getSerializableExtra("micro_app_info");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel");
            MicroAppModel microAppModel = (MicroAppModel) serializableExtra;
            if (microAppModel.isCanMoveMiniAppToFront()) {
                ((C2319361Fjn) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMiniAppService()).LIZ(microAppModel.getAppId(), microAppModel.getSchema());
            }
        }
        int intExtra = intent.getIntExtra("translation_type", 0);
        if (!TextUtils.isEmpty(stringExtra) && intent.getSerializableExtra("micro_app_info") == null && !TextUtils.isEmpty(stringExtra) && !TextUtils.equals("__BACKURL__", stringExtra)) {
            try {
                Uri uri = Uri.parse(stringExtra);
                Intent intent2 = new Intent();
                intent2.setData(uri);
                intent2.setAction("android.intent.action.VIEW");
                intent2.addCategory("android.intent.category.BROWSABLE");
                intent2.setComponent(null);
                intent2.setSelector(null);
                getActivity().startActivityIfNeeded(intent2, -1);
                getActivity().moveTaskToBack(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.com273", "bactthiapp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        switch (intExtra) {
            case 3:
                C0RRW.LIZ(getActivity(), 3);
                break;
            case 5:
                C0RRW.LIZ(getActivity(), 5);
                break;
            case 6:
                C0RRW.LIZ(getActivity(), 6);
                break;
            case 7:
                C0RRW.LIZ(getActivity(), 7);
                break;
            case 8:
                C0RRW.LIZ(getActivity(), 8);
                break;
            case 9:
                C0RRW.LIZ(getActivity(), 9);
                break;
        }
    }

    public C2274311DtK(ObjectContainer diContainer, InterfaceC688480Qsl registerApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(registerApi, "registerApi");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZ(diContainer, Context.class);
        this.e = C680170QfM.LIZ(diContainer, Activity.class);
        registerApi.O4().LIZIZ(this);
        registerApi.lI().LIZIZ(this);
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        if (i == 1002 && i2 == -1) {
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = f;
            if (((ShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).k4 != null) {
                z = true;
            } else {
                z = false;
            }
            if (intent != null && intent.getExtras() != null && !z) {
                Intent intent2 = new Intent();
                intent2.setClass((Context) this.d.getValue(this, kPropertyArr[1]), ((C20786516Fo) C2317371Fga.LIZJ).LJ());
                intent2.addFlags(67108864);
                Bundle extras = intent.getExtras();
                Intrinsics.checkNotNull(extras);
                intent2.putExtras(extras);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getActivity(), intent2);
            }
            C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(getActivity());
        }
        return false;
    }
}
