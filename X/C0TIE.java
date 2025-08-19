package X;

import Y.AObjectS309S0100000_18;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;

/* renamed from: X.0TIE, reason: invalid class name */
/* loaded from: classes11.dex */
public final /* synthetic */ class C0TIE implements View.OnClickListener {
    public final /* synthetic */ C0THC a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Aweme d;

    public /* synthetic */ C0TIE(C0THC c0thc, C0TAY c0tay, String str, boolean z, Aweme aweme) {
        this.a = c0thc;
        this.b = str;
        this.c = z;
        this.d = aweme;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        C0THC c0thc = this.a;
        String str = this.b;
        boolean z2 = this.c;
        Aweme aweme = this.d;
        if (c0thc.LIZIZ instanceof FragmentActivity) {
            C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
            if (currentUser != null && currentUser.LJII() && 5 != c0thc.LJFF) {
                VideoPublishEditModel videoPublishEditModel = c0thc.LJI;
                if (videoPublishEditModel != null && videoPublishEditModel.isXGUpdatedUserPublishVideo() && (!c0thc.LJI.isPublishDyStar() || currentUser.LJIIIIZZ())) {
                    z = true;
                } else {
                    z = false;
                }
                c0thc.LJIIIZ = z;
                VideoPublishEditModel videoPublishEditModel2 = c0thc.LJI;
                if (videoPublishEditModel2 != null && videoPublishEditModel2.getEditPermissionModel() != null && c0thc.LJI.getEditPermissionModel().getXgPrivateType() != null) {
                    c0thc.LJIIIIZZ = c0thc.LJI.getEditPermissionModel().getXgPrivateType().intValue();
                }
            }
            PrivacyPermissionService.LIZIZ.LJJIIZ(((FragmentActivity) c0thc.LIZIZ).getSupportFragmentManager(), new C2255641DAh(2, c0thc.LIZJ.getPermission(), c0thc.LIZJ.getAllowRecommend(), c0thc.LIZJ.getExcludeUserList(), c0thc.LIZJ.getPartSeeUserList(), str, z2, aweme, c0thc.LIZIZ(), c0thc.LJIIIIZZ, c0thc.LJIIIZ, c0thc.LJIIJ), null, new AObjectS309S0100000_18(c0thc, 2));
        }
    }
}
