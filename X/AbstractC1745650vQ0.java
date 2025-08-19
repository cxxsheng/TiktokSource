package X;

import Y.ATListenerS640S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1745650vQ0<S extends PlogItemBaseContent> {
    public final Context LIZ;
    public S LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public InterfaceC1745750vQA LJ;

    public abstract View LIZIZ();

    public void LIZJ() {
    }

    public abstract void LJ(C1745670vQ2 c1745670vQ2);

    public final View LIZLLL() {
        if (this.LIZJ == null) {
            View viewLIZIZ = LIZIZ();
            this.LIZJ = viewLIZIZ;
            View view = this.LIZLLL;
            if (view != null) {
                viewLIZIZ = view;
            }
            InterfaceC1745750vQA interfaceC1745750vQA = new InterfaceC1745750vQA(this) { // from class: X.0vQ8
                public final /* synthetic */ AbstractC1745650vQ0<PlogItemBaseContent> LIZ;

                @Override // X.InterfaceC1745750vQA
                public /* bridge */ /* synthetic */ void onDeliverEvent(MotionEvent motionEvent) {
                    C1745760vQB.LIZ(this, motionEvent);
                }

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC1745750vQA
                public final void LIZ(MotionEvent motionEvent) {
                    InterfaceC1745750vQA interfaceC1745750vQA2 = this.LIZ.LJ;
                    if (interfaceC1745750vQA2 != null) {
                        interfaceC1745750vQA2.LIZ(motionEvent);
                    }
                }

                @Override // X.InterfaceC1745750vQA
                public final void LIZIZ(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    InterfaceC1745750vQA interfaceC1745750vQA2 = this.LIZ.LJ;
                    if (interfaceC1745750vQA2 != null) {
                        interfaceC1745750vQA2.LIZIZ(event);
                    }
                }

                @Override // X.InterfaceC1745750vQA
                public final void onDoubleClick(MotionEvent motionEvent) {
                    InterfaceC1745750vQA interfaceC1745750vQA2 = this.LIZ.LJ;
                    if (interfaceC1745750vQA2 != null) {
                        interfaceC1745750vQA2.onDoubleClick(motionEvent);
                    }
                }
            };
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZIZ, new ATListenerS640S0100000_34(new ViewOnTouchListenerC1745780vQD((Activity) context, interfaceC1745750vQA), 15));
        }
        View view2 = this.LIZJ;
        Intrinsics.checkNotNull(view2);
        return view2;
    }

    public AbstractC1745650vQ0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final void LIZ(S data, C1745670vQ2 plogCellData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
        LIZLLL();
        LJ(plogCellData);
    }
}
