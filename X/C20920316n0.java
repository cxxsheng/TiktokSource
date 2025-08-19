package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20920316n0 extends C1627510sLS {
    public final Function0<PlayMode> b;
    public final LiveData<AbstractC20896216j7> c;
    public final Function0<Integer> d;
    public final InterfaceC1487320ohL e;
    public final InterfaceC20901816k1 f;
    public final MutableLiveData<Map<String, PkBaseResult>> g;
    public final MutableLiveData h;
    public final MutableLiveData<Long> i;
    public final IRoom j;
    public final CompositeDisposable k;
    public PlayMode l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS180S0100000_43 f4320m;

    public final void al1(List<? extends InterfaceC20899116ja> scoreList, PlayMode playMode) {
        if (playMode == null) {
            playMode = this.b.invoke();
        }
        if (playMode == PlayMode.PERSONAL_PK) {
            MutableLiveData<Map<String, PkBaseResult>> mutableLiveData = this.g;
            Intrinsics.checkNotNullParameter(scoreList, "scoreList");
            mutableLiveData.setValue(new C20920516n2(PkBaseResult.WIN, PkBaseResult.LOSE, PkBaseResult.EVEN).LIZ(scoreList));
        }
        if (playMode == PlayMode.TEAM_PK) {
            MutableLiveData<Map<String, PkBaseResult>> mutableLiveData2 = this.g;
            Intrinsics.checkNotNullParameter(scoreList, "scoreList");
            mutableLiveData2.setValue(new C20920516n2(PkBaseResult.WIN, PkBaseResult.LOSE, PkBaseResult.EVEN).LIZIZ(scoreList));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(boolean r8, X.C20912516lk r9) {
        /*
            r7 = this;
            r4 = 4
            java.lang.String r3 = "ttlive_PkBaseResultDataContext"
            r2 = 0
            if (r8 == 0) goto L82
            if (r9 == 0) goto L82
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "skip peanl "
            r1.append(r0)
            X.16lQ r0 = r9.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZJ(r4, r3, r0, r2)
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r7.d
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto Lc5
            java.util.Map<java.lang.String, com.bytedance.android.livesdk.link.model.IBattleUserInfo> r5 = r9.LIZIZ
            if (r5 == 0) goto L43
            androidx.lifecycle.MutableLiveData<java.util.Map<java.lang.String, com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult>> r1 = r7.g
            X.16k1 r0 = r7.f
            if (r0 == 0) goto Lc2
            X.16mQ r0 = r0.X0()
            if (r0 == 0) goto Lc2
            java.util.Map r0 = r0.LIZ(r5)
        L40:
            r1.setValue(r0)
        L43:
            java.util.List<com.bytedance.android.livesdk.link.model.IBattleDataScore> r0 = r9.LIZJ
            if (r0 == 0) goto L82
            java.util.Iterator r5 = r0.iterator()
        L4b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r6 = r5.next()
            com.bytedance.android.livesdk.link.model.IBattleDataScore r6 = (com.bytedance.android.livesdk.link.model.IBattleDataScore) r6
            java.lang.String r1 = X.C20884216hB.LIZ(r6)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r7.j
            if (r0 == 0) goto Lc0
            java.lang.String r0 = r0.getOwnerUserIdString()
        L63:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
            com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade r0 = r6.getGrade()
            if (r0 == 0) goto L4b
            androidx.lifecycle.MutableLiveData<java.lang.Long> r5 = r7.i
            com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade r0 = r6.getGrade()
            if (r0 == 0) goto Lbe
            long r0 = r0.getStarCount()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L7f:
            r5.setValue(r0)
        L82:
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "finish update pk result "
            r5.append(r0)
            androidx.lifecycle.MutableLiveData r0 = r7.h
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto Lbc
            X.16k1 r0 = r7.f
            if (r0 == 0) goto Lba
            X.16ge r0 = r0.LLLLZLL()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.LIZJ()
        La3:
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult r0 = (com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult) r0
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.getType()
        Laf:
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            X.C21223317um.LIZJ(r4, r3, r0, r2)
            return
        Lba:
            r0 = r2
            goto La3
        Lbc:
            r0 = r2
            goto Laf
        Lbe:
            r0 = r2
            goto L7f
        Lc0:
            r0 = r2
            goto L63
        Lc2:
            r0 = r2
            goto L40
        Lc5:
            java.util.List<com.bytedance.android.livesdk.link.model.IBattleDataScore> r1 = r9.LIZJ
            if (r1 != 0) goto Lce
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        Lce:
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = r7.l
            r7.al1(r1, r0)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20920316n0.Zk1(boolean, X.16lk):void");
    }

    public C20920316n0(AObjectS521S0100000_43 getCurPkMode, MutableLiveData pkSideEffect, Function0 scene, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1) {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(getCurPkMode, "getCurPkMode");
        Intrinsics.checkNotNullParameter(pkSideEffect, "pkSideEffect");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = getCurPkMode;
        this.c = pkSideEffect;
        this.d = scene;
        this.e = interfaceC1487320ohL;
        this.f = interfaceC20901816k1;
        MutableLiveData<Map<String, PkBaseResult>> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.i = new MutableLiveData<>();
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        this.j = (IRoom) iRoomBaseSF0;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 115);
        this.f4320m = aObjectS180S0100000_43;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 35)), compositeDisposable);
        pkSideEffect.observeForever(aObjectS180S0100000_43);
    }
}
