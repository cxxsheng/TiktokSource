package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1081110e8A extends ScrollPresenter {
    public final C1086920eHX e;
    public SharePanelModel f;
    public RecyclerView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1081110e8A(C1086920eHX config) {
        super(null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = config;
    }

    @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        MutableLiveData<Integer> mutableLiveData;
        IMLog.i("Share panel SingleLineSocialScrollPresenter onBind");
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) sharePanelModel.j).get(this);
        if (!(qModel2 instanceof C1081130e8C)) {
            return;
        }
        this.f = sharePanelModel;
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.recycler_view);
        this.g = recyclerView;
        if (recyclerView != null) {
            C1067890dmq.LIZ(recyclerView, ((C1081130e8C) qModel2).r, getQContext().context());
        }
        List<QUIModule> qUIModuleList = this.b;
        Intrinsics.checkNotNullParameter(qUIModuleList, "qUIModuleList");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getQContext().context(), 0, false);
        this.c = linearLayoutManager;
        SocialIMViewModel socialIMViewModel = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setItemAnimator(null);
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0e8B
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    String string;
                    Aweme awemeLIZIZ;
                    SharePackage sharePackageLJJ;
                    SharePackage sharePackageLJJ2;
                    Bundle extras;
                    if (recyclerView.getHeight() > 0 && recyclerView.getWidth() > 0) {
                        recyclerView.removeOnLayoutChangeListener(this);
                        SocialCoreModel socialCoreModel = this.e.LJIJ;
                        Map<String, String> mapLIZLLL = null;
                        if (socialCoreModel != null && (sharePackageLJJ2 = socialCoreModel.LJJ()) != null && (extras = sharePackageLJJ2.getExtras()) != null) {
                            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
                        } else {
                            string = null;
                        }
                        SocialCoreModel socialCoreModel2 = this.e.LJIJ;
                        if (socialCoreModel2 != null) {
                            awemeLIZIZ = C1081400e8d.LIZIZ(socialCoreModel2);
                        } else {
                            awemeLIZIZ = null;
                        }
                        SocialCoreModel socialCoreModel3 = this.e.LJIJ;
                        if (socialCoreModel3 != null && (sharePackageLJJ = socialCoreModel3.LJJ()) != null) {
                            mapLIZLLL = IImShareServiceKt.LIZLLL(sharePackageLJJ);
                        }
                        AwemeShareMobHelper.LJ(awemeLIZIZ, string, "friend", mapLIZLLL, true);
                    }
                }
            });
        }
        Intrinsics.checkNotNull(recyclerView);
        T(sharePanelModel, (C1081130e8C) qModel2, recyclerView);
        if (ImShareInputEmoticonExp.LIZ()) {
            SharePanelModel sharePanelModel2 = this.f;
            if (sharePanelModel2 != null) {
                socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel2, SocialIMViewModel.class, null);
            }
            SharePanelModel sharePanelModel3 = this.f;
            if (sharePanelModel3 != null && (abstractC1069060doj = sharePanelModel3.l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && socialIMViewModel != null && (mutableLiveData = socialIMViewModel.b) != null) {
                mutableLiveData.observe(dialogFragment, new C1176504cC(new ALambdaS497S0200000_24(this, socialIMViewModel, 166)));
            }
        }
    }
}
