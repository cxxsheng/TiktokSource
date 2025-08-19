package X;

import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640160sfr implements InterfaceC1640190sfu<NormalGiftMessage> {
    public final TreeSet<NormalGiftMessage> LIZ;
    public final TreeSet<NormalGiftMessage> LIZIZ;
    public final TreeSet<NormalGiftMessage> LIZJ;
    public final TreeSet<NormalGiftMessage> LIZLLL;
    public final List<InterfaceC1640260sg1> LJ;

    @Override // X.InterfaceC1640190sfu
    public final int LIZJ() {
        return this.LIZJ.size();
    }

    @Override // X.InterfaceC1640190sfu
    public final InterfaceC1639790sfG<NormalGiftMessage> iterator() {
        return new InterfaceC1639790sfG<NormalGiftMessage>() { // from class: X.0sfv
            public Iterator<? extends NormalGiftMessage> LIZ;
            public int LIZIZ;

            @Override // X.InterfaceC1639790sfG
            public final void remove() {
                Iterator<? extends NormalGiftMessage> it = this.LIZ;
                if (it != null) {
                    it.remove();
                }
            }

            @Override // X.InterfaceC1639790sfG
            public final NormalGiftMessage next() {
                NormalGiftMessage next;
                Iterator<? extends NormalGiftMessage> it = this.LIZ;
                if (it == null || (next = it.next()) == null) {
                    return null;
                }
                return next;
            }

            @Override // X.InterfaceC1639790sfG
            public final boolean hasNext() {
                Iterator<NormalGiftMessage> it;
                while (true) {
                    Iterator<? extends NormalGiftMessage> it2 = this.LIZ;
                    if (it2 == null || it2.hasNext()) {
                        break;
                    }
                    int i = this.LIZIZ + 1;
                    this.LIZIZ = i;
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    it = null;
                                } else {
                                    it = this.LIZJ.LIZLLL.iterator();
                                }
                            } else {
                                it = this.LIZJ.LIZIZ.iterator();
                            }
                        } else {
                            it = this.LIZJ.LIZJ.iterator();
                        }
                    } else {
                        it = this.LIZJ.LIZ.iterator();
                    }
                    this.LIZ = it;
                }
                Iterator<? extends NormalGiftMessage> it3 = this.LIZ;
                if (it3 == null) {
                    return false;
                }
                return it3.hasNext();
            }

            {
                this.LIZ = this.LIZJ.LIZ.iterator();
            }
        };
    }

    @Override // X.InterfaceC1640190sfu
    public final void clear() {
        this.LIZ.clear();
        this.LIZIZ.clear();
        this.LIZJ.clear();
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC1640190sfu
    public final int size() {
        return this.LIZ.size() + this.LIZIZ.size() + this.LIZJ.size() + this.LIZLLL.size();
    }

    public C1640160sfr() {
        Comparator<NormalGiftMessage> comparator = new Comparator<NormalGiftMessage>() { // from class: X.0sdH
            /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
            @Override // java.util.Comparator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int compare(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r8, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r9) {
                /*
                    r7 = this;
                    com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r8 = (com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage) r8
                    com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r9 = (com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage) r9
                    if (r8 == 0) goto L6b
                    if (r9 == 0) goto L6b
                    com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage r0 = r8.LJIIL()
                    if (r0 == 0) goto L19
                    com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage r0 = r9.LJIIL()
                    if (r0 == 0) goto L19
                    int r0 = r8.LJII(r9)
                    return r0
                L19:
                    com.bytedance.android.livesdk.message.model.IAssetMessage r0 = r8.LJIILIIL()
                    if (r0 == 0) goto L2a
                    com.bytedance.android.livesdk.message.model.IAssetMessage r0 = r9.LJIILIIL()
                    if (r0 == 0) goto L2a
                    int r0 = r8.LJI(r9)
                    return r0
                L2a:
                    long r1 = r8.LJIIJ()
                    long r5 = r9.LJIIJ()
                    boolean r0 = r8.v
                    r3 = 0
                    if (r0 != 0) goto L3d
                    long r1 = r1 - r5
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 != 0) goto L53
                L3d:
                    boolean r0 = r9 instanceof X.C1638570sdI
                    if (r0 != 0) goto L67
                    java.lang.String r2 = r9.LJIIJJI()
                    java.lang.String r1 = r8.LJIIJJI()
                    java.lang.String r0 = "getAssertUniqueKey(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r0 = r2.compareTo(r1)
                    long r1 = (long) r0
                L53:
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 < 0) goto L69
                    if (r0 != 0) goto L67
                    long r3 = r8.G
                    long r1 = r9.G
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 > 0) goto L67
                    if (r0 < 0) goto L69
                    boolean r0 = r8.K
                    if (r0 == 0) goto L6b
                L67:
                    r0 = -1
                    return r0
                L69:
                    r0 = 1
                    return r0
                L6b:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1638560sdH.compare(java.lang.Object, java.lang.Object):int");
            }
        };
        this.LIZ = new TreeSet<>(comparator);
        this.LIZIZ = new TreeSet<>(comparator);
        this.LIZJ = new TreeSet<>(comparator);
        this.LIZLLL = new TreeSet<>(comparator);
        this.LJ = new ArrayList();
    }

    @Override // X.InterfaceC1640190sfu
    public final NormalGiftMessage pollFirst() {
        if (this.LIZ.size() > 0) {
            return this.LIZ.pollFirst();
        }
        if (this.LIZJ.size() > 0) {
            return this.LIZJ.pollFirst();
        }
        if (this.LIZIZ.size() > 0) {
            return this.LIZIZ.pollFirst();
        }
        if (this.LIZLLL.size() > 0) {
            return this.LIZLLL.pollFirst();
        }
        return null;
    }

    @Override // X.InterfaceC1640190sfu
    public final void putFirst(NormalGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        throw new IllegalStateException("not support this function");
    }

    @Override // X.InterfaceC1640190sfu
    public final void LIZ(AbstractC1640110sfm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LJ).contains(listener)) {
            ((ArrayList) this.LJ).add(listener);
        }
    }

    @Override // X.InterfaceC1640190sfu
    public final boolean LIZIZ(NormalGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.f6520t instanceof IAssetMessage) {
            return this.LIZ.remove(msg);
        }
        if (msg.LJIIL() != null) {
            if (this.LIZIZ.contains(msg)) {
                return this.LIZIZ.remove(msg);
            }
            return false;
        }
        if (msg.v) {
            return this.LIZJ.remove(msg);
        }
        return this.LIZLLL.remove(msg);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    @Override // X.InterfaceC1640190sfu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void put(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r6) throws org.json.JSONException {
        /*
            r5 = this;
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r6 = (com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage) r6
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r6.h = r0
            X.0sdO r0 = r6.f6520t
            boolean r0 = r0 instanceof com.bytedance.android.livesdk.message.model.IAssetMessage
            if (r0 == 0) goto L47
            java.util.TreeSet<com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage> r0 = r5.LIZ
            r0.add(r6)
        L18:
            java.util.TreeSet<com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage> r0 = r5.LIZJ
            int r3 = r0.size()
            java.util.List<X.0sg1> r1 = r5.LJ
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r1 = r1.iterator()
        L31:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r1.next()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            r2.add(r0)
            goto L31
        L47:
            com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage r0 = r6.LJIIL()
            if (r0 == 0) goto L9c
            com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage r0 = r6.LJIIL()
            long r3 = r0.getPrice()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L95
            com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage r0 = r6.LJIIL()
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getFromUser()
            r3 = 0
            if (r0 == 0) goto L93
            java.lang.String r2 = r0.getIdString()
        L6a:
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            if (r0 == 0) goto L87
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.m51()
            if (r0 == 0) goto L87
            java.lang.String r3 = r0.getIdString()
        L87:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r0 != 0) goto L95
            java.util.TreeSet<com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage> r0 = r5.LIZLLL
            r0.add(r6)
            goto L18
        L93:
            r2 = r3
            goto L6a
        L95:
            java.util.TreeSet<com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage> r0 = r5.LIZIZ
            r0.add(r6)
            goto L18
        L9c:
            boolean r0 = r6.v
            if (r0 == 0) goto La7
            java.util.TreeSet<com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage> r0 = r5.LIZJ
            r0.add(r6)
            goto L18
        La7:
            java.util.TreeSet<com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage> r0 = r5.LIZLLL
            r0.add(r6)
            goto L18
        Lae:
            X.C1642800sk7.LJJIIJZLJL(r6, r3, r2)
            java.util.List<X.0sg1> r0 = r5.LJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Lb9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc9
            java.lang.Object r0 = r1.next()
            X.0sg1 r0 = (X.InterfaceC1640260sg1) r0
            r0.LIZIZ()
            goto Lb9
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640160sfr.put(java.lang.Object):void");
    }
}
