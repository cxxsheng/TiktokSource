package X;

import Y.AConsumerS104S0100000_17;
import Y.AOSubscribeS53S1200000_17;
import android.content.Context;
import android.graphics.PointF;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739560Ssx implements InterfaceC1921570zzk {
    public final Context LIZ;
    public final InteractStickerStruct LIZIZ;
    public final InterfaceC732900SiD LIZJ;
    public final IPreviewApiDelegate LIZLLL;
    public final InterfaceC739580Ssz LJ;
    public InterfaceC739630St4 LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public String LJIILIIL;
    public C0SZZ LJIILJJIL;
    public final float LJIILL;
    public PointF LJIILLIIL;

    @Override // X.InterfaceC1921570zzk
    public final void LIZIZ() {
    }

    public final PointF LJI() {
        InterfaceC739580Ssz interfaceC739580Ssz;
        PointF pointF = this.LJIILLIIL;
        if (pointF == null || (interfaceC739580Ssz = this.LJ) == null) {
            return null;
        }
        return interfaceC739580Ssz.ec(pointF);
    }

    public final void LJFF() {
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        InterfaceC739630St4 interfaceC739630St4 = this.LJFF;
        if (interfaceC739630St4 != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS53S1200000_17(interfaceC727550SZaLIZ.LIZ(), this.LIZ, this, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(this, interfaceC727550SZaLIZ, 463), 45));
        }
    }

    public final void LJII() {
        InteractStickerStruct interactStickerStruct = this.LIZIZ;
        if (interactStickerStruct != null) {
            NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
            float f = 2;
            normalTrackTimeStamp.setX(this.LJI - (this.LJIIIIZZ / f));
            normalTrackTimeStamp.setY(this.LJII + (this.LJIIIZ / f));
            normalTrackTimeStamp.setWidth(this.LJIIIIZZ * this.LJIIJJI);
            normalTrackTimeStamp.setHeight(this.LJIIIZ * this.LJIIJJI);
            normalTrackTimeStamp.setScale(Float.valueOf(this.LJIIJJI));
            normalTrackTimeStamp.setGlobalWidth(this.LIZLLL.Dd().getFirst().intValue());
            normalTrackTimeStamp.setGlobalHeight(this.LIZLLL.Dd().getSecond().intValue());
            normalTrackTimeStamp.setGlobalX(normalTrackTimeStamp.getX());
            normalTrackTimeStamp.setGlobalY(normalTrackTimeStamp.getY());
            normalTrackTimeStamp.setGlobalW(normalTrackTimeStamp.getWidth());
            normalTrackTimeStamp.setGlobalH(normalTrackTimeStamp.getHeight());
            C739590St0.LIZLLL(interactStickerStruct, CollectionsKt__CollectionsKt.arrayListOf(normalTrackTimeStamp));
        }
    }

    public final void LJIIIIZZ() {
        InterfaceC739630St4 interfaceC739630St4;
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        float f;
        InterfaceC739630St4 interfaceC739630St42 = this.LJFF;
        if (interfaceC739630St42 != null && interfaceC739630St42.LIZ() != null && (interfaceC739630St4 = this.LJFF) != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
            PointF pointFLJI = LJI();
            float f2 = 0.0f;
            if (pointFLJI != null) {
                f = pointFLJI.x;
            } else {
                f = 0.0f;
            }
            Intrinsics.checkNotNull(this.LJIILJJIL);
            this.LJI = f + (((r0.LIZIZ / 2) * this.LJIIJJI) / pairLIZIZ.getFirst().floatValue());
            PointF pointFLJI2 = LJI();
            if (pointFLJI2 != null) {
                f2 = pointFLJI2.y;
            }
            float f3 = this.LJIILL;
            Intrinsics.checkNotNull(this.LJIILJJIL);
            this.LJII = f2 - (((f3 + (r0.LIZJ / 2)) * this.LJIIJJI) / pairLIZIZ.getSecond().floatValue());
            if (!TextUtils.isEmpty(this.LJIILIIL)) {
                InterfaceC732900SiD interfaceC732900SiD = this.LIZJ;
                String str = this.LJIILIIL;
                Intrinsics.checkNotNull(str);
                interfaceC732900SiD.LJJIJLIJ(str, "", Float.valueOf(this.LJI), Float.valueOf(this.LJII));
                LJII();
            }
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
            InterfaceC732900SiD interfaceC732900SiD = this.LIZJ;
            Intrinsics.checkNotNull(str);
            interfaceC732900SiD.LLI(str, this.LJIIL, "");
            LJII();
        }
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZ(Pair<Pair<Float, Float>, Pair<Float, Float>> x) {
        InterfaceC739630St4 interfaceC739630St4;
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        float f;
        Intrinsics.checkNotNullParameter(x, "x");
        if (this.LJIILJJIL != null && (interfaceC739630St4 = this.LJFF) != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
            PointF pointFLJI = LJI();
            float f2 = 0.0f;
            if (pointFLJI != null) {
                f = pointFLJI.x;
            } else {
                f = 0.0f;
            }
            Intrinsics.checkNotNull(this.LJIILJJIL);
            this.LJI = f + (((r0.LIZIZ / 2) * this.LJIIJJI) / pairLIZIZ.getFirst().floatValue());
            if (pointFLJI != null) {
                f2 = pointFLJI.y;
            }
            float f3 = this.LJIILL;
            Intrinsics.checkNotNull(this.LJIILJJIL);
            this.LJII = f2 - (((f3 + (r0.LIZJ / 2)) * this.LJIIJJI) / pairLIZIZ.getSecond().floatValue());
            if (!TextUtils.isEmpty(this.LJIILIIL)) {
                InterfaceC732900SiD interfaceC732900SiD = this.LIZJ;
                String str = this.LJIILIIL;
                Intrinsics.checkNotNull(str);
                interfaceC732900SiD.LJJIJLIJ(str, "", Float.valueOf(this.LJI), Float.valueOf(this.LJII));
                LJII();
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
                InterfaceC732900SiD interfaceC732900SiD = this.LIZJ;
                String str = this.LJIILIIL;
                Intrinsics.checkNotNull(str);
                interfaceC732900SiD.LJJIJLIJ(str, "", Float.valueOf(this.LJI), Float.valueOf(this.LJII));
                LJII();
            }
        }
    }

    public C739560Ssx(Context context, InteractStickerStruct interactStickerStruct, InterfaceC732900SiD editor, IPreviewApiDelegate previewApi, InterfaceC739580Ssz interfaceC739580Ssz) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        this.LIZ = context;
        this.LIZIZ = interactStickerStruct;
        this.LIZJ = editor;
        this.LIZLLL = previewApi;
        this.LJ = interfaceC739580Ssz;
        this.LJI = -1.0f;
        this.LJII = -1.0f;
        this.LJIIJ = -1.0f;
        this.LJIIJJI = 1.0f;
        this.LJIIL = 1.0f;
        this.LJIILL = UIUtils.dip2Px(context, 12.0f);
    }
}
