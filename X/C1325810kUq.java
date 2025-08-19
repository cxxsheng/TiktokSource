package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0kUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1325810kUq implements Function2<IExternalService, String, Unit> {
    public final /* synthetic */ int a;
    public final /* synthetic */ UrgeDetailActivity b;

    public C1325810kUq(UrgeDetailActivity urgeDetailActivity, int i) {
        this.b = urgeDetailActivity;
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(IExternalService iExternalService, String str) {
        final boolean zIsRecording = iExternalService.configService().shortVideoConfig().isRecording();
        int i = this.a;
        if (i == R.id.cme) {
            this.b.Z3(zIsRecording);
            this.b.a4();
            return null;
        }
        if (i != R.id.cim) {
            return null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        final boolean zHasLivePermission = platformAbility.getLiveApi().hasLivePermission();
        if (zHasLivePermission) {
            this.b.Y3(zIsRecording);
            return null;
        }
        UrgeDetailActivity urgeDetailActivity = this.b;
        if (urgeDetailActivity.q) {
            return null;
        }
        urgeDetailActivity.q = true;
        platformAbility.getLiveApi().LIZIZ(new C1I88() { // from class: X.0kUu
            @Override // X.C1I88
            public final void onFailed() {
                UrgeDetailActivity urgeDetailActivity2 = this.LIZJ.b;
                urgeDetailActivity2.q = false;
                urgeDetailActivity2.Z3(zIsRecording);
            }

            @Override // X.C1I88
            public final void onSuccess() {
                UrgeDetailActivity urgeDetailActivity2 = this.LIZJ.b;
                urgeDetailActivity2.q = false;
                if (zHasLivePermission) {
                    urgeDetailActivity2.Y3(zIsRecording);
                } else {
                    urgeDetailActivity2.Z3(zIsRecording);
                }
            }
        });
        return null;
    }
}
