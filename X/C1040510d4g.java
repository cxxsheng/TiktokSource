package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentImageComponentLiveOpt;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040510d4g extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public RemoteImageView e;
    public LongPressLayout f;
    public View g;
    public View h;
    public DuxImageView i;
    public DuxTextView j;
    public ViewStubDelegate<ConstraintLayout> k;
    public UrlModel l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f2835m;
    public DuxImageView n;
    public FrameLayout o;
    public TextView p;
    public long q;
    public Comment r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1040510d4g(C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.k = C1037840d0N.LIZ(R.id.lif, rootView, CommentListQualityOptExp.LIZ());
    }

    public final void LJJIIJ(float f) {
        GenericDraweeHierarchy hierarchy;
        RoundingParams roundingParams;
        GenericDraweeHierarchy hierarchy2;
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(f);
            RemoteImageView remoteImageView2 = this.e;
            if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(roundingParams);
            }
        }
    }

    public final void LJJIIZI(Comment comment) {
        List<CommentImageStruct> imageList;
        List<CommentImageStruct> imageList2;
        FrameLayout frameLayout;
        TextView textView;
        if (!C1037030cz4.LIZIZ()) {
            return;
        }
        Integer numValueOf = null;
        if (this.o == null) {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.k;
            if (viewStubDelegate != null) {
                frameLayout = (FrameLayout) viewStubDelegate.LIZLLL(R.id.ro1);
            } else {
                frameLayout = null;
            }
            this.o = frameLayout;
            ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.k;
            if (viewStubDelegate2 != null) {
                textView = (TextView) viewStubDelegate2.LIZLLL(R.id.ro2);
            } else {
                textView = null;
            }
            this.p = textView;
        }
        if (comment != null && (imageList = comment.getImageList()) != null && imageList.size() > 1) {
            FrameLayout frameLayout2 = this.o;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            TextView textView2 = this.p;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                if (comment != null && (imageList2 = comment.getImageList()) != null) {
                    numValueOf = Integer.valueOf(imageList2.size() - 1);
                }
                sb.append(numValueOf);
                textView2.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        FrameLayout frameLayout3 = this.o;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setVisibility(8);
    }

    public final void LJJIJ(Comment comment) {
        DuxImageView duxImageView = null;
        LinearLayout linearLayout = null;
        if (!C1037030cz4.LIZJ()) {
            if (this.f2835m == null) {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.k;
                if (viewStubDelegate != null) {
                    linearLayout = (LinearLayout) viewStubDelegate.LIZLLL(R.id.lhw);
                }
                this.f2835m = linearLayout;
                if (linearLayout != null) {
                    C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(linearLayout);
                    c1317904z0LIZ.LIZ(R.color.__res_0x7f060035);
                    c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
                    c1317904z0LIZ.LIZJ();
                }
            }
            LinearLayout linearLayout2 = this.f2835m;
            if (linearLayout2 != null) {
                ViewExtentionKt.LIZIZ(linearLayout2, C1044620dBJ.LJJIJIL(comment));
                return;
            }
            return;
        }
        if (this.n == null) {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.k;
            if (viewStubDelegate2 != null) {
                duxImageView = (DuxImageView) viewStubDelegate2.LIZLLL(R.id.o9v);
            }
            this.n = duxImageView;
        }
        DuxImageView duxImageView2 = this.n;
        if (duxImageView2 == null) {
            return;
        }
        ViewExtentionKt.LIZIZ(duxImageView2, C1044620dBJ.LJJIJL(0, comment));
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) throws InterruptedException {
        List<CommentImageStruct> imageList;
        UrlModel mediumUrl;
        String cid;
        Integer width;
        Integer height;
        CommentImageStruct commentImageStruct;
        List<CommentImageStruct> imageList2;
        List<CommentImageStruct> imageList3;
        CommentImageStruct commentImageStruct2;
        List<CommentImageStruct> imageList4;
        ViewStubDelegate<ConstraintLayout> viewStubDelegate;
        List<CommentImageStruct> imageList5;
        UrlModel mediumUrl2;
        String cid2;
        Integer width2;
        Integer height2;
        List<CommentImageStruct> imageList6;
        CommentImageStruct commentImageStruct3;
        Comment comment;
        List<CommentImageStruct> imageList7;
        View viewLIZJ;
        View viewLIZJ2;
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        this.r = s.LIZ;
        if (C1037030cz4.LIZ() && (comment = this.r) != null && (imageList7 = comment.getImageList()) != null && imageList7.size() > 1) {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.k;
            if (viewStubDelegate2 != null && (viewLIZJ2 = viewStubDelegate2.LIZJ()) != null) {
                C1044620dBJ.LJJJJZI(viewLIZJ2, null, null, null, null, Integer.valueOf(UnitUtils.dp2px(20)), null);
            }
            ViewStubDelegate<ConstraintLayout> viewStubDelegate3 = this.k;
            if (viewStubDelegate3 != null && (viewLIZJ = viewStubDelegate3.LIZJ()) != null) {
                C1044620dBJ.LJJJJZI(viewLIZJ, null, null, null, Integer.valueOf(UnitUtils.dp2px(6)), null, null);
            }
        }
        Comment comment2 = this.r;
        if (CommentListQualityOptExp.LIZ()) {
            if (comment2 != null && (imageList5 = comment2.getImageList()) != null && imageList5.size() == 1) {
                if (comment2 != null && (imageList6 = comment2.getImageList()) != null && (commentImageStruct3 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList6, 0)) != null) {
                    mediumUrl2 = commentImageStruct3.getMediumUrl();
                } else {
                    mediumUrl2 = null;
                }
                if (comment2 != null) {
                    cid2 = comment2.getCid();
                } else {
                    cid2 = null;
                }
                if (mediumUrl2 != null) {
                    width2 = mediumUrl2.getWidth();
                    height2 = mediumUrl2.getHeight();
                } else {
                    width2 = null;
                    height2 = null;
                }
                C1040620d4r.LIZIZ(width2, height2, 0, cid2);
                ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(this, comment2, 32);
                ViewStubDelegate<ConstraintLayout> viewStubDelegate4 = this.k;
                if (viewStubDelegate4 != null && viewStubDelegate4.LIZ()) {
                    aLambdaS549S0200000_24.invoke();
                } else {
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate5 = this.k;
                    if (viewStubDelegate5 != null) {
                        viewStubDelegate5.LJ(aLambdaS549S0200000_24);
                    }
                }
            } else {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate6 = this.k;
                if (viewStubDelegate6 != null && viewStubDelegate6.LIZ() && (viewStubDelegate = this.k) != null) {
                    viewStubDelegate.LJII(8);
                }
            }
            new C1041510d6I(LJJ(), comment2, null, false);
            return;
        }
        if ((comment2 != null && (imageList4 = comment2.getImageList()) != null && imageList4.size() == 1) || (C1037030cz4.LIZIZ() && comment2 != null && (imageList = comment2.getImageList()) != null && imageList.size() > 1)) {
            if (comment2 != null && (imageList3 = comment2.getImageList()) != null && (commentImageStruct2 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList3, 0)) != null) {
                mediumUrl = commentImageStruct2.getMediumUrl();
            } else {
                mediumUrl = null;
            }
            if (comment2 != null) {
                cid = comment2.getCid();
            } else {
                cid = null;
            }
            if (mediumUrl != null) {
                width = mediumUrl.getWidth();
                height = mediumUrl.getHeight();
            } else {
                width = null;
                height = null;
            }
            C1040620d4r.LIZIZ(width, height, 0, cid);
            ViewStubDelegate<ConstraintLayout> viewStubDelegate7 = this.k;
            if (viewStubDelegate7 != null) {
                viewStubDelegate7.LJII(0);
            }
            if (comment2 != null && (imageList2 = comment2.getImageList()) != null) {
                commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, 0);
            } else {
                commentImageStruct = null;
            }
            LJJIIJZLJL(comment2, commentImageStruct);
            if (CommentImageComponentLiveOpt.LIZ()) {
                LJJIJ(comment2);
                LJJIIZI(comment2);
            }
        } else {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate8 = this.k;
            if (viewStubDelegate8 != null && viewStubDelegate8.LIZJ) {
                viewStubDelegate8.LJII(8);
            }
        }
        if (!CommentImageComponentLiveOpt.LIZ()) {
            LJJIJ(comment2);
            LJJIIZI(comment2);
        }
        new C1041510d6I(LJJ(), comment2, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0224 A[PHI: r1
      0x0224: PHI (r1v1 java.lang.Integer) = (r1v0 java.lang.Integer), (r1v27 java.lang.Integer) binds: [B:133:0x0220, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.ss.android.ugc.aweme.comment.model.Comment r9, com.ss.android.ugc.aweme.comment.model.CommentImageStruct r10) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040510d4g.LJJIIJZLJL(com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.model.CommentImageStruct):void");
    }
}
