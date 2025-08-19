package X;

import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.abtest.CommentAudioPlayerOptAB;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063470dfi extends AbstractC1037950d0Y {
    public ViewStubDelegate<CommentAudioView> LJIIIIZZ;
    public CommentAudioView LJIIIZ;
    public String LJIIJ;
    public VideoModel LJIIJJI;
    public boolean LJIIL;
    public final boolean LJII = false;
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 256));
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 255));
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 254));
    public final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 257));
    public final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 253));
    public final C1063650dg0 LJIJ = new C1063650dg0(new InterfaceC1063680dg3() { // from class: X.0dft
        @Override // X.InterfaceC1063680dg3
        public void onEvent(long j) {
            CommentRoot<?> commentRootLJJIII;
            Comment comment;
            CommentItemViewState commentItemViewState;
            Comment comment2;
            CommentAudioStruct commentAudio;
            CommentItemViewState commentItemViewState2;
            Long lValueOf = Long.valueOf(j);
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.LIZ);
            Long duration = null;
            if (vHSharedDataComponentLIZIZ != null) {
                commentRootLJJIII = vHSharedDataComponentLIZIZ.LJJIII();
            } else {
                commentRootLJJIII = null;
            }
            C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZ.LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null) {
                comment = commentItemViewState2.getComment();
            } else {
                comment = null;
            }
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZ.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (comment2 = commentItemViewState.getComment()) != null && (commentAudio = comment2.getCommentAudio()) != null) {
                duration = commentAudio.getDuration();
            }
            C1063490dfk.LIZLLL(lValueOf, commentRootLJJIII, comment, "consumption", duration);
        }
    });
    public final AObjectS162S0100000_24 LJIJI = new AObjectS162S0100000_24(this, 24);

    public final C14J8 LJJIFFI() {
        return (C14J8) this.LJIILIIL.getValue();
    }

    public final void LJJII() {
        DuxToast.showToast(LJIIIZ(), LJIIIZ().getResources().getString(R.string.__res_0x7f110933), 0);
        CommentAudioView commentAudioView = this.LJIIIZ;
        if (commentAudioView != null) {
            commentAudioView.LIZJ();
        }
        LJJIIZ();
    }

    public final void LJJIII() {
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        String strLJJIIJ;
        VideoCommentPageParam videoCommentPageParamLIZJ = C1038390d1G.LIZJ(this);
        if (videoCommentPageParamLIZJ != null && (commentHostAwemePlayerDelegate = videoCommentPageParamLIZJ.getCommentHostAwemePlayerDelegate()) != null) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
            } else {
                strLJJIIJ = null;
            }
            commentHostAwemePlayerDelegate.B(new C1053950dQM(strLJJIIJ));
        }
    }

    public final void LJJIIZ() {
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        String strLJJIIJ;
        VideoCommentPageParam videoCommentPageParamLIZJ = C1038390d1G.LIZJ(this);
        if (videoCommentPageParamLIZJ != null && (commentHostAwemePlayerDelegate = videoCommentPageParamLIZJ.getCommentHostAwemePlayerDelegate()) != null) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
            } else {
                strLJJIIJ = null;
            }
            commentHostAwemePlayerDelegate.LLILLIZIL(new C1053950dQM(strLJJIIJ));
        }
    }

    public final void LJJIIJ() {
        CommentItemViewState commentItemViewState;
        Comment comment;
        String awemeId;
        CommentItemViewState commentItemViewState2;
        String cid;
        String cid2;
        CommentItemViewState commentItemViewState3;
        Comment comment2;
        Comment comment3;
        if (!LJJIFFI().LJI()) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context contextLJIIIZ = LJIIIZ();
            Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(2, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            commentServiceLLLL.LLJJIJIL((FragmentActivity) contextLJIIIZ, audioCommentPlayStateModel);
            C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z != null) {
                commentItemViewState2 = c1037960d0Z.LIZ;
            } else {
                commentItemViewState2 = null;
            }
            for (Map.Entry entry : ((LinkedHashMap) C1063530dfo.LIZJ).entrySet()) {
                if (commentItemViewState2 != null && (comment3 = commentItemViewState2.getComment()) != null) {
                    cid = comment3.getCid();
                } else {
                    cid = null;
                }
                CommentItemViewState commentItemViewState4 = (CommentItemViewState) entry.getValue();
                if (commentItemViewState4 != null && (comment2 = commentItemViewState4.getComment()) != null) {
                    cid2 = comment2.getCid();
                } else {
                    cid2 = null;
                }
                if (!TextUtils.equals(cid, cid2) && (commentItemViewState3 = (CommentItemViewState) entry.getValue()) != null) {
                    commentItemViewState3.LJJ();
                }
            }
            this.LJIJ.LJFF = false;
        } else {
            this.LJIJ.LJFF = true;
        }
        ((LinkedHashMap) C1063530dfo.LIZIZ).clear();
        ((LinkedHashMap) C1063530dfo.LIZ).clear();
        LJJIII();
        C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (awemeId = comment.getAwemeId()) != null) {
            float targetLoudness = ISmartVolumeService.CC.get().getTargetLoudness(awemeId, LiveAudienceAvatarConfig.DEFAULT);
            VideoModel videoModel = this.LJIIJJI;
            if (videoModel != null) {
                LJJIFFI().LJIIJJI(videoModel, targetLoudness);
            }
        }
    }

    public C1063470dfi(int i) {
    }

    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJIIJZLJL, reason: merged with bridge method [inline-methods] */
    public final void LJIILL(C1037960d0Z state) {
        View viewLIZJ;
        FoldableViewComponent foldableViewComponent;
        Comment comment;
        CommentAudioStruct commentAudio;
        CommentAudioView commentAudioView;
        Integer numValueOf;
        View viewLIZJ2;
        FoldableViewComponent foldableViewComponent2;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        CommentViewHolderParam commentViewHolderParam;
        CommentItemViewState commentItemViewState2;
        Comment comment3;
        CommentViewHolderParam commentViewHolderParam2;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState3 = state.LIZ;
        Integer numValueOf2 = null;
        if (commentItemViewState3 != null && (comment = commentItemViewState3.getComment()) != null && (commentAudio = comment.getCommentAudio()) != null) {
            this.LJIIJ = commentAudio.getVid();
            if (!this.LJII) {
                if (LJJIFFI().c.isReleased()) {
                    C14J8 c14j8LJJIFFI = LJJIFFI();
                    c14j8LJJIFFI.c = c14j8LJJIFFI.LIZLLL();
                }
                C14J8 c14j8LJJIFFI2 = LJJIFFI();
                VideoEngineCallback videoEngineCallback = (VideoEngineCallback) this.LJIILLIIL.getValue();
                c14j8LJJIFFI2.getClass();
                Intrinsics.checkNotNullParameter(videoEngineCallback, "videoEngineCallback");
                c14j8LJJIFFI2.c.setVideoEngineCallback(videoEngineCallback);
                String content = commentAudio.getContent();
                if (content != null) {
                    if (commentAudio.isLocal()) {
                        C14J8 c14j8LJJIFFI3 = LJJIFFI();
                        c14j8LJJIFFI3.getClass();
                        c14j8LJJIFFI3.c.setLocalURL(content);
                    } else {
                        VideoModel videoModel = C1053160dP5.LJFF(content);
                        this.LJIIJJI = videoModel;
                        C14J8 c14j8LJJIFFI4 = LJJIFFI();
                        c14j8LJJIFFI4.getClass();
                        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
                        c14j8LJJIFFI4.c.setVideoModel((IVideoModel) videoModel);
                    }
                }
            }
            ViewStubDelegate<CommentAudioView> viewStubDelegate = this.LJIIIIZZ;
            if (viewStubDelegate != null) {
                commentAudioView = (CommentAudioView) viewStubDelegate.LIZJ();
            } else {
                commentAudioView = null;
            }
            this.LJIIIZ = commentAudioView;
            if (commentAudioView != null) {
                commentAudioView.LIZ(C1053160dP5.LJ(commentAudio), (InterfaceC1076570e0q) this.LJIIZILJ.getValue(), (C1063500dfl) this.LJIILL.getValue(), (C1063520dfn) this.LJIILJJIL.getValue());
            }
            C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null && (comment3 = commentItemViewState2.getComment()) != null && (commentViewHolderParam2 = comment3.getCommentViewHolderParam()) != null) {
                numValueOf = Integer.valueOf(commentViewHolderParam2.LIZ());
            } else {
                numValueOf = null;
            }
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (comment2 = commentItemViewState.getComment()) != null && (commentViewHolderParam = comment2.getCommentViewHolderParam()) != null) {
                numValueOf2 = Integer.valueOf(commentViewHolderParam.LIZIZ());
            }
            if (numValueOf != null && numValueOf.intValue() > 0 && numValueOf2 != null && numValueOf2.intValue() > 0) {
                LJJIFFI().c.setStartTime(numValueOf.intValue());
                CommentAudioView commentAudioView2 = this.LJIIIZ;
                if (commentAudioView2 != null) {
                    commentAudioView2.setPlayStatus(numValueOf.intValue() / numValueOf2.intValue());
                }
            }
            Context contextLJIIIZ = LJIIIZ();
            Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) contextLJIIIZ;
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            AObjectS162S0100000_24 observer = this.LJIJI;
            c1050390dKcLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1050390dKcLIZ.k.observe(fragmentActivity, observer);
            CommentItemViewState commentItemViewState4 = state.LIZ;
            if (commentItemViewState4 != null && commentItemViewState4.LJIJJ()) {
                ViewStubDelegate<CommentAudioView> viewStubDelegate2 = this.LJIIIIZZ;
                if (viewStubDelegate2 != null) {
                    viewStubDelegate2.LJII(8);
                }
            } else {
                ViewStubDelegate<CommentAudioView> viewStubDelegate3 = this.LJIIIIZZ;
                if (viewStubDelegate3 != null) {
                    viewStubDelegate3.LJII(0);
                }
            }
            ViewStubDelegate<CommentAudioView> viewStubDelegate4 = this.LJIIIIZZ;
            if (viewStubDelegate4 != null && (viewLIZJ2 = viewStubDelegate4.LIZJ()) != null && (foldableViewComponent2 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) != null) {
                foldableViewComponent2.LJJ(viewLIZJ2);
                return;
            }
            return;
        }
        this.LJIIJ = "";
        this.LJIIJJI = null;
        ViewStubDelegate<CommentAudioView> viewStubDelegate5 = this.LJIIIIZZ;
        if (viewStubDelegate5 == null || !viewStubDelegate5.LIZJ) {
            return;
        }
        viewStubDelegate5.LJII(8);
        ViewStubDelegate<CommentAudioView> viewStubDelegate6 = this.LJIIIIZZ;
        if (viewStubDelegate6 == null || (viewLIZJ = viewStubDelegate6.LIZJ()) == null || (foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) == null) {
            return;
        }
        foldableViewComponent.LJJIIZ(viewLIZJ);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = C1037840d0N.LIZ(R.id.a9_, itemView, false);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0dfj
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                CommentItemViewState commentItemViewState;
                Comment comment;
                Fragment fragment;
                CommentItemViewState commentItemViewState2;
                String cid;
                CommentItemViewState commentItemViewState3;
                Comment comment2;
                FragmentActivity fragmentActivity;
                InterfaceC1039280d2h interfaceC1039280d2h;
                Intrinsics.checkNotNullParameter(v, "v");
                C1063470dfi c1063470dfi = this.a;
                C1037960d0Z c1037960d0Z = (C1037960d0Z) c1063470dfi.LIZLLL;
                if (c1037960d0Z != null) {
                    c1063470dfi.LJIILL(c1037960d0Z);
                }
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) c1063470dfi.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (comment = commentItemViewState.getComment()) != null && comment.getCommentAudio() != null) {
                    Context contextLJIIIZ = c1063470dfi.LJIIIZ();
                    VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(c1063470dfi);
                    String strLIZ = null;
                    if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null) {
                        fragment = interfaceC1039280d2h.getFragment();
                    } else {
                        fragment = null;
                    }
                    String scene = C1053160dP5.LIZLLL(contextLJIIIZ, fragment);
                    if (C1063530dfo.LIZIZ(scene, "detach_from_screen")) {
                        String str = c1063470dfi.LJIIJ;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        if (str != null) {
                            C1063640dfz c1063640dfz = (C1063640dfz) ((LinkedHashMap) C1063530dfo.LIZ).get(scene);
                            if (c1063640dfz != null) {
                                strLIZ = c1063640dfz.LIZ;
                            }
                            if (TextUtils.equals(strLIZ, str)) {
                                Context contextLJIIIZ2 = c1063470dfi.LJIIIZ();
                                if ((contextLJIIIZ2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIIZ2) != null) {
                                    C1063530dfo.LJ(fragmentActivity, new C1063660dg1(scene, "detach_from_screen"));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C1037960d0Z c1037960d0Z3 = (C1037960d0Z) c1063470dfi.LIZLLL;
                    if (c1037960d0Z3 == null || (commentItemViewState2 = c1037960d0Z3.LIZ) == null || C1043910dAA.LIZ(commentItemViewState2) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Map<String, CommentItemViewState> map = C1063530dfo.LIZJ;
                    CommentItemViewState commentItemViewState4 = (CommentItemViewState) ((LinkedHashMap) map).get(scene);
                    if (commentItemViewState4 != null && (comment2 = commentItemViewState4.getComment()) != null) {
                        cid = comment2.getCid();
                    } else {
                        cid = null;
                    }
                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) c1063470dfi.LIZLLL;
                    if (c1037960d0Z4 != null && (commentItemViewState3 = c1037960d0Z4.LIZ) != null) {
                        strLIZ = C1043910dAA.LIZ(commentItemViewState3);
                    }
                    if (!TextUtils.equals(cid, strLIZ)) {
                        return;
                    }
                    map.remove(scene);
                    c1063470dfi.LJJI(false, false, false);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                CommentItemViewState commentItemViewState;
                Comment comment;
                FragmentActivity fragmentActivity;
                Comment comment2;
                CommentItemViewState commentItemViewState2;
                Intrinsics.checkNotNullParameter(v, "v");
                Context contextLJIIIZ = this.a.LJIIIZ();
                if ((contextLJIIIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIIZ) != null) {
                    C1063470dfi c1063470dfi = this.a;
                    if ((!((Boolean) CommentAudioPlayerOptAB.LIZ.getValue()).booleanValue() || c1063470dfi.LJIIL) && c1063470dfi.LJJIFFI().LJII()) {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        C1037960d0Z c1037960d0Z = (C1037960d0Z) c1063470dfi.LIZLLL;
                        if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null) {
                            comment2 = commentItemViewState2.getComment();
                        } else {
                            comment2 = null;
                        }
                        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, comment2, null);
                        audioCommentPlayStateModel.LJIIIZ("detach_from_screen");
                        commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
                    }
                }
                C1063470dfi c1063470dfi2 = this.a;
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) c1063470dfi2.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (comment = commentItemViewState.getComment()) != null && comment.getCommentAudio() != null) {
                    CommentAudioView commentAudioView = c1063470dfi2.LJIIIZ;
                    if (commentAudioView != null) {
                        commentAudioView.LIZLLL();
                    }
                    c1063470dfi2.LJIIJ = "";
                    c1063470dfi2.LJIIJJI = null;
                    C14J8 c14j8LJJIFFI = c1063470dfi2.LJJIFFI();
                    c14j8LJJIFFI.LIZIZ();
                    c14j8LJJIFFI.c.release();
                    c14j8LJJIFFI.e = null;
                    Context contextLJIIIZ2 = c1063470dfi2.LJIIIZ();
                    Intrinsics.checkNotNull(contextLJIIIZ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ((FragmentActivity) contextLJIIIZ2);
                    AObjectS162S0100000_24 observer = c1063470dfi2.LJIJI;
                    c1050390dKcLIZ.getClass();
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    c1050390dKcLIZ.k.removeObserver(observer);
                }
            }
        });
    }

    public final void LJJI(boolean z, boolean z2, boolean z3) {
        String strLJJIIJ;
        CommentRoot<?> commentRootLJJIII;
        Comment comment;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        CommentAudioStruct commentAudio;
        CommentItemViewState commentItemViewState2;
        CommentRoot<?> commentRootLJJIII2;
        Comment comment3;
        CommentItemViewState commentItemViewState3;
        Comment comment4;
        CommentAudioStruct commentAudio2;
        CommentItemViewState commentItemViewState4;
        VideoCommentPageParam videoCommentPageParamLIZJ;
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        CommentItemViewState commentItemViewState5;
        Comment comment5;
        CommentViewHolderParam commentViewHolderParam;
        this.LJIJ.LIZJ();
        LJJIFFI().LJIIL();
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState5 = c1037960d0Z.LIZ) != null && (comment5 = commentItemViewState5.getComment()) != null && (commentViewHolderParam = comment5.getCommentViewHolderParam()) != null) {
            commentViewHolderParam.LJII(0);
        }
        if (z) {
            LJJIIZ();
        }
        if (z2 && (videoCommentPageParamLIZJ = C1038390d1G.LIZJ(this)) != null && (commentHostAwemePlayerDelegate = videoCommentPageParamLIZJ.getCommentHostAwemePlayerDelegate()) != null) {
            commentHostAwemePlayerDelegate.h();
        }
        Long duration = null;
        if (z3) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                commentRootLJJIII2 = vHSharedDataComponentLIZIZ.LJJIII();
            } else {
                commentRootLJJIII2 = null;
            }
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState4 = c1037960d0Z2.LIZ) != null) {
                comment3 = commentItemViewState4.getComment();
            } else {
                comment3 = null;
            }
            C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z3 != null && (commentItemViewState3 = c1037960d0Z3.LIZ) != null && (comment4 = commentItemViewState3.getComment()) != null && (commentAudio2 = comment4.getCommentAudio()) != null) {
                duration = commentAudio2.getDuration();
            }
            C1063490dfk.LIZ(commentRootLJJIII2, comment3, duration, "consumption");
            return;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null) {
            strLJJIIJ = vHSharedDataComponentLIZIZ2.LJJIIJ();
        } else {
            strLJJIIJ = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ3 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ3.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z4 != null && (commentItemViewState2 = c1037960d0Z4.LIZ) != null) {
            comment = commentItemViewState2.getComment();
        } else {
            comment = null;
        }
        C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z5 != null && (commentItemViewState = c1037960d0Z5.LIZ) != null && (comment2 = commentItemViewState.getComment()) != null && (commentAudio = comment2.getCommentAudio()) != null) {
            duration = commentAudio.getDuration();
        }
        C1063490dfk.LJ(comment, commentRootLJJIII, duration, strLJJIIJ, "consumption");
    }

    public static void LJJ(C1063470dfi c1063470dfi, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        VideoCommentPageParam videoCommentPageParamLIZJ;
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        c1063470dfi.LJIJ.LIZ(z3);
        c1063470dfi.LJJIFFI().LJIIIIZZ(z4);
        if (z) {
            c1063470dfi.LJJIIZ();
        }
        if (z2 && (videoCommentPageParamLIZJ = C1038390d1G.LIZJ(c1063470dfi)) != null && (commentHostAwemePlayerDelegate = videoCommentPageParamLIZJ.getCommentHostAwemePlayerDelegate()) != null) {
            commentHostAwemePlayerDelegate.h();
        }
    }
}
