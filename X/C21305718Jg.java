package X;

import Y.ACallableS137S0200000_44;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.ReadCalendarEventResultModel;
import com.bytedance.android.annie.bridge.method.permission.PermissionStatus;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21305718Jg extends AbstractC1411210mia<C1414210mnQ, ReadCalendarEventResultModel> {
    public final IInnerHybridFragment a;
    public C1414210mnQ b;
    public ContentResolver c;

    public C21305718Jg(IInnerHybridFragment iInnerHybridFragment) {
        IInnerHybridFragment iInnerHybridFragment2 = this.a;
        if (iInnerHybridFragment2 != null) {
            iInnerHybridFragment2.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.18Jh
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (C1518730pW0.LJII(grantResults)) {
                        C21305718Jg c21305718Jg = this.LIZ;
                        C1414210mnQ c1414210mnQ = c21305718Jg.b;
                        if (c1414210mnQ != null && c21305718Jg.c != null) {
                            Intrinsics.checkNotNull(c1414210mnQ);
                            ContentResolver contentResolver = this.LIZ.c;
                            Intrinsics.checkNotNull(contentResolver);
                            c21305718Jg.LJIIIIZZ(c1414210mnQ, contentResolver);
                            return;
                        }
                        ReadCalendarEventResultModel readCalendarEventResultModel = new ReadCalendarEventResultModel();
                        readCalendarEventResultModel.LIZIZ(ReadCalendarEventResultModel.Code.Failed);
                        readCalendarEventResultModel.LJ("read calendar failed");
                        c21305718Jg.finishWithResult(readCalendarEventResultModel);
                        return;
                    }
                    C21305718Jg c21305718Jg2 = this.LIZ;
                    ReadCalendarEventResultModel readCalendarEventResultModel2 = new ReadCalendarEventResultModel();
                    readCalendarEventResultModel2.LIZIZ(ReadCalendarEventResultModel.Code.NoPermission);
                    readCalendarEventResultModel2.LJ("user denied permission");
                    c21305718Jg2.finishWithResult(readCalendarEventResultModel2);
                }
            });
        }
        this.a = iInnerHybridFragment;
    }

    public C21305718Jg(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment != null) {
            iInnerHybridFragment.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.18Jh
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (C1518730pW0.LJII(grantResults)) {
                        C21305718Jg c21305718Jg = this.LIZ;
                        C1414210mnQ c1414210mnQ = c21305718Jg.b;
                        if (c1414210mnQ != null && c21305718Jg.c != null) {
                            Intrinsics.checkNotNull(c1414210mnQ);
                            ContentResolver contentResolver = this.LIZ.c;
                            Intrinsics.checkNotNull(contentResolver);
                            c21305718Jg.LJIIIIZZ(c1414210mnQ, contentResolver);
                            return;
                        }
                        ReadCalendarEventResultModel readCalendarEventResultModel = new ReadCalendarEventResultModel();
                        readCalendarEventResultModel.LIZIZ(ReadCalendarEventResultModel.Code.Failed);
                        readCalendarEventResultModel.LJ("read calendar failed");
                        c21305718Jg.finishWithResult(readCalendarEventResultModel);
                        return;
                    }
                    C21305718Jg c21305718Jg2 = this.LIZ;
                    ReadCalendarEventResultModel readCalendarEventResultModel2 = new ReadCalendarEventResultModel();
                    readCalendarEventResultModel2.LIZIZ(ReadCalendarEventResultModel.Code.NoPermission);
                    readCalendarEventResultModel2.LJ("user denied permission");
                    c21305718Jg2.finishWithResult(readCalendarEventResultModel2);
                }
            });
        }
        IInnerHybridFragment iInnerHybridFragment2 = (IInnerHybridFragment) providerFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment2 != null) {
            this.a = iInnerHybridFragment2;
        }
    }

    public final void LJIIIIZZ(C1414210mnQ c1414210mnQ, ContentResolver contentResolver) {
        Single.fromCallable(new ACallableS137S0200000_44(c1414210mnQ, contentResolver, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 4), new AConsumerS131S0100000_44(this, 4));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1518710pVy interfaceC1518710pVy;
        final C1414210mnQ params = (C1414210mnQ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final ContentResolver contentResolver = context.getContext().getContentResolver();
        if (contentResolver == null) {
            ReadCalendarEventResultModel readCalendarEventResultModel = new ReadCalendarEventResultModel();
            readCalendarEventResultModel.LIZIZ(ReadCalendarEventResultModel.Code.Failed);
            readCalendarEventResultModel.LJ("try to obtain contentResolver, but got a null");
            finishWithResult(readCalendarEventResultModel);
            return;
        }
        this.b = params;
        this.c = contentResolver;
        InterfaceC1518690pVw interfaceC1518690pVw = (InterfaceC1518690pVw) Annie.LJIIIZ(InterfaceC1518690pVw.class, "host");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        if (interfaceC1518690pVw.isPermissionAllGranted(context2, "android.permission.READ_CALENDAR")) {
            LJIIIIZZ(params, contentResolver);
            return;
        }
        Activity activityLIZ = C21305918Ji.LIZ(context.getContext());
        if (activityLIZ == null) {
            return;
        }
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment == null) {
            interfaceC1518710pVy = new InterfaceC1518710pVy() { // from class: X.18Jc
                @Override // X.InterfaceC1518710pVy
                public final void onResult(boolean z, Map<String, ? extends PermissionStatus> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        C21305718Jg c21305718Jg = this.LIZ;
                        C1414210mnQ c1414210mnQ = params;
                        ContentResolver contentResolver2 = contentResolver;
                        Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                        c21305718Jg.LJIIIIZZ(c1414210mnQ, contentResolver2);
                        return;
                    }
                    Iterator it = ((LinkedHashMap) result).values().iterator();
                    while (it.hasNext()) {
                        if (it.next() == PermissionStatus.DENIED) {
                            C21305718Jg c21305718Jg2 = this.LIZ;
                            ReadCalendarEventResultModel readCalendarEventResultModel2 = new ReadCalendarEventResultModel();
                            readCalendarEventResultModel2.LIZIZ(ReadCalendarEventResultModel.Code.NoPermission);
                            readCalendarEventResultModel2.LJ("user denied permission");
                            c21305718Jg2.finishWithResult(readCalendarEventResultModel2);
                            return;
                        }
                    }
                    C21305718Jg c21305718Jg3 = this.LIZ;
                    ReadCalendarEventResultModel readCalendarEventResultModel3 = new ReadCalendarEventResultModel();
                    readCalendarEventResultModel3.LIZIZ(ReadCalendarEventResultModel.Code.NoPermission);
                    readCalendarEventResultModel3.LJ("user rejected permission");
                    c21305718Jg3.finishWithResult(readCalendarEventResultModel3);
                }
            };
        } else {
            interfaceC1518710pVy = null;
        }
        interfaceC1518690pVw.LJJIJL(activityLIZ, iInnerHybridFragment, interfaceC1518710pVy, "android.permission.READ_CALENDAR");
    }
}
