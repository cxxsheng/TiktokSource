package X;

import android.content.Context;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.editSticker.infosticker.InfoStickerCallback;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733090SiW extends C733480Sj9 {
    public final int V;
    public final List<C0SFO> W;

    /* renamed from: X, reason: collision with root package name */
    public final InterfaceC734980SlZ f2226X;

    /* renamed from: Y, reason: collision with root package name */
    public String f2227Y;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLI(int i) {
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIILZ(int i) {
    }

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.V;
    }

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        if (this.a.LJJIJLIJ && !this.f2231O.LJIIIIZZ()) {
            LLFF(true);
            LLIIJI(false);
            InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIJI(this, false);
            }
            return true;
        }
        super.LJLJJLL();
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJIIZI() {
        Object next;
        C733290Siq c733290Siq;
        Iterator<T> it = this.W.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int i = ((C0SFO) next).LIZ.LJIILJJIL;
                do {
                    Object next2 = it.next();
                    int i2 = ((C0SFO) next2).LIZ.LJIILJJIL;
                    if (i < i2) {
                        next = next2;
                        i = i2;
                    }
                } while (it.hasNext());
            }
        }
        C0SFO c0sfo = (C0SFO) next;
        if (c0sfo != null && (c733290Siq = c0sfo.LIZ) != null) {
            return c733290Siq.LJIILJJIL;
        }
        return super.LJJIIZI();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJLZIJ() {
        Object next;
        C733290Siq c733290Siq;
        Iterator<T> it = this.W.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int i = ((C0SFO) next).LIZ.LJIILIIL;
                do {
                    Object next2 = it.next();
                    int i2 = ((C0SFO) next2).LIZ.LJIILIIL;
                    if (i > i2) {
                        next = next2;
                        i = i2;
                    }
                } while (it.hasNext());
            }
        }
        C0SFO c0sfo = (C0SFO) next;
        if (c0sfo != null && (c733290Siq = c0sfo.LIZ) != null) {
            return c733290Siq.LJIILIIL;
        }
        return this.B;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIJ(BoundingBoxScene boundingBoxScene) {
        this.f2231O.LJI(false);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJ(this, null);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLLL(float f) {
        boolean zLJLLL = super.LJLLL(f);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIL(this, null);
        }
        return zLJLLL;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJI(int i) {
        Iterator<C0SFO> it = this.W.iterator();
        while (it.hasNext()) {
            C733290Siq c733290Siq = it.next().LIZ;
            if (c733290Siq.LJIILIIL <= i && c733290Siq.LJIILJJIL >= i) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    @Override // X.C733480Sj9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LLIIL(int r7) {
        /*
            r6 = this;
            java.util.List<X.0SFO> r0 = r6.W
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L7:
            boolean r0 = r3.hasNext()
            r1 = 1
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r3.next()
            X.0SFO r0 = (X.C0SFO) r0
            X.0Siq r0 = r0.LIZ
            int r0 = r0.LJIILIIL
            if (r7 < r0) goto L1e
            int r2 = r2 + 1
            goto L7
        L1d:
            r2 = -1
        L1e:
            r5 = 0
            if (r2 <= r1) goto L64
            java.util.List<X.0SFO> r1 = r6.W
            int r0 = r2 + (-1)
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            X.0SFO r4 = (X.C0SFO) r4
        L2b:
            java.util.List<X.0SFO> r0 = r6.W
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            X.0SFO r3 = (X.C0SFO) r3
        L33:
            if (r4 == 0) goto L62
            r0 = 1
        L36:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L5e
            X.0Siq r0 = r4.LIZ
            int r0 = r0.LJIILJJIL
            int r0 = r0 - r7
            int r1 = java.lang.Math.abs(r0)
        L44:
            if (r3 == 0) goto L4f
            X.0Siq r0 = r3.LIZ
            int r0 = r0.LJIILIIL
            int r0 = r0 - r7
            int r2 = java.lang.Math.abs(r0)
        L4f:
            if (r1 >= r2) goto L69
            if (r4 == 0) goto L5d
            X.0Siq r0 = r4.LIZ
            if (r0 == 0) goto L5d
            int r0 = r0.LJIILJJIL
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L5d:
            return r5
        L5e:
            r1 = 2147483647(0x7fffffff, float:NaN)
            goto L44
        L62:
            r0 = 0
            goto L36
        L64:
            r4 = r5
            if (r2 >= 0) goto L2b
            r3 = r5
            goto L33
        L69:
            if (r3 == 0) goto L75
            X.0Siq r0 = r3.LIZ
            if (r0 == 0) goto L75
            int r0 = r0.LJIILIIL
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733090SiW.LLIIL(int):java.lang.Integer");
    }

    @Override // X.C733480Sj9
    public final C0SZB LLIILII(int i) {
        Object next;
        Iterator<T> it = this.W.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C733290Siq c733290Siq = ((C0SFO) next).LIZ;
                if (c733290Siq.LJIILIIL <= i && c733290Siq.LJIILJJIL >= i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0SFO c0sfo = (C0SFO) next;
        if (c0sfo == null) {
            return null;
        }
        if (c0sfo.LIZIZ.getItemInfo() == null) {
            InfoStickerBizModel infoStickerBizModel = c0sfo.LIZIZ;
            infoStickerBizModel.setItemInfo(new C0SZB(infoStickerBizModel.getIndex(), c0sfo.LIZIZ.getStickerUuid()));
        }
        C0SZB itemInfo = c0sfo.LIZIZ.getItemInfo();
        Intrinsics.checkNotNull(itemInfo);
        return itemInfo;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIJJI(float f, float f2) {
        if (this.f2231O.LJIIIIZZ() && this.f2231O.LJIILIIL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIILL(float f, float f2) {
        if (this.f2231O.LJIIIIZZ() && this.f2231O.LJIILL(f, f2)) {
            return true;
        }
        return false;
    }

    public final void LLIILZL(int i, String clipId) {
        Object next;
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Iterator<T> it = this.W.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C0SFO) next).LIZIZ.getStickerUuid(), clipId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0SFO c0sfo = (C0SFO) next;
        if (c0sfo != null) {
            C0SFO c0sfoLIZ = C0SFO.LIZ(c0sfo, C733290Siq.LIZ(c0sfo.LIZ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, i, 0, i, 0, 0, false, false, false, false, false, false, null, false, false, false, -81921, 2047));
            this.W.remove(c0sfo);
            this.W.add(c0sfoLIZ);
        }
    }

    public final void LLIIZ(int i, String clipId) {
        Object next;
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Iterator<T> it = this.W.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C0SFO) next).LIZIZ.getStickerUuid(), clipId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0SFO c0sfo = (C0SFO) next;
        if (c0sfo != null) {
            C0SFO c0sfoLIZ = C0SFO.LIZ(c0sfo, C733290Siq.LIZ(c0sfo.LIZ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, i, 0, i, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -40961, 2047));
            this.W.remove(c0sfo);
            this.W.add(c0sfoLIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C733090SiW(Context context, int i, final List models, final InterfaceC734980SlZ editor, InfoStickerCallback infoStickerCallback, boolean z) {
        super(context, i, (C0SFO) models.get(0), new InterfaceC734980SlZ(models, editor) { // from class: X.0SlY
            public final List<C0SFO> a;
            public final InterfaceC734980SlZ b;

            @Override // X.InterfaceC734980SlZ
            public final Function4<BaseSticker, Integer, String, String, Unit> LIZ() {
                return this.b.LIZ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<String, Float, Float, String, Unit> LIZIZ() {
                return this.b.LIZIZ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<BaseSticker, Integer, String, String, Unit> LIZJ() {
                return this.b.LIZJ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LIZLLL() {
                return this.b.LIZLLL();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function3<Integer, String, String, Unit> LJFF() {
                return this.b.LJFF();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<BaseSticker, Integer, String, String, RectF> LJI() {
                return this.b.LJI();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<BaseSticker, Integer, String, String, Unit> LJII() {
                return this.b.LJII();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<Integer, String, Integer, String, Unit> LJIIIIZZ() {
                return this.b.LJIIIIZZ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function5<BaseSticker, Integer, String, Float, String, Unit> LJIIIZ() {
                return this.b.LJIIIZ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function1<String, Unit> LJIILIIL() {
                return this.b.LJIILIIL();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function5<BaseSticker, Integer, String, Float, String, Unit> LJIILJJIL() {
                return this.b.LJIILJJIL();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function1<String, Unit> LJIILL() {
                return this.b.LJIILL();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function6<BaseSticker, Integer, String, Float, Float, String, Unit> LJIILLIIL() {
                return this.b.LJIILLIIL();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<C733480Sj9, Float, Float, String, Unit> LJIIZILJ() {
                return this.b.LJIIZILJ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LJIJ() {
                return this.b.LJIJ();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function4<Integer, String, Float, String, Unit> getAlpha() {
                return this.b.getAlpha();
            }

            @Override // X.InterfaceC734980SlZ
            public final Function1<String, Integer> getDuration() {
                return this.b.getDuration();
            }

            {
                Intrinsics.checkNotNullParameter(models, "models");
                Intrinsics.checkNotNullParameter(editor, "editor");
                this.a = models;
                this.b = editor;
            }
        }, infoStickerCallback, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.V = i;
        this.W = models;
        this.f2226X = editor;
    }
}
