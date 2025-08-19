package X;

import android.view.View;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.view.CommentTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042100d7F {
    public final View LIZ;
    public final CommentTextView LIZIZ;
    public final TextExtraStruct LIZJ;
    public final String LIZLLL;
    public final Comment LJ;
    public final boolean LJFF;
    public final CommentRoot<?> LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final Function4<String, String, TextExtraStruct, String, Unit> LJIILJJIL;
    public final VideoCommentPageParam LJIILL;
    public final InterfaceC1039280d2h LJIILLIIL;
    public final InterfaceC1051350dMA LJIIZILJ;

    public C1042100d7F(View itemView, CommentTextView commentTextView, TextExtraStruct textExtraStruct, String str, Comment comment, boolean z, CommentRoot commentRoot, String str2, String str3, String str4, boolean z2, String str5, String str6, Function4 mobHyperLinkClickEvent, VideoCommentPageParam videoCommentPageParam, InterfaceC1039280d2h interfaceC1039280d2h, InterfaceC1051350dMA interfaceC1051350dMA, int i) {
        String str7 = str;
        TextExtraStruct textExtraStruct2 = textExtraStruct;
        CommentRoot commentRoot2 = commentRoot;
        Comment comment2 = comment;
        String str8 = str4;
        String str9 = str3;
        String str10 = str2;
        String str11 = str6;
        String str12 = str5;
        boolean z3 = z2;
        InterfaceC1051350dMA interfaceC1051350dMA2 = interfaceC1051350dMA;
        InterfaceC1039280d2h interfaceC1039280d2h2 = interfaceC1039280d2h;
        VideoCommentPageParam videoCommentPageParam2 = videoCommentPageParam;
        CommentTextView commentTextView2 = (i & 2) != 0 ? null : commentTextView;
        textExtraStruct2 = (i & 4) != 0 ? null : textExtraStruct2;
        str7 = (i & 8) != 0 ? null : str7;
        comment2 = (i & 16) != 0 ? null : comment2;
        commentRoot2 = (i & 64) != 0 ? null : commentRoot2;
        str10 = (i & 128) != 0 ? null : str10;
        str9 = (i & 256) != 0 ? null : str9;
        str8 = (i & 512) != 0 ? null : str8;
        z3 = (i & 1024) != 0 ? false : z3;
        str12 = (i & 4096) != 0 ? null : str12;
        str11 = (i & 8192) != 0 ? null : str11;
        videoCommentPageParam2 = (32768 & i) != 0 ? null : videoCommentPageParam2;
        interfaceC1039280d2h2 = (65536 & i) != 0 ? null : interfaceC1039280d2h2;
        interfaceC1051350dMA2 = (i & 131072) != 0 ? null : interfaceC1051350dMA2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mobHyperLinkClickEvent, "mobHyperLinkClickEvent");
        this.LIZ = itemView;
        this.LIZIZ = commentTextView2;
        this.LIZJ = textExtraStruct2;
        this.LIZLLL = str7;
        this.LJ = comment2;
        this.LJFF = z;
        this.LJI = commentRoot2;
        this.LJII = str10;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str8;
        this.LJIIJ = z3;
        this.LJIIJJI = 0;
        this.LJIIL = str12;
        this.LJIILIIL = str11;
        this.LJIILJJIL = mobHyperLinkClickEvent;
        this.LJIILL = videoCommentPageParam2;
        this.LJIILLIIL = interfaceC1039280d2h2;
        this.LJIIZILJ = interfaceC1051350dMA2;
    }
}
