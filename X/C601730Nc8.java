package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C601730Nc8 implements ISlcActionHandler {
    public final ECStoreViewModel a;
    public final Activity b;
    public final Set<String> c;

    public void LIZ(IAction iAction, View view) {
        throw null;
    }

    public IAction LIZIZ(IAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action;
    }

    public C601730Nc8(ECStoreViewModel storeViewModel, Activity activity) {
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.a = storeViewModel;
        this.b = activity;
        this.c = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0474  */
    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleAction(com.bytedance.android.ecom.arch.slice.action.IAction r20, android.view.View r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C601730Nc8.handleAction(com.bytedance.android.ecom.arch.slice.action.IAction, android.view.View):void");
    }
}
