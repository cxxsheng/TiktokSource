package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315320CHn extends C0CHT {
    public final InterfaceC315330CHo LIZIZ;
    public final List<C0CI3> LIZJ;
    public int LIZLLL;
    public final CompositeDisposable LJ;
    public final C315310CHm LJFF;

    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZIZ.LJJJZ(this.LJFF);
    }

    @Override // X.C0CHM
    public final void detach() {
        this.LIZIZ.LJJIIJZLJL(this.LJFF);
        this.LJ.clear();
    }

    public final void LJ() {
        ALogger.i("RemoteRtcHandlerEx", "clear");
        if (!((CopyOnWriteArrayList) this.LIZJ).isEmpty()) {
            C307660Buz.LIZ("RemoteRtcHandlerEx", "clear", false);
            ((CopyOnWriteArrayList) this.LIZJ).clear();
            LIZLLL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0CHm] */
    public C315320CHn(InterfaceC315330CHo rtcManagerForDataMerge) {
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        this.LIZIZ = rtcManagerForDataMerge;
        this.LIZJ = new CopyOnWriteArrayList();
        this.LJ = new CompositeDisposable();
        this.LJFF = new C315300CHl() { // from class: X.0CHm
            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIL() {
                this.LIZ.LJ();
                C307660Buz.LIZ("RemoteRtcHandlerEx", "onLocalUserLeaved", false);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJ(String str) {
                super.LJ(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLocalUserJoined, interactId: ");
                sb.append(str);
                C307660Buz.LIZ("RemoteRtcHandlerEx", StringBuilderCache.release(sb), false);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIILIIL(int i) {
                C315320CHn c315320CHn = this.LIZ;
                if (c315320CHn.LIZLLL == i) {
                    return;
                }
                c315320CHn.LIZLLL = i;
                Iterator it = ((CopyOnWriteArrayList) c315320CHn.LIZJ).iterator();
                while (it.hasNext()) {
                    C0CI3 c0ci3 = (C0CI3) it.next();
                    C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, false, c315320CHn.LIZLLL, 63);
                    ((CopyOnWriteArrayList) c315320CHn.LIZJ).remove(c0ci3);
                    ((CopyOnWriteArrayList) c315320CHn.LIZJ).add(c0ci3LIZ);
                }
                this.LIZ.LIZLLL();
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LLIZLLLIL(String rtcRoomId, String interactId) {
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                super.LLIZLLLIL(rtcRoomId, interactId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExRtcRoomLocalUserJoined, rtcRoomId: ");
                sb.append(rtcRoomId);
                sb.append(", interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RemoteRtcHandlerEx", StringBuilderCache.release(sb), false);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LLLLLZ(String rtcRoomId, String interactId) {
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExRtcRoomLocalUserLeaved, rtcRoomId: ");
                sb.append(rtcRoomId);
                sb.append(", interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RemoteRtcHandlerEx", StringBuilderCache.release(sb), false);
                this.LIZ.LJ();
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LIZLLL(String rtcRoomId, String interactId) {
                boolean z;
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExRtcRoomRemoteUserLeaved, rtcRoomId: ");
                sb.append(rtcRoomId);
                sb.append(", interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RemoteRtcHandlerEx", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZJ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0CI3) next).LIZ, interactId)) {
                        if (next != null) {
                            ((CopyOnWriteArrayList) this.LIZ.LIZJ).remove(next);
                            z = true;
                        }
                    }
                }
                z = false;
                C315320CHn c315320CHn = this.LIZ;
                if (z) {
                    c315320CHn.LIZLLL();
                } else {
                    c315320CHn.getClass();
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIIIZZ(String rtcRoomId, String interactId) {
                boolean z;
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExRtcRoomRemoteUserJoined, rtcRoomId: ");
                sb.append(rtcRoomId);
                sb.append(", interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RemoteRtcHandlerEx", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZJ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0CI3) next).LIZ, interactId)) {
                        if (next != null) {
                            z = false;
                        }
                    }
                }
                z = true;
                ((CopyOnWriteArrayList) this.LIZ.LIZJ).add(new C0CI3(interactId, true, true, this.LIZ.LIZLLL));
                C315320CHn c315320CHn = this.LIZ;
                if (z) {
                    c315320CHn.LIZLLL();
                } else {
                    c315320CHn.getClass();
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void onTalkStateUpdated(String[] strArr, boolean[] zArr) {
                Object next;
                if (strArr.length == zArr.length) {
                    int length = strArr.length;
                    boolean z = false;
                    for (int i = 0; i < length; i++) {
                        String str = strArr[i];
                        boolean z2 = zArr[i];
                        Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZJ).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((C0CI3) next).LIZ, str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C0CI3 c0ci3 = (C0CI3) next;
                        if (c0ci3 != null) {
                            C315320CHn c315320CHn = this.LIZ;
                            if (c0ci3.LJ != z2) {
                                C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, z2, 0, 111);
                                ((CopyOnWriteArrayList) c315320CHn.LIZJ).remove(c0ci3);
                                ((CopyOnWriteArrayList) c315320CHn.LIZJ).add(c0ci3LIZ);
                                if (z2) {
                                    c0ci3LIZ.LJFF = System.currentTimeMillis();
                                } else {
                                    c0ci3LIZ.LJFF = 0L;
                                }
                                z = true;
                            }
                        }
                    }
                    C315320CHn c315320CHn2 = this.LIZ;
                    if (z) {
                        c315320CHn2.LIZLLL();
                    } else {
                        c315320CHn2.getClass();
                    }
                }
            }
        };
    }

    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ALogger.i("RemoteRtcHandlerEx", "updateRemoteLinkUserMergeData");
        List<C0CI3> list = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C0CI3) next).LIZ, next);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        boolean z = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            C0CI3 c0ci3 = (C0CI3) linkedHashMap.get(c0ci62.LIZ.getInteractId());
            if (c0ci62.LIZJ(c0ci3)) {
                c0ci6LIZ = c0ci62;
            } else {
                c0ci6LIZ = C0CI6.LIZ(c0ci62, null, c0ci3, null, null, 13);
                z = true;
            }
            IBaseUser user = c0ci6LIZ.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(z, arrayList, c0ci6);
    }
}
