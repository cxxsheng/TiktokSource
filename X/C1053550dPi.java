package X;

import androidx.core.util.Consumer;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.abtest.InputBarIconOptAB;
import com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.model.RiskModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053550dPi implements InterfaceC1054140dQf {
    public boolean LIZ;

    public final void LIZIZ(CommentListFragment commentListFragment) {
        String str;
        FragmentActivity activity = commentListFragment.getActivity();
        if (activity == null) {
            return;
        }
        CommentRoot<?> commentRoot = commentListFragment.k;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        CommentListState commentListState = new CommentListState(1);
        activity.hashCode();
        commentListState.LIZJ = str;
        commentListState.LIZLLL = str;
        C1057130dVU.LIZ(commentListState);
        C1053900dQH c1053900dQH = ((C1053930dQK) ViewModelProviders.of(activity).get(C1053930dQK.class)).a;
        int i = c1053900dQH.LIZIZ + 1;
        c1053900dQH.LIZIZ = i;
        if (i == 1) {
            c1053900dQH.LIZ.setValue(Boolean.TRUE);
        }
        Task.callInBackground(new Callable() { // from class: X.0dul
            @Override // java.util.concurrent.Callable
            public final Object call() {
                OlderGuideManager.LIZ.LJI("COMMENT");
                return Unit.INSTANCE;
            }
        });
        this.LIZ = true;
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("video_id", commentListFragment.getAwemeId());
        bcmParams.put("author_id", commentListFragment.j.getAuthorUid());
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via(this), bcmParams, false);
    }

    @Override // X.InterfaceC1054140dQf
    public final void LIZ(final CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.c.LJII(new Consumer() { // from class: X.0dOO
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                String str;
                CommentListFragment commentListFragment = fragment;
                CommentRoot<?> commentRoot = commentListFragment.f;
                if (commentRoot != null) {
                    str = commentRoot.LIZ;
                } else {
                    str = null;
                }
                C1052720dON.LIZ(commentListFragment, str, obj.getClass().getSimpleName(), "CommentListFragment");
            }
        });
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1059960da3.LIZIZ(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(this, 268));
            C1059960da3.LIZIZ(fragment, C1057440dVz.class, AFLambdaS382S0000000_24.get$arr$(52));
            C1059960da3.LJI(fragment, new Consumer() { // from class: X.0dIb
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    Boolean bool = (Boolean) obj;
                    if (fragment.isAdded() && !bool.booleanValue()) {
                        C19353610gt.LIZIZ("comment_list");
                    }
                }
            });
            C1059960da3.LJFF(fragment, new ALambdaS908S0100000_24(fragment, 270));
            C1059960da3.LIZJ(fragment, AFLambdaS382S0000000_24.get$arr$(53));
            InterfaceC1043530d9Y interfaceC1043530d9YZV = fragment.zV();
            if (interfaceC1043530d9YZV != null) {
                CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV, C1054080dQZ.class, fragment, new Consumer() { // from class: X.0dPk
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        C1047690dGG c1047690dGGNc0;
                        FragmentActivity activity = fragment.getActivity();
                        CommentListFragmentPanel commentListFragmentPanel = fragment.g;
                        if (commentListFragmentPanel != null && (c1047690dGGNc0 = commentListFragmentPanel.Nc0()) != null && activity != null && ((Boolean) InputBarIconOptAB.LIZ.getValue()).booleanValue()) {
                            AsyncStackHandler.postAtFrontOfQueue(LegoExecutor.INSTANCE.getUIResource(), new RunnableC1053580dPl(activity, c1047690dGGNc0));
                        }
                    }
                });
            }
            C1059960da3.LIZJ(fragment, new ALambdaS908S0100000_24(fragment, 271));
            C1059960da3.LIZLLL(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(fragment, 269));
            InterfaceC1043530d9Y interfaceC1043530d9YZV2 = fragment.zV();
            if (interfaceC1043530d9YZV2 != null) {
                CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV2, C1054050dQW.class, fragment, new Consumer() { // from class: X.0dAr
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        FragmentActivity activity = fragment.getActivity();
                        if (activity != null) {
                            ((ArrayList) C1044320dAp.LIZ).clear();
                            C1044320dAp.LIZIZ = false;
                            ((LinkedHashMap) C1044330dAq.LIZ).clear();
                            RiskModel.Companion.getClass();
                            RiskModel.Companion.LIZ(activity).al1(true);
                            C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                            if (c1048340dHJLIZ != null) {
                                c1048340dHJLIZ.d = false;
                                c1048340dHJLIZ.e = false;
                            }
                        }
                    }
                });
            }
            InterfaceC1043530d9Y interfaceC1043530d9YZV3 = fragment.zV();
            if (interfaceC1043530d9YZV3 != null) {
                CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV3, C1054100dQb.class, fragment, new Consumer() { // from class: X.0dQA
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        C1065710djK.LIZ.LJIIIZ(UGCMonitor.EVENT_COMMENT);
                    }
                });
            }
            InterfaceC1043530d9Y interfaceC1043530d9YZV4 = fragment.zV();
            if (interfaceC1043530d9YZV4 != null) {
                CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV4, C1054010dQS.class, fragment, new Consumer() { // from class: X.0dQB
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        C1065710djK.LIZ.LJII(UGCMonitor.EVENT_COMMENT);
                    }
                });
            }
            InterfaceC1043530d9Y interfaceC1043530d9YZV5 = fragment.zV();
            if (interfaceC1043530d9YZV5 != null) {
                CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV5, C1054090dQa.class, fragment, new Consumer() { // from class: X.0dQ6
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        CommentListFragment commentListFragment = fragment;
                        C1054440dR9.LJIIIZ(commentListFragment.k, commentListFragment.j.getEventType());
                    }
                });
            }
            C1059960da3.LJ(fragment, C1054070dQY.class, new ALambdaS497S0200000_24(this, fragment, 54));
            C1059960da3.LJ(fragment, C1053810dQ8.class, new ALambdaS908S0100000_24(this, 267));
            C1059960da3.LIZLLL(fragment, C968000bBj.class, new ALambdaS497S0200000_24(this, fragment, 55));
        }
    }
}
