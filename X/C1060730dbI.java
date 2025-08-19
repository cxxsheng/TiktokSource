package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060730dbI extends C1038620d1d<C1060720dbH> {
    public final C1059250dYu g;
    public CommentRoot<?> h;
    public VideoCommentPageParam i;
    public InterfaceC1060840dbT j;
    public C1060820dbR k;
    public ICommentAnchorService l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2875m;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final boolean fl1() {
        return C1038630d1e.LIZ;
    }

    public final CommonAnchorStruct ml1() {
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.h);
        if (awemeLIZIZ != null) {
            return awemeLIZIZ.commonAnchor;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        r2 = X.C03UV.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b8, code lost:
    
        if (r2.containsKey(r4) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        r0 = (java.lang.Class) ((java.util.LinkedHashMap) X.C03UV.LIZ).get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        if (r0 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c6, code lost:
    
        r0 = (com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService) r0.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
    
        if (r0 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ce, code lost:
    
        r2.put(r4, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d1, code lost:
    
        r0 = r2.get(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0239 A[PHI: r4
      0x0239: PHI (r4v3 com.ss.ugc.aweme.CommonAnchorStruct) = (r4v2 com.ss.ugc.aweme.CommonAnchorStruct), (r4v5 com.ss.ugc.aweme.CommonAnchorStruct) binds: [B:153:0x0236, B:132:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0295 A[PHI: r13
      0x0295: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String), (r13v3 java.lang.String) binds: [B:186:0x0291, B:74:0x0123, B:76:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v102, types: [X.0dbR] */
    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(X.C08TW r19) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1060730dbI.cl1(X.08TW):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060730dbI(C1059250dYu cmtContext, C1060720dbH initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = cmtContext;
    }
}
