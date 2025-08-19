package X;

import android.content.Context;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.ReaderUtils;
import java.text.DateFormat;
import java.util.HashMap;

/* renamed from: X.1Bis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216871Bis {
    public final AbsFrameController LIZ;
    public final C2216921Bix LIZIZ;
    public final FramePager LIZJ;
    public final VerticalConfig LIZLLL;
    public float LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;

    public final void LIZJ() {
        if (!LIZIZ()) {
            return;
        }
        LIZ();
    }

    public final void LIZ() {
        AbsFrameController absFrameController = this.LIZ;
        if (absFrameController != null && absFrameController.getClient() != null) {
            this.LIZ.getClient().getReaderConfig().isDebug();
        }
    }

    public final boolean LIZIZ() {
        int pageTurnMode = this.LIZJ.getPageTurnMode();
        HashMap<String, DateFormat> map = ReaderUtils.LIZ;
        if (pageTurnMode != 4 && pageTurnMode != 5) {
            return false;
        }
        return true;
    }

    public C2216871Bis(Context context, FramePager framePager) {
        AbsFrameController controller = framePager.getController();
        this.LIZ = controller;
        this.LIZJ = framePager;
        VerticalConfig verticalConfig = controller.getClient().getReaderConfig().getVerticalConfig();
        this.LIZLLL = verticalConfig;
        verticalConfig.getClass();
        this.LIZIZ = new C2216921Bix(context, 0);
    }
}
