package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene;

/* loaded from: classes2.dex */
public class ACListenerS21S2100000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJJIZ(aCListenerS21S2100000_9.s0, "confirm");
        AIGCMobUtils.LJJJ(aCListenerS21S2100000_9.s0, "delete");
        ((AIProfilePortraitArchivesScene) aCListenerS21S2100000_9.l2).getUiActions().LJI.invoke(aCListenerS21S2100000_9.s1);
    }

    public static final void onClick$1(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS21S2100000_9.s0, "delete");
        ((AIProfilePortraitArchivesScene) aCListenerS21S2100000_9.l2).getUiActions().LJI.invoke(aCListenerS21S2100000_9.s1);
    }

    public static final void onClick$2(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS21S2100000_9.s0, "delete");
        ((AIProfilePortraitArchivesScene) aCListenerS21S2100000_9.l2).getUiActions().LJI.invoke(aCListenerS21S2100000_9.s1);
    }

    public static final void onClick$3(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJJIZ(aCListenerS21S2100000_9.s0, "confirm");
        AIGCMobUtils.LJJJ(aCListenerS21S2100000_9.s0, "delete");
        ((LoraMultiPortraitManagerUIScene) aCListenerS21S2100000_9.l2).getUiActions().LIZ.invoke(aCListenerS21S2100000_9.s1);
    }

    public static final void onClick$4(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS21S2100000_9.s0, "delete");
        ((LoraMultiPortraitManagerUIScene) aCListenerS21S2100000_9.l2).getUiActions().LIZ.invoke(aCListenerS21S2100000_9.s1);
    }

    public static final void onClick$5(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS21S2100000_9.s0, "delete");
        ((LoraMultiPortraitManagerUIScene) aCListenerS21S2100000_9.l2).getUiActions().LIZ.invoke(aCListenerS21S2100000_9.s1);
    }

    public static final void onClick$6(ACListenerS21S2100000_9 aCListenerS21S2100000_9, DialogInterface dialogInterface, int i) {
        ((LoraMultiPortraitManagerUIScene) aCListenerS21S2100000_9.l2).getUiActions().LIZ.invoke(aCListenerS21S2100000_9.s0);
        AIGCMobUtils.LJJJ(aCListenerS21S2100000_9.s1, "delete");
        AIGCMobUtils.LJJLIIIJJIZ(aCListenerS21S2100000_9.s1, "confirm");
    }

    public ACListenerS21S2100000_9(String str, AIProfilePortraitArchivesScene aIProfilePortraitArchivesScene, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l2 = aIProfilePortraitArchivesScene;
        this.s1 = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS21S2100000_9(com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene r2, java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 3: goto L10;
                case 4: goto L10;
                case 5: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l2 = r2
            r0.s0 = r3
            r0.s1 = r4
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.s0 = r3
            r0.l2 = r2
            r0.s1 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS21S2100000_9.<init>(com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene, java.lang.String, java.lang.String, int):void");
    }
}
