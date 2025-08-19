package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052800dOV implements InterfaceC1052820dOX, ByteXGenericLifecycleObserver {
    public final CommentFeedFragment a;
    public final InterfaceC1052840dOZ b;
    public final C1036850cym c;
    public final Boolean d;
    public InterfaceC1052820dOX e;
    public final C1035830cx8 f;
    public String g;
    public String h;
    public int i;
    public int j;
    public boolean k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f2859m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        C1047990dGk.LIZIZ = null;
        C1047990dGk.LIZJ = null;
        C1047990dGk.LIZ = null;
    }

    @Override // X.InterfaceC1052820dOX
    public final void onStart() {
        InterfaceC1052820dOX interfaceC1052820dOX = this.e;
        if (interfaceC1052820dOX != null) {
            interfaceC1052820dOX.onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Boolean bool = this.d;
        if (bool != null) {
            bool.booleanValue();
            MapModeKtxKt.runOnUiThread(this, 50L, new ALambdaS855S0100000_24(this, 405));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        String str;
        int i = 1;
        if (!this.k) {
            if (TextUtils.equals(this.h, "comment_image")) {
                this.i++;
            }
            if (TextUtils.equals(this.h, "comment_video")) {
                this.j++;
            }
        }
        if (this.k) {
            this.k = false;
        }
        InterfaceC1052820dOX interfaceC1052820dOX = this.e;
        if (interfaceC1052820dOX != null) {
            interfaceC1052820dOX.onLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("transition_comment_feed");
        if (fpsMonitorLIZ != null) {
            C1035830cx8 c1035830cx8 = this.f;
            if (c1035830cx8 != null) {
                str = c1035830cx8.LJII;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "IMAGE")) {
                if (Intrinsics.areEqual(str, "VIDEO")) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            RealFpsMonitor realFpsMonitorLIZ = fpsMonitorLIZ.LIZ(Integer.valueOf(i), "comment_media_type");
            if (realFpsMonitorLIZ != null) {
                realFpsMonitorLIZ.LJII(2000L);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1052830dOY.LIZ = jCurrentTimeMillis;
        C1052830dOY.LIZIZ = jCurrentTimeMillis;
        C1052830dOY.LIZJ = 0L;
        C1052830dOY.LJ = 0L;
        C1052830dOY.LIZLLL = 0L;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Comment comment;
        CharSequence charSequence;
        String str;
        int i;
        String str2;
        String str3;
        String authorUid;
        User author;
        int i2;
        String str4;
        Integer numValueOf;
        VideoCommentPageParam videoCommentPageParam;
        CommentRoot<?> commentRoot;
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRoot2;
        Aweme awemeLIZIZ2;
        CommentRoot<?> commentRoot3;
        boolean z;
        C1035830cx8 c1035830cx8;
        Aweme aweme;
        C1036850cym c1036850cym = this.c;
        InterfaceC1051350dMA commentTrackNode = null;
        if (c1036850cym != null && (aweme = c1036850cym.a) != null) {
            comment = aweme.commentFeedOuterComment;
        } else {
            comment = null;
        }
        if (C1044620dBJ.LJJIJIIJI(comment)) {
            charSequence = "comment_image";
        } else {
            charSequence = "comment_video";
        }
        C1036850cym c1036850cym2 = this.c;
        if (c1036850cym2 != null && (c1035830cx8 = c1036850cym2.c) != null) {
            str = c1035830cx8.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "INFLOW")) {
            if (TextUtils.equals(charSequence, "comment_image")) {
                C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(this.a);
                if (c1036530cyGLIZ != null) {
                    z = c1036530cyGLIZ.l;
                } else {
                    z = false;
                }
                C1052830dOY.LIZJ += System.currentTimeMillis() - C1052830dOY.LIZ;
                if (z) {
                    C1052830dOY.LJ += System.currentTimeMillis() - C1052830dOY.LIZ;
                }
            }
            if (TextUtils.equals(charSequence, "comment_video")) {
                C1052830dOY.LIZLLL += System.currentTimeMillis() - C1052830dOY.LIZIZ;
            }
            C1052830dOY.LJFF += C1052830dOY.LIZJ;
            C1052830dOY.LJI += C1052830dOY.LIZLLL;
            C1035830cx8 c1035830cx82 = this.f;
            if (c1035830cx82 != null && c1035830cx82.LJIIIZ == 0) {
                i = this.i;
            } else {
                i = this.i - 1;
            }
            C1052810dOW c1052810dOW = new C1052810dOW();
            if (c1035830cx82 != null) {
                str2 = c1035830cx82.LJFF;
            } else {
                str2 = null;
            }
            c1052810dOW.LIZ = str2;
            if (c1035830cx82 != null && (commentRoot3 = c1035830cx82.LJI) != null) {
                str3 = commentRoot3.LIZ;
            } else {
                str3 = null;
            }
            c1052810dOW.LIZIZ = str3;
            if (c1035830cx82 != null && (commentRoot2 = c1035830cx82.LJI) != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                authorUid = awemeLIZIZ2.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1052810dOW.LIZJ = authorUid;
            C1035830cx8 c1035830cx83 = this.f;
            if (c1035830cx83 != null && (commentRoot = c1035830cx83.LJI) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
                author = awemeLIZIZ.getAuthor();
            } else {
                author = null;
            }
            if (C10W6.LJIL(author)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            c1052810dOW.LIZLLL = i2;
            c1052810dOW.LJFF = Integer.valueOf(i);
            c1052810dOW.LJI = Integer.valueOf(this.j);
            c1052810dOW.LJII = Long.valueOf(C1052830dOY.LIZJ);
            c1052810dOW.LJIIIIZZ = Long.valueOf(C1052830dOY.LIZLLL);
            c1052810dOW.LJIIJ = Integer.valueOf(this.l.size());
            c1052810dOW.LJIIJJI = Integer.valueOf(this.f2859m.size());
            C1036530cyG c1036530cyGLIZ2 = C0BE3.LIZ(this.a);
            if (c1036530cyGLIZ2 != null) {
                str4 = c1036530cyGLIZ2.j;
            } else {
                str4 = null;
            }
            c1052810dOW.LJIIIZ = str4;
            if (c1036530cyGLIZ2 != null) {
                numValueOf = Integer.valueOf(c1036530cyGLIZ2.k);
            } else {
                numValueOf = null;
            }
            c1052810dOW.LJ = numValueOf;
            C1035830cx8 c1035830cx84 = this.f;
            if (c1035830cx84 != null && (videoCommentPageParam = c1035830cx84.LJIIIIZZ) != null) {
                commentTrackNode = videoCommentPageParam.getCommentTrackNode();
            }
            c1052810dOW.LJIIL = commentTrackNode;
            c1052810dOW.LJIILIIL = Long.valueOf(C1052830dOY.LJ);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c1052810dOW.LIZ);
            eventMapBuilderNewBuilder.appendParam("group_id", c1052810dOW.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("author_id", c1052810dOW.LIZJ);
            eventMapBuilderNewBuilder.appendParam("is_author", c1052810dOW.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("view_pic_cnt", c1052810dOW.LJFF);
            eventMapBuilderNewBuilder.appendParam("cmt_show_cnt_lv_1", c1052810dOW.LJIIJ);
            eventMapBuilderNewBuilder.appendParam("cmt_show_cnt_lv_2", c1052810dOW.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam("view_video_cnt", c1052810dOW.LJI);
            eventMapBuilderNewBuilder.appendParam("pic_duration", c1052810dOW.LJII);
            eventMapBuilderNewBuilder.appendParam("video_duration", c1052810dOW.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("exit_method", c1052810dOW.LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("horizontal_slide_pic_cnt", c1052810dOW.LJ);
            eventMapBuilderNewBuilder.appendParam("horizontal_slide_pic_duration", c1052810dOW.LJIILIIL);
            if (CommentOptForCommentTrack.LIZ()) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1052810dOW.LJIIL, SupportedCmtTrackChainEvents.EXIT_CMT_PIC_INFLOW);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_cmt_pic_inflow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobExitCommentFeed", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentFeedExitMobParam;)V", "0");
        }
        InterfaceC1052820dOX interfaceC1052820dOX = this.e;
        if (interfaceC1052820dOX != null) {
            interfaceC1052820dOX.onLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        this.i = 0;
        this.j = 0;
        this.l.clear();
        this.f2859m.clear();
    }

    @Override // X.InterfaceC1052820dOX
    public void onLifecycleEvent(Lifecycle.Event event) {
        C1052350dNm.onLifecycleEvent(this, event);
    }

    @Override // X.InterfaceC1052820dOX
    public final void LJIIJ(Aweme aweme) {
        InterfaceC1052820dOX interfaceC1052820dOX = this.e;
        if (interfaceC1052820dOX != null) {
            interfaceC1052820dOX.LJIIJ(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    @Override // X.InterfaceC1052820dOX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1052800dOV.LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public C1052800dOV(CommentFeedFragment fragment, InterfaceC1052840dOZ interfaceC1052840dOZ, C1036850cym c1036850cym) {
        Boolean boolValueOf;
        String str;
        Aweme aweme;
        Comment comment;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = interfaceC1052840dOZ;
        this.c = c1036850cym;
        if (interfaceC1052840dOZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC1052840dOZ.LLIL());
        } else {
            boolValueOf = null;
        }
        this.d = boolValueOf;
        this.f = c1036850cym != null ? c1036850cym.c : null;
        if (c1036850cym == null || (aweme = c1036850cym.a) == null || (comment = aweme.commentFeedOuterComment) == null) {
            str = "";
        } else if (C1044620dBJ.LJJIJIIJI(comment)) {
            str = "comment_image";
        } else {
            str = "comment_video";
        }
        this.g = str;
        this.h = "";
        this.k = true;
        this.l = new LinkedHashSet();
        this.f2859m = new LinkedHashSet();
    }
}
