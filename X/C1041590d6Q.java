package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.CommentVHPreloadDelayOpt;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreCreateViewOptHolderManager;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.PublishComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ShareComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.TimeComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.experiment.CommentBigFontSpaceConfig;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041590d6Q {
    public final BaseCommentAdapter<ICommentItem> LIZ;
    public Fragment LIZIZ;
    public final C644350P9a LIZJ;
    public final Context LIZLLL;
    public final CommentPreCreateViewOptHolderManager LJ;
    public InterfaceC1041670d6Y LJFF;
    public final C1040790d58 LJI;
    public final ViewOnLayoutChangeListenerC1041600d6R LJII;

    public final VideoCommentPageParam LJ() {
        return this.LIZ.LLLZIL();
    }

    public final String LIZJ() {
        VideoCommentPageParam videoCommentPageParamLLLZIL = this.LIZ.LLLZIL();
        if (videoCommentPageParamLLLZIL != null) {
            return videoCommentPageParamLLLZIL.getCommentTag();
        }
        return null;
    }

    public final RecyclerView.ViewHolder LJFF(int i) {
        Integer numValueOf;
        int i2;
        int i3;
        CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager = this.LJ;
        RecyclerView.ViewHolder viewHolder = null;
        Integer numValueOf2 = null;
        viewHolder = null;
        viewHolder = null;
        if (commentPreCreateViewOptHolderManager != null) {
            synchronized (commentPreCreateViewOptHolderManager.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#getCache type=");
                sb.append(i);
                sb.append(", list size=");
                List list = (List) ((LinkedHashMap) commentPreCreateViewOptHolderManager.LIZLLL).get(Integer.valueOf(i));
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                List list2 = (List) ((LinkedHashMap) commentPreCreateViewOptHolderManager.LIZLLL).get(Integer.valueOf(i));
                if (list2 != null && list2.size() > 0) {
                    RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) list2.get(0);
                    list2.remove(viewHolder2);
                    int size = list2.size();
                    C1041610d6S c1041610d6S = commentPreCreateViewOptHolderManager.LJ.get(i);
                    if (c1041610d6S != null) {
                        i2 = c1041610d6S.LIZJ;
                    } else {
                        i2 = 0;
                    }
                    if (size == i2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#getCache after hit: type=");
                        sb2.append(i);
                        sb2.append(", less than min:");
                        C1041610d6S c1041610d6S2 = commentPreCreateViewOptHolderManager.LJ.get(i);
                        if (c1041610d6S2 != null) {
                            numValueOf2 = Integer.valueOf(c1041610d6S2.LIZJ);
                        }
                        sb2.append(numValueOf2);
                        StringBuilderCache.release(sb2);
                        C1041610d6S c1041610d6S3 = commentPreCreateViewOptHolderManager.LJ.get(i);
                        if (c1041610d6S3 != null) {
                            i3 = c1041610d6S3.LIZIZ;
                        } else {
                            i3 = 1;
                        }
                        commentPreCreateViewOptHolderManager.LIZIZ(i, i3, false);
                    }
                    viewHolder = viewHolder2;
                }
            }
        }
        return viewHolder;
    }

    public final C1039480d31 LIZLLL(int i, ViewGroup parent) throws Throwable {
        C1039480d31 c1039480d31LIZIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ViewHolder viewHolderLJFF = LJFF(i);
        if (viewHolderLJFF instanceof C1039480d31) {
            c1039480d31LIZIZ = (C1039480d31) viewHolderLJFF;
        } else {
            c1039480d31LIZIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreateBasicViewHolder: , type = [");
        sb.append(i);
        sb.append("], cache hit = ");
        if (c1039480d31LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        VideoCommentPageParam videoCommentPageParamLLLZIL = this.LIZ.LLLZIL();
        if (c1039480d31LIZIZ == null) {
            if (videoCommentPageParamLLLZIL != null) {
                videoCommentPageParamLLLZIL.setFirstCacheMissCount(videoCommentPageParamLLLZIL.getFirstCacheMissCount() + 1);
            }
            c1039480d31LIZIZ = LIZIZ(parent, this.LIZ, this.LIZLLL, this.LIZIZ);
        }
        if (videoCommentPageParamLLLZIL != null) {
            videoCommentPageParamLLLZIL.getAuthorUid();
            videoCommentPageParamLLLZIL.getGroupId();
        }
        VideoCommentPageParam videoCommentPageParamLLLZIL2 = this.LIZ.LLLZIL();
        if (videoCommentPageParamLLLZIL2 != null) {
            videoCommentPageParamLLLZIL2.getEventType();
        }
        if (videoCommentPageParamLLLZIL != null) {
            videoCommentPageParamLLLZIL.getPageType();
        }
        LIZJ();
        c1039480d31LIZIZ.e = this.LJFF;
        if (videoCommentPageParamLLLZIL != null) {
            videoCommentPageParamLLLZIL.isSlidesDetail();
        }
        return c1039480d31LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0d32] */
    public final C1039490d32 LIZ(ViewGroup viewGroup, BaseCommentAdapter<ICommentItem> baseCommentAdapter, Context context, Fragment fragment) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0463, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "run(...)");
        final C1040660d4v c1040660d4v = new C1040660d4v(baseCommentAdapter, context, fragment);
        final C644350P9a c644350P9a = this.LIZJ;
        return new AbstractC1040100d41(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1040660d4v, c644350P9a) { // from class: X.0d32
            /* JADX WARN: Illegal instructions before constructor call */
            {
                boolean z;
                Integer spaceOptimize;
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                AbstractC1040350d4Q[] abstractC1040350d4QArr = new AbstractC1040350d4Q[27];
                abstractC1040350d4QArr[0] = new VHSharedDataComponent(c1040660d4v, c644350P9a, 4);
                abstractC1040350d4QArr[1] = new C1039820d3Z(true);
                abstractC1040350d4QArr[2] = new UserNameComponent();
                abstractC1040350d4QArr[3] = new C1039890d3g();
                abstractC1040350d4QArr[4] = new C1038290d16();
                abstractC1040350d4QArr[5] = new ReplyRelationComponent();
                abstractC1040350d4QArr[6] = new C1039540d37();
                abstractC1040350d4QArr[7] = new C1039330d2m();
                abstractC1040350d4QArr[8] = new TimeComponent();
                abstractC1040350d4QArr[9] = new C1038520d1T();
                abstractC1040350d4QArr[10] = new ReplyComponent();
                abstractC1040350d4QArr[11] = new ShareComponent();
                abstractC1040350d4QArr[12] = new PublishComponent();
                abstractC1040350d4QArr[13] = new C1039550d38();
                abstractC1040350d4QArr[14] = new C1038590d1a();
                abstractC1040350d4QArr[15] = new C1033840ctv();
                abstractC1040350d4QArr[16] = new EmojiComponent();
                abstractC1040350d4QArr[17] = new C1040500d4f();
                abstractC1040350d4QArr[18] = new ImageCommentComponent();
                abstractC1040350d4QArr[19] = new C1037040cz5();
                abstractC1040350d4QArr[20] = new C1063470dfi(0);
                abstractC1040350d4QArr[21] = new C1039630d3G();
                abstractC1040350d4QArr[22] = new ContentComponent();
                CommentBigFontSpaceConfig commentBigFontSpaceConfig = C1039560d39.LIZ;
                if (commentBigFontSpaceConfig != null && (spaceOptimize = commentBigFontSpaceConfig.getSpaceOptimize()) != null && spaceOptimize.intValue() == 1 && LargeFontModeService.LIZ().isLargeFontMode()) {
                    z = true;
                } else {
                    z = false;
                }
                abstractC1040350d4QArr[23] = new C1039360d2p(true, z);
                abstractC1040350d4QArr[24] = new C1039270d2g();
                abstractC1040350d4QArr[25] = new C1039290d2i();
                abstractC1040350d4QArr[26] = new FoldableViewComponent();
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(abstractC1040350d4QArr);
                if (SettingsManager.getInstance().getIntValue("ai_clone_comment_guide_settings", 1) == 1) {
                    listMutableListOf.add(new C1037350cza());
                }
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listMutableListOf);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0d31] */
    public final C1039480d31 LIZIZ(ViewGroup viewGroup, BaseCommentAdapter<ICommentItem> baseCommentAdapter, Context context, Fragment fragment) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TransmitHandler transmitHandler = CommentInflateCommitter.LIZ;
        if (CommentInflateCommitter.LIZ(viewGroup.getContext(), "comment_item_first")) {
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = CommentInflateCommitter.LIZIZ(R.layout.__res_0x7f0d0461, (Activity) context2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0461, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        final C1040660d4v c1040660d4v = new C1040660d4v(baseCommentAdapter, context, fragment);
        final C644350P9a c644350P9a = this.LIZJ;
        return new AbstractC1040100d41(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1040660d4v, c644350P9a) { // from class: X.0d31
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new VHSharedDataComponent(c1040660d4v, c644350P9a, 4), new C1039820d3Z(false), new UserNameComponent(), new C1039890d3g(), new C1038290d16(), new C1039330d2m(), new TimeComponent(), new C1038520d1T(), new ReplyComponent(), new ShareComponent(), new PublishComponent(), new C1039550d38(), new C1039300d2j(), new C1039310d2k(), new C1038590d1a(), new C1033840ctv(), new EmojiComponent(), new C1040500d4f(), new ImageCommentComponent(), new C1037040cz5(), new C1063470dfi(0), new C1039630d3G(), new ContentComponent(), new C1039970d3o(), new C1039360d2p(false, false), new C1039270d2g(), new C1039290d2i(), new FoldableViewComponent(), new C1033850ctw());
                if (CommentFeatureSettingsForCommentMerge.LIZ()) {
                    listMutableListOf.add(new AbstractC1040350d4Q<C961350b10>() { // from class: X.0cwq
                        public ViewStub LJI;
                        public DuxTextView LJII;
                        public boolean LJIIIIZZ;
                        public ConstraintLayout LJIIIZ;

                        @Override // X.AbstractC1040350d4Q
                        public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
                            View viewInflate;
                            C961350b10 state = (C961350b10) interfaceC961310b0w;
                            Intrinsics.checkNotNullParameter(state, "state");
                            if (StringExtKt.isNotNullOrEmpty(state.LIZ)) {
                                if (this.LJII == null) {
                                    ViewStub viewStub = this.LJI;
                                    DuxTextView duxTextView = null;
                                    if (viewStub != null) {
                                        viewInflate = viewStub.inflate();
                                    } else {
                                        viewInflate = null;
                                    }
                                    if (viewInflate instanceof DuxTextView) {
                                        duxTextView = (DuxTextView) viewInflate;
                                    }
                                    this.LJII = duxTextView;
                                }
                                DuxTextView duxTextView2 = this.LJII;
                                if (duxTextView2 != null) {
                                    duxTextView2.setText(state.LIZ);
                                }
                                DuxTextView duxTextView3 = this.LJII;
                                if (duxTextView3 != null) {
                                    duxTextView3.setVisibility(0);
                                }
                                LJJ(true);
                                return;
                            }
                            DuxTextView duxTextView4 = this.LJII;
                            if (duxTextView4 != null) {
                                duxTextView4.setVisibility(8);
                            }
                            LJJ(false);
                        }

                        public final void LJJ(boolean z) {
                            if (this.LJIIIIZZ == z) {
                                return;
                            }
                            if (z) {
                                ConstraintSet constraintSet = new ConstraintSet();
                                constraintSet.clone(this.LJIIIZ);
                                constraintSet.connect(R.id.content, 3, R.id.qsh, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                constraintSet.applyTo(this.LJIIIZ);
                            } else {
                                ConstraintSet constraintSet2 = new ConstraintSet();
                                constraintSet2.clone(this.LJIIIZ);
                                constraintSet2.connect(R.id.content, 3, R.id.title, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                constraintSet2.applyTo(this.LJIIIZ);
                            }
                            this.LJIIIIZZ = z;
                        }

                        @Override // X.AbstractC1040350d4Q
                        public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            super.LJIILJJIL(itemView, holder);
                            this.LJI = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qsi);
                            this.LJIIIZ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k46);
                        }

                        @Override // X.AbstractC1040350d4Q
                        public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
                            CommentItemViewState commentItemViewState;
                            Comment comment;
                            if ((obj instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) obj) != null && (comment = commentItemViewState.getComment()) != null && CommentListMergeManager.LIZLLL(comment)) {
                                return new C961350b10(comment.getMergeLabel());
                            }
                            return new C961350b10("");
                        }
                    });
                }
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listMutableListOf);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0d6O] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0d58] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0d6R] */
    public C1041590d6Q(BaseCommentAdapter<ICommentItem> commentAdapter, RecyclerView recyclerView, Fragment fragment, C644350P9a c644350P9a) {
        Context context;
        Intrinsics.checkNotNullParameter(commentAdapter, "commentAdapter");
        this.LIZ = commentAdapter;
        this.LIZIZ = fragment;
        this.LIZJ = c644350P9a;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        this.LIZLLL = context;
        ?? r0 = new InterfaceC782630UgE() { // from class: X.0d6O
            @Override // X.InterfaceC782630UgE
            public final RecyclerView.ViewHolder LIZ(int i, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1041590d6Q c1041590d6Q = this.LIZ;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 11) {
                                c1041590d6Q.getClass();
                                return null;
                            }
                            c1041590d6Q.getClass();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0465, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C1042300d7Z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1041590d6Q.LIZJ);
                        }
                        return c1041590d6Q.LIZ(parent, c1041590d6Q.LIZ, c1041590d6Q.LIZLLL, c1041590d6Q.LIZIZ);
                    }
                    return c1041590d6Q.LIZIZ(parent, c1041590d6Q.LIZ, c1041590d6Q.LIZLLL, c1041590d6Q.LIZIZ);
                }
                c1041590d6Q.getClass();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0462, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new ViewOnClickListenerC1040410d4W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c1041590d6Q.LIZJ);
            }
        };
        if (recyclerView != null) {
            CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager = new CommentPreCreateViewOptHolderManager(r0, recyclerView);
            this.LJ = commentPreCreateViewOptHolderManager;
            if (((Number) CommentVHPreloadDelayOpt.LIZ.getValue()).intValue() <= 0) {
                commentPreCreateViewOptHolderManager.LIZ();
            }
        }
        this.LJI = new InterfaceC1069260dp3() { // from class: X.0d58
            @Override // X.InterfaceC1069260dp3
            public final void onItemClick() {
                C1039670d3K.LIZ(this.LIZ.LIZJ);
            }

            @Override // X.InterfaceC1069260dp3
            public final void LIZ(Comment comment) {
                MutableLiveData<Comment> mutableLiveData;
                C1041590d6Q c1041590d6Q = this.LIZ;
                C644350P9a c644350P9a2 = c1041590d6Q.LIZJ;
                if (c644350P9a2 != null) {
                    C1039670d3K.LJ(c644350P9a2, comment, 0);
                    return;
                }
                C1043750d9u c1043750d9u = c1041590d6Q.LIZ.G;
                if (c1043750d9u == null || (mutableLiveData = c1043750d9u.j) == null) {
                    return;
                }
                mutableLiveData.setValue(comment);
            }

            @Override // X.InterfaceC1069260dp3
            public final void LIZIZ(Comment comment) {
                MutableLiveData<C1040310d4M> mutableLiveData;
                int i;
                Intrinsics.checkNotNullParameter(comment, "comment");
                C1041590d6Q c1041590d6Q = this.LIZ;
                if (c1041590d6Q.LIZJ != null) {
                    if (comment.isUserDigged()) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    C1039670d3K.LJI(this.LIZ.LIZJ, new C1040310d4M(comment, i, 16));
                    return;
                }
                C1043750d9u c1043750d9u = c1041590d6Q.LIZ.G;
                if (c1043750d9u == null || (mutableLiveData = c1043750d9u.i) == null) {
                    return;
                }
                mutableLiveData.setValue(new C1040310d4M(comment, 0, 24));
            }

            @Override // X.InterfaceC1069260dp3
            public final void LIZJ(C1069200dox itemView) {
                List listLIZ;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                C644350P9a c644350P9a2 = this.LIZ.LIZJ;
                if (c644350P9a2 != null && (listLIZ = c644350P9a2.LIZ(C0YVG.class)) != null && !listLIZ.isEmpty()) {
                    Iterator it = listLIZ.iterator();
                    while (it.hasNext()) {
                        ((C0YVG) it.next()).LJIILJJIL(itemView);
                    }
                }
            }
        };
        this.LJII = new View.OnLayoutChangeListener() { // from class: X.0d6R
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                MutableLiveData<Boolean> mutableLiveData;
                C1043750d9u c1043750d9u = this.a.LIZ.G;
                if (c1043750d9u != null && (mutableLiveData = c1043750d9u.y) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }
        };
    }
}
