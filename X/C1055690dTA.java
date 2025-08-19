package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.experiment.CommentEvaluationKeyboardExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055690dTA extends AbstractC1049720dJX {
    public InputFunctionConfig A;
    public InterfaceC1049520dJD B;
    public InterfaceC1061150dby C;
    public InterfaceC1058700dY1 D;
    public InterfaceC1055700dTB E;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> F;
    public Integer G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2864J;
    public Long K;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2865t;
    public String u;
    public Boolean v;
    public Boolean w;
    public String x;
    public int y;
    public int z;

    @Override // X.AbstractC1049720dJX
    public final String LIZJ() {
        return this.q;
    }

    @Override // X.InterfaceC1061360dcJ
    public final String getEventType() {
        return this.q;
    }

    @Override // X.AbstractC1049720dJX
    public final InputContent LIZIZ() {
        return LJI();
    }

    public final boolean LIZLLL() {
        InputContent inputContentLJI = LJI();
        if (inputContentLJI == null || !inputContentLJI.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final String LJFF() {
        String str;
        CommentRoot<?> commentRoot = this.d;
        if (commentRoot == null || (str = commentRoot.LIZ) == null) {
            return "";
        }
        return str;
    }

    public final InputContent LJI() {
        InterfaceC1049520dJD interfaceC1049520dJD = this.B;
        if (interfaceC1049520dJD != null) {
            return interfaceC1049520dJD.Na();
        }
        return null;
    }

    public final Comment LJIIIIZZ() {
        InterfaceC1049520dJD interfaceC1049520dJD = this.B;
        if (interfaceC1049520dJD != null) {
            return interfaceC1049520dJD.getReplyComment();
        }
        return null;
    }

    @Override // X.AbstractC1053660dPt, X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        CommentMobParameters commentMobParameters = this.s;
        if (commentMobParameters != null) {
            return commentMobParameters.getCommentTrackNode();
        }
        return null;
    }

    public final String LJ() {
        User userLIZIZ;
        String uid;
        CommentRoot<?> commentRoot = this.d;
        if (commentRoot == null || (userLIZIZ = commentRoot.LIZIZ()) == null || (uid = userLIZIZ.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public final boolean LJII() {
        Boolean boolAd;
        InterfaceC1049520dJD interfaceC1049520dJD = this.B;
        if (interfaceC1049520dJD != null && (boolAd = interfaceC1049520dJD.Ad()) != null) {
            return boolAd.booleanValue();
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (CommentEvaluationKeyboardExperiment.LIZ()) {
            if (!this.f2865t && !this.o) {
                return false;
            }
            return true;
        }
        return this.f2865t;
    }

    public final boolean LJIIJ() {
        if (!this.i && !this.k) {
            String str = LotteryManager.LIZ;
            if (!LotteryManager.LIZLLL && !LJII()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIL(boolean z) {
        InterfaceC1049520dJD interfaceC1049520dJD = this.B;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.Ed(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055690dTA(InterfaceC1048240dH9 pageOwner, FragmentActivity mActivity) {
        int iIntValue;
        Integer numValueOf;
        super(pageOwner, mActivity);
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.u = "";
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null && (numValueOf = Integer.valueOf(userLIZJ.commentInputCountLimit)) != null && numValueOf.intValue() != 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 100;
        }
        this.y = iIntValue;
        this.I = "";
    }
}
