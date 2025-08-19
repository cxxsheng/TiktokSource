package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048150dH0 {
    public static final C1048150dH0 LIZ = new C1048150dH0();
    public static final MutableLiveData<AwemeCommentCount> LIZIZ = new MutableLiveData<>();
    public static final NextLiveData<AwemeCommentCount> LIZJ = new NextLiveData<>();

    public final void LJ(C1067830dmk observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ.removeObserver(observer);
    }

    public static void LIZIZ(CommentRoot commentRoot) {
        String aid;
        if (commentRoot != null) {
            if (C1052020dNF.LJIILL(commentRoot)) {
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                if (awemeLIZIZ != null && (aid = awemeLIZIZ.getAid()) != null) {
                    AwemeService.LJIJI().LJII(aid);
                    Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
                    long commentCount = 0;
                    if (awemeById == null) {
                        MutableLiveData<AwemeCommentCount> mutableLiveData = LIZIZ;
                        AwemeCommentCount awemeCommentCount = new AwemeCommentCount(aid, 0L, null);
                        awemeCommentCount.LJ = 1;
                        awemeCommentCount.LIZLLL = 1;
                        mutableLiveData.setValue(awemeCommentCount);
                        return;
                    }
                    MutableLiveData<AwemeCommentCount> mutableLiveData2 = LIZIZ;
                    AwemeStatistics statistics = awemeById.getStatistics();
                    if (statistics != null) {
                        commentCount = statistics.getCommentCount();
                    }
                    mutableLiveData2.setValue(new AwemeCommentCount(aid, commentCount, null));
                    EventBusWrapper.post(new C21629419e5(14, aid));
                    return;
                }
                return;
            }
            LJII(commentRoot, 1L);
        }
    }

    public final void LIZJ(LifecycleOwner lifecycleOwner, Observer<AwemeCommentCount> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        LIZIZ.observe(lifecycleOwner, observer);
    }

    public final void LIZLLL(LifecycleOwner lifecycleOwner, Observer<AwemeCommentCount> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        LIZJ.observe(lifecycleOwner, observer);
    }

    public static void LJFF(CommentRoot commentRoot, Long l) {
        String str;
        long jLongValue;
        GroupDataAccessor groupDataAccessor;
        if (commentRoot != null && C1052020dNF.LJIILL(commentRoot)) {
            LJI(l, C1052020dNF.LIZIZ(commentRoot));
            return;
        }
        if (CommentEvaluatePageBuildExp.LIZ() && l != null && commentRoot != null && (groupDataAccessor = commentRoot.getGroupDataAccessor()) != null) {
            groupDataAccessor.setCommentCount(l.longValue());
        }
        MutableLiveData<AwemeCommentCount> mutableLiveData = LIZIZ;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mutableLiveData.setValue(new AwemeCommentCount(str, jLongValue, commentRoot));
    }

    public static void LJI(Long l, Aweme aweme) {
        long commentCount;
        if (l != null) {
            l.longValue();
            if (aweme == null) {
                return;
            }
            if (AwemeService.LJIJI().getAwemeById(aweme.getAid()) == null) {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    statistics.setCommentCount(l.longValue());
                }
                MutableLiveData<AwemeCommentCount> mutableLiveData = LIZIZ;
                String aid = aweme.getAid();
                AwemeStatistics statistics2 = aweme.getStatistics();
                if (statistics2 != null) {
                    commentCount = statistics2.getCommentCount();
                } else {
                    commentCount = 0;
                }
                mutableLiveData.setValue(new AwemeCommentCount(aid, commentCount, null));
                return;
            }
            AwemeService.LJIJI().LJIILLIIL(l.longValue(), aweme.getAid());
            LIZIZ.setValue(new AwemeCommentCount(aweme.getAid(), l.longValue(), null));
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                return;
            }
            EventBusWrapper.post(new C21629419e5(14, aid2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r4, long r5) {
        /*
            if (r4 == 0) goto L12
            boolean r1 = X.C1052020dNF.LJIILL(r4)
            r0 = 1
            if (r1 != r0) goto L35
        L9:
            r2 = 0
            if (r0 == 0) goto L33
            java.lang.String r0 = r4.LIZ
            if (r0 != 0) goto L14
            return
        L12:
            r0 = 0
            goto L9
        L14:
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.lang.String r0 = r4.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getAwemeById(r0)
            if (r1 == 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto L2a
            long r2 = r0.getCommentCount()
        L2a:
            long r2 = r2 + r5
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            LJI(r0, r1)
            return
        L33:
            if (r4 == 0) goto L39
        L35:
            long r2 = com.ss.android.ugc.aweme.comment.root.CommentRoot.LIZ(r4)
        L39:
            long r2 = r2 + r5
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            LJFF(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048150dH0.LJII(com.ss.android.ugc.aweme.comment.root.CommentRoot, long):void");
    }

    public static long LIZ(CommentRoot commentRoot, InterfaceC1048160dH1 interfaceC1048160dH1, long j, int i) {
        if ((i & 2) != 0) {
            interfaceC1048160dH1 = null;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        if (commentRoot != null) {
            if (C1052020dNF.LJIILL(commentRoot)) {
                if (interfaceC1048160dH1 != null) {
                    return interfaceC1048160dH1.LIZ(j, C1052020dNF.LIZIZ(commentRoot));
                }
                return new InterfaceC1048160dH1() { // from class: X.0dGy
                    @Override // X.InterfaceC1048160dH1
                    public final long LIZ(long j2, Aweme aweme) {
                        if (aweme == null || aweme.getStatistics() == null) {
                            return j2;
                        }
                        AwemeStatistics statistics = aweme.getStatistics();
                        if (statistics != null && statistics.getCommentCount() == 0) {
                            return 0L;
                        }
                        AwemeStatistics statistics2 = aweme.getStatistics();
                        if (statistics2 != null) {
                            j2 = statistics2.getCommentCount();
                        }
                        return j2 + (C1047110dFK.LIZ(aweme) ? 1L : 0L);
                    }
                }.LIZ(j, C1052020dNF.LIZIZ(commentRoot));
            }
            IGroupDataAccessor iGroupDataAccessor = commentRoot.LJFF;
            if (iGroupDataAccessor == null) {
                return j;
            }
            return iGroupDataAccessor.getCommentCount(j);
        }
        return j;
    }
}
