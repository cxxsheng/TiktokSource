package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847660y4X {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IMContact iMContact, Context context, String str, Function0 defaultToast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultToast, "defaultToast");
        if (iMContact != null && !C1865790yXm.LJ()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", str);
            bundle.putString("enter_method", "push_interaction_toast");
            bundle.putString("postscript_type", "click_push_interaction");
            IMInternalProxy.get().getShareService().LJJLJ(context, CollectionsKt__CollectionsKt.mutableListOf(iMContact), null, bundle, null);
            return;
        }
        defaultToast.invoke();
    }
}
