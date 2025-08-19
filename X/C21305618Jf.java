package X;

import Y.ACallableS71S0300000_44;
import Y.AConsumerS147S0300000_44;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.CreateCalendarEventResultModel;
import com.bytedance.android.annie.bridge.method.permission.PermissionStatus;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21305618Jf extends AbstractC1411110miQ<C18JV, CreateCalendarEventResultModel> {
    public final IInnerHybridFragment a;
    public C18JV b;
    public ContentResolver c;

    public C21305618Jf(IInnerHybridFragment iInnerHybridFragment) {
        IInnerHybridFragment iInnerHybridFragment2 = this.a;
        if (iInnerHybridFragment2 != null) {
            iInnerHybridFragment2.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.18Je
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (C1518730pW0.LJII(grantResults)) {
                        C21305618Jf c21305618Jf = this.LIZ;
                        C18JV c18jv = c21305618Jf.b;
                        if (c18jv != null && c21305618Jf.c != null) {
                            Intrinsics.checkNotNull(c18jv);
                            ContentResolver contentResolver = this.LIZ.c;
                            Intrinsics.checkNotNull(contentResolver);
                            c21305618Jf.LJIIIIZZ(c18jv, contentResolver);
                            return;
                        }
                        CreateCalendarEventResultModel createCalendarEventResultModel = new CreateCalendarEventResultModel();
                        createCalendarEventResultModel.LIZ(CreateCalendarEventResultModel.Code.Failed);
                        createCalendarEventResultModel.LIZIZ("create calendar failed!");
                        c21305618Jf.finishWithResult(createCalendarEventResultModel);
                        return;
                    }
                    C21305618Jf c21305618Jf2 = this.LIZ;
                    CreateCalendarEventResultModel createCalendarEventResultModel2 = new CreateCalendarEventResultModel();
                    createCalendarEventResultModel2.LIZ(CreateCalendarEventResultModel.Code.NoPermission);
                    createCalendarEventResultModel2.LIZIZ("user denied permission");
                    c21305618Jf2.finishWithResult(createCalendarEventResultModel2);
                }
            });
        }
        this.a = iInnerHybridFragment;
    }

    public C21305618Jf(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment != null) {
            iInnerHybridFragment.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.18Je
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (C1518730pW0.LJII(grantResults)) {
                        C21305618Jf c21305618Jf = this.LIZ;
                        C18JV c18jv = c21305618Jf.b;
                        if (c18jv != null && c21305618Jf.c != null) {
                            Intrinsics.checkNotNull(c18jv);
                            ContentResolver contentResolver = this.LIZ.c;
                            Intrinsics.checkNotNull(contentResolver);
                            c21305618Jf.LJIIIIZZ(c18jv, contentResolver);
                            return;
                        }
                        CreateCalendarEventResultModel createCalendarEventResultModel = new CreateCalendarEventResultModel();
                        createCalendarEventResultModel.LIZ(CreateCalendarEventResultModel.Code.Failed);
                        createCalendarEventResultModel.LIZIZ("create calendar failed!");
                        c21305618Jf.finishWithResult(createCalendarEventResultModel);
                        return;
                    }
                    C21305618Jf c21305618Jf2 = this.LIZ;
                    CreateCalendarEventResultModel createCalendarEventResultModel2 = new CreateCalendarEventResultModel();
                    createCalendarEventResultModel2.LIZ(CreateCalendarEventResultModel.Code.NoPermission);
                    createCalendarEventResultModel2.LIZIZ("user denied permission");
                    c21305618Jf2.finishWithResult(createCalendarEventResultModel2);
                }
            });
        }
        IInnerHybridFragment iInnerHybridFragment2 = (IInnerHybridFragment) providerFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment2 != null) {
            this.a = iInnerHybridFragment2;
        }
    }

    public final void LJIIIIZZ(C18JV c18jv, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS71S0300000_44(this, c18jv, contentResolver, 0)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS147S0300000_44(this, c18jv, contentResolver, 0), new Consumer() { // from class: X.04YX
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        }), "private fun dispatchActi… /* onError */ {})\n\n    }");
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1518710pVy interfaceC1518710pVy;
        final C18JV params = (C18JV) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final ContentResolver contentResolver = context.getContext().getContentResolver();
        if (contentResolver == null) {
            CreateCalendarEventResultModel createCalendarEventResultModel = new CreateCalendarEventResultModel();
            createCalendarEventResultModel.LIZ(CreateCalendarEventResultModel.Code.Failed);
            createCalendarEventResultModel.LIZIZ("try to obtain contentResolver, but got a null");
            finishWithResult(createCalendarEventResultModel);
            return;
        }
        this.b = params;
        this.c = contentResolver;
        String[] strArr = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
        InterfaceC1518690pVw interfaceC1518690pVw = (InterfaceC1518690pVw) Annie.LJIIIZ(InterfaceC1518690pVw.class, "host");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        if (interfaceC1518690pVw.isPermissionAllGranted(context2, (String[]) Arrays.copyOf(strArr, 2))) {
            LJIIIIZZ(params, contentResolver);
            return;
        }
        if (this.a == null) {
            interfaceC1518710pVy = new InterfaceC1518710pVy() { // from class: X.18Jd
                @Override // X.InterfaceC1518710pVy
                public final void onResult(boolean z, Map<String, ? extends PermissionStatus> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        C21305618Jf c21305618Jf = this.LIZ;
                        C18JV c18jv = params;
                        ContentResolver contentResolver2 = contentResolver;
                        Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                        c21305618Jf.LJIIIIZZ(c18jv, contentResolver2);
                        return;
                    }
                    Iterator it = ((LinkedHashMap) result).values().iterator();
                    while (it.hasNext()) {
                        if (it.next() == PermissionStatus.DENIED) {
                            C21305618Jf c21305618Jf2 = this.LIZ;
                            CreateCalendarEventResultModel createCalendarEventResultModel2 = new CreateCalendarEventResultModel();
                            createCalendarEventResultModel2.LIZ(CreateCalendarEventResultModel.Code.NoPermission);
                            createCalendarEventResultModel2.LIZIZ("user denied permission");
                            c21305618Jf2.finishWithResult(createCalendarEventResultModel2);
                            return;
                        }
                    }
                    C21305618Jf c21305618Jf3 = this.LIZ;
                    CreateCalendarEventResultModel createCalendarEventResultModel3 = new CreateCalendarEventResultModel();
                    createCalendarEventResultModel3.LIZ(CreateCalendarEventResultModel.Code.NoPermission);
                    createCalendarEventResultModel3.LIZIZ("user rejected permission");
                    c21305618Jf3.finishWithResult(createCalendarEventResultModel3);
                }
            };
        } else {
            interfaceC1518710pVy = null;
        }
        Activity activityLIZ = C21305918Ji.LIZ(context.getContext());
        if (activityLIZ == null) {
            return;
        }
        interfaceC1518690pVw.LJJIJL(activityLIZ, this.a, interfaceC1518710pVy, (String[]) Arrays.copyOf(strArr, 2));
    }
}
