package com.bytedance.android.annie.bridge.method.permission;

import X.AbstractC1411240mid;
import X.C1518560pVj;
import X.C1518580pVl;
import X.C1518730pW0;
import X.InterfaceC1518640pVr;
import X.InterfaceC1518690pVw;
import X.InterfaceC1518710pVy;
import X.InterfaceC1539310q3C;
import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.RequestPermissionParamModel;
import com.bytedance.android.annie.bridge.method.abs.RequestPermissionResultModel;
import com.bytedance.android.annie.bridge.method.permission.PermissionStatus;
import com.bytedance.android.annie.bridge.method.permission.RequestPermissionMethod;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RequestPermissionMethod extends AbstractC1411240mid<RequestPermissionParamModel, RequestPermissionResultModel> {
    public final IInnerHybridFragment a;
    public Lifecycle.Event b;
    public Context c;
    public final Lazy d;

    public RequestPermissionMethod(IInnerHybridFragment iInnerHybridFragment) {
        IInnerHybridFragment iInnerHybridFragment2 = this.a;
        if (iInnerHybridFragment2 != null) {
            iInnerHybridFragment2.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.0pVv
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    String string;
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (i == 200) {
                        RequestPermissionMethod requestPermissionMethod = this.LIZ;
                        RequestPermissionResultModel requestPermissionResultModel = new RequestPermissionResultModel();
                        requestPermissionResultModel.LIZ(RequestPermissionResultModel.Code.Success);
                        if (C1518730pW0.LJII(grantResults)) {
                            string = RequestPermissionResultModel.Status.Permitted.toString();
                        } else {
                            string = RequestPermissionResultModel.Status.Denied.toString();
                        }
                        requestPermissionResultModel.LIZJ(string);
                        requestPermissionResultModel.LIZIZ("Request Permission Success !");
                        requestPermissionMethod.finishWithResult(requestPermissionResultModel);
                    }
                }
            });
        }
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 6));
        this.a = iInnerHybridFragment;
    }

    public RequestPermissionMethod(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment != null) {
            iInnerHybridFragment.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.0pVv
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    String string;
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (i == 200) {
                        RequestPermissionMethod requestPermissionMethod = this.LIZ;
                        RequestPermissionResultModel requestPermissionResultModel = new RequestPermissionResultModel();
                        requestPermissionResultModel.LIZ(RequestPermissionResultModel.Code.Success);
                        if (C1518730pW0.LJII(grantResults)) {
                            string = RequestPermissionResultModel.Status.Permitted.toString();
                        } else {
                            string = RequestPermissionResultModel.Status.Denied.toString();
                        }
                        requestPermissionResultModel.LIZJ(string);
                        requestPermissionResultModel.LIZIZ("Request Permission Success !");
                        requestPermissionMethod.finishWithResult(requestPermissionResultModel);
                    }
                }
            });
        }
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 6));
        IInnerHybridFragment iInnerHybridFragment2 = (IInnerHybridFragment) providerFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment2 != null) {
            this.a = iInnerHybridFragment2;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        List<String> listLIZJ;
        PermissionStatus permissionStatus;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        RequestPermissionParamModel params = (RequestPermissionParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context.getContext();
        RequestPermissionParamModel.Permission permissionLIZ = params.LIZ();
        if (permissionLIZ == null) {
            RequestPermissionResultModel requestPermissionResultModel = new RequestPermissionResultModel();
            requestPermissionResultModel.LIZ(RequestPermissionResultModel.Code.InvalidParam);
            requestPermissionResultModel.LIZIZ("Illegal permission");
            finishWithResult(requestPermissionResultModel);
            return;
        }
        C1518560pVj c1518560pVj = Permission.Companion;
        String string = permissionLIZ.toString();
        c1518560pVj.getClass();
        Permission permissionLIZ2 = C1518560pVj.LIZ(string);
        if (permissionLIZ2 == Permission.UNKNOWN) {
            RequestPermissionResultModel requestPermissionResultModel2 = new RequestPermissionResultModel();
            requestPermissionResultModel2.LIZ(RequestPermissionResultModel.Code.InvalidParam);
            requestPermissionResultModel2.LIZIZ("Illegal permission");
            finishWithResult(requestPermissionResultModel2);
            return;
        }
        InterfaceC1518710pVy interfaceC1518710pVy = null;
        if (permissionLIZ2 == Permission.NOTIFICATION) {
            Map<String, InterfaceC1518640pVr> map = C1518730pW0.LIZ;
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context.context");
            if (C1518730pW0.LJI(context2)) {
                RequestPermissionResultModel requestPermissionResultModel3 = new RequestPermissionResultModel();
                requestPermissionResultModel3.LIZ(RequestPermissionResultModel.Code.Success);
                RequestPermissionResultModel.Status status = RequestPermissionResultModel.Status.Permitted;
                requestPermissionResultModel3.LIZIZ(status.toString());
                requestPermissionResultModel3.LIZJ(status.toString());
                finishWithResult(requestPermissionResultModel3);
                return;
            }
            Context context3 = context.getContext();
            if ((context3 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context3) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.addObserver((LifecycleObserver) this.d.getValue());
            }
            Context context4 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context.context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context4, C1518730pW0.LIZIZ(context4));
            return;
        }
        if (permissionLIZ2 == Permission.LOCATION) {
            Map<String, InterfaceC1518640pVr> map2 = C1518730pW0.LIZ;
            Context context5 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "context.context");
            if (C1518730pW0.LJIIIIZZ(context5) && ContextCompat.checkSelfPermission(context5, "android.permission.ACCESS_COARSE_LOCATION") != -1 && ContextCompat.checkSelfPermission(context5, "android.permission.ACCESS_FINE_LOCATION") != -1) {
                permissionStatus = PermissionStatus.PERMITTED;
            } else {
                permissionStatus = PermissionStatus.DENIED;
            }
            if (permissionStatus != PermissionStatus.PERMITTED && permissionStatus != PermissionStatus.DENIED) {
                if (!(context.getContext() instanceof Activity)) {
                    return;
                }
                if (this.a == null) {
                    interfaceC1518710pVy = new InterfaceC1518710pVy() { // from class: X.0pVu
                        @Override // X.InterfaceC1518710pVy
                        public final void onResult(boolean z, Map<String, ? extends PermissionStatus> result) {
                            Activity activity;
                            Intrinsics.checkNotNullParameter(result, "result");
                            if (z) {
                                RequestPermissionMethod requestPermissionMethod = this.LIZ;
                                RequestPermissionResultModel requestPermissionResultModel4 = new RequestPermissionResultModel();
                                requestPermissionResultModel4.LIZ(RequestPermissionResultModel.Code.Success);
                                requestPermissionResultModel4.LIZJ(RequestPermissionResultModel.Status.Permitted.toString());
                                requestPermissionResultModel4.LIZIZ("permission is allGranted");
                                requestPermissionMethod.finishWithResult(requestPermissionResultModel4);
                                return;
                            }
                            Object obj2 = context;
                            if ((obj2 instanceof FragmentActivity) && (activity = (Activity) obj2) != null && (!ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_COARSE_LOCATION") || !ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION"))) {
                                RequestPermissionMethod requestPermissionMethod2 = this.LIZ;
                                RequestPermissionResultModel requestPermissionResultModel5 = new RequestPermissionResultModel();
                                requestPermissionResultModel5.LIZ(RequestPermissionResultModel.Code.Success);
                                requestPermissionResultModel5.LIZJ(RequestPermissionResultModel.Status.Denied.toString());
                                requestPermissionResultModel5.LIZIZ("permission is DENIED");
                                requestPermissionMethod2.finishWithResult(requestPermissionResultModel5);
                                return;
                            }
                            RequestPermissionMethod requestPermissionMethod3 = this.LIZ;
                            RequestPermissionResultModel requestPermissionResultModel6 = new RequestPermissionResultModel();
                            requestPermissionResultModel6.LIZ(RequestPermissionResultModel.Code.Success);
                            requestPermissionResultModel6.LIZJ(RequestPermissionResultModel.Status.Undetermined.toString());
                            requestPermissionResultModel6.LIZIZ("permission is UNDETERMINED");
                            requestPermissionMethod3.finishWithResult(requestPermissionResultModel6);
                        }
                    };
                }
                InterfaceC1518690pVw interfaceC1518690pVw = (InterfaceC1518690pVw) Annie.LJIIIZ(InterfaceC1518690pVw.class, "host");
                Context context6 = context.getContext();
                Intrinsics.checkNotNull(context6, "null cannot be cast to non-null type android.app.Activity");
                interfaceC1518690pVw.LJJIJL((Activity) context6, this.a, interfaceC1518710pVy, "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
                return;
            }
            RequestPermissionResultModel requestPermissionResultModel4 = new RequestPermissionResultModel();
            requestPermissionResultModel4.LIZ(RequestPermissionResultModel.Code.Success);
            String lowerCase = permissionStatus.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            requestPermissionResultModel4.LIZJ(lowerCase);
            String lowerCase2 = permissionStatus.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            requestPermissionResultModel4.LIZIZ(lowerCase2);
            finishWithResult(requestPermissionResultModel4);
            return;
        }
        int i = C1518580pVl.LIZ[permissionLIZ2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    listLIZJ = permissionLIZ2.getPermission();
                } else {
                    listLIZJ = C1518730pW0.LIZLLL();
                }
            } else {
                listLIZJ = C1518730pW0.LJFF();
            }
        } else {
            listLIZJ = C1518730pW0.LIZJ();
        }
        InterfaceC1518690pVw interfaceC1518690pVw2 = (InterfaceC1518690pVw) Annie.LJIIIZ(InterfaceC1518690pVw.class, "host");
        Context context7 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "context.context");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listLIZJ) {
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (interfaceC1518690pVw2.isPermissionAllGranted(context7, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            RequestPermissionResultModel requestPermissionResultModel5 = new RequestPermissionResultModel();
            requestPermissionResultModel5.LIZ(RequestPermissionResultModel.Code.Success);
            RequestPermissionResultModel.Status status2 = RequestPermissionResultModel.Status.Permitted;
            requestPermissionResultModel5.LIZJ(status2.toString());
            requestPermissionResultModel5.LIZIZ(status2.toString());
            finishWithResult(requestPermissionResultModel5);
            return;
        }
        Context context8 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "context.context");
        Intrinsics.checkNotNullExpressionValue(context.getBizKey(), "context.bizKey");
        if (!(context8 instanceof Activity)) {
            return;
        }
        InterfaceC1518690pVw interfaceC1518690pVw3 = (InterfaceC1518690pVw) Annie.LJIIIZ(InterfaceC1518690pVw.class, "host");
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment == null) {
            interfaceC1518710pVy = new InterfaceC1518710pVy() { // from class: X.0pVt
                @Override // X.InterfaceC1518710pVy
                public final void onResult(boolean z, Map<String, ? extends PermissionStatus> result) {
                    String string2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    RequestPermissionMethod requestPermissionMethod = this.LIZ;
                    RequestPermissionResultModel requestPermissionResultModel6 = new RequestPermissionResultModel();
                    requestPermissionResultModel6.LIZ(RequestPermissionResultModel.Code.Success);
                    if (z) {
                        string2 = RequestPermissionResultModel.Status.Permitted.toString();
                    } else {
                        Iterator it = ((LinkedHashMap) result).values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next() == PermissionStatus.UNDETERMINED) {
                                    string2 = RequestPermissionResultModel.Status.Undetermined.toString();
                                    break;
                                }
                            } else {
                                string2 = RequestPermissionResultModel.Status.Denied.toString();
                                break;
                            }
                        }
                    }
                    requestPermissionResultModel6.LIZJ(string2);
                    requestPermissionResultModel6.LIZIZ("Request Permission Success !");
                    requestPermissionMethod.finishWithResult(requestPermissionResultModel6);
                }
            };
        }
        Activity activity = (Activity) context8;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : listLIZJ) {
            if (obj3 != null) {
                arrayList2.add(obj3);
            }
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        interfaceC1518690pVw3.LJJIJL(activity, iInnerHybridFragment, interfaceC1518710pVy, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }
}
