package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.coroutines.Continuation;

/* renamed from: X.1Drz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273481Drz extends C18QA {
    public final /* synthetic */ C2273491Ds0 LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ String[] LIZJ;
    public final /* synthetic */ C0WW6 LIZLLL;

    @Override // X.C18QA, X.InterfaceC19842512dY
    public final void LIZIZ() {
        C1EWE.LIZIZ(4, "PermissionFragment", "requestPermissions use ezpermission; beforeRequest called");
        this.LIZ.LIZ();
    }

    @Override // X.C18QA, X.InterfaceC19842512dY
    public final void LIZLLL() {
        C1EWE.LIZIZ(4, "PermissionFragment", "requestPermissions use ezpermission; noNeedToRequest called");
        this.LIZ.LIZJ(false);
    }

    @Override // X.C18QA, X.InterfaceC19842512dY
    public final void LIZ(String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPermissions use ezpermission; onPermissionDenied called,grantedList=");
        sb.append(Arrays.toString(strArr));
        C1EWE.LIZIZ(4, "PermissionFragment", StringBuilderCache.release(sb));
        this.LIZ.LIZIZ();
    }

    @Override // X.C18QA, X.InterfaceC19842512dY
    public final void LIZJ(String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPermissions use ezpermission; onPermissionGrant called,grantedList=");
        sb.append(Arrays.toString(strArr));
        C1EWE.LIZIZ(4, "PermissionFragment", StringBuilderCache.release(sb));
        this.LIZ.LIZJ(true);
    }

    @Override // X.C18QA, X.InterfaceC19842512dY
    public final void LJ(final Continuation continuation) {
        boolean z = !C197308121n.LIZLLL(this.LIZIZ, this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPermissions use ezpermission; goToAppSetting called, go=");
        sb.append(z);
        C1EWE.LIZIZ(4, "PermissionFragment", StringBuilderCache.release(sb));
        if (z) {
            this.LIZ.LIZJ = C197308121n.LIZIZ(this.LIZIZ, this.LIZJ);
            this.LIZLLL.LIZ(this.LIZIZ, new C0WVT() { // from class: X.1Ds2
                public boolean LIZ;

                @Override // X.C0WVT
                public final void cancel() {
                    if (!this.LIZ) {
                        this.LIZ = true;
                        C18Q9.LIZ(Boolean.FALSE, continuation);
                    }
                }

                @Override // X.C0WVT
                public final void execute() {
                    if (!this.LIZ) {
                        C1EWE.LIZIZ(4, "PermissionFragment", "requestPermissions use ezpermission; beforeGoToAppSetting called");
                        this.LIZJ.LIZ.getClass();
                        this.LIZ = true;
                        C18Q9.LIZ(Boolean.TRUE, continuation);
                    }
                }
            }, this.LIZ.LIZIZ);
            return;
        }
        C18Q9.LIZ(Boolean.FALSE, continuation);
    }

    public C2273481Drz(C2273491Ds0 c2273491Ds0, Activity activity, String[] strArr, C0WW6 c0ww6) {
        this.LIZ = c2273491Ds0;
        this.LIZIZ = activity;
        this.LIZJ = strArr;
        this.LIZLLL = c0ww6;
    }
}
