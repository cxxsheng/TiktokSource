package X;

import Y.AObjectS146S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315560CIl extends C0CHR {
    public boolean b;
    public long c;
    public C0CAT d;
    public Object e;
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // X.C0CHV
    public final void detach() {
        this.f.dispose();
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        C311230C1u.LIZLLL("is_guestbattle_showing", new AObjectS146S0100000_6(this, 31));
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLLL(new C0CAT() { // from class: X.0CIo
            }, new InterfaceC308020BvZ() { // from class: X.0CIm
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    Intrinsics.checkNotNullParameter(store, "store");
                    if (obj instanceof C315610CIq) {
                        final C315560CIl c315560CIl = this.LIZ;
                        obj.getClass();
                        c315560CIl.getClass();
                        Runnable runnable = new Runnable() { // from class: X.0CIn
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ C0CAT b = null;
                            public final /* synthetic */ Object c = null;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C307660Buz.LIZ("UniversalPlayModeExtHandler", "updateLinkUserMergeDataAndNotify", false);
                                C315560CIl c315560CIl2 = c315560CIl;
                                c315560CIl2.d = this.b;
                                c315560CIl2.e = this.c;
                                c315560CIl2.LJ();
                                c315560CIl.c = System.currentTimeMillis();
                            }
                        };
                        if (System.currentTimeMillis() - c315560CIl.c < 60) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dispatchGuestBattleMicSeatUpdateAction: ");
                            sb.append((Object) null);
                            sb.append(", delay");
                            C307660Buz.LIZ("UniversalPlayModeExtHandler", StringBuilderCache.release(sb), false);
                            MainThreadPostUtils.LIZJ(runnable, 60L);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dispatchGuestBattleMicSeatUpdateAction: ");
                        sb2.append((Object) null);
                        C307660Buz.LIZ("UniversalPlayModeExtHandler", StringBuilderCache.release(sb2), false);
                        runnable.run();
                    }
                }
            });
        }
    }

    public C315560CIl() {
        C307970BvU c307970BvU;
        C307980BvV c307980BvV = C311230C1u.LIZ;
        boolean z = false;
        if (c307980BvV != null && (c307970BvU = c307980BvV.LIZIZ) != null && Intrinsics.areEqual(c307970BvU.LIZ("is_guestbattle_showing"), Boolean.TRUE)) {
            z = true;
        }
        this.b = z;
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            HashMap map = new HashMap(c0ci62.LIZLLL);
            map.put("EXT_KEY_GUEST_BATTLE_ACTION", this.d);
            map.put("EXT_KEY_GUEST_BATTLE_ACTION_PAYLOAD", this.e);
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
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
        return new C315210CHc(true, arrayList, c0ci6);
    }
}
