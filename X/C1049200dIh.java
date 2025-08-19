package X;

import X.C03B7;
import X.C1060860dbV;
import X.C1060870dbW;
import X.InterfaceC1051350dMA;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049200dIh implements InterfaceC1075250dyi, ByteXGenericLifecycleObserver {
    public final CommentListFragment a;
    public VideoCommentPageParam b;
    public final AbstractC1053660dPt c;
    public final C1044210dAe d;
    public final Function2<Long, String, Unit> e;
    public final C1049210dIi f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.InterfaceC1075250dyi
    public final void pause() {
        this.f.pause();
    }

    @Override // X.InterfaceC1075250dyi
    public final void start() {
        this.f.start();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        InterfaceC1048000dGl interfaceC1048000dGlZt;
        if (this.a.isShowing() && (interfaceC1048000dGlZt = this.a.zt()) != null) {
            Iterator it = ((ArrayList) ((C1049230dIk) interfaceC1048000dGlZt).LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1049220dIj) it.next()).onResume();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        InterfaceC1048000dGl interfaceC1048000dGlZt;
        if (this.a.isShowing() && (interfaceC1048000dGlZt = this.a.zt()) != null) {
            Iterator it = ((ArrayList) ((C1049230dIk) interfaceC1048000dGlZt).LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1049220dIj) it.next()).onStart();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        InterfaceC1048000dGl interfaceC1048000dGlZt = this.a.zt();
        if (interfaceC1048000dGlZt != null) {
            Iterator it = ((ArrayList) ((C1049230dIk) interfaceC1048000dGlZt).LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1049220dIj) it.next()).onStop();
            }
        }
    }

    @Override // X.InterfaceC1075250dyi
    public final void LIZ(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        this.f.LIZ(closeType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1049200dIh(CommentListFragment fragment, VideoCommentPageParam videoCommentPageParam, final AbstractC1053660dPt cmtContext, C1044210dAe c1044210dAe, Function2<? super Long, ? super String, Unit> onMob) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(onMob, "onMob");
        this.a = fragment;
        this.b = videoCommentPageParam;
        this.c = cmtContext;
        this.d = c1044210dAe;
        this.e = onMob;
        this.f = new C1049210dIi(new ALambdaS961S0100000_24(this, 27));
        fragment.getLifecycle().addObserver(this);
        final VideoCommentPageParam videoCommentPageParam2 = this.b;
        if (videoCommentPageParam2 != null) {
            C1054560dRL.LIZ(videoCommentPageParam2, new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.comment.merge.CommentMergeTrackHelper$getCommentTrackNode$1
                @Override // X.InterfaceC1051350dMA
                public final InterfaceC1051350dMA SE() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final InterfaceC1051350dMA referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final void nh(C03B7 params, String eventName) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(videoCommentPageParam2, cmtContext, params, 11));
                    c1060860dbVLIZ.LIZIZ = eventName;
                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.CLOSE_COMMENT);
                }
            });
        }
    }
}
