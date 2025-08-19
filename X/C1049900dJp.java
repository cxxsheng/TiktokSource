package X;

import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.AudioModel;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.VideoModel;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.PasteEditMethod;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049900dJp extends AbstractC1049910dJq<CommentPublishParameters, C1049900dJp> {
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public Comment LJIILIIL;
    public boolean LJIIZILJ;
    public InputContent LJIJJ;
    public CommentRoot<?> LJIJJLI;
    public String LJIL;
    public String LJJ;
    public boolean LJJI;
    public String LJJIFFI;
    public String LJJII;
    public User LJJIII;
    public int LJJIIJ;
    public Integer LJJIIJZLJL;
    public String LJJIJ;
    public Long LJIIIIZZ = 0L;
    public Long LJIIIZ = 0L;
    public Set<Comment> LJIILJJIL = new LinkedHashSet();
    public String LJIILL = "";
    public String LJIILLIIL = "";
    public String LJIJ = "unknown";
    public final boolean LJIJI = true;
    public PasteEditMethod LJJIIZ = PasteEditMethod.UNKNOWN;
    public int LJJIIZI = -1;

    @Override // X.AbstractC1049910dJq
    public final C1049900dJp LIZ() {
        return this;
    }

    public final CommentPublishParameters LJI() {
        long jLongValue;
        CommentPublishParameters commentPublishParameters = new CommentPublishParameters();
        commentPublishParameters.f9001m = this.LIZ;
        commentPublishParameters.a = this.LIZIZ;
        commentPublishParameters.b = this.LIZJ;
        commentPublishParameters.c = this.LIZLLL;
        commentPublishParameters.d = this.LJ;
        commentPublishParameters.e = this.LJFF;
        commentPublishParameters.f = this.LJI;
        commentPublishParameters.j = this.LJIIJ;
        commentPublishParameters.p = this.LJIIJJI;
        commentPublishParameters.z = this.LJIIL;
        commentPublishParameters.i = this.LJII;
        String strLIZ = ((C788050Uoy) C21400218iD.LJ()).LIZ(this.LIZ);
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        commentPublishParameters.k = strLIZ;
        commentPublishParameters.n = this.LJIILIIL;
        Set<Comment> set = this.LJIILJJIL;
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        commentPublishParameters.o = set;
        String str = this.LJIILL;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        commentPublishParameters.l = str;
        Long l = this.LJIIIIZZ;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        commentPublishParameters.r = jLongValue;
        Long l2 = this.LJIIIZ;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        commentPublishParameters.s = jLongValue2;
        commentPublishParameters.u = this.LJIIZILJ;
        String str2 = this.LJIJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        commentPublishParameters.v = str2;
        commentPublishParameters.w = this.LJIJJLI;
        commentPublishParameters.x = this.LJIJI;
        commentPublishParameters.y = this.LJIJJ;
        String str3 = this.LJIILLIIL;
        if (str3 == null) {
            str3 = "";
        }
        commentPublishParameters.q = str3;
        commentPublishParameters.A = this.LJIL;
        commentPublishParameters.B = null;
        commentPublishParameters.C = this.LJJ;
        commentPublishParameters.D = this.LJJI;
        commentPublishParameters.F = this.LJJII;
        commentPublishParameters.G = this.LJJIII;
        commentPublishParameters.H = this.LJJIIJ;
        commentPublishParameters.I = this.LJJIIJZLJL;
        PasteEditMethod pasteEditMethod = this.LJJIIZ;
        Intrinsics.checkNotNullParameter(pasteEditMethod, "<set-?>");
        commentPublishParameters.f9000J = pasteEditMethod;
        commentPublishParameters.K = this.LJJIIZI;
        commentPublishParameters.E = this.LJJIFFI;
        commentPublishParameters.L = this.LJJIJ;
        return commentPublishParameters;
    }

    public final void LJII(InputContent inputContent) {
        InputContent inputContent2;
        if (inputContent != null) {
            inputContent2 = new InputContent();
            if (!C082700Co.LIZ) {
                inputContent2.LIZ = inputContent.LIZ;
            }
            inputContent2.LIZLLL(inputContent.LJ);
            inputContent2.LJFF(inputContent.LJFF);
            VideoModel videoModel = inputContent.LJI;
            VideoModel videoModel2 = inputContent2.LJI;
            inputContent2.LJI = videoModel;
            InterfaceC1049920dJr interfaceC1049920dJr = inputContent2.LIZJ;
            if (interfaceC1049920dJr != null) {
                interfaceC1049920dJr.invoke(videoModel2, videoModel);
            }
            AudioModel audioModel = inputContent.LJII;
            AudioModel audioModel2 = inputContent2.LJII;
            inputContent2.LJII = audioModel;
            InterfaceC1049920dJr interfaceC1049920dJr2 = inputContent2.LIZJ;
            if (interfaceC1049920dJr2 != null) {
                interfaceC1049920dJr2.invoke(audioModel2, audioModel);
            }
            CameraCommentInputStruct cameraCommentInputStruct = inputContent.LJIIIIZZ;
            CameraCommentInputStruct cameraCommentInputStruct2 = inputContent2.LJIIIIZZ;
            inputContent2.LJIIIIZZ = cameraCommentInputStruct;
            InterfaceC1049920dJr interfaceC1049920dJr3 = inputContent2.LIZJ;
            if (interfaceC1049920dJr3 != null) {
                interfaceC1049920dJr3.invoke(cameraCommentInputStruct2, cameraCommentInputStruct);
            }
            inputContent2.LJ(inputContent.LJIIIZ);
        } else {
            inputContent2 = null;
        }
        this.LJIJJ = inputContent2;
    }
}
