package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.entrance.ImageTextEntrance;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172970gWK extends AbstractViewOnTouchListenerC1173270gWo {
    public boolean i;
    public final /* synthetic */ ImageTextEntrance j;

    public C1172970gWK(ImageTextEntrance imageTextEntrance) {
        this.j = imageTextEntrance;
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        if (motionEvent.getX() >= this.j.R().getLeft() && motionEvent.getX() <= this.j.R().getRight() && motionEvent.getY() >= this.j.R().getTop() && motionEvent.getY() <= this.j.R().getBottom()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 6) {
                return false;
            }
            boolean zLIZIZ = LIZIZ(event);
            if (this.j.LIZ.LJIIJJI().p && this.i) {
                if (this.c && zLIZIZ) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
                    AbstractC1172890gWC abstractC1172890gWC = this.j.LIZ;
                    QmiHandler.removeCallbacks2(abstractC1172890gWC.LIZLLL, abstractC1172890gWC.LJ);
                    if (0 <= jCurrentTimeMillis && jCurrentTimeMillis <= this.j.LIZ.LJI) {
                        this.j.LIZJ().el1(TouchModeEnum.CLICK);
                        C1172920gWF.LIZ(this.j.LIZJ().x, VosSignalEnum.CLICK_ENTRANCE);
                        ((VosComponentImpl) this.j.LIZ.LIZ).LJJ(null, false);
                    } else {
                        this.j.LIZ.LJ.run();
                        C1172920gWF.LIZ(this.j.LIZJ().x, VosSignalEnum.TOUCH_FINISH);
                    }
                } else {
                    AbstractC1172890gWC abstractC1172890gWC2 = this.j.LIZ;
                    QmiHandler.removeCallbacks2(abstractC1172890gWC2.LIZLLL, abstractC1172890gWC2.LJ);
                    C1172920gWF.LIZ(this.j.LIZJ().x, VosSignalEnum.TOUCH_UP);
                }
            }
            this.b = System.currentTimeMillis();
            this.f = 0.0f;
            this.g = 0.0f;
            return zLIZIZ;
        }
        this.f = event.getRawX();
        this.g = event.getRawY();
        if (LIZIZ(event)) {
            VosViewModel vosViewModelLIZJ = this.j.LIZJ();
            vosViewModelLIZJ.getClass();
            vosViewModelLIZJ.G = "";
            if (this.j.LIZ.LIZIZ(null, false) && LIZ()) {
                this.i = true;
                ImageTextEntrance imageTextEntrance = this.j;
                imageTextEntrance.LIZ.LJIIJJI = true;
                C1172920gWF.LIZ(imageTextEntrance.LIZJ().x, VosSignalEnum.TOUCH_DOWN);
                this.h = System.currentTimeMillis();
                AbstractC1172890gWC abstractC1172890gWC3 = this.j.LIZ;
                abstractC1172890gWC3.LIZLLL.postDelayed(abstractC1172890gWC3.LJ, abstractC1172890gWC3.LJI);
                return true;
            }
            this.i = false;
            this.j.LIZ.LJIIJJI = false;
            return true;
        }
        this.i = false;
        this.j.LIZ.LJIIJJI = false;
        return false;
    }
}
