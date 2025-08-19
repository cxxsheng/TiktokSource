package Y;

import X.C0SVY;
import X.C715310Ruw;
import X.C718760S1f;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEException;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ARunnableS2S1210000_17 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(ARunnableS2S1210000_17 aRunnableS2S1210000_17) {
        C718760S1f c718760S1f = (C718760S1f) aRunnableS2S1210000_17.l1;
        boolean z = aRunnableS2S1210000_17.z3;
        String str = aRunnableS2S1210000_17.s0;
        C0SVY c0svy = (C0SVY) aRunnableS2S1210000_17.l2;
        c718760S1f.getClass();
        if (z) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                C715310Ruw.LIZLLL("infosep#getInfoStickerPosition", c718760S1f.LJ, new AObjectS60S1100000_17(objectRef, str, 4));
                T t2 = objectRef.element;
                return;
            } catch (VEException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf37", "lam2stidraite4", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                CukaieManifest.LJFF().e("getInfoStickerBoundingBox error in infoStickerHint, index is " + c0svy.c.getId() + " veState is " + c718760S1f.LJ.getState().getValue());
                return;
            }
        }
        if (c0svy != null) {
            c0svy.f2194m.width();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.ARunnableS2S1210000_17 r14) {
        /*
            java.lang.Object r3 = r14.l1
            X.0SE6 r3 = (X.C0SE6) r3
            boolean r13 = r14.z3
            java.lang.String r9 = r14.s0
            java.lang.Object r4 = r14.l2
            X.0SVZ r4 = (X.C0SVZ) r4
            r3.getClass()
            r8 = 1
            if (r13 == 0) goto L47
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r6 = 0
            java.lang.String r5 = "infosep#getInfoStickerPosition"
            X.0S1H r2 = r3.LJ     // Catch: com.ss.android.vesdk.VEException -> L44
            Y.AObjectS60S1100000_17 r1 = new Y.AObjectS60S1100000_17     // Catch: com.ss.android.vesdk.VEException -> L44
            r0 = 7
            r1.<init>(r7, r9, r0)     // Catch: com.ss.android.vesdk.VEException -> L44
            X.C0SEB.LIZ(r5, r2, r1)     // Catch: com.ss.android.vesdk.VEException -> L44
            com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView r5 = r3.LIZLLL     // Catch: com.ss.android.vesdk.VEException -> L44
            int r0 = r5.a     // Catch: com.ss.android.vesdk.VEException -> L44
            float r9 = (float) r0     // Catch: com.ss.android.vesdk.VEException -> L44
            T r2 = r7.element     // Catch: com.ss.android.vesdk.VEException -> L44
            r0 = r2
            float[] r0 = (float[]) r0     // Catch: com.ss.android.vesdk.VEException -> L44
            r1 = r0[r6]     // Catch: com.ss.android.vesdk.VEException -> L44
            int r0 = r5.c     // Catch: com.ss.android.vesdk.VEException -> L44
            float r0 = (float) r0     // Catch: com.ss.android.vesdk.VEException -> L44
            float r1 = r1 * r0
            float r9 = r9 + r1
            int r0 = r5.b     // Catch: com.ss.android.vesdk.VEException -> L58
            float r11 = (float) r0     // Catch: com.ss.android.vesdk.VEException -> L58
            float[] r2 = (float[]) r2     // Catch: com.ss.android.vesdk.VEException -> L58
            r0 = 3
            r1 = r2[r0]     // Catch: com.ss.android.vesdk.VEException -> L58
            int r0 = r5.d     // Catch: com.ss.android.vesdk.VEException -> L58
            float r0 = (float) r0     // Catch: com.ss.android.vesdk.VEException -> L58
            float r1 = r1 * r0
            float r11 = r11 + r1
            goto L94
        L44:
            r6 = move-exception
            r9 = 0
            goto L59
        L47:
            android.graphics.RectF r0 = r4.f2195m
            float r9 = r0.left
            float r1 = r0.width()
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            float r9 = r9 + r1
            android.graphics.RectF r0 = r4.f2195m
            float r11 = r0.top
            goto L94
        L58:
            r6 = move-exception
        L59:
            java.lang.String r5 = "c.s.a.u.aw.te.edi.st.inf3.inf37"
            java.lang.String r2 = "lambda$getStickerDrawItem$13"
            java.lang.String r1 = "com/ss/android/vesdk/VEException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInfoStickerBoundingBox error in infoStickerHint, index is "
            r1.append(r0)
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = r4.c
            int r0 = r0.getId()
            r1.append(r0)
            java.lang.String r0 = " veState is "
            r1.append(r0)
            X.0S1H r0 = r3.LJ
            com.ss.android.vesdk.VEEditor$VEState r0 = r0.getState()
            int r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 6
            java.lang.String r0 = "InfoStickerEditPresenter"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            r8 = 0
            r11 = 0
        L94:
            r4.getClass()
            if (r8 == 0) goto Lb7
            r10 = 2131855385(0x7f118819, float:1.9344472E38)
            r12 = 0
            X.0SEA r1 = r3.LJII
            androidx.lifecycle.MutableLiveData<X.0SFX> r0 = r1.b
            if (r0 != 0) goto Laa
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.b = r0
        Laa:
            androidx.lifecycle.MutableLiveData<X.0SFX> r0 = r1.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0SFX r8 = new X.0SFX
            r8.<init>(r9, r10, r11, r12, r13)
            r0.postValue(r8)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS2S1210000_17.run$1(Y.ARunnableS2S1210000_17):void");
    }

    public ARunnableS2S1210000_17(Object obj, boolean z, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.z3 = z;
        this.s0 = str;
        this.l2 = obj2;
    }
}
