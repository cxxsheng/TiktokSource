package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS11S0101100_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673290QMi extends C0QMO {
    public static long E;
    public long B;
    public boolean C;
    public Runnable D;

    @Override // X.C0QMO, com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment, com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/poi/content/PoiChoosePhotoBottomTabFragment";
    }

    @Override // X.C0QMO, com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment, com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiChoosePhotoBottomTabFragment";
    }

    @Override // X.C0QMO, com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.p = new C0QUI() { // from class: X.0QMj
                @Override // X.C0QUI
                public final void LIZ(int i, long j) {
                    C673290QMi c673290QMi = this.LIZ;
                    long j2 = c673290QMi.B;
                    if (j2 > 0 && j2 > C673290QMi.E) {
                        C673290QMi.E = j2;
                        CreativeMonitorExperiment.LJII("enter_poi_comment_album", new ALambdaS11S0101100_16(j, c673290QMi, i, 0));
                    }
                }
            };
        }
        boolean z = this.C;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.H = z;
        }
        Runnable runnable = this.D;
        this.s = runnable;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.f8587J = runnable;
            mvImageChooseAdapter.K = R.drawable.__res_0x7f084c5c;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        int[] iArr = {DimensUtilKt.dp2Px(contextRequireContext, 48.0f), DimensUtilKt.dp2Px(contextRequireContext2, 48.0f)};
        MvImageChooseAdapter mvImageChooseAdapter2 = this.e;
        if (mvImageChooseAdapter2 != null) {
            mvImageChooseAdapter2.L = iArr;
        }
    }
}
