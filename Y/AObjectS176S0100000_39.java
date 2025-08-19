package Y;

import X.AbstractC1759200vlr;
import X.AnonymousClass1956;
import X.C0WQU;
import X.C122J;
import X.C1277650jFA;
import X.C12AE;
import X.C1618880s7X;
import X.C1759180vlp;
import X.C1759190vlq;
import X.C1759210vls;
import X.C1759220vlt;
import X.C1759230vlu;
import X.C19545211Sd;
import X.C19616011i7;
import X.C19678611sD;
import X.C197347123a;
import X.C19756012Bf;
import X.C19758012Bz;
import X.C2470109fM;
import X.C2542209qz;
import X.RunnableC841660WtF;
import android.widget.TextView;
import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog;
import com.bytedance.android.gamecp.business.comment.edit.view.CommentEditText;
import com.bytedance.android.gamecp.business.comment.edit.view.CommentLabelsRecycleView;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.common.collection.ObservableList;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity;
import com.bytedance.gamecp.cloudgame_impl.api.GiftPackage;
import com.bytedance.gamecp.cloudgame_impl.api.LoadingPageResponse;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLoadingProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxDialogProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.InitFailType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS40S1101000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public class AObjectS176S0100000_39 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public AObjectS176S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$3(AObjectS176S0100000_39 aObjectS176S0100000_39, Object obj) {
        C19545211Sd c19545211Sd = (C19545211Sd) obj;
        if (c19545211Sd != null) {
            DownloadProvider downloadProvider = (DownloadProvider) aObjectS176S0100000_39.l0;
            String str = c19545211Sd.LJIIJ;
            downloadProvider.getClass();
            AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
            if (str == null) {
                str = "";
            }
            C19545211Sd c19545211SdLIZIZ = DownloadListManager.LIZIZ(str);
            if (c19545211SdLIZIZ != null) {
                downloadProvider.LJJJZ(c19545211SdLIZIZ);
            } else {
                C1277650jFA<C19545211Sd> c1277650jFA = DownloadListManager.LIZIZ;
                Function2<? super ObservableList.DataChangeType, ? super C19545211Sd, Unit> listener = downloadProvider.d;
                c1277650jFA.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                c1277650jFA.b.add(listener);
            }
            ((DownloadProvider) aObjectS176S0100000_39.l0).n.LIZIZ.removeObserver(aObjectS176S0100000_39);
        }
    }

    public static final void onChanged$4(AObjectS176S0100000_39 aObjectS176S0100000_39, Object obj) {
        String str;
        LoadingPageResponse loadingPageResponse = (LoadingPageResponse) obj;
        C19756012Bf c19756012Bf = ((CGLoadingProvider) aObjectS176S0100000_39.l0).d;
        GiftPackage giftPackage = null;
        if (c19756012Bf != null) {
            if (loadingPageResponse != null) {
                str = loadingPageResponse.b;
            } else {
                str = null;
            }
            c19756012Bf.setLoadingBg(str);
        }
        C19756012Bf c19756012Bf2 = ((CGLoadingProvider) aObjectS176S0100000_39.l0).d;
        if (c19756012Bf2 != null) {
            if (loadingPageResponse != null) {
                giftPackage = loadingPageResponse.c;
            }
            c19756012Bf2.setPackageList(giftPackage);
        }
    }

    public static final void onChanged$5(AObjectS176S0100000_39 aObjectS176S0100000_39, Object obj) {
        AnonymousClass1956 anonymousClass1956 = (AnonymousClass1956) aObjectS176S0100000_39.l0;
        if (obj != null) {
            anonymousClass1956.getClass();
            if ((obj instanceof Integer) && anonymousClass1956.hashCode() == ((Integer) obj).intValue()) {
                anonymousClass1956.LJIIJ();
                return;
            }
            return;
        }
        anonymousClass1956.LJIIJ();
    }

    public static final void onChanged$1(AObjectS176S0100000_39 aObjectS176S0100000_39, Object obj) {
        CommentEditViewModel.LoadingStatus loadingStatus = (CommentEditViewModel.LoadingStatus) obj;
        if (loadingStatus != null) {
            int i = C19678611sD.LIZ[loadingStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getLoading().LIZLLL();
                        ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getLoading().setVisibility(0);
                        ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).setTitleBarAndPublishVisible(false);
                        return;
                    }
                } else {
                    ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getLoading().LIZJ();
                    ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getLoading().setVisibility(0);
                    ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).setTitleBarAndPublishVisible(false);
                    return;
                }
            } else {
                ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getLoading().LIZ();
                ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getLoading().setVisibility(8);
                ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).setTitleBarAndPublishVisible(true);
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$0(AObjectS176S0100000_39 aObjectS176S0100000_39, Object obj) {
        Map<Integer, String> map;
        List<String> listEmptyList;
        C2542209qz c2542209qz;
        String str;
        String str2;
        C2542209qz c2542209qz2;
        C2470109fM c2470109fM;
        C19616011i7 c19616011i7 = (C19616011i7) obj;
        if (c19616011i7 != null) {
            CommentEditorFullscreenDialog commentEditorFullscreenDialog = (CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0;
            CommentEntranceInfo commentEntranceInfo = c19616011i7.LIZJ;
            if (commentEntranceInfo == null || (c2470109fM = commentEntranceInfo.g) == null || (map = c2470109fM.b) == null) {
                map = C0WQU.LIZ;
            }
            commentEditorFullscreenDialog.startPrompts = map;
            TextView tvGameName = commentEditorFullscreenDialog.getTvGameName();
            CommentEntranceInfo commentEntranceInfo2 = c19616011i7.LIZJ;
            String str3 = null;
            if (commentEntranceInfo2 != null && (c2542209qz2 = commentEntranceInfo2.i) != null) {
                str3 = c2542209qz2.a;
            }
            tvGameName.setText(str3);
            CommentEntranceInfo commentEntranceInfo3 = c19616011i7.LIZJ;
            if (commentEntranceInfo3 != null && (str2 = commentEntranceInfo3.b) != null && str2.length() != 0) {
                ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getEditPanel().setHint(c19616011i7.LIZJ.b);
            }
            CommentEntranceInfo commentEntranceInfo4 = c19616011i7.LIZJ;
            if (commentEntranceInfo4 != null && (c2542209qz = commentEntranceInfo4.i) != null && (str = c2542209qz.b) != null && str.length() > 0) {
                HSImageView ivGameIcon = ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getIvGameIcon();
                ImageModel imageModel = new ImageModel();
                imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(str));
                C1618880s7X.LIZIZ(ivGameIcon, imageModel);
            }
            CommentLabelsRecycleView rvLabels = ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getRvLabels();
            CommentEntranceInfo commentEntranceInfo5 = c19616011i7.LIZJ;
            if (commentEntranceInfo5 == null || (listEmptyList = commentEntranceInfo5.h) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            rvLabels.setData(listEmptyList);
            CommentEditText editPanel = ((CommentEditorFullscreenDialog) aObjectS176S0100000_39.l0).getEditPanel();
            if (editPanel != null) {
                TimonTransmit.android_view_View_postDelayed(editPanel, new RunnableC841660WtF(editPanel), 500L);
            }
        }
    }

    public static final void onChanged$2(AObjectS176S0100000_39 aObjectS176S0100000_39, Object obj) {
        AbstractC1759200vlr abstractC1759200vlr = (AbstractC1759200vlr) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchInitStateObserver, state=");
        sb.append(abstractC1759200vlr);
        C197347123a.LIZLLL("CGAheadInitActivity", StringBuilderCache.release(sb));
        CGLynxDialogProvider cGLynxDialogProvider = null;
        if (abstractC1759200vlr instanceof C1759190vlq) {
            CGAheadInitActivity cGAheadInitActivity = (CGAheadInitActivity) aObjectS176S0100000_39.l0;
            cGAheadInitActivity.getClass();
            DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(cGAheadInitActivity, null);
            doubleBallLoadingDialog.setOnDismiss(new ALambdaS923S0100000_39(cGAheadInitActivity, 378));
            C122J.LIZJ(doubleBallLoadingDialog);
            cGAheadInitActivity.f = doubleBallLoadingDialog;
            return;
        }
        if (abstractC1759200vlr instanceof C1759210vls) {
            CGAheadInitActivity cGAheadInitActivity2 = (CGAheadInitActivity) aObjectS176S0100000_39.l0;
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = cGAheadInitActivity2.f;
            if (doubleBallLoadingDialog2 != null) {
                C122J.LIZIZ(doubleBallLoadingDialog2);
            }
            cGAheadInitActivity2.f = null;
            ((CGAheadInitActivity) aObjectS176S0100000_39.l0).W3(true);
            return;
        }
        if (abstractC1759200vlr instanceof C1759230vlu) {
            C1759230vlu c1759230vlu = (C1759230vlu) abstractC1759200vlr;
            int i = c1759230vlu.LIZ;
            String str = c1759230vlu.LIZIZ;
            CGAheadInitActivity cGAheadInitActivity3 = (CGAheadInitActivity) aObjectS176S0100000_39.l0;
            DoubleBallLoadingDialog doubleBallLoadingDialog3 = cGAheadInitActivity3.f;
            if (doubleBallLoadingDialog3 != null) {
                C122J.LIZIZ(doubleBallLoadingDialog3);
            }
            cGAheadInitActivity3.f = null;
            InitFailType initFailType = c1759230vlu.LIZJ;
            C19758012Bz c19758012BzX3 = ((CGAheadInitActivity) aObjectS176S0100000_39.l0).X3();
            if (c19758012BzX3 != null) {
                cGLynxDialogProvider = (CGLynxDialogProvider) c19758012BzX3.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxDialogProvider.class));
            }
            final CGAheadInitActivity cGAheadInitActivity4 = (CGAheadInitActivity) aObjectS176S0100000_39.l0;
            CloudGameLaunchCommon.LJFF(false, initFailType, i, cGLynxDialogProvider, new ALambdaS870S0100000_39(cGAheadInitActivity4, 178), new ALambdaS40S1101000_39((CGAheadInitActivity) aObjectS176S0100000_39.l0, i, str, 1), new C12AE() { // from class: X.129u
                @Override // X.C12AE
                public final void LIZ() {
                    cGAheadInitActivity4.b = true;
                }

                @Override // X.C12AE
                public final void LIZIZ() {
                    cGAheadInitActivity4.b = false;
                }
            });
            return;
        }
        if (abstractC1759200vlr instanceof C1759180vlp) {
            CGAheadInitActivity cGAheadInitActivity5 = (CGAheadInitActivity) aObjectS176S0100000_39.l0;
            DoubleBallLoadingDialog doubleBallLoadingDialog4 = cGAheadInitActivity5.f;
            if (doubleBallLoadingDialog4 != null) {
                C122J.LIZIZ(doubleBallLoadingDialog4);
            }
            cGAheadInitActivity5.f = null;
            ((CGAheadInitActivity) aObjectS176S0100000_39.l0).W3(true);
            return;
        }
        if (abstractC1759200vlr instanceof C1759220vlt) {
            CGAheadInitActivity cGAheadInitActivity6 = (CGAheadInitActivity) aObjectS176S0100000_39.l0;
            TransmitHandler transmitHandler = CGAheadInitActivity.j;
            cGAheadInitActivity6.W3(false);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unknown launchInitState, ");
            sb2.append(abstractC1759200vlr);
            C197347123a.LIZLLL("CGAheadInitActivity", StringBuilderCache.release(sb2));
        }
    }
}
