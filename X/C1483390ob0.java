package X;

import Y.ACListenerS69S1100000_11;
import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.GeolocationPermissions;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ob0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483390ob0 implements InterfaceC1483590obK {
    public final /* synthetic */ C1538380q1h LIZ;
    public final /* synthetic */ Context LIZIZ;

    @Override // X.InterfaceC1483590obK
    public final List<InterfaceC1538090q1E> LIZJ() {
        final Context context = this.LIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1538060q1B(context) { // from class: X.0qCS
            public final Context LIZIZ;
            public WeakReference<AlertDialog> LIZJ;

            @Override // X.C1538060q1B
            public final void LJIILIIL() {
                AlertDialog alertDialog;
                WeakReference<AlertDialog> weakReference = this.LIZJ;
                if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZIZ = context;
            }

            @Override // X.C1538060q1B
            public final void LJIILJJIL(String str, GeolocationPermissions.Callback callback) {
                AlertDialog alertDialog;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                WeakReference<AlertDialog> weakReference = this.LIZJ;
                if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZIZ);
                builder.setTitle(R.string.__res_0x7f1105fb);
                builder.setMessage(builder.getContext().getString(R.string.__res_0x7f1105fa, str));
                ACListenerS69S1100000_11 aCListenerS69S1100000_11 = new ACListenerS69S1100000_11(callback, str, 0);
                builder.setNegativeButton(R.string.__res_0x7f1105f9, aCListenerS69S1100000_11);
                builder.setPositiveButton(R.string.__res_0x7f1105f8, aCListenerS69S1100000_11);
                builder.setCancelable(false);
                this.LIZJ = new WeakReference<>(GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder));
            }
        });
        listMutableListOf.addAll(((InterfaceC1483400ob1) Annie.LJIIIZ(InterfaceC1483400ob1.class, "host")).LIZJ());
        return new ArrayList(listMutableListOf);
    }

    @Override // X.InterfaceC1483590obK
    public final List<IMethodInvocationListener> LIZIZ(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C1426720n7b.LIZ(this.LIZ.getBizKey()));
        Intrinsics.checkNotNullParameter(view, "view");
        arrayList.addAll(((InterfaceC1483400ob1) Annie.LJIIIZ(InterfaceC1483400ob1.class, "host")).LIZIZ(view));
        return arrayList;
    }

    public C1483390ob0(C1538380q1h c1538380q1h, Context context) {
        this.LIZ = c1538380q1h;
        this.LIZIZ = context;
    }
}
