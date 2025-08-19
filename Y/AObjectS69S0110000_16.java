package Y;

import X.C08VT;
import X.C0R8K;
import X.C699860RQn;
import X.C700320RSh;
import X.C700330RSi;
import X.InterfaceC692890Qzs;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;

/* loaded from: classes9.dex */
public class AObjectS69S0110000_16 implements C08VT {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS69S0110000_16 aObjectS69S0110000_16, Object obj) {
        ((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).G50(Boolean.valueOf(!((Boolean) obj).booleanValue()), null, null, aObjectS69S0110000_16.z1);
    }

    public static final void onChanged$2(AObjectS69S0110000_16 aObjectS69S0110000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                boolean z = aObjectS69S0110000_16.z1;
                AllInOneRecordControlProgressComponent allInOneRecordControlProgressComponent = (AllInOneRecordControlProgressComponent) aObjectS69S0110000_16.l0;
                bool.booleanValue();
                if (!z && allInOneRecordControlProgressComponent.a.LIZLLL(InterfaceC692890Qzs.class)) {
                    allInOneRecordControlProgressComponent.whenReadyOrThrowInternal(allInOneRecordControlProgressComponent.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(allInOneRecordControlProgressComponent, 1308));
                }
            }
        }
    }

    public static final void onChanged$4(AObjectS69S0110000_16 aObjectS69S0110000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                boolean z = aObjectS69S0110000_16.z1;
                StoryBaseRecordControlProgressComponent storyBaseRecordControlProgressComponent = (StoryBaseRecordControlProgressComponent) aObjectS69S0110000_16.l0;
                bool.booleanValue();
                if (!z && storyBaseRecordControlProgressComponent.a.LIZLLL(InterfaceC692890Qzs.class)) {
                    storyBaseRecordControlProgressComponent.whenReadyOrThrowInternal(storyBaseRecordControlProgressComponent.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(storyBaseRecordControlProgressComponent, 1334));
                }
            }
        }
    }

    public static final void onChanged$1(AObjectS69S0110000_16 aObjectS69S0110000_16, Object obj) {
        boolean z;
        C0R8K c0r8k = (C0R8K) obj;
        if ((c0r8k instanceof C700330RSi) && C699860RQn.LJIILIIL(((C700330RSi) c0r8k).LIZ, "cancel_music")) {
            ((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LJIIIIZZ.LJI(Boolean.TRUE);
        }
        if (((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).N0()) {
            if ((c0r8k instanceof C700320RSh) && !((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZ.getValue().getFirst().booleanValue()) {
                ((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZ.LJFF(TuplesKt.to(Boolean.TRUE, Boolean.valueOf(aObjectS69S0110000_16.z1)));
            } else {
                Effect effectLIZ = c0r8k.LIZ();
                if (effectLIZ != null && effectLIZ.isBusiness()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).F0(z2)) {
                    ((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZ.LJFF(TuplesKt.to(Boolean.valueOf(z2), Boolean.valueOf(aObjectS69S0110000_16.z1)));
                }
            }
            ((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZJ.LJFF(Boolean.valueOf(((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZ.getValue().getFirst().booleanValue()));
            ((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZIZ.LJFF(Boolean.valueOf(((StoryBaseRecordChooseMusicComponent) aObjectS69S0110000_16.l0).e.LIZ.getValue().getFirst().booleanValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObjectS69S0110000_16 r3, java.lang.Object r4) {
        /*
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r1 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r1 = (com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent) r1
            java.lang.Class<X.0QxA> r0 = X.InterfaceC691210QxA.class
            X.0Ety r0 = r1.findReadyComponent(r1, r0)
            X.0QxA r0 = (X.InterfaceC691210QxA) r0
            r2 = 0
            if (r0 == 0) goto Lc7
            boolean r0 = r0.sF()
            r1 = 1
            if (r0 != r1) goto Lc7
        L18:
            boolean r0 = r3.z1
            if (r0 != 0) goto L84
            if (r1 != 0) goto L84
            java.lang.Object r0 = r4.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene r0 = r0.u0()
            boolean r0 = r1.isShowing(r0)
            if (r0 != 0) goto L56
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L49
            r2 = 2130772297(0x7f010149, float:1.7147708E38)
        L49:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene r0 = r0.u0()
            r1.show(r0, r2)
        L56:
            return
        L57:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene r0 = r0.u0()
            boolean r0 = r1.isShowing(r0)
            if (r0 == 0) goto L56
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            r2 = 2130773135(0x7f01048f, float:1.7149408E38)
        L76:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene r0 = r0.u0()
            r1.hide(r0, r2)
            return
        L84:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent) r0
            com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene r3 = r0.u0()
            java.lang.Object r0 = r4.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r1 == 0) goto Lb4
            if (r0 == 0) goto Lac
            android.widget.FrameLayout r0 = r3.v
            if (r0 == 0) goto L56
            X.C682680QjP.LIZ(r0)
            return
        Lac:
            android.widget.FrameLayout r0 = r3.v
            if (r0 == 0) goto L56
            r0.setVisibility(r2)
            return
        Lb4:
            if (r0 == 0) goto Lbe
            android.widget.FrameLayout r0 = r3.v
            if (r0 == 0) goto L56
            X.C682680QjP.LIZIZ(r0)
            return
        Lbe:
            android.widget.FrameLayout r1 = r3.v
            if (r1 == 0) goto L56
            r0 = 4
            r1.setVisibility(r0)
            return
        Lc7:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS69S0110000_16.onChanged$3(Y.AObjectS69S0110000_16, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$5(Y.AObjectS69S0110000_16 r3, java.lang.Object r4) {
        /*
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r1 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r1 = (com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent) r1
            java.lang.Class<X.0QxA> r0 = X.InterfaceC691210QxA.class
            X.0Ety r0 = r1.findReadyComponent(r1, r0)
            X.0QxA r0 = (X.InterfaceC691210QxA) r0
            r2 = 0
            if (r0 == 0) goto Lc7
            boolean r0 = r0.sF()
            r1 = 1
            if (r0 != r1) goto Lc7
        L18:
            boolean r0 = r3.z1
            if (r0 != 0) goto L84
            if (r1 != 0) goto L84
            java.lang.Object r0 = r4.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene r0 = r0.D0()
            boolean r0 = r1.isShowing(r0)
            if (r0 != 0) goto L56
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L49
            r2 = 2130772297(0x7f010149, float:1.7147708E38)
        L49:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene r0 = r0.D0()
            r1.show(r0, r2)
        L56:
            return
        L57:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene r0 = r0.D0()
            boolean r0 = r1.isShowing(r0)
            if (r0 == 0) goto L56
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            r2 = 2130773135(0x7f01048f, float:1.7149408E38)
        L76:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent) r0
            X.1Dts r1 = r0.b
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene r0 = r0.D0()
            r1.hide(r0, r2)
            return
        L84:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r0 = (com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent) r0
            com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene r3 = r0.D0()
            java.lang.Object r0 = r4.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r1 == 0) goto Lb4
            if (r0 == 0) goto Lac
            android.widget.FrameLayout r0 = r3.D
            if (r0 == 0) goto L56
            X.C682680QjP.LIZ(r0)
            return
        Lac:
            android.widget.FrameLayout r0 = r3.D
            if (r0 == 0) goto L56
            r0.setVisibility(r2)
            return
        Lb4:
            if (r0 == 0) goto Lbe
            android.widget.FrameLayout r0 = r3.D
            if (r0 == 0) goto L56
            X.C682680QjP.LIZIZ(r0)
            return
        Lbe:
            android.widget.FrameLayout r1 = r3.D
            if (r1 == 0) goto L56
            r0 = 4
            r1.setVisibility(r0)
            return
        Lc7:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS69S0110000_16.onChanged$5(Y.AObjectS69S0110000_16, java.lang.Object):void");
    }

    public AObjectS69S0110000_16(StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent, boolean z, int i) {
        this.$t = i;
        this.l0 = storyBaseRecordChooseMusicComponent;
        this.z1 = z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS69S0110000_16(com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent r2, boolean r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 4 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.z1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.z1 = r3
            r0.l0 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS69S0110000_16.<init>(com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressComponent, boolean, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS69S0110000_16(com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent r2, boolean r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 2 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.z1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.z1 = r3
            r0.l0 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS69S0110000_16.<init>(com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent, boolean, int):void");
    }
}
