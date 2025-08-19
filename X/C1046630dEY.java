package X;

import X.InterfaceC1045840dDH;
import X.InterfaceC1046640dEZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS7S0101000_2;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.comment.guide.DeleteCmtTipGuideScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046630dEY extends ViewModel {
    public final Fragment a;
    public final FragmentActivity b;
    public final LinkedHashMap<Integer, InterfaceC1046640dEZ<InterfaceC1045840dDH>> c;
    public final Lazy d;
    public final LifecycleOwner e;
    public final C1043750d9u f;
    public final Lazy g;
    public C1046620dEX h;

    public final void Yk1(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        for (InterfaceC1046640dEZ interfaceC1046640dEZ : (List) this.d.getValue()) {
            if (interfaceC1046640dEZ != null) {
                interfaceC1046640dEZ.LIZLLL(action);
            }
        }
    }

    public final void Zk1(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        for (InterfaceC1046640dEZ interfaceC1046640dEZ : (List) this.d.getValue()) {
            if (interfaceC1046640dEZ != null) {
                interfaceC1046640dEZ.LIZJ(action);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1046630dEY(FragmentActivity activity, Fragment fragment) {
        FragmentActivity fragmentActivity;
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = fragment;
        this.b = activity;
        LinkedHashMap<Integer, InterfaceC1046640dEZ<InterfaceC1045840dDH>> linkedHashMap = new LinkedHashMap<>();
        this.c = linkedHashMap;
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<List<? extends InterfaceC1046640dEZ<InterfaceC1045840dDH>>>() { // from class: com.ss.android.ugc.aweme.comment.guide.CommentGuideViewModel$defaultPageList$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends InterfaceC1046640dEZ<InterfaceC1045840dDH>> invoke() {
                Collection<InterfaceC1046640dEZ<InterfaceC1045840dDH>> collectionValues = this.this$0.c.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                return CollectionsKt___CollectionsKt.toList(collectionValues);
            }
        });
        if (fragment != 0) {
            fragmentActivity = fragment;
        } else {
            fragmentActivity = activity;
        }
        this.e = fragmentActivity;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.f = c1043750d9uLIZIZ;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 299));
        this.h = new C1046620dEX(0);
        linkedHashMap.put(0, new DeleteCmtTipGuideScene(new C1045830dDG(null, null, null)));
        linkedHashMap.put(1, new InterfaceC1046640dEZ<InterfaceC1045840dDH>() { // from class: X.0dSn
            public C1046620dEX LIZ;

            @Override // X.InterfaceC1046640dEZ
            public final void LIZJ(String action) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // X.InterfaceC1046640dEZ
            public final void onCloseClick() {
            }

            @Override // X.InterfaceC1046640dEZ
            public final void LIZIZ() {
                String strLIZIZ;
                C1047690dGG c1047690dGG;
                C1055470dSo c1055470dSo;
                Object objLIZ = C467701lA.LIZ();
                FragmentActivity fragmentActivity2 = null;
                if (!(objLIZ instanceof C1055470dSo) || (c1055470dSo = (C1055470dSo) objLIZ) == null || (strLIZIZ = c1055470dSo.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                if (strLIZIZ.length() == 0) {
                    return;
                }
                C1046620dEX c1046620dEX = this.LIZ;
                if (c1046620dEX != null && (c1047690dGG = c1046620dEX.LIZIZ) != null) {
                    fragmentActivity2 = c1047690dGG.b;
                }
                SmartRouter.buildRoute(fragmentActivity2, strLIZIZ).open();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.dux.panel.DuxBasicPanel] */
            @Override // X.InterfaceC1046640dEZ
            public final void LJ() {
                LifecycleOwner lifecycleOwner;
                CommentViewDelegate commentViewDelegate;
                InterfaceC1043310d9C interfaceC1043310d9CLIZLLL;
                final C1046630dEY c1046630dEYGI;
                C1047690dGG c1047690dGG;
                FragmentActivity fragmentActivity2;
                C1055470dSo c1055470dSo;
                String strLJFF;
                String strLIZJ;
                String strLIZ;
                C1055470dSo c1055470dSo2;
                C1055470dSo c1055470dSo3;
                C1046620dEX c1046620dEX = this.LIZ;
                CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                boolean z = C1044770dBY.LIZ;
                if (c1046620dEX != null) {
                    lifecycleOwner = c1046620dEX.LJ;
                    C1043750d9u c1043750d9u = c1046620dEX.LIZLLL;
                    if (c1043750d9u != null) {
                        commentViewDelegate = c1043750d9u.F;
                    }
                    interfaceC1043310d9CLIZLLL = C1044770dBY.LIZLLL(lifecycleOwner, commentViewDelegate);
                    if (interfaceC1043310d9CLIZLLL == null && (c1046630dEYGI = interfaceC1043310d9CLIZLLL.gI()) != null && c1046620dEX != null && (c1047690dGG = c1046620dEX.LIZIZ) != null && (fragmentActivity2 = c1047690dGG.b) != null) {
                        Object objLIZ = C467701lA.LIZ();
                        if (objLIZ instanceof C1055470dSo) {
                            c1055470dSo = (C1055470dSo) objLIZ;
                        } else {
                            c1055470dSo = null;
                        }
                        if (c1055470dSo == null || (strLJFF = c1055470dSo.LJFF()) == null) {
                            strLJFF = "";
                        }
                        Object objLIZ2 = C467701lA.LIZ();
                        if (!(objLIZ2 instanceof C1055470dSo) || (c1055470dSo3 = (C1055470dSo) objLIZ2) == null || (strLIZJ = c1055470dSo3.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        Object objLIZ3 = C467701lA.LIZ();
                        if (!(objLIZ3 instanceof C1055470dSo) || (c1055470dSo2 = (C1055470dSo) objLIZ3) == null || (strLIZ = c1055470dSo2.LIZ()) == null) {
                            strLIZ = "";
                        }
                        FragmentManager supportFragmentManager = fragmentActivity2.getSupportFragmentManager();
                        if (supportFragmentManager != null) {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity2, null, null, false, false, 30, null);
                            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                            C1444805eN c1444805eN = new C1444805eN(fragmentActivity2, null);
                            c1444805eN.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(fragmentActivity2, DuxInfoPanelSingleBtnActionView.Style.SECONDARY);
                            duxInfoPanelSingleBtnActionView.setBtnText("我知道了");
                            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS16S0200000_2(objectRef, c1046630dEYGI, 378));
                            c1444805eN.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
                            c1444805eN.setTitle(strLJFF);
                            c1444805eN.setDesc(strLIZJ);
                            C1109304Fk c1109304Fk = new C1109304Fk(fragmentActivity2);
                            c1109304Fk.setEntranceText(strLIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1109304Fk, new ACListenerS7S0101000_2(c1046630dEYGI, 13));
                            ViewGroup viewGroup = c1444805eN.e;
                            if (viewGroup != null) {
                                viewGroup.addView(c1109304Fk);
                            }
                            builder.content(c1444805eN);
                            builder.allowHeaderFloating(true);
                            builder.header(basicPanelDefaultHeader);
                            builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0dEd
                                @Override // android.content.DialogInterface.OnCancelListener
                                public final void onCancel(DialogInterface dialogInterface) {
                                    C1046630dEY c1046630dEY = c1046630dEYGI;
                                    if (c1046630dEY != null) {
                                        c1046630dEY.Yk1("close");
                                    }
                                }
                            });
                            objectRef.element = builder.build();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelDefaultHeader.LJII, new ACListenerS16S0200000_2(objectRef, c1046630dEYGI, 379));
                            ((DuxBasicPanelFragment) objectRef.element).setRemoveMinHeight(true);
                            ((DialogFragment) objectRef.element).show(supportFragmentManager, "");
                            c1046630dEYGI.Yk1("show");
                            C1061020dbl.LIZIZ(CommentDuxComponent.LIZIZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                lifecycleOwner = null;
                commentViewDelegate = null;
                interfaceC1043310d9CLIZLLL = C1044770dBY.LIZLLL(lifecycleOwner, commentViewDelegate);
                if (interfaceC1043310d9CLIZLLL == null) {
                }
            }

            @Override // X.InterfaceC1046640dEZ
            public final void LIZLLL(String action) {
                String enterFrom;
                String groupId;
                String authorUid;
                VideoCommentPageParam videoCommentPageParam;
                Intrinsics.checkNotNullParameter(action, "action");
                C1046620dEX c1046620dEX = this.LIZ;
                String commentInputGuide = null;
                if (c1046620dEX != null && (videoCommentPageParam = c1046620dEX.LIZJ) != null) {
                    enterFrom = videoCommentPageParam.getEnterFrom();
                    groupId = videoCommentPageParam.getGroupId();
                    authorUid = videoCommentPageParam.getAuthorUid();
                } else {
                    enterFrom = null;
                    groupId = null;
                    authorUid = null;
                }
                User userLIZJ = C10W6.LIZJ();
                if (userLIZJ != null) {
                    commentInputGuide = userLIZJ.getCommentInputGuide();
                }
                C1054680dRX.LIZ(enterFrom, groupId, authorUid, action, commentInputGuide, null, null, null);
            }

            @Override // X.InterfaceC1046640dEZ
            public final boolean LIZ(InterfaceC1045840dDH interfaceC1045840dDH, C1046620dEX commonParams) {
                String strLJFF;
                int iIntValue;
                int iIntValue2;
                C1046620dEX c1046620dEX;
                VideoCommentPageParam videoCommentPageParam;
                C1055470dSo c1055470dSo;
                Integer numLIZLLL;
                C1055470dSo c1055470dSo2;
                Integer numLJ;
                C1055470dSo c1055470dSo3;
                Intrinsics.checkNotNullParameter(commonParams, "commonParams");
                this.LIZ = commonParams;
                Object objLIZ = C467701lA.LIZ();
                if (!(objLIZ instanceof C1055470dSo) || (c1055470dSo3 = (C1055470dSo) objLIZ) == null || (strLJFF = c1055470dSo3.LJFF()) == null) {
                    strLJFF = "";
                }
                if (!IMExtensionsKt.isNonNullOrEmpty(strLJFF)) {
                    return false;
                }
                CommentDuxComponent.LIZ.getClass();
                C1061010dbk c1061010dbk = new C1061010dbk();
                String repoName = CommentDuxComponent.LIZIZ;
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                c1061010dbk.LIZ = repoName;
                c1061010dbk.LIZIZ = true;
                Object objLIZ2 = C467701lA.LIZ();
                if ((objLIZ2 instanceof C1055470dSo) && (c1055470dSo2 = (C1055470dSo) objLIZ2) != null && (numLJ = c1055470dSo2.LJ()) != null) {
                    iIntValue = numLJ.intValue();
                } else {
                    iIntValue = 0;
                }
                Object objLIZ3 = C467701lA.LIZ();
                if ((objLIZ3 instanceof C1055470dSo) && (c1055470dSo = (C1055470dSo) objLIZ3) != null && (numLIZLLL = c1055470dSo.LIZLLL()) != null) {
                    iIntValue2 = numLIZLLL.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c1061010dbk.LIZ(iIntValue, iIntValue2);
                c1061010dbk.LIZ(1, 1);
                C1061020dbl.LIZ(c1061010dbk.LIZIZ());
                if (!C1061020dbl.LJII(repoName) || (c1046620dEX = this.LIZ) == null || (videoCommentPageParam = c1046620dEX.LIZJ) == null || videoCommentPageParam.isLandscape() || C1059240dYt.LIZ()) {
                    return false;
                }
                return true;
            }
        });
        c1043750d9uLIZIZ.a.observe(fragmentActivity, new C1307404xJ(new ALambdaS908S0100000_24(this, 208)));
    }
}
