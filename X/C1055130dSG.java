package X;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationContentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CmtInputPresenterManager;
import com.ss.android.ugc.aweme.comment.experiment.CommentFeedBottomInputLiveFixSettings;
import com.ss.android.ugc.aweme.comment.input.ContentModelTAG;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055130dSG extends AbstractC1053660dPt {
    public InterfaceC1055630dT4 A;
    public InterfaceC1055120dSF B;
    public InterfaceC1055400dSh C;
    public InterfaceC1055670dT8 D;
    public InterfaceC1054380dR3 E;
    public InterfaceC1055620dT3 F;
    public InterfaceC1047640dGB G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f2861J;
    public String K;
    public String L;
    public Integer M;
    public int N;
    public CommentInputParam h;
    public InterfaceC1054340dQz i;
    public int j;
    public final FeedLiveShareParams k;
    public InterfaceC1049520dJD l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2862m;
    public Context n;
    public C1055180dSL o;
    public InputFunctionConfig p;
    public FeedPlayerContext q;
    public Integer r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f2863t;
    public InputContent u;
    public CommentConfigStruct v;
    public InterfaceC1051110dLm w;
    public InterfaceC1055490dSq x;
    public InterfaceC1055740dTF y;
    public InterfaceC1055710dTC z;

    public final Integer LJFF() {
        AbstractC1055390dSg abstractC1055390dSg;
        CommentInputParam commentInputParam = this.h;
        if (commentInputParam != null && (abstractC1055390dSg = commentInputParam.LIZJ) != null) {
            return abstractC1055390dSg.LIZJ();
        }
        return null;
    }

    public final String LJII() {
        CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
        if (commentRootLJIIJJI != null) {
            return commentRootLJIIJJI.LIZ;
        }
        return null;
    }

    public final C1054510dRG LJIIIZ() {
        CommentInputParam commentInputParam = this.h;
        if (commentInputParam != null) {
            return commentInputParam.LJFF;
        }
        return null;
    }

    public final Comment LJIIJ() {
        InterfaceC1054380dR3 interfaceC1054380dR3 = this.E;
        if (interfaceC1054380dR3 != null) {
            return interfaceC1054380dR3.getReplyComment();
        }
        return null;
    }

    @Override // X.AbstractC1053660dPt, X.InterfaceC1061360dcJ
    public final CommentRoot<?> LJIIJJI() {
        AbstractC1055390dSg abstractC1055390dSg;
        CommentInputParam commentInputParam = this.h;
        if (commentInputParam != null && (abstractC1055390dSg = commentInputParam.LIZJ) != null) {
            return abstractC1055390dSg.LIZLLL();
        }
        return null;
    }

    public final Resources LJIIL() {
        Resources resources = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @Override // X.InterfaceC1061360dcJ
    public final String getEventType() {
        AbstractC1055390dSg abstractC1055390dSg;
        CommentInputParam commentInputParam = this.h;
        if (commentInputParam != null && (abstractC1055390dSg = commentInputParam.LIZJ) != null) {
            return abstractC1055390dSg.LJ();
        }
        return null;
    }

    @Override // X.AbstractC1053660dPt, X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        C1054510dRG c1054510dRG;
        CommentInputParam commentInputParam = this.h;
        if (commentInputParam != null && (c1054510dRG = commentInputParam.LJFF) != null) {
            return c1054510dRG.LJFF;
        }
        return null;
    }

    public final InterfaceC1055610dT2 LJI() {
        ContentModelTAG contentModelTAG;
        if (this.o == null) {
            FragmentActivity fragmentActivity = this.b;
            CommentInputParam commentInputParam = this.h;
            if (commentInputParam != null) {
                contentModelTAG = commentInputParam.LJIIZILJ;
            } else {
                contentModelTAG = null;
            }
            this.o = C1054360dR1.LIZ(fragmentActivity, contentModelTAG);
        }
        return this.o;
    }

    @Override // X.AbstractC1053660dPt, X.InterfaceC1061360dcJ
    public final Context getContext() {
        Context context;
        Context context2 = this.n;
        if (context2 != null) {
            Intrinsics.checkNotNull(context2);
            return context2;
        }
        Fragment fragment = this.e;
        if (fragment != null && fragment.isAdded()) {
            Fragment fragment2 = this.e;
            if (fragment2 != null) {
                context = fragment2.getContext();
            } else {
                context = null;
            }
            this.n = context;
            Intrinsics.checkNotNull(context);
            return context;
        }
        FragmentActivity fragmentActivity = this.b;
        this.n = fragmentActivity;
        return fragmentActivity;
    }

    public final String LIZLLL() {
        boolean z;
        Aweme awemeLIZIZ;
        String authorUid;
        FeedCommentConfigStruct feedCommentConfigStruct;
        CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
        if (commentRootLJIIJJI != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        CommentRoot<?> commentRootLJIIJJI2 = LJIIJJI();
        if (commentRootLJIIJJI2 != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI2);
        } else {
            awemeLIZIZ = null;
        }
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            return "留下你的友善评论吧";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (awemeLIZIZ != null) {
            authorUid = awemeLIZIZ.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (Intrinsics.areEqual(curUserId, authorUid) || awemeLIZIZ == null || (feedCommentConfigStruct = awemeLIZIZ.feedCommentConfig) == null || feedCommentConfigStruct.authorAuditStatus != 1) {
            return null;
        }
        return "作者已选择部分评论不展示";
    }

    public final String LJ() {
        HintConfig hintConfig;
        String str;
        HintConfig hintConfig2;
        CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
        boolean z = false;
        if (commentRootLJIIJJI != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
            z = true;
        }
        String str2 = null;
        Aweme awemeLIZIZ = null;
        str2 = null;
        if (z) {
            CommentRoot<?> commentRootLJIIJJI2 = LJIIJJI();
            if (commentRootLJIIJJI2 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI2);
            }
            return C1053410dPU.LIZ(this.b, awemeLIZIZ);
        }
        if (CommentEvaluatePageBuildExp.LIZ()) {
            CommentInputParam commentInputParam = this.h;
            if (commentInputParam != null && (hintConfig2 = commentInputParam.LJI) != null) {
                str2 = hintConfig2.LIZJ;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                CommentInputParam commentInputParam2 = this.h;
                if (commentInputParam2 == null || (hintConfig = commentInputParam2.LJI) == null || (str = hintConfig.LIZJ) == null) {
                    return C241000ph.LIZ;
                }
                return str;
            }
        }
        return C241000ph.LIZ;
    }

    public final InputFunctionConfig LJIIIIZZ() {
        InputFunctionConfig inputFunctionConfig;
        CommentRoot<?> commentRootLJIIJJI;
        InputFunctionConfig inputFunctionConfig2;
        int i;
        if (this.p == null) {
            CommentInputParam commentInputParam = this.h;
            if (commentInputParam != null) {
                i = commentInputParam.LJIIJJI;
            } else {
                i = 0;
            }
            this.p = LIZIZ(i);
        }
        CommentRoot<?> commentRootLJIIJJI2 = LJIIJJI();
        if ((commentRootLJIIJJI2 == null || !C1052020dNF.LJIILL(commentRootLJIIJJI2)) && (inputFunctionConfig = this.p) != null) {
            inputFunctionConfig.setImageLivePhotoEnable(false);
        }
        if (((Number) CommentFeedBottomInputLiveFixSettings.LIZ.getValue()).intValue() == 1 && LIZJ().isImageLivePhotoEnable() && (commentRootLJIIJJI = LJIIJJI()) != null && C1052020dNF.LJIILL(commentRootLJIIJJI) && (inputFunctionConfig2 = this.p) != null) {
            inputFunctionConfig2.setImageLivePhotoEnable(true);
        }
        InputFunctionConfig inputFunctionConfig3 = this.p;
        Intrinsics.checkNotNull(inputFunctionConfig3);
        return inputFunctionConfig3;
    }

    public final InputFunctionConfig LIZJ() {
        FastEmojiConfig fastEmojiConfig;
        boolean z;
        int i;
        BravoInputConfig bravoInputConfig;
        String fullPageTitle;
        BravoInputConfig bravoInputConfig2;
        EvaluationContentConfig evaluationContentConfig;
        BravoInputConfig bravoInputConfig3;
        ExtConfig extConfig;
        BravoInputConfig bravoInputConfig4;
        BravoInputConfig bravoInputConfig5;
        RichEditorConfig richEditorConfig;
        FastEmojiConfig fastEmojiConfig2;
        InputFunctionConfig.Companion.getClass();
        C1055270dSU c1055270dSU = new C1055270dSU();
        CommentInputParam commentInputParam = this.h;
        Boolean boolValueOf = null;
        if (commentInputParam != null) {
            fastEmojiConfig = commentInputParam.LJIIIIZZ;
        } else {
            fastEmojiConfig = null;
        }
        boolean z2 = false;
        if (fastEmojiConfig == null) {
            z = true;
        } else {
            z = false;
        }
        c1055270dSU.LJIIIZ = z;
        if (commentInputParam != null && (fastEmojiConfig2 = commentInputParam.LJIIIIZZ) != null) {
            boolValueOf = Boolean.valueOf(fastEmojiConfig2.getX3Style());
        }
        c1055270dSU.LJJI = boolValueOf;
        CommentInputParam commentInputParam2 = this.h;
        if (commentInputParam2 != null) {
            i = commentInputParam2.LJIILL;
        } else {
            i = -1;
        }
        c1055270dSU.LJIIJ = i;
        if (commentInputParam2 != null && (bravoInputConfig5 = commentInputParam2.LJIIJ) != null && (richEditorConfig = bravoInputConfig5.getRichEditorConfig()) != null) {
            c1055270dSU.LIZLLL = !richEditorConfig.getMultiEnable();
            c1055270dSU.LJFF = !richEditorConfig.getAudioEnable();
            c1055270dSU.LJI = !richEditorConfig.getShootEnable();
            c1055270dSU.LIZJ = !richEditorConfig.getImageEnable();
            c1055270dSU.LIZ = !richEditorConfig.getAtEnable();
            c1055270dSU.LJII = !richEditorConfig.getEmojiEnable();
            c1055270dSU.LIZIZ = !richEditorConfig.getGifEnable();
            c1055270dSU.LJIJJLI = !richEditorConfig.getPreviewEnable();
            c1055270dSU.LJIL = richEditorConfig.getImageLivePhotoEnable();
            c1055270dSU.LJIJJ = richEditorConfig.getEnableAlbumCamera();
            richEditorConfig.getExtRichFunc();
            if (!richEditorConfig.getMultiEnable() && !richEditorConfig.getAudioEnable() && !richEditorConfig.getShootEnable() && !richEditorConfig.getImageEnable() && !richEditorConfig.getAtEnable() && !richEditorConfig.getEmojiEnable() && !richEditorConfig.getGifEnable() && !richEditorConfig.getCanHideAll()) {
                c1055270dSU.LJII = false;
            }
            richEditorConfig.getExtRichFunc();
        }
        CommentInputParam commentInputParam3 = this.h;
        if (commentInputParam3 == null || (bravoInputConfig4 = commentInputParam3.LJIIJ) == null || bravoInputConfig4.getFastEmojiConfig() == null) {
            z2 = true;
        }
        c1055270dSU.LJIIIZ = z2;
        CommentInputParam commentInputParam4 = this.h;
        if (commentInputParam4 != null && (bravoInputConfig3 = commentInputParam4.LJIIJ) != null && (extConfig = bravoInputConfig3.getExtConfig()) != null) {
            c1055270dSU.LJIILJJIL = !extConfig.getAnonymousEnabled();
            c1055270dSU.LJIILL = !extConfig.getCustomExtensionEnabled();
            c1055270dSU.LJIILLIIL = extConfig.getCustomExtensions();
            c1055270dSU.LJIJ = extConfig.isMultiImageDisabled();
            c1055270dSU.LJIJI = extConfig.isMultiSelectDefault();
        }
        CommentInputParam commentInputParam5 = this.h;
        if (commentInputParam5 != null && (bravoInputConfig2 = commentInputParam5.LJIIJ) != null && (evaluationContentConfig = bravoInputConfig2.getEvaluationContentConfig()) != null) {
            c1055270dSU.LJJ = evaluationContentConfig;
        }
        CommentInputParam commentInputParam6 = this.h;
        if (commentInputParam6 != null && (bravoInputConfig = commentInputParam6.LJIIJ) != null && (fullPageTitle = bravoInputConfig.getFullPageTitle()) != null) {
            c1055270dSU.LJIIL = fullPageTitle;
        }
        return c1055270dSU.LIZ();
    }

    public final void LJIILIIL(boolean z) {
        InterfaceC1055490dSq interfaceC1055490dSq;
        InterfaceC1055610dT2 interfaceC1055610dT2LJI;
        String cid;
        InputContent inputContent = this.u;
        CharSequence charSequenceFy0 = null;
        if (inputContent != null && (interfaceC1055610dT2LJI = LJI()) != null) {
            String strLJII = LJII();
            Comment commentLJIIJ = LJIIJ();
            if (commentLJIIJ != null) {
                cid = commentLJIIJ.getCid();
            } else {
                cid = null;
            }
            ((C1055180dSL) interfaceC1055610dT2LJI).DR0(inputContent, strLJII, cid);
        }
        if (z && (interfaceC1055490dSq = this.x) != null) {
            InterfaceC1055630dT4 interfaceC1055630dT4 = this.A;
            if (interfaceC1055630dT4 != null) {
                charSequenceFy0 = interfaceC1055630dT4.fy0(true);
            }
            interfaceC1055490dSq.DY(charSequenceFy0);
        }
    }

    public final InputFunctionConfig LIZIZ(int i) {
        switch (i) {
            case 0:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU = new C1055270dSU();
                c1055270dSU.LJIL = true;
                return c1055270dSU.LIZ();
            case 1:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU2 = new C1055270dSU();
                c1055270dSU2.LIZ = true;
                c1055270dSU2.LIZIZ = true;
                c1055270dSU2.LIZJ = true;
                c1055270dSU2.LIZLLL = true;
                c1055270dSU2.LJFF = true;
                c1055270dSU2.LJI = true;
                return c1055270dSU2.LIZ();
            case 2:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU3 = new C1055270dSU();
                c1055270dSU3.LIZJ = true;
                c1055270dSU3.LIZLLL = true;
                c1055270dSU3.LJI = true;
                c1055270dSU3.LJFF = true;
                return c1055270dSU3.LIZ();
            case 3:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU4 = new C1055270dSU();
                c1055270dSU4.LIZLLL = true;
                c1055270dSU4.LJI = true;
                return c1055270dSU4.LIZ();
            case 4:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU5 = new C1055270dSU();
                c1055270dSU5.LJI = true;
                c1055270dSU5.LJIILIIL = true;
                c1055270dSU5.LJIIZILJ = true;
                c1055270dSU5.LJ = true;
                c1055270dSU5.LIZLLL = true;
                c1055270dSU5.LJFF = true;
                if (CommentEvaluatePageBuildExp.LIZ()) {
                    c1055270dSU5.LJIIJ = CameraPositionSearchWaitTime.DEFAULT;
                    c1055270dSU5.LJJI = Boolean.FALSE;
                    c1055270dSU5.LJIL = false;
                } else {
                    c1055270dSU5.LIZ = true;
                    c1055270dSU5.LIZIZ = true;
                    c1055270dSU5.LJII = true;
                    c1055270dSU5.LJIILJJIL = false;
                    c1055270dSU5.LJIJ = true;
                }
                return c1055270dSU5.LIZ();
            case 5:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU6 = new C1055270dSU();
                c1055270dSU6.LJ = true;
                c1055270dSU6.LJI = true;
                c1055270dSU6.LJFF = true;
                return c1055270dSU6.LIZ();
            case 6:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU7 = new C1055270dSU();
                c1055270dSU7.LJI = true;
                return c1055270dSU7.LIZ();
            case 7:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU8 = new C1055270dSU();
                c1055270dSU8.LIZ = true;
                c1055270dSU8.LIZIZ = true;
                c1055270dSU8.LIZJ = true;
                c1055270dSU8.LIZLLL = true;
                c1055270dSU8.LJFF = true;
                c1055270dSU8.LJI = true;
                c1055270dSU8.LJ = false;
                c1055270dSU8.LJIIIZ = true;
                c1055270dSU8.LJIIIIZZ = true;
                c1055270dSU8.LJIJJLI = true;
                return c1055270dSU8.LIZ();
            case 8:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU9 = new C1055270dSU();
                c1055270dSU9.LIZLLL = true;
                c1055270dSU9.LJI = true;
                c1055270dSU9.LJFF = true;
                c1055270dSU9.LJIILIIL = true;
                c1055270dSU9.LJIJJLI = true;
                return c1055270dSU9.LIZ();
            case 9:
                return LIZJ();
            case 10:
                InputFunctionConfig.Companion.getClass();
                C1055270dSU c1055270dSU10 = new C1055270dSU();
                c1055270dSU10.LIZ = true;
                return c1055270dSU10.LIZ();
            default:
                InputFunctionConfig.Companion.getClass();
                return new C1055270dSU().LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055130dSG(CmtInputPresenterManager pageOwner, FragmentActivity mActivity) {
        FeedLiveShareParams feedLiveShareParamsLJFF;
        AbstractC1055390dSg abstractC1055390dSg;
        super(pageOwner, mActivity);
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        CommentInputParam commentInputParam = this.h;
        if (commentInputParam != null && (abstractC1055390dSg = commentInputParam.LIZJ) != null) {
            feedLiveShareParamsLJFF = abstractC1055390dSg.LJFF();
        } else {
            feedLiveShareParamsLJFF = null;
        }
        this.k = feedLiveShareParamsLJFF;
    }
}
