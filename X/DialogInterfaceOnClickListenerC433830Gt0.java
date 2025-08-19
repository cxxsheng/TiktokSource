package X;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Gt0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC433830Gt0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ MvServiceImpl a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ MvThemeData c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1<Boolean, Unit> e;
    public final /* synthetic */ Bundle f;

    /* JADX WARN: Multi-variable type inference failed */
    public DialogInterfaceOnClickListenerC433830Gt0(MvServiceImpl mvServiceImpl, Activity activity, MvThemeData mvThemeData, boolean z, Function1<? super Boolean, Unit> function1, Bundle bundle) {
        this.a = mvServiceImpl;
        this.b = activity;
        this.c = mvThemeData;
        this.d = z;
        this.e = function1;
        this.f = bundle;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MvServiceImpl mvServiceImpl = this.a;
        Activity activity = this.b;
        MvThemeData mvThemeData = this.c;
        boolean z = this.d;
        mvServiceImpl.LJII(activity, this.f, mvThemeData, this.e, z);
    }
}
