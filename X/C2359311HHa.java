package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.notes.MomentNotesCompatible;
import com.ss.android.ugc.aweme.closefriends.notes.bubble.StrategyID;
import com.ss.android.ugc.aweme.closefriends.notes.view.MomentBubbleView;
import com.ss.android.ugc.aweme.closefriends.notes.view.MomentNotesBubbleView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359311HHa implements InterfaceC1853080yDH {
    public ViewStub LIZ;
    public final List<InterfaceC2359351HHe> LIZIZ;
    public C1HHZ LIZJ;
    public MomentNotesCompatible LIZLLL;
    public boolean LJ;

    public final void LIZIZ() {
        MomentBubbleView momentBubbleView;
        MomentNotesBubbleView momentNotesBubbleView;
        String str;
        C1HHX c1hhxLIZIZ;
        String str2;
        C1HHX c1hhx;
        View viewInflate;
        if (!this.LJ) {
            return;
        }
        this.LJ = false;
        ViewStub viewStub = this.LIZ;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d1028);
        }
        ViewStub viewStub2 = this.LIZ;
        MomentNotesBubbleView momentNotesBubbleView2 = null;
        if (viewStub2 != null && (viewInflate = viewStub2.inflate()) != null) {
            momentBubbleView = (MomentBubbleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rh__res_0x7f0a73e5);
            momentNotesBubbleView = (MomentNotesBubbleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rid);
        } else {
            momentBubbleView = null;
            momentNotesBubbleView = null;
        }
        this.LIZ = null;
        C1HHZ c1hhz = this.LIZJ;
        if (c1hhz != null) {
            if ((momentBubbleView instanceof MomentBubbleView) && momentBubbleView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(momentBubbleView, new ACListenerS42S0100000_4(c1hhz, 170));
                if (momentBubbleView.getVisibility() == 0) {
                    C1406900mbd c1406900mbd = c1hhz.LIZLLL;
                    if (c1406900mbd != null && (str2 = c1406900mbd.LIZ) != null) {
                        C1HHX c1hhxLIZIZ2 = C1HHW.LIZIZ(str2);
                        if (c1hhxLIZIZ2 != null) {
                            c1hhx = C1HHX.LIZ(c1hhxLIZIZ2, false, System.currentTimeMillis(), 0L, 0L, 25);
                        } else {
                            c1hhx = new C1HHX(StrategyID.COLOR_RING, false, System.currentTimeMillis(), 0L, 0L, 24);
                        }
                        C1HHW.LIZLLL(str2, c1hhx);
                    }
                    momentBubbleView.setVisibility(8);
                    c1hhz.LIZJ = false;
                } else {
                    C1406900mbd c1406900mbd2 = c1hhz.LIZLLL;
                    if (c1406900mbd2 != null && (str = c1406900mbd2.LIZ) != null && (c1hhxLIZIZ = C1HHW.LIZIZ(str)) != null) {
                        long j = c1hhxLIZIZ.LIZJ - c1hhxLIZIZ.LIZLLL;
                        if (j > 0 && System.currentTimeMillis() - c1hhxLIZIZ.LIZLLL < c1hhz.LJ) {
                            momentBubbleView.setVisibility(0);
                            c1hhz.LIZJ = true;
                            TimonTransmit.android_view_View_postDelayed(momentBubbleView, c1hhz.LJFF, c1hhz.LJ - j);
                        }
                    }
                }
            } else {
                momentBubbleView = null;
            }
            c1hhz.LJIIIIZZ = momentBubbleView;
        }
        MomentNotesCompatible momentNotesCompatible = this.LIZLLL;
        if (momentNotesCompatible != null) {
            if (momentNotesBubbleView instanceof MomentNotesBubbleView) {
                momentNotesBubbleView2 = momentNotesBubbleView;
            }
            momentNotesCompatible.LJFF = momentNotesBubbleView2;
            momentNotesCompatible.LJIIIZ();
        }
    }

    @Override // X.InterfaceC1853080yDH
    public final void LIZ(C1406900mbd c1406900mbd) {
        for (InterfaceC2359351HHe interfaceC2359351HHe : this.LIZIZ) {
            interfaceC2359351HHe.unBind();
            if (interfaceC2359351HHe.isValid()) {
                interfaceC2359351HHe.LIZ(c1406900mbd);
            }
        }
    }

    public C2359311HHa(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = viewStub;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LJ = true;
        if (C963210b40.LIZ && !C963210b40.LIZJ) {
            C1HHZ c1hhz = new C1HHZ(context, new ALambdaS882S0100000_51(this, 216), new ALambdaS935S0100000_51(this, 173));
            arrayList.add(c1hhz);
            this.LIZJ = c1hhz;
            MomentNotesCompatible momentNotesCompatible = new MomentNotesCompatible(context, new ALambdaS935S0100000_51(this, 174));
            arrayList.add(momentNotesCompatible);
            this.LIZLLL = momentNotesCompatible;
            return;
        }
        C1HHZ c1hhz2 = new C1HHZ(context, new ALambdaS882S0100000_51(this, 215), null);
        arrayList.add(c1hhz2);
        this.LIZJ = c1hhz2;
        MomentNotesCompatible momentNotesCompatible2 = new MomentNotesCompatible(context, new ALambdaS935S0100000_51(this, 172));
        arrayList.add(momentNotesCompatible2);
        this.LIZLLL = momentNotesCompatible2;
        LIZIZ();
    }
}
