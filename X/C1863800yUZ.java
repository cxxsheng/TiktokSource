package X;

import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchSettingActivity;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863800yUZ extends ApiObserver<BaseResponse> {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ SwitchCompat f;

    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.onError(e);
        this.f.setChecked(!this.e);
    }

    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
    public final void LIZJ(BaseResponse baseResponse) {
        BaseResponse baseResponse2 = baseResponse;
        if (baseResponse2 != null && baseResponse2.status_code == 0) {
            C0KHD.LJ(this.d, this.e);
            boolean zIsChecked = this.f.isChecked();
            boolean z = this.e;
            if (zIsChecked != z) {
                this.f.setChecked(z);
                return;
            }
            return;
        }
        boolean zIsChecked2 = this.f.isChecked();
        boolean z2 = !this.e;
        if (zIsChecked2 == z2) {
            return;
        }
        this.f.setChecked(z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1863800yUZ(WorkBenchSettingActivity workBenchSettingActivity, int i, boolean z, SwitchCompat switchCompat) {
        super((FragmentActivity) workBenchSettingActivity);
        this.d = i;
        this.e = z;
        this.f = switchCompat;
    }
}
