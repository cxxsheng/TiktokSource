package X;

import Y.AObjectS75S0200000_19;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.AdCommentViewServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.cmtmanager.ab.CmtManagerSelectConfig;
import com.ss.android.ugc.aweme.cmtmanager.adapter.TitleHolder;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder;
import com.ss.android.ugc.aweme.comment.adapter.vhproviders.ViewHolderEventHandlerProvider;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentTitleStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoAbstractStruct;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0d8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043100d8r {
    public final Map<Integer, AbstractC1043110d8s> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, new AbstractC1043110d8s() { // from class: X.0d8p
        @Override // X.AbstractC1043110d8s
        public final InterfaceC1043320d9D LIZIZ() {
            return new C1043010d8i();
        }

        @Override // X.AbstractC1043110d8s
        public final List<InterfaceC1043320d9D> LIZ() {
            return CollectionsKt__CollectionsKt.mutableListOf(new ViewHolderEventHandlerProvider());
        }

        @Override // X.AbstractC1043110d8s
        public final List<InterfaceC1042970d8e> LIZJ() {
            return CollectionsKt__CollectionsKt.mutableListOf(new C1040800d59(), new C1043450d9Q(), new AbstractC1041740d6f() { // from class: X.0d6e
                @Override // X.InterfaceC1042970d8e
                public final List<Integer> LIZIZ() {
                    return CollectionsKt__CollectionsJVMKt.listOf(10);
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    C1041590d6Q c1041590d6QLIZLLL = LJFF().LIZLLL();
                    c1041590d6QLIZLLL.getClass();
                    C0YVN c0yvn = new C0YVN();
                    c0yvn.LIZLLL = c1041590d6QLIZLLL.LIZJ();
                    c0yvn.LJIIIIZZ = c1041590d6QLIZLLL.LJI;
                    IAdCommentViewService iAdCommentViewServiceLJI = AdCommentViewServiceImpl.LJI();
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return iAdCommentViewServiceLJI.LIZLLL(context, c0yvn);
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    String commentTag;
                    boolean zIsHasItemDigg;
                    CommentListPanelConfig commentListPanelConfig;
                    CommentStruct commentStruct;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C0YVN c0yvn = new C0YVN();
                    ICommentItem iCommentItem = LJFF().getAdapter().getData().get(i);
                    VideoCommentPageParam videoCommentPageParamLIZ = LJFF().LIZ();
                    CommentRoot<?> commentRootLJIIJJI = LJFF().LJIIJJI();
                    Aweme awemeLIZIZ = null;
                    if (iCommentItem instanceof InterfaceC1040120d43) {
                        Comment comment = ((InterfaceC1040120d43) iCommentItem).getComment();
                        if (comment instanceof CommentStruct) {
                            commentStruct = (CommentStruct) comment;
                        } else {
                            commentStruct = null;
                        }
                        c0yvn.LIZIZ = commentStruct;
                    }
                    c0yvn.LIZJ = C1041540d6L.LIZIZ(LJFF().getAdapter(), i);
                    VideoCommentPageParam videoCommentPageParamLIZ2 = LJFF().LIZ();
                    if (videoCommentPageParamLIZ2 != null) {
                        commentTag = videoCommentPageParamLIZ2.getCommentTag();
                    } else {
                        commentTag = null;
                    }
                    c0yvn.LIZLLL = commentTag;
                    if (commentRootLJIIJJI != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
                    }
                    c0yvn.LIZ = awemeLIZIZ;
                    if (videoCommentPageParamLIZ != null && (commentListPanelConfig = videoCommentPageParamLIZ.getCommentListPanelConfig()) != null) {
                        zIsHasItemDigg = commentListPanelConfig.isHasItemDigg();
                    } else {
                        zIsHasItemDigg = false;
                    }
                    c0yvn.LJII = zIsHasItemDigg;
                    ((AbstractC1041720d6d) holder).h2(AppContextManager.INSTANCE.getApplicationContext(), c0yvn);
                }
            }, new C1041560d6N(), new C1041580d6P(), new C1040820d5B(), new AbstractC1040700d4z() { // from class: X.0dA2
                @Override // X.AbstractC1040700d4z
                public final int LJI() {
                    return 221;
                }

                @Override // X.AbstractC1041740d6f, X.InterfaceC1043320d9D
                public final void LJ(InterfaceC1041790d6k context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1059710dZe.LIZ(context.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0dA3
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj) {
                            ValueAnimator valueAnimator;
                            RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                            if (viewHolder instanceof CommentVideoDescViewHolder) {
                                final CommentVideoDescViewHolder commentVideoDescViewHolder = (CommentVideoDescViewHolder) viewHolder;
                                CommentItemViewState commentItemViewState = commentVideoDescViewHolder.f8956t;
                                if (commentItemViewState != null && commentItemViewState.LJIL()) {
                                    TimonTransmit.android_view_View_postDelayed(commentVideoDescViewHolder.k, new Runnable() { // from class: X.0dA4
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i;
                                            CommentVideoDescViewHolder commentVideoDescViewHolder2 = commentVideoDescViewHolder;
                                            ConstraintLayout constraintLayout = commentVideoDescViewHolder2.k;
                                            int[] iArr = new int[2];
                                            Context context2 = commentVideoDescViewHolder2.e.getContext();
                                            CommentColorViewModel commentColorViewModel = commentVideoDescViewHolder.z;
                                            if (commentColorViewModel != null && commentColorViewModel.al1()) {
                                                i = R.color.__res_0x7f060040;
                                            } else if (commentVideoDescViewHolder.isDarkMode()) {
                                                i = R.color.__res_0x7f060091;
                                            } else {
                                                i = R.color.BGInputReverse;
                                            }
                                            iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i);
                                            iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(commentVideoDescViewHolder.e.getContext(), R.color.SDQuaternary);
                                            commentVideoDescViewHolder2.C = ObjectAnimator.ofInt(constraintLayout, "backgroundColor", iArr);
                                            ValueAnimator valueAnimator2 = commentVideoDescViewHolder.C;
                                            if (valueAnimator2 != null) {
                                                valueAnimator2.setDuration(PageSessionHandleDelay.DEFAULT);
                                            }
                                            ValueAnimator valueAnimator3 = commentVideoDescViewHolder.C;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.setEvaluator(new ArgbEvaluator());
                                            }
                                            ValueAnimator valueAnimator4 = commentVideoDescViewHolder.C;
                                            if (valueAnimator4 != null) {
                                                valueAnimator4.start();
                                            }
                                            CommentItemViewState commentItemViewState2 = commentVideoDescViewHolder.f8956t;
                                            if (commentItemViewState2 != null) {
                                                commentItemViewState2.LJJIL(false);
                                            }
                                        }
                                    }, 300L);
                                    return;
                                }
                                ValueAnimator valueAnimator2 = commentVideoDescViewHolder.C;
                                if (valueAnimator2 == null || !valueAnimator2.isRunning() || (valueAnimator = commentVideoDescViewHolder.C) == null) {
                                    return;
                                }
                                valueAnimator.end();
                            }
                        }
                    });
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    String eventType;
                    String previousPage;
                    int pageType;
                    boolean zIsStoryListPlayer;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    C1041590d6Q c1041590d6QLIZLLL = LJFF().LIZLLL();
                    c1041590d6QLIZLLL.getClass();
                    boolean zIsSlidesDetail = false;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0483, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    CommentVideoDescViewHolder commentVideoDescViewHolder = new CommentVideoDescViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1041590d6QLIZLLL.LIZ.G, c1041590d6QLIZLLL.LIZJ);
                    VideoCommentPageParam videoCommentPageParamLJ = c1041590d6QLIZLLL.LJ();
                    String authorUid = null;
                    if (videoCommentPageParamLJ != null) {
                        eventType = videoCommentPageParamLJ.getEventType();
                    } else {
                        eventType = null;
                    }
                    commentVideoDescViewHolder.v = eventType;
                    VideoCommentPageParam videoCommentPageParamLJ2 = c1041590d6QLIZLLL.LJ();
                    if (videoCommentPageParamLJ2 != null) {
                        previousPage = videoCommentPageParamLJ2.getPreviousPage();
                    } else {
                        previousPage = null;
                    }
                    commentVideoDescViewHolder.u = previousPage;
                    VideoCommentPageParam videoCommentPageParamLJ3 = c1041590d6QLIZLLL.LJ();
                    if (videoCommentPageParamLJ3 != null) {
                        authorUid = videoCommentPageParamLJ3.getAuthorUid();
                    }
                    commentVideoDescViewHolder.x = authorUid;
                    VideoCommentPageParam videoCommentPageParamLJ4 = c1041590d6QLIZLLL.LJ();
                    if (videoCommentPageParamLJ4 != null) {
                        pageType = videoCommentPageParamLJ4.getPageType();
                    } else {
                        pageType = 0;
                    }
                    commentVideoDescViewHolder.w = pageType;
                    VideoCommentPageParam videoCommentPageParamLJ5 = c1041590d6QLIZLLL.LJ();
                    if (videoCommentPageParamLJ5 != null) {
                        zIsStoryListPlayer = videoCommentPageParamLJ5.isStoryListPlayer();
                    } else {
                        zIsStoryListPlayer = false;
                    }
                    commentVideoDescViewHolder.y = zIsStoryListPlayer;
                    VideoCommentPageParam videoCommentPageParamLJ6 = c1041590d6QLIZLLL.LJ();
                    if (videoCommentPageParamLJ6 != null) {
                        videoCommentPageParamLJ6.isLandscape();
                    }
                    VideoCommentPageParam videoCommentPageParamLJ7 = c1041590d6QLIZLLL.LJ();
                    if (videoCommentPageParamLJ7 != null) {
                        zIsSlidesDetail = videoCommentPageParamLJ7.isSlidesDetail();
                    }
                    commentVideoDescViewHolder.B = zIsSlidesDetail;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnLayoutChangeListener(c1041590d6QLIZLLL.LJII);
                    return commentVideoDescViewHolder;
                }

                /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x01b8  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x01be  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x020c  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x0212  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x0253  */
                @Override // X.InterfaceC1042970d8e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
                    /*
                        Method dump skipped, instructions count: 631
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1043830dA2.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
                }
            }, new AbstractC1040700d4z() { // from class: X.0d8x
                @Override // X.AbstractC1040700d4z
                public final int LJI() {
                    return 223;
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0479, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1043180d8z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    Aweme awemeLIZIZ;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C1043180d8z) {
                        List<ICommentItem> data = LJFF().getAdapter().getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        if (data.get(i) instanceof CommentTitleStruct) {
                            C1043180d8z c1043180d8z = (C1043180d8z) holder;
                            List<ICommentItem> data2 = LJFF().getAdapter().getData();
                            Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
                            ICommentItem iCommentItem = data2.get(i);
                            Intrinsics.checkNotNull(iCommentItem, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentTitleStruct");
                            CommentTitleStruct data3 = (CommentTitleStruct) iCommentItem;
                            Intrinsics.checkNotNullParameter(data3, "data");
                            CommentRoot<?> commentRoot = data3.getCommentRoot();
                            if (commentRoot != null) {
                                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                            } else {
                                awemeLIZIZ = null;
                            }
                            c1043180d8z.b = awemeLIZIZ;
                            c1043180d8z.h2(Long.valueOf(C1048150dH0.LIZ(data3.getCommentRoot(), null, 0L, 6)));
                        }
                    }
                }
            }, new C1040780d57(), new C1040720d51(), new C1043140d8v(), new C1043170d8y(), new C1041940d6z(), new C1040650d4u(), new C1043090d8q(), new C1043150d8w(), new C1041980d73(), new C1043120d8t(), new AbstractC1040700d4z() { // from class: X.0d9a
                @Override // X.AbstractC1040700d4z
                public final int LJI() {
                    return 400;
                }

                @Override // X.AbstractC1041740d6f, X.InterfaceC1043320d9D
                public final void LJ(InterfaceC1041790d6k context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1059710dZe.LIZ(context.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0d9c
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj) {
                            C1043560d9b c1043560d9b;
                            AObjectS75S0200000_19 aObjectS75S0200000_19;
                            FragmentActivity fragmentActivity;
                            RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                            if ((viewHolder instanceof C1043560d9b) && (aObjectS75S0200000_19 = (c1043560d9b = (C1043560d9b) viewHolder).h) != null) {
                                Context context2 = c1043560d9b.itemView.getContext();
                                if (context2 instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) context2;
                                } else {
                                    fragmentActivity = null;
                                }
                                C0VXO.LIZ(fragmentActivity, aObjectS75S0200000_19);
                            }
                        }
                    });
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    Aweme awemeLIZIZ;
                    int i2;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    C1041590d6Q c1041590d6QLIZLLL = LJFF().LIZLLL();
                    c1041590d6QLIZLLL.getClass();
                    CommentRoot<?> commentRootLLLZ = c1041590d6QLIZLLL.LIZ.LLLZ();
                    if (commentRootLLLZ != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLLLZ);
                    } else {
                        awemeLIZIZ = null;
                    }
                    if (C798550VEc.LIZ(awemeLIZIZ)) {
                        i2 = R.layout.__res_0x7f0d0477;
                    } else {
                        i2 = R.layout.__res_0x7f0d0476;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    BaseCommentAdapter<ICommentItem> baseCommentAdapter = c1041590d6QLIZLLL.LIZ;
                    return new C1043560d9b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, baseCommentAdapter.G, baseCommentAdapter.F);
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    Aweme awemeLIZIZ;
                    Aweme awemeLIZIZ2;
                    Aweme awemeLIZIZ3;
                    VideoAbstract videoAbstract;
                    String contentText;
                    CommentViewDelegate commentViewDelegate;
                    List<ICommentItem> listLIZJ;
                    Aweme awemeLIZIZ4;
                    VideoAbstract videoAbstract2;
                    List<VideoAbstractSections> sections;
                    Aweme awemeLIZIZ5;
                    FragmentActivity fragmentActivity;
                    String contentText2;
                    Aweme awemeLIZIZ6;
                    VideoAbstract videoAbstract3;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C1043560d9b) {
                        List<ICommentItem> data = LJFF().getAdapter().getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        if (data.get(i) instanceof CommentVideoAbstractStruct) {
                            final C1043560d9b c1043560d9b = (C1043560d9b) holder;
                            List<ICommentItem> data2 = LJFF().getAdapter().getData();
                            Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
                            ICommentItem iCommentItem = data2.get(i);
                            Intrinsics.checkNotNull(iCommentItem, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentVideoAbstractStruct");
                            CommentVideoAbstractStruct videoAbstractStruct = (CommentVideoAbstractStruct) iCommentItem;
                            Intrinsics.checkNotNullParameter(videoAbstractStruct, "videoAbstractStruct");
                            CommentRoot<?> group = videoAbstractStruct.getGroup();
                            c1043560d9b.c = group;
                            if (group != null) {
                                awemeLIZIZ = C1052020dNF.LIZIZ(group);
                            } else {
                                awemeLIZIZ = null;
                            }
                            if (C798550VEc.LIZ(awemeLIZIZ)) {
                                c1043560d9b.g = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1043560d9b.itemView, R.id.wq__res_0x7f0a94d4);
                            }
                            long jLongValue = 0;
                            Long lValueOf = Long.valueOf(C1048150dH0.LIZ(c1043560d9b.c, null, 0L, 6));
                            TextView textView = c1043560d9b.d;
                            if (textView != null) {
                                if (lValueOf != null) {
                                    jLongValue = lValueOf.longValue();
                                }
                                textView.setText(C0G61.LIZ(C1HGI.LIZ(jLongValue)));
                            }
                            CommentRoot<?> commentRoot = c1043560d9b.c;
                            if (commentRoot != null) {
                                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
                            } else {
                                awemeLIZIZ2 = null;
                            }
                            if (C798550VEc.LIZ(awemeLIZIZ2)) {
                                TextView textView2 = c1043560d9b.e;
                                if (textView2 != null) {
                                    CommentRoot<?> commentRoot2 = c1043560d9b.c;
                                    if (commentRoot2 != null && (awemeLIZIZ6 = C1052020dNF.LIZIZ(commentRoot2)) != null && (videoAbstract3 = awemeLIZIZ6.videoAbstract) != null) {
                                        contentText2 = videoAbstract3.getContentText();
                                    } else {
                                        contentText2 = null;
                                    }
                                    textView2.setText(contentText2);
                                    CharSequence text = textView2.getText();
                                    if (text != null && text.length() != 0) {
                                        textView2.setVisibility(0);
                                    } else {
                                        textView2.setVisibility(8);
                                    }
                                }
                                CommentRoot<?> commentRoot3 = c1043560d9b.c;
                                if (commentRoot3 != null && (awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot3)) != null && (videoAbstract2 = awemeLIZIZ4.videoAbstract) != null && (sections = videoAbstract2.getSections()) != null) {
                                    C0VXM c0vxm = c1043560d9b.i;
                                    CommentRoot<?> commentRoot4 = c1043560d9b.c;
                                    if (commentRoot4 != null) {
                                        awemeLIZIZ5 = C1052020dNF.LIZIZ(commentRoot4);
                                    } else {
                                        awemeLIZIZ5 = null;
                                    }
                                    c0vxm.c = awemeLIZIZ5;
                                    RecyclerView recyclerView = c1043560d9b.g;
                                    if (recyclerView != null) {
                                        recyclerView.setAdapter(c1043560d9b.i);
                                        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
                                        recyclerView.setAdapter(c1043560d9b.i);
                                        C0VXM c0vxm2 = c1043560d9b.i;
                                        ((ArrayList) c0vxm2.b).clear();
                                        if (!sections.isEmpty()) {
                                            ((ArrayList) c0vxm2.b).addAll(sections);
                                        }
                                    }
                                    c1043560d9b.f.setValue(-1);
                                    AObjectS75S0200000_19 aObjectS75S0200000_19 = c1043560d9b.h;
                                    if (aObjectS75S0200000_19 != null) {
                                        NextLiveData<C0VXN> nextLiveData = C0VXO.LIZ;
                                        C0VXO.LIZ.removeObserver(aObjectS75S0200000_19);
                                    }
                                    AObjectS75S0200000_19 aObjectS75S0200000_192 = new AObjectS75S0200000_19(c1043560d9b, sections, 1);
                                    c1043560d9b.h = aObjectS75S0200000_192;
                                    Context context = c1043560d9b.itemView.getContext();
                                    if (context instanceof FragmentActivity) {
                                        fragmentActivity = (FragmentActivity) context;
                                    } else {
                                        fragmentActivity = null;
                                    }
                                    C0VXO.LIZ(fragmentActivity, aObjectS75S0200000_192);
                                }
                            } else {
                                CommentRoot<?> commentRoot5 = c1043560d9b.c;
                                if (commentRoot5 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot5)) != null && (videoAbstract = awemeLIZIZ3.videoAbstract) != null && (contentText = videoAbstract.getContentText()) != null) {
                                    SpannableString spannableString = new SpannableString(contentText);
                                    int length = contentText.length();
                                    for (int i2 = 0; i2 < length; i2++) {
                                        if (contentText.charAt(i2) == '\n' && i2 != contentText.length() - 1) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) { // from class: X.04BU
                                                public final int a;

                                                {
                                                    this.a = i;
                                                }

                                                @Override // android.text.style.ReplacementSpan
                                                public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                                                    Intrinsics.checkNotNullParameter(paint, "paint");
                                                    if (fontMetricsInt != null) {
                                                        int i5 = fontMetricsInt.ascent;
                                                        int i6 = this.a;
                                                        fontMetricsInt.ascent = i5 - i6;
                                                        fontMetricsInt.top -= i6;
                                                    }
                                                    if (charSequence != null) {
                                                        return MathKt__MathJVMKt.roundToInt(paint.measureText(charSequence, i3, i4));
                                                    }
                                                    return 0;
                                                }

                                                @Override // android.text.style.ReplacementSpan
                                                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                                                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                                                    Intrinsics.checkNotNullParameter(paint, "paint");
                                                    if (charSequence != null) {
                                                        canvas.drawText(charSequence, i3, i4, f, i6, paint);
                                                    }
                                                }
                                            }, i2 + 1, i2 + 2, 33);
                                        }
                                    }
                                    TextView textView3 = c1043560d9b.e;
                                    if (textView3 != null) {
                                        textView3.setText(spannableString);
                                    }
                                }
                            }
                            if (C1044770dBY.LIZ) {
                                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                                LifecycleOwner lifecycleOwner = c1043560d9b.b;
                                c1043210d92.getClass();
                                InterfaceC1043310d9C interfaceC1043310d9CLIZ = C1043210d92.LIZ(lifecycleOwner);
                                if (interfaceC1043310d9CLIZ != null) {
                                    listLIZJ = interfaceC1043310d9CLIZ.im();
                                } else {
                                    return;
                                }
                            } else {
                                C1043750d9u c1043750d9u = c1043560d9b.a;
                                if (c1043750d9u == null || (commentViewDelegate = c1043750d9u.F) == null) {
                                    return;
                                } else {
                                    listLIZJ = commentViewDelegate.LIZJ();
                                }
                            }
                            if (listLIZJ != null) {
                                if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
                                    return;
                                }
                                Iterator<T> it = listLIZJ.iterator();
                                while (it.hasNext()) {
                                    if (((ICommentItem) it.next()).getViewType() == 1) {
                                        TimonTransmit.android_view_View_post(c1043560d9b.itemView, new Runnable() { // from class: X.0d9d
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                MutableLiveData<Integer> mutableLiveData;
                                                C1043560d9b c1043560d9b2 = c1043560d9b;
                                                C1043750d9u c1043750d9u2 = c1043560d9b2.a;
                                                if (c1043750d9u2 != null && (mutableLiveData = c1043750d9u2.p) != null) {
                                                    mutableLiveData.postValue(Integer.valueOf(c1043560d9b2.itemView.getHeight()));
                                                }
                                            }
                                        });
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }, new C1040840d5D(), new C1044260dAj());
        }
    }), TuplesKt.to(1, new AbstractC1043110d8s() { // from class: X.0d8n
        @Override // X.AbstractC1043110d8s
        public final InterfaceC1043320d9D LIZIZ() {
            return new C1043010d8i();
        }

        @Override // X.AbstractC1043110d8s
        public final List<InterfaceC1043320d9D> LIZ() {
            return CollectionsKt__CollectionsKt.mutableListOf(new ViewHolderEventHandlerProvider());
        }

        @Override // X.AbstractC1043110d8s
        public final List<InterfaceC1042970d8e> LIZJ() {
            return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1041740d6f() { // from class: X.0d4x
                @Override // X.InterfaceC1042970d8e
                public final List<Integer> LIZIZ() {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{228, 229, 224});
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C1039500d33) {
                        List<ICommentItem> data = LJFF().getAdapter().getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        ((AbstractC1040100d41) holder).LLILZIL(data.get(i), null);
                    }
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Fragment fragment = LJFF().getFragment();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0461, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1039500d33(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C1040640d4t(LJFF(), LJFF().getContext(), fragment), LJFF().LJII());
                }
            }, new C1040670d4w(), new C1040800d59(), new C1041560d6N(), new AbstractC1040700d4z() { // from class: X.0dF0
                @Override // X.AbstractC1040700d4z
                public final int LJI() {
                    return 227;
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0498, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1046920dF1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C1046920dF1) {
                        C1046920dF1 c1046920dF1 = (C1046920dF1) holder;
                        C1046960dF5[] c1046960dF5ArrLIZ = ((C1047910dGc) CmtManagerSelectConfig.LIZIZ.getValue()).LIZ();
                        if (c1046960dF5ArrLIZ == null) {
                            c1046960dF5ArrLIZ = new C1046960dF5[0];
                        }
                        RecyclerView.Adapter adapter = ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1046920dF1.a, R.id.j_o_res_0x7f0a45e1)).getAdapter();
                        if (adapter instanceof C1046900dEz) {
                            C1046900dEz c1046900dEz = (C1046900dEz) adapter;
                            C1046960dF5[] c1046960dF5Arr = c1046900dEz.a;
                            if (c1046960dF5Arr == null || c1046960dF5Arr.length == 0) {
                                c1046900dEz.a = c1046960dF5ArrLIZ;
                                c1046900dEz.notifyDataSetChanged();
                            }
                        }
                    }
                }
            }, new AbstractC1040700d4z() { // from class: X.0d6u
                @Override // X.AbstractC1040700d4z
                public final int LJI() {
                    return 226;
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d049f, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new TitleHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    long jLongValue;
                    String string;
                    Intent intent;
                    Long l;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof TitleHolder) {
                        C1043750d9u c1043750d9uLJFF = LJFF().LJFF();
                        TitleHolder titleHolder = (TitleHolder) holder;
                        long jLongValue2 = 0;
                        if (c1043750d9uLJFF != null && (l = c1043750d9uLJFF.N) != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        TextView textView = titleHolder.a;
                        if (textView != null) {
                            FragmentActivity fragmentActivity = titleHolder.d;
                            if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (string = intent.getStringExtra("list_title")) == null) {
                                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                Object[] objArr = new Object[1];
                                Long lValueOf = Long.valueOf(jLongValue);
                                if (lValueOf != null) {
                                    jLongValue2 = lValueOf.longValue();
                                }
                                objArr[0] = CommentHelper.LIZIZ(jLongValue2);
                                string = applicationContext.getString(R.string.__res_0x7f110a1a, objArr);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            textView.setText(string);
                        }
                        ImageView imageView = titleHolder.b;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                    }
                }
            }, new C1043450d9Q(), new C1041580d6P(), new C1040820d5B(), new C1040780d57(), new C1040720d51(), new C1043140d8v(), new C1043170d8y(), new C1041940d6z(), new C1040650d4u(), new C1043090d8q(), new C1043150d8w(), new C1041980d73(), new C1043120d8t());
        }
    }), TuplesKt.to(3, new AbstractC1043110d8s() { // from class: X.0d8o
        @Override // X.AbstractC1043110d8s
        public final InterfaceC1043320d9D LIZIZ() {
            return new C1043010d8i();
        }

        @Override // X.AbstractC1043110d8s
        public final List<InterfaceC1043320d9D> LIZ() {
            return CollectionsKt__CollectionsKt.mutableListOf(new ViewHolderEventHandlerProvider());
        }

        @Override // X.AbstractC1043110d8s
        public final List<InterfaceC1042970d8e> LIZJ() {
            return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1041740d6f() { // from class: X.0d4y
                @Override // X.InterfaceC1042970d8e
                public final List<Integer> LIZIZ() {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{304, 305});
                }

                @Override // X.InterfaceC1042970d8e
                public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C1041540d6L.LIZ(holder, LJFF(), i);
                }

                @Override // X.InterfaceC1042970d8e
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Fragment fragment = LJFF().getFragment();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0461, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1039500d33(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C1040640d4t(LJFF(), LJFF().getContext(), fragment), LJFF().LJII());
                }
            }, new C1040670d4w() { // from class: X.0d50
                @Override // X.C1040670d4w, X.AbstractC1040700d4z
                public final int LJI() {
                    return 306;
                }
            }, new C1040840d5D(), new C1040800d59(), new C1041560d6N(), new C1043450d9Q(), new C1041580d6P(), new C1040820d5B(), new C1040780d57(), new C1040720d51(), new C1043140d8v(), new C1043170d8y(), new C1041940d6z(), new C1040650d4u(), new C1043090d8q(), new C1043150d8w(), new C1041980d73(), new C1043120d8t(), new C1044260dAj());
        }
    }));
}
