package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthSubjectView;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model.VerifiedExchangeModel;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15dV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20606615dV extends Fragment implements SceneInterface {
    public static final /* synthetic */ int e = 0;
    public VerifiedExchangeModel.VerifiedExchangeData c;
    public InterfaceC20606715dW d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/verifiedexchange/ui/fragment/VerifiedExchangeAFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifiedExchangeAFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            verifiedExchangeData = (VerifiedExchangeModel.VerifiedExchangeData) arguments.getParcelable("data_model");
        } else {
            verifiedExchangeData = null;
        }
        this.c = verifiedExchangeData;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<String> listLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AuthSubjectView authSubjectView = (AuthSubjectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.slt);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.slr);
        if (this.c != null) {
            authSubjectView.setAlwaysLight(true);
            RemoteImageView clientIconIv = authSubjectView.getClientIconIv();
            VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData = this.c;
            Intrinsics.checkNotNull(verifiedExchangeData);
            FrescoHelper.bindImage(clientIconIv, verifiedExchangeData.LJ());
            DmtTextView clientNameIv = authSubjectView.getClientNameIv();
            VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData2 = this.c;
            Intrinsics.checkNotNull(verifiedExchangeData2);
            clientNameIv.setText(verifiedExchangeData2.LJFF());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(authSubjectView, R.id.a_a_res_0x7f0a0c9a)).setText(R.string.__res_0x7f116583);
            authSubjectView.getAuthDescTv().setText(R.string.__res_0x7f116584);
            VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData3 = this.c;
            if (verifiedExchangeData3 != null && (listLIZJ = verifiedExchangeData3.LIZJ()) != null) {
                for (String str : listLIZJ) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    C08SB c08sb = new C08SB(contextRequireContext);
                    c08sb.setText(str);
                    c08sb.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    viewGroup.addView(c08sb);
                }
            }
            authSubjectView.getAuthRightIconIV().setActualImageResource(R.drawable.__res_0x7f082d44);
            RemoteImageView authRightIconIV = authSubjectView.getAuthRightIconIV();
            Intrinsics.checkNotNullExpressionValue(authRightIconIV, "<get-authRightIconIV>(...)");
            UtilityKotlinExtentionsKt.setVisibilityVisible(authRightIconIV);
            authSubjectView.getAuthRightIconIV().setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823")));
            InterfaceC20606715dW interfaceC20606715dW = this.d;
            if (interfaceC20606715dW != null) {
                RemoteImageView authRightIconIV2 = authSubjectView.getAuthRightIconIV();
                Intrinsics.checkNotNullExpressionValue(authRightIconIV2, "<get-authRightIconIV>(...)");
                interfaceC20606715dW.LIZ(authRightIconIV2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d274a, viewGroup, false);
    }
}
