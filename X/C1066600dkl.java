package X;

import Y.ACListenerS25S0300000_24;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.share.commentpanel.OutSideModel;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066600dkl extends AbstractC1066610dkm {
    public final ChannelKey c = ChannelKey.f66default;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        throw null;
    }

    @Override // X.AbstractC1066610dkm
    public final boolean U() {
        SharePackage sharePackageLIZIZ;
        Comment comment;
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if (abstractC1069060doj == null || (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) == null || (comment = ((CommentSharePackage) sharePackageLIZIZ).a) == null || !comment.getCanShare()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws Throwable {
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof OutSideModel)) {
            return;
        }
        this.b = c1069070dok;
        c0((AbstractC1069140dor) qModel2);
        OutSideModel outSideModel = (OutSideModel) qModel2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getView().getContext());
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d335f, (ViewGroup) view, true);
        if (U()) {
            getView().setAlpha(1.0f);
        } else {
            getView().setAlpha(0.34f);
        }
        if (C962650b36.LIZ() && (abstractC1069060doj = c1069070dok.l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.a) != null) {
            mutableLiveData.observe(dialogFragment, new C1176404cB(new ALambdaS908S0100000_24(this, 629)));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x0__res_0x7f0a9cc2);
        if (textView != null && outSideModel.LJIILLIIL().length() > 0) {
            textView.setText(outSideModel.LJIILLIIL());
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x05);
        if (imageView != null) {
            if (outSideModel.LJIILL() > 0) {
                imageView.setImageResource(outSideModel.LJIILL());
            }
            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.content_layout);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS25S0300000_24(this, c1069070dok, outSideModel, 31));
        }
    }
}
