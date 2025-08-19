package com.bytedance.android.livesdk.gamesticker.t01;

import X.C1830410xci;
import X.C1HP5;
import X.C1HP7;
import X.C1HP8;
import X.C966480b9H;
import Y.AComparatorS78S0000000_25;
import Y.AConsumerS110S0100000_23;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.model.GameTemplate01StickerInfo;
import com.bytedance.android.livesdk.chatroom.model.T01GameTemplate;
import com.bytedance.android.livesdk.chatroom.model.T01RoleInfo;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameRoleView;
import com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS193S0101000_51;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class T01GameViewController {
    public final T01GameStickerView LIZ;
    public T01RoleInfo LIZIZ;
    public List<C1830410xci> LIZJ;
    public int LIZLLL;
    public Disposable LJ;
    public C1HP5 LJFF;
    public int LJI;
    public Disposable LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;

    public final void LIZ() {
        int iLIZIZ;
        C1HP5 c1hp5 = this.LJFF;
        if (c1hp5 != null) {
            iLIZIZ = c1hp5.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delayHideContainerView duration:");
        sb.append(iLIZIZ);
        StringBuilderCache.release(sb);
        if (iLIZIZ > 0) {
            this.LJI = 8;
            Disposable disposableSubscribe = Observable.timer(iLIZIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS935S0100000_51(this, 32), 3));
            if (disposableSubscribe != null) {
                this.LJII = disposableSubscribe;
            }
        }
    }

    public final void destroy() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        Disposable disposable2 = this.LJII;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJII = null;
        T01GameStickerView t01GameStickerView = this.LIZ;
        C1HP7 c1hp7 = t01GameStickerView.j;
        Iterator<C1HP8> it = c1hp7.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C1HP8 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C1HP8 c1hp8 = next;
            c1hp8.LIZIZ = null;
            c1hp8.LIZJ = null;
            c1hp8.LIZ();
        }
        c1hp7.LIZJ.clear();
        t01GameStickerView.getFirstRoleView().setRoleInfo(null);
        t01GameStickerView.getSecondRoleView().setRoleInfo(null);
        t01GameStickerView.getFirstLiveView().setLiveInfo(null);
        t01GameStickerView.getSecondLiveView().setLiveInfo(null);
        t01GameStickerView.h = null;
    }

    public T01GameViewController(T01GameStickerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZLLL = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
    }

    public final List<C966480b9H> LIZIZ(List<C1830410xci> list) {
        long jLongValue;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Long lLIZIZ = list.get(i).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 10;
            }
            arrayList.add(new C966480b9H(jLongValue, new ALambdaS193S0101000_51(this, i, 0)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOrientationChanged(int r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onOrientationChanged orientation:"
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView r0 = r4.LIZ
            r0.LIZLLL(r5)
            int r3 = r4.LJIIIZ
            r1 = -1
            r2 = 0
            r0 = 1
            if (r3 != r1) goto L23
            if (r5 != 0) goto L33
            r4.LIZ()
        L20:
            r4.LJIIIZ = r5
            return
        L23:
            if (r3 != r0) goto L33
            if (r5 != 0) goto L33
            int r1 = r4.LJI
            r0 = 8
            if (r1 != r0) goto L20
            com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView r0 = r4.LIZ
            r0.LIZJ(r2)
            goto L20
        L33:
            if (r5 != r0) goto L20
            io.reactivex.disposables.Disposable r0 = r4.LJII
            if (r0 == 0) goto L3c
            r0.dispose()
        L3c:
            r0 = 0
            r4.LJII = r0
            com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView r0 = r4.LIZ
            r0.LJ(r2)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gamesticker.t01.T01GameViewController.onOrientationChanged(int):void");
    }

    public final void handleStickerInfo(GameTemplate01StickerInfo info) {
        T01RoleInfo roleInfo;
        String strLIZIZ;
        T01GameTemplate template;
        List<C1830410xci> listLIZJ;
        List<C1830410xci> listSortedWith;
        boolean z;
        C966480b9H next;
        Function0<Unit> function0;
        C1HP5 c1hp5;
        int iLIZ;
        List<C1HP5> listLIZ;
        Object next2;
        final List<C1830410xci> list;
        Intrinsics.checkNotNullParameter(info, "info");
        T01GameTemplate template2 = info.getTemplate();
        if (template2 != null) {
            int iLIZIZ = template2.LIZIZ();
            T01GameTemplate template3 = info.getTemplate();
            if (template3 != null && (roleInfo = template3.getRoleInfo()) != null && (strLIZIZ = roleInfo.LIZIZ()) != null && strLIZIZ.length() != 0 && (template = info.getTemplate()) != null && (listLIZJ = template.LIZJ()) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZJ, new AComparatorS78S0000000_25(11))) != null) {
                List<C1830410xci> list2 = this.LIZJ;
                if (list2 != null && listSortedWith.size() == list2.size()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                this.LIZIZ = roleInfo;
                this.LIZJ = listSortedWith;
                int i = this.LIZLLL;
                if (i != -1 && i == iLIZIZ && !z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleStickerInfo gameState:");
                    sb.append(this.LIZLLL);
                    StringBuilderCache.release(sb);
                    this.LIZLLL = iLIZIZ;
                    final T01RoleInfo t01RoleInfo = this.LIZIZ;
                    if (t01RoleInfo != null && (list = this.LIZJ) != null) {
                        T01GameStickerView t01GameStickerView = this.LIZ;
                        t01GameStickerView.getClass();
                        t01GameStickerView.j.LIZ(new C1HP8(t01RoleInfo, list) { // from class: X.1HP9
                            public final T01RoleInfo LIZLLL;
                            public final List<C1830410xci> LJ;

                            @Override // X.C1HP8
                            public final void LIZ() {
                            }

                            @Override // X.C1HP8
                            public final String LIZLLL() {
                                return "UpdateInfoTask";
                            }

                            @Override // X.C1HP8
                            public final void LIZJ() {
                                LIZIZ(TaskState.START);
                                C1HPF c1hpf = this.LIZJ;
                                if (c1hpf != null) {
                                    ((T01GameRoleView) LJ(c1hpf.LIZLLL(), new T01GameRoleView[]{c1hpf.LIZLLL(), c1hpf.LIZ()})).setRoleInfo(this.LIZLLL);
                                    T01GameLiveView t01GameLiveView = (T01GameLiveView) LJ(c1hpf.LIZJ(), new T01GameLiveView[]{c1hpf.LIZJ(), c1hpf.LIZIZ()});
                                    for (C1830410xci c1830410xci : this.LJ) {
                                        C1830410xci liveInfo = t01GameLiveView.getLiveInfo();
                                        if (liveInfo != null && liveInfo.LIZ() == c1830410xci.LIZ()) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("updateLiveInfoView index ");
                                            sb2.append(c1830410xci.LIZ());
                                            String msg = StringBuilderCache.release(sb2);
                                            Intrinsics.checkNotNullParameter(msg, "msg");
                                            t01GameLiveView.setLiveInfo(c1830410xci);
                                        }
                                    }
                                }
                                LIZIZ(TaskState.END);
                            }

                            {
                                Intrinsics.checkNotNullParameter(t01RoleInfo, "roleInfo");
                                Intrinsics.checkNotNullParameter(list, "liveInfos");
                                this.LIZLLL = t01RoleInfo;
                                this.LJ = list;
                            }

                            public static Object LJ(Object obj, Object[] objArr) {
                                if (objArr.length == 0) {
                                    return obj;
                                }
                                for (Object obj2 : objArr) {
                                    if ((obj2 instanceof View) && ((View) obj2).getVisibility() == 0) {
                                        return obj2;
                                    }
                                }
                                return obj;
                            }
                        });
                        t01GameStickerView.LIZIZ();
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleStickerInfo gameState:");
                    sb2.append(this.LIZLLL);
                    sb2.append(" -> ");
                    sb2.append(iLIZIZ);
                    sb2.append(" , sizeChanged:");
                    sb2.append(z2);
                    StringBuilderCache.release(sb2);
                    this.LIZLLL = iLIZIZ;
                    Disposable disposable = this.LJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ArrayList arrayList = (ArrayList) LIZIZ(listSortedWith);
                    if (arrayList.size() == 1) {
                        ((C966480b9H) arrayList.get(0)).LIZIZ.invoke();
                    } else {
                        List<C966480b9H> listLIZIZ = LIZIZ(listSortedWith);
                        Iterator<C966480b9H> it = listLIZIZ.iterator();
                        long j = 0;
                        while (it.hasNext()) {
                            j += it.next().LIZ;
                        }
                        long j2 = 1 + j;
                        final ArrayList arrayList2 = new ArrayList();
                        int size = listLIZIZ.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (i2 == 0) {
                                arrayList2.add(i2, 0L);
                            } else {
                                int i3 = i2 - 1;
                                long j3 = ((C966480b9H) ((ArrayList) listLIZIZ).get(i3)).LIZ;
                                Object obj = arrayList2.get(i3);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                arrayList2.add(i2, Long.valueOf(j3 + ((Number) obj).longValue()));
                            }
                            C966480b9H c966480b9H = (C966480b9H) ((ArrayList) listLIZIZ).get(i2);
                            Object obj2 = arrayList2.get(i2);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            c966480b9H.LIZJ = ((Number) obj2).longValue();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("startLoop durationFilter index:");
                            sb3.append(i2);
                            sb3.append(" duration:");
                            sb3.append(((Number) arrayList2.get(i2)).longValue());
                            StringBuilderCache.release(sb3);
                        }
                        this.LJIIJ = true;
                        Iterator<C966480b9H> it2 = listLIZIZ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (next.LIZJ == 0) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C966480b9H c966480b9H2 = next;
                        if (c966480b9H2 != null && (function0 = c966480b9H2.LIZIZ) != null) {
                            function0.invoke();
                        }
                        Observable<Long> observableRepeat = Observable.intervalRange(0L, j2, 0L, 1L, TimeUnit.SECONDS).repeat();
                        final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.bytedance.android.livesdk.gamesticker.t01.T01GameViewController$startLoop$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                                Long it3 = l;
                                Intrinsics.checkNotNullParameter(it3, "it");
                                return Boolean.valueOf(arrayList2.contains(it3));
                            }
                        };
                        this.LJ = observableRepeat.filter(new Predicate(function1) { // from class: X.1HP4
                            public final /* synthetic */ Function1 a;

                            {
                                Intrinsics.checkNotNullParameter(function1, "function");
                                this.a = function1;
                            }

                            @Override // io.reactivex.functions.Predicate
                            public final /* synthetic */ boolean test(Object obj3) {
                                return ((Boolean) this.a.invoke(obj3)).booleanValue();
                            }
                        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS496S0200000_23(this, (T01GameViewController) listLIZIZ, (List<C966480b9H>) 0), 3));
                    }
                }
                T01GameTemplate template4 = info.getTemplate();
                if (template4 != null && (listLIZ = template4.LIZ()) != null) {
                    Iterator<T> it3 = listLIZ.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (Intrinsics.areEqual(((C1HP5) next2).LIZJ(), "portrait")) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    c1hp5 = (C1HP5) next2;
                } else {
                    c1hp5 = null;
                }
                this.LJFF = c1hp5;
                if (c1hp5 != null) {
                    iLIZ = c1hp5.LIZ();
                } else {
                    iLIZ = -1;
                }
                int i4 = this.LJIIIIZZ;
                if (i4 != -1 && i4 != iLIZ && this.LJIIIZ == 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handleStickerInfo DisplayState:");
                    sb4.append(this.LJIIIIZZ);
                    sb4.append(" -> ");
                    sb4.append(iLIZ);
                    StringBuilderCache.release(sb4);
                    Disposable disposable2 = this.LJII;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    this.LJII = null;
                    this.LIZ.LJ(true);
                    LIZ();
                }
                this.LJIIIIZZ = iLIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("handleStickerInfo DisplayState:");
                sb5.append(this.LJIIIIZZ);
                StringBuilderCache.release(sb5);
            }
        }
    }
}
