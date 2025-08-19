package X;

import Y.ACallableS137S0200000_44;
import Y.AConsumerS131S0100000_44;
import Y.AConsumerS289S0200000_44;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.DeleteCalendarEventResultModel;
import com.bytedance.android.annie.bridge.method.permission.PermissionStatus;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21306118Jk extends AbstractC1411120miR<C21306418Jn, DeleteCalendarEventResultModel> {
    public final IInnerHybridFragment a;
    public C21306418Jn b;
    public ContentResolver c;

    public C21306118Jk(IInnerHybridFragment iInnerHybridFragment) {
        IInnerHybridFragment iInnerHybridFragment2 = this.a;
        if (iInnerHybridFragment2 != null) {
            iInnerHybridFragment2.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.18Jm
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (C1518730pW0.LJII(grantResults)) {
                        C21306118Jk c21306118Jk = this.LIZ;
                        C21306418Jn c21306418Jn = c21306118Jk.b;
                        if (c21306418Jn != null && c21306118Jk.c != null) {
                            Intrinsics.checkNotNull(c21306418Jn);
                            ContentResolver contentResolver = this.LIZ.c;
                            Intrinsics.checkNotNull(contentResolver);
                            c21306118Jk.LJIIIIZZ(c21306418Jn, contentResolver);
                            return;
                        }
                        DeleteCalendarEventResultModel deleteCalendarEventResultModel = new DeleteCalendarEventResultModel();
                        deleteCalendarEventResultModel.LIZ(DeleteCalendarEventResultModel.Code.Failed);
                        deleteCalendarEventResultModel.LIZIZ("delete failed.");
                        c21306118Jk.finishWithResult(deleteCalendarEventResultModel);
                        return;
                    }
                    C21306118Jk c21306118Jk2 = this.LIZ;
                    DeleteCalendarEventResultModel deleteCalendarEventResultModel2 = new DeleteCalendarEventResultModel();
                    deleteCalendarEventResultModel2.LIZ(DeleteCalendarEventResultModel.Code.NoPermission);
                    deleteCalendarEventResultModel2.LIZIZ("user denied permission");
                    c21306118Jk2.finishWithResult(deleteCalendarEventResultModel2);
                }
            });
        }
        this.a = iInnerHybridFragment;
    }

    public C21306118Jk(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment != null) {
            iInnerHybridFragment.registerOnRequestPermissionsCallBack(new InterfaceC1539310q3C() { // from class: X.18Jm
                @Override // X.InterfaceC1539310q3C
                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    if (C1518730pW0.LJII(grantResults)) {
                        C21306118Jk c21306118Jk = this.LIZ;
                        C21306418Jn c21306418Jn = c21306118Jk.b;
                        if (c21306418Jn != null && c21306118Jk.c != null) {
                            Intrinsics.checkNotNull(c21306418Jn);
                            ContentResolver contentResolver = this.LIZ.c;
                            Intrinsics.checkNotNull(contentResolver);
                            c21306118Jk.LJIIIIZZ(c21306418Jn, contentResolver);
                            return;
                        }
                        DeleteCalendarEventResultModel deleteCalendarEventResultModel = new DeleteCalendarEventResultModel();
                        deleteCalendarEventResultModel.LIZ(DeleteCalendarEventResultModel.Code.Failed);
                        deleteCalendarEventResultModel.LIZIZ("delete failed.");
                        c21306118Jk.finishWithResult(deleteCalendarEventResultModel);
                        return;
                    }
                    C21306118Jk c21306118Jk2 = this.LIZ;
                    DeleteCalendarEventResultModel deleteCalendarEventResultModel2 = new DeleteCalendarEventResultModel();
                    deleteCalendarEventResultModel2.LIZ(DeleteCalendarEventResultModel.Code.NoPermission);
                    deleteCalendarEventResultModel2.LIZIZ("user denied permission");
                    c21306118Jk2.finishWithResult(deleteCalendarEventResultModel2);
                }
            });
        }
        IInnerHybridFragment iInnerHybridFragment2 = (IInnerHybridFragment) providerFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment2 != null) {
            this.a = iInnerHybridFragment2;
        }
    }

    public final void LJIIIIZZ(C21306418Jn c21306418Jn, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c21306418Jn, contentResolver, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(this, 3), new AConsumerS289S0200000_44(this, c21306418Jn, 1)), "private fun deleteAction…\n                })\n    }");
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1518710pVy interfaceC1518710pVy;
        final C21306418Jn params = (C21306418Jn) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final ContentResolver contentResolver = context.getContext().getContentResolver();
        if (contentResolver == null) {
            DeleteCalendarEventResultModel deleteCalendarEventResultModel = new DeleteCalendarEventResultModel();
            deleteCalendarEventResultModel.LIZ(DeleteCalendarEventResultModel.Code.Failed);
            deleteCalendarEventResultModel.LIZIZ("try to obtain contentResolver, but got a null");
            finishWithResult(deleteCalendarEventResultModel);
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
        Activity activityLIZ = C21305918Ji.LIZ(context.getContext());
        if (activityLIZ == null) {
            return;
        }
        IInnerHybridFragment iInnerHybridFragment = this.a;
        if (iInnerHybridFragment == null) {
            interfaceC1518710pVy = new InterfaceC1518710pVy() { // from class: X.18Jl
                @Override // X.InterfaceC1518710pVy
                public final void onResult(boolean z, Map<String, ? extends PermissionStatus> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        C21306118Jk c21306118Jk = this.LIZ;
                        C21306418Jn c21306418Jn = params;
                        ContentResolver contentResolver2 = contentResolver;
                        Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                        c21306118Jk.LJIIIIZZ(c21306418Jn, contentResolver2);
                        return;
                    }
                    Iterator it = ((LinkedHashMap) result).values().iterator();
                    while (it.hasNext()) {
                        if (it.next() == PermissionStatus.DENIED) {
                            C21306118Jk c21306118Jk2 = this.LIZ;
                            DeleteCalendarEventResultModel deleteCalendarEventResultModel2 = new DeleteCalendarEventResultModel();
                            deleteCalendarEventResultModel2.LIZ(DeleteCalendarEventResultModel.Code.NoPermission);
                            deleteCalendarEventResultModel2.LIZIZ("user denied permission");
                            c21306118Jk2.finishWithResult(deleteCalendarEventResultModel2);
                            return;
                        }
                    }
                    C21306118Jk c21306118Jk3 = this.LIZ;
                    DeleteCalendarEventResultModel deleteCalendarEventResultModel3 = new DeleteCalendarEventResultModel();
                    deleteCalendarEventResultModel3.LIZ(DeleteCalendarEventResultModel.Code.NoPermission);
                    deleteCalendarEventResultModel3.LIZIZ("user rejected permission");
                    c21306118Jk3.finishWithResult(deleteCalendarEventResultModel3);
                }
            };
        } else {
            interfaceC1518710pVy = null;
        }
        interfaceC1518690pVw.LJJIJL(activityLIZ, iInnerHybridFragment, interfaceC1518710pVy, (String[]) Arrays.copyOf(strArr, 2));
    }
}
