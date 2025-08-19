package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat;

import X.AbstractC664820Pvh;
import X.C0C7H;
import X.C0CHZ;
import X.C0CI6;
import X.C662760PsN;
import X.C663070Pss;
import X.C664550PvG;
import X.C669330Q7c;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomSeatDataDispatcher {
    public IRoom LIZ;
    public C0CHZ LIZIZ;
    public C669330Q7c LIZJ = null;
    public boolean LIZLLL = false;
    public boolean LJ;
    public final BehaviorSubject<List<AbstractC664820Pvh>> LJFF;
    public final CompositeDisposable LJI;

    public final List<C0CI6> LIZJ() {
        if (this.LIZLLL) {
            C669330Q7c c669330Q7c = this.LIZJ;
            if (c669330Q7c != null) {
                return c669330Q7c.LJJLJ();
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C0CHZ c0chz = this.LIZIZ;
        if (c0chz != null) {
            return c0chz.LJJLJ();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetach, ");
        sb.append(this);
        ALogger.i("KtvSeatListDataCenter", StringBuilderCache.release(sb));
        CompositeDisposable compositeDisposable = this.LJI;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.LJ = false;
    }

    public final void LJ() {
        BehaviorSubject<C662760PsN> behaviorSubject;
        Disposable disposableSubscribe;
        BehaviorSubject<IVoiceLiveTheme> behaviorSubject2;
        Disposable disposableSubscribe2;
        BehaviorSubject<List<C0CI6>> behaviorSubject3;
        Disposable disposableSubscribe3;
        BehaviorSubject<List<C0CI6>> behaviorSubject4;
        Disposable disposableSubscribe4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttach, ");
        sb.append(this);
        ALogger.i("KtvSeatListDataCenter", StringBuilderCache.release(sb));
        C669330Q7c c669330Q7c = this.LIZJ;
        if (c669330Q7c != null && (behaviorSubject4 = c669330Q7c.LJ) != null && (disposableSubscribe4 = behaviorSubject4.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 581), 257))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.LJI);
        }
        C0CHZ c0chz = this.LIZIZ;
        if (c0chz != null && (behaviorSubject3 = c0chz.LJI) != null && (disposableSubscribe3 = behaviorSubject3.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 582), 257))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LJI);
        }
        C0CHZ c0chz2 = this.LIZIZ;
        if (c0chz2 != null && (behaviorSubject2 = c0chz2.LJIILIIL) != null && (disposableSubscribe2 = behaviorSubject2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 583), 257))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJI);
        }
        C0CHZ c0chz3 = this.LIZIZ;
        if (c0chz3 != null && (behaviorSubject = c0chz3.LJIIL) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 584), 257))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJI);
        }
        LJI();
        this.LJ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvRoomSeatDataDispatcher.LJI():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C663070Pss LIZ(int i) {
        boolean z;
        boolean z2;
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && 2 == num.intValue()) {
            z = true;
        } else {
            z = false;
        }
        C0CHZ c0chz = this.LIZIZ;
        if (c0chz != null && c0chz.LJJII()) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new C663070Pss(i, null, null, false, false, z, false, false, z2, 734);
    }

    public static List LIZLLL(List list) {
        boolean z;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj;
                boolean z2 = abstractC664820Pvh instanceof C664550PvG;
                if (z2) {
                    IMicPosTagInfo micPosTagInfo = ((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ.getMicPosTagInfo();
                    if (micPosTagInfo != null && micPosTagInfo.getTagType() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z2 || !ILinkPlayerInfoBridgeKt.isKtvHost(((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ)) {
                        if (!z) {
                        }
                    }
                }
                arrayList.add(obj);
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039 A[PHI: r5
      0x0039: PHI (r5v3 java.util.List) = (r5v0 java.util.List), (r5v4 java.util.List) binds: [B:14:0x0037, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[PHI: r5
      0x0080: PHI (r5v2 java.util.List) = (r5v0 java.util.List), (r5v3 java.util.List) binds: [B:14:0x0037, B:28:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(java.util.List r9) {
        /*
            if (r9 == 0) goto L32
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r9.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r2 = r3.next()
            r1 = r2
            X.0Pvh r1 = (X.AbstractC664820Pvh) r1
            boolean r0 = r1 instanceof X.C664550PvG
            if (r0 == 0) goto Lb
            X.0PvG r1 = (X.C664550PvG) r1
            X.0CI6 r0 = r1.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            boolean r0 = com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt.isKtvHost(r0)
            if (r0 == 0) goto Lb
            r4.add(r2)
            goto Lb
        L2c:
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r5 != 0) goto L39
        L32:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r9 == 0) goto L80
        L39:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r9 = r9.iterator()
        L42:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r7 = r9.next()
            r8 = r7
            X.0Pvh r8 = (X.AbstractC664820Pvh) r8
            boolean r0 = r8 instanceof X.C664550PvG
            if (r0 == 0) goto L42
            r0 = r8
            X.0PvG r0 = (X.C664550PvG) r0
            X.0CI6 r0 = r0.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo r0 = r0.getMicPosTagInfo()
            if (r0 == 0) goto L42
            long r3 = r0.getTagType()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L42
            X.0PvG r8 = (X.C664550PvG) r8
            X.0CI6 r0 = r8.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            boolean r0 = com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt.isKtvHost(r0)
            if (r0 != 0) goto L42
            r6.add(r7)
            goto L42
        L7a:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r6)
            if (r0 != 0) goto L85
        L80:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L85:
            r5.addAll(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvRoomSeatDataDispatcher.LIZIZ(java.util.List):java.util.List");
    }

    public KtvRoomSeatDataDispatcher(IRoom iRoom, C0CHZ c0chz) {
        this.LIZ = iRoom;
        this.LIZIZ = c0chz;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJFF = behaviorSubjectCreateDefault;
        this.LJI = new CompositeDisposable();
    }
}
