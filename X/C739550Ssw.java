package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739550Ssw implements InterfaceC1921570zzk {
    public final Context LIZ;
    public final Function0<Float> LIZIZ;
    public final InteractStickerStruct LIZJ;
    public final InterfaceC732900SiD LIZLLL;
    public final IPreviewApiDelegate LJ;
    public InterfaceC739630St4 LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public String LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public int LJIILLIIL;
    public C0SZZ LJIIZILJ;

    @Override // X.InterfaceC1921570zzk
    public final void LIZIZ() {
    }

    public final void LJFF() {
        float fIntValue;
        Pair<Integer, Integer> pairDd;
        Pair<Integer, Integer> pairDd2;
        InteractStickerStruct interactStickerStruct = this.LIZJ;
        if (interactStickerStruct != null) {
            NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
            float f = 2;
            normalTrackTimeStamp.setX(this.LJI - (this.LJIIIIZZ / f));
            normalTrackTimeStamp.setY(this.LJII + (this.LJIIIZ / f));
            normalTrackTimeStamp.setWidth(this.LJIIIIZZ * this.LJIIJJI);
            normalTrackTimeStamp.setHeight(this.LJIIIZ * this.LJIIJJI);
            normalTrackTimeStamp.setScale(Float.valueOf(this.LJIIJJI));
            IPreviewApiDelegate iPreviewApiDelegate = this.LJ;
            float fIntValue2 = 0.0f;
            if (iPreviewApiDelegate != null && (pairDd2 = iPreviewApiDelegate.Dd()) != null) {
                fIntValue = pairDd2.getFirst().intValue();
            } else {
                fIntValue = 0.0f;
            }
            normalTrackTimeStamp.setGlobalWidth(fIntValue);
            IPreviewApiDelegate iPreviewApiDelegate2 = this.LJ;
            if (iPreviewApiDelegate2 != null && (pairDd = iPreviewApiDelegate2.Dd()) != null) {
                fIntValue2 = pairDd.getSecond().intValue();
            }
            normalTrackTimeStamp.setGlobalHeight(fIntValue2);
            normalTrackTimeStamp.setGlobalX(normalTrackTimeStamp.getX());
            normalTrackTimeStamp.setGlobalY(normalTrackTimeStamp.getY());
            normalTrackTimeStamp.setGlobalW(normalTrackTimeStamp.getWidth());
            normalTrackTimeStamp.setGlobalH(normalTrackTimeStamp.getHeight());
            C739590St0.LIZLLL(interactStickerStruct, CollectionsKt__CollectionsKt.arrayListOf(normalTrackTimeStamp));
        }
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZJ(InterfaceC739630St4 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.LJFF = group;
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZLLL(float f) {
        if (this.LJIIJ < 0.0f) {
            this.LJIIJ = f;
        }
        float f2 = f / this.LJIIJ;
        this.LJIIL = f2;
        this.LJIIJJI *= f2;
        this.LJIIJ = f;
        String str = this.LJIILIIL;
        if (str != null) {
            InterfaceC732900SiD interfaceC732900SiD = this.LIZLLL;
            Intrinsics.checkNotNull(str);
            interfaceC732900SiD.LLI(str, this.LJIIL, "");
            LJFF();
        }
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZ(Pair<Pair<Float, Float>, Pair<Float, Float>> x) {
        InterfaceC739630St4 interfaceC739630St4;
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(x, "x");
        if (this.LJIIZILJ != null && (interfaceC739630St4 = this.LJFF) != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
            float fFloatValue2 = x.getFirst().getFirst().floatValue();
            float fFloatValue3 = x.getSecond().getSecond().floatValue();
            float fDip2Px = UIUtils.dip2Px(this.LIZ, 8.0f);
            Float fInvoke = this.LIZIZ.invoke();
            if (fInvoke != null) {
                fFloatValue = fInvoke.floatValue();
            } else {
                fFloatValue = this.LJIIJJI;
            }
            Intrinsics.checkNotNull(this.LJIIZILJ);
            this.LJI = (fFloatValue2 + (((r0.LIZIZ / 2) + fDip2Px) * this.LJIIJJI)) / pairLIZIZ.getFirst().floatValue();
            float f = fFloatValue3 - (((this.LJIILL / 2) + this.LJIILJJIL) * fFloatValue);
            float fDip2Px2 = UIUtils.dip2Px(this.LIZ, 12.0f);
            Intrinsics.checkNotNull(this.LJIIZILJ);
            this.LJII = (f - ((fDip2Px2 + (r0.LIZJ / 2)) * this.LJIIJJI)) / pairLIZIZ.getSecond().floatValue();
            if (!TextUtils.isEmpty(this.LJIILIIL)) {
                InterfaceC732900SiD interfaceC732900SiD = this.LIZLLL;
                String str = this.LJIILIIL;
                Intrinsics.checkNotNull(str);
                interfaceC732900SiD.LJJIJLIJ(str, "", Float.valueOf(this.LJI), Float.valueOf(this.LJII));
                LJFF();
            }
        }
    }

    @Override // X.InterfaceC1921570zzk
    public final void LJ(float f, float f2) {
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        InterfaceC739630St4 interfaceC739630St4 = this.LJFF;
        if (interfaceC739630St4 != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
            this.LJI += f / pairLIZIZ.getFirst().floatValue();
            this.LJII += f2 / pairLIZIZ.getSecond().floatValue();
            if (!TextUtils.isEmpty(this.LJIILIIL)) {
                InterfaceC732900SiD interfaceC732900SiD = this.LIZLLL;
                String str = this.LJIILIIL;
                Intrinsics.checkNotNull(str);
                interfaceC732900SiD.LJJIJLIJ(str, "", Float.valueOf(this.LJI), Float.valueOf(this.LJII));
                LJFF();
            }
        }
    }

    public C739550Ssw(Context context, Function0<Float> scale, InteractStickerStruct interactStickerStruct, InterfaceC732900SiD editor, IPreviewApiDelegate previewApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        this.LIZ = context;
        this.LIZIZ = scale;
        this.LIZJ = interactStickerStruct;
        this.LIZLLL = editor;
        this.LJ = previewApi;
        this.LJI = -1.0f;
        this.LJII = -1.0f;
        this.LJIIJ = -1.0f;
        this.LJIIJJI = 1.0f;
        this.LJIIL = 1.0f;
        this.LJIILLIIL = -1;
    }
}
