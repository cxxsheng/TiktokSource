package com.bytedance.android.live.profit.vote.model;

import X.C07VH;
import X.C0AQD;
import X.C0PBC;
import X.C1579790r6U;
import X.C1636860saX;
import X.C17O1;
import X.C17OL;
import X.C17OO;
import X.C17OQ;
import X.C17QT;
import X.C19907812o5;
import X.C20878916gK;
import X.C21070817Qx;
import X.C658270Pl8;
import X.C939170aRE;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import android.os.SystemClock;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.vote.VoteState;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.android.live.profit.vote.transfer.IVoteListModel;
import com.bytedance.android.live.profit.vote.transfer.VoteMessageClient;
import com.bytedance.android.livesdk.message.model.IGiftVoteMessage;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class VoteService implements C07VH {
    public final VoteMessageClient a;
    public final C1636860saX b;
    public final C17QT c;
    public final InterfaceC1642330sjM d;
    public final C939170aRE e;
    public final CompositeDisposable f;
    public long g;
    public final Set<Long> h;

    public final C17OO LIZJ() {
        return (C17OO) C0PBC.LIZIZ(this.c.a);
    }

    @Override // X.C07VH
    public final void onStop() {
        C20878916gK.LJ("VoteService", "stop");
        this.f.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        C20878916gK.LJ("VoteService", "start");
        if (C21070817Qx.LIZ("vote")) {
            ((C17O1) C658270Pl8.LIZ(C17O1.class)).Rq(this.d.getRoom().getRoomId(), IVoteListModel.class, new ALambdaS863S0100000_32(this, 30), null, new ALambdaS1017S0100000_32(this, 1), null, this.f);
        } else {
            RxUtilKt.LIZIZ(RxUtilKt.LJIIIZ(this.b.LIZ(), new AnonymousClass1(this)), this.f);
        }
        RxUtilKt.LIZIZ(this.a.d.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 144)), this.f);
    }

    /* renamed from: com.bytedance.android.live.profit.vote.model.VoteService$onStart$1, reason: invalid class name */
    /* loaded from: classes27.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IVoteModel, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, VoteService.class, "onVoteFetch", "onVoteFetch(Lcom/bytedance/android/live/profit/vote/model/IVoteModel;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IVoteModel iVoteModel) {
            invoke2(iVoteModel);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IVoteModel p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((VoteService) this.receiver).LJFF(p0);
        }
    }

    /* renamed from: com.bytedance.android.live.profit.vote.model.VoteService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<IGiftVoteMessage, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, VoteService.class, "onVoteMessage", "onVoteMessage(Lcom/bytedance/android/livesdk/message/model/IGiftVoteMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IGiftVoteMessage iGiftVoteMessage) {
            invoke2(iGiftVoteMessage);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IGiftVoteMessage p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            VoteService voteService = (VoteService) this.receiver;
            voteService.getClass();
            if (p0.getCurrentTime() < voteService.g) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drop out-dated message ");
                sb.append(VoteUtilsKt.LIZJ(p0));
                C20878916gK.LJ("VoteService", StringBuilderCache.release(sb));
                return;
            }
            if (voteService.h.contains(Long.valueOf(p0.getVoteId()))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("drop finished message ");
                sb2.append(VoteUtilsKt.LIZJ(p0));
                C20878916gK.LJ("VoteService", StringBuilderCache.release(sb2));
                return;
            }
            if (p0.getVoteType() == VoteType.Ktv.getValue() && !VoteConfig.LIZLLL(voteService.d.isAnchor())) {
                C20878916gK.LIZ("VoteService", "ktv vote is not visible to current user");
                return;
            }
            long msgType = p0.getMsgType();
            if (msgType != VoteMessageType.Create.getValue() && msgType != VoteMessageType.Update.getValue()) {
                if (msgType == VoteMessageType.Pause.getValue()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PAUSE vote=");
                    sb3.append(voteService.LIZJ());
                    C20878916gK.LJ("VoteService", StringBuilderCache.release(sb3));
                    voteService.LIZLLL(p0.getVoteId(), AFLambdaS402S0000000_43.get$arr$(80));
                } else if (msgType == VoteMessageType.Resume.getValue()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("RESUME vote=");
                    sb4.append(voteService.LIZJ());
                    C20878916gK.LJ("VoteService", StringBuilderCache.release(sb4));
                    voteService.LIZLLL(p0.getVoteId(), new ALambdaS516S0200000_43(voteService, p0, 56));
                } else if (msgType == VoteMessageType.Finish.getValue()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("FINISH vote=");
                    sb5.append(voteService.LIZJ());
                    C20878916gK.LJ("VoteService", StringBuilderCache.release(sb5));
                    voteService.LIZLLL(p0.getVoteId(), new ALambdaS516S0200000_43(p0, voteService, 57));
                }
            } else {
                C17OO c17ooLIZJ = voteService.LIZJ();
                if (c17ooLIZJ != null) {
                    if (c17ooLIZJ.LIZ == p0.getVoteId()) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("UPDATE vote=");
                        sb6.append(c17ooLIZJ);
                        C20878916gK.LJ("VoteService", StringBuilderCache.release(sb6));
                        c17ooLIZJ.LIZLLL.LIZJ(C0AQD.LIZ(p0.getResults()));
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("force finish previous vote ");
                        sb7.append(c17ooLIZJ);
                        C20878916gK.LJ("VoteService", StringBuilderCache.release(sb7));
                        voteService.LIZIZ(c17ooLIZJ);
                        VoteState state = VoteState.RESUMED;
                        Intrinsics.checkNotNullParameter(state, "state");
                        voteService.LIZ(new C17OO(p0.getVoteId(), p0.getVoteType(), state, C0AQD.LIZ(p0.getResults())), p0.getCurrentTime(), p0.getFinishTime());
                    }
                } else {
                    VoteState state2 = VoteState.RESUMED;
                    Intrinsics.checkNotNullParameter(state2, "state");
                    voteService.LIZ(new C17OO(p0.getVoteId(), p0.getVoteType(), state2, C0AQD.LIZ(p0.getResults())), p0.getCurrentTime(), p0.getFinishTime());
                }
            }
            voteService.g = p0.getCurrentTime();
        }
    }

    public final void LIZIZ(C17OO c17oo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishVote vote=");
        sb.append(c17oo);
        C20878916gK.LJ("VoteService", StringBuilderCache.release(sb));
        PropertyOwner<VoteState> propertyOwner = c17oo.LIZJ;
        VoteState voteState = propertyOwner.c;
        if (voteState == VoteState.RESUMED || voteState == VoteState.PAUSED) {
            propertyOwner.LIZJ(VoteState.FINISHED);
        }
        this.h.add(Long.valueOf(c17oo.LIZ));
    }

    public final void LJFF(IVoteModel iVoteModel) {
        long j;
        C17OO c17oo = (C17OO) C0PBC.LIZIZ(this.c.a);
        if (c17oo != null && C17OL.LIZ(c17oo)) {
            return;
        }
        Intrinsics.checkNotNullParameter(iVoteModel, "<this>");
        C19907812o5 c19907812o5 = VoteState.Companion;
        long status = iVoteModel.getStatus();
        c19907812o5.getClass();
        VoteState voteState = VoteState.RESUMED;
        if (status != voteState.getCode()) {
            voteState = VoteState.PAUSED;
            if (status != voteState.getCode()) {
                voteState = VoteState.FINISHED;
                if (status != voteState.getCode()) {
                    return;
                }
            }
        }
        String voteId = iVoteModel.getVoteId();
        if (voteId != null) {
            j = Long.parseLong(voteId);
        } else {
            j = 0;
        }
        C17OO c17oo2 = new C17OO(j, iVoteModel.getVoteType(), voteState, C0AQD.LIZ(iVoteModel.getVoteItems()));
        C20878916gK.LIZ("VoteService", VoteUtilsKt.LIZIZ(iVoteModel));
        if (VoteUtilsKt.LJFF(c17oo2) && !VoteConfig.LIZLLL(this.d.isAnchor())) {
            C20878916gK.LIZ("VoteService", "ktv vote is not visible to current user");
        } else {
            LIZ(c17oo2, iVoteModel.getCurrentTime(), iVoteModel.getFinishTime());
        }
    }

    public final void LIZLLL(long j, Function1<? super C17OO, Unit> function1) {
        C17OO c17ooLIZJ = LIZJ();
        if (c17ooLIZJ != null && c17ooLIZJ.LIZ == j) {
            function1.invoke(c17ooLIZJ);
        }
    }

    public final void LIZ(C17OO c17oo, long j, long j2) {
        C17OQ c17oq = c17oo.LJ;
        c17oq.getClass();
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((1000 * j2) - (j * 1000), 0L);
        c17oq.LIZ = SystemClock.uptimeMillis();
        c17oq.LIZIZ = -1L;
        c17oq.LIZJ = SystemClock.uptimeMillis() + jCoerceAtLeast;
        PropertyOwner<VoteState> propertyOwner = c17oo.LIZJ;
        VoteState voteState = VoteState.RESUMED;
        propertyOwner.LIZJ(voteState);
        if (c17oo.LIZ() <= 0) {
            PropertyOwner<VoteState> propertyOwner2 = c17oo.LIZJ;
            VoteState voteState2 = propertyOwner2.c;
            if (voteState2 == voteState || voteState2 == VoteState.PAUSED) {
                propertyOwner2.LIZJ(VoteState.FINISHED);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("assignVote force finish vote ");
            sb.append(j);
            sb.append('/');
            sb.append(j2);
            C20878916gK.LJ("VoteService", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("assignVote vote=");
        sb2.append(c17oo);
        C20878916gK.LJ("VoteService", StringBuilderCache.release(sb2));
        PropertyOwner propertyOwner3 = this.c.a;
        Intrinsics.checkNotNullParameter(propertyOwner3, "<this>");
        propertyOwner3.LIZJ(C1579790r6U.LIZ(c17oo));
    }

    public VoteService(VoteMessageClient messageClient, C1636860saX apiClient, C17QT repo, InterfaceC1642330sjM roomDataService, C939170aRE backendHandler) {
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(backendHandler, "backendHandler");
        this.a = messageClient;
        this.b = apiClient;
        this.c = repo;
        this.d = roomDataService;
        this.e = backendHandler;
        this.f = new CompositeDisposable();
        this.h = new LinkedHashSet();
    }
}
