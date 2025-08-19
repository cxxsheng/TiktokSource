package X;

import X.C14KV;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.module.ModuleExtKt$buildCommentModule$1;
import com.ss.android.ugc.aweme.listen.v2.module.ModuleExtKt$buildDiggModule$1;
import com.ss.android.ugc.aweme.listen.v2.module.ModuleExtKt$buildShareModule$1;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.uimodule.CommentUIModule;
import com.ss.android.ugc.aweme.o.share.core.ShareUIModule;
import com.ss.android.ugc.aweme.o.share.iconstyle.IconShareUIModule;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.14KV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KV {
    public static final boolean LIZLLL() {
        if (!ListenAwemePlayerUIShootOptExperiment.LIZ() && !ListenAwemePlayerUISimplityOptExperiment.LIZ()) {
            return false;
        }
        return true;
    }

    public static final ShareUIModule LIZJ() {
        int i;
        C14KX c14kx = new C14KX();
        ModuleExtKt$buildShareModule$1 uiAdvance = (ModuleExtKt$buildShareModule$1) new Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.module.ModuleExtKt$buildShareModule$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, DuxImageView duxImageView, DuxTextView duxTextView) {
                QModel qModel2 = qModel;
                DuxImageView duxImageView2 = duxImageView;
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel2, "qModel");
                if (!C14KV.LIZLLL()) {
                    if (duxImageView2 != null) {
                        ListenAwemeCommonExtKt.LJ(duxImageView2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), Float.valueOf(24.0f), Float.valueOf(24.0f));
                    }
                    if (duxTextView2 != null) {
                        ListenAwemeCommonExtKt.LJI(duxTextView2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), Float.valueOf(11.0f));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(uiAdvance, "uiAdvance");
        c14kx.LJ = uiAdvance;
        if (LIZLLL()) {
            i = R.layout.__res_0x7f0d21d0;
        } else {
            i = R.layout.__res_0x7f0d21cf;
        }
        Integer numValueOf = Integer.valueOf(i);
        C1345850l1A c1345850l1A = new C1345850l1A(c14kx.LIZLLL, c14kx.LIZJ, c14kx.LJ, numValueOf);
        String str = c14kx.LIZ;
        int i2 = c14kx.LIZIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IconShareUIModule(c1345850l1A));
        arrayList.addAll(c14kx.LJI);
        return new ShareUIModule(str, i2, arrayList, c14kx.LJFF);
    }

    public static final CommentUIModule LIZ(final ListenAwemeFragmentVM listenAwemeFragmentVM) {
        int i;
        C14KW c14kwLIZ = C20289114Kg.LIZ(R.id.n33, "listen_comment_module");
        c14kwLIZ.LJI = (ModuleExtKt$buildCommentModule$1) new Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.module.ModuleExtKt$buildCommentModule$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, DuxImageView duxImageView, DuxTextView duxTextView) {
                QModel qModel2 = qModel;
                DuxImageView duxImageView2 = duxImageView;
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel2, "qModel");
                if (!C14KV.LIZLLL()) {
                    if (duxImageView2 != null) {
                        ListenAwemeCommonExtKt.LJ(duxImageView2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), Float.valueOf(24.0f), Float.valueOf(24.0f));
                    }
                    if (duxTextView2 != null) {
                        ListenAwemeCommonExtKt.LJI(duxTextView2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), Float.valueOf(11.0f));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        c14kwLIZ.LJII = new ALambdaS965S0100000_28(listenAwemeFragmentVM, 15);
        c14kwLIZ.LIZ(new BaseCommentPresenter(listenAwemeFragmentVM) { // from class: X.14Bd
            public final C14A1 j;

            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            public final InterfaceC20290214Kr LJJIJ() {
                return this.j;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.14A1] */
            {
                this.j = new InterfaceC20290214Kr() { // from class: X.14A1
                    @Override // X.InterfaceC20290214Kr
                    public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                        return false;
                    }

                    @Override // X.InterfaceC20290214Kr
                    public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    }

                    @Override // X.InterfaceC20290214Kr
                    public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    }

                    @Override // X.InterfaceC20290214Kr
                    public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        EntranceParam entranceParam;
                        EntranceParam entranceParam2;
                        EntranceParam entranceParam3;
                        EntranceParam entranceParam4;
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                        Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
                        BravoInputConfig bravoInputConfig = commentDialogParam.getBravoInputConfig();
                        if (bravoInputConfig != null) {
                            bravoInputConfig.setSceneId(CommentPublishScene.LISTEN_AWEME);
                        }
                        ListenAwemeFragmentVM listenAwemeFragmentVM2 = listenAwemeFragmentVM;
                        String str5 = "";
                        if (listenAwemeFragmentVM2 == null || (entranceParam4 = listenAwemeFragmentVM2.a) == null || (str = entranceParam4.a) == null) {
                            str = "";
                        }
                        commentDialogParam.setPreviousPage(str);
                        ListenAwemeFragmentVM listenAwemeFragmentVM3 = listenAwemeFragmentVM;
                        if (listenAwemeFragmentVM3 == null || (entranceParam3 = listenAwemeFragmentVM3.a) == null || (str2 = entranceParam3.g) == null) {
                            str2 = "";
                        }
                        commentDialogParam.setFromGroupId(str2);
                        Map<String, Object> mobExtra = commentDialogParam.getMobExtra();
                        ListenAwemeFragmentVM listenAwemeFragmentVM4 = listenAwemeFragmentVM;
                        if (listenAwemeFragmentVM4 == null || (entranceParam2 = listenAwemeFragmentVM4.a) == null || (str3 = entranceParam2.b) == null) {
                            str3 = "";
                        }
                        mobExtra.put("previous_method", str3);
                        ListenAwemeFragmentVM listenAwemeFragmentVM5 = listenAwemeFragmentVM;
                        if (listenAwemeFragmentVM5 == null || (str4 = listenAwemeFragmentVM5.e) == null) {
                            str4 = "";
                        }
                        commentDialogParam.setEnterFrom(str4);
                        String aid = commentParam.getAweme().getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        commentDialogParam.setGroupId(aid);
                        String authorUid = commentParam.getAweme().getAuthorUid();
                        if (authorUid != null) {
                            str5 = authorUid;
                        }
                        commentDialogParam.setAuthorUid(str5);
                        ListenAwemeFragmentVM listenAwemeFragmentVM6 = listenAwemeFragmentVM;
                        if (listenAwemeFragmentVM6 != null && (entranceParam = listenAwemeFragmentVM6.a) != null) {
                            commentDialogParam.getMobExtra().putAll(C8357038e.LIZ(entranceParam));
                        }
                    }
                };
            }
        });
        if (LIZLLL()) {
            i = R.layout.__res_0x7f0d21b0;
        } else {
            i = R.layout.__res_0x7f0d21af;
        }
        c14kwLIZ.LJIIJ = Integer.valueOf(i);
        return c14kwLIZ.LIZIZ();
    }

    public static final DiggModule LIZIZ(ListenAwemeFragmentVM listenAwemeFragmentVM) {
        EntranceParam entranceParam;
        int i;
        C14KU c14kuLIZ = new C20288914Ke("listen_digg_module", R.id.n4c).LIZ();
        c14kuLIZ.LJIIJJI = (ModuleExtKt$buildDiggModule$1) new Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.module.ModuleExtKt$buildDiggModule$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, ImageView imageView, DuxTextView duxTextView) {
                ImageView duxImageView = imageView;
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                Intrinsics.checkNotNullParameter(constraintLayout, "<unused var>");
                Intrinsics.checkNotNullParameter(duxImageView, "duxImageView");
                Intrinsics.checkNotNullParameter(duxTextView2, "duxTextView");
                if (!C14KV.LIZLLL()) {
                    float fLIZJ = ListenAwemeCommonExtKt.LIZJ();
                    float f = ListenAwemeCommonExtKt.LIZ;
                    ListenAwemeCommonExtKt.LJ(duxImageView, Float.valueOf(RangesKt___RangesKt.coerceAtMost(fLIZJ, f)), Float.valueOf(24.0f), Float.valueOf(24.0f));
                    ListenAwemeCommonExtKt.LJI(duxTextView2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), f)), Float.valueOf(11.0f));
                }
                return Unit.INSTANCE;
            }
        };
        c14kuLIZ.LJFF = AFLambdaS365S0000000_12.get$arr$(470);
        c14kuLIZ.LJ = AFLambdaS365S0000000_12.get$arr$(471);
        c14kuLIZ.LJI = AFLambdaS356S0000000_4.get$arr$(395);
        c14kuLIZ.LIZ(new C20289014Kf());
        if (listenAwemeFragmentVM != null) {
            entranceParam = listenAwemeFragmentVM.a;
        } else {
            entranceParam = null;
        }
        c14kuLIZ.LIZ(new C20265714Bg(entranceParam));
        if (LIZLLL()) {
            i = R.layout.__res_0x7f0d21b6;
        } else {
            i = R.layout.__res_0x7f0d21b5;
        }
        c14kuLIZ.LJIIL = Integer.valueOf(i);
        return c14kuLIZ.LIZIZ();
    }
}
