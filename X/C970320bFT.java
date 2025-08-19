package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.IMAbLongClickBtnSupportRedDotSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.edit.IMAbEditMsgShowRedDotExperiment;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.Lazy;

/* renamed from: X.0bFT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970320bFT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        IMAbEditMsgShowRedDotExperiment.LIZ.getClass();
        Lazy lazy = IMAbEditMsgShowRedDotExperiment.LIZJ;
        if (((C958640awd) lazy.getValue()).LIZ() && ((Boolean) IMAbLongClickBtnSupportRedDotSettings.LIZ.getValue()).booleanValue()) {
            IMKevaConfig.Companion.getClass();
            if (C1750190vXK.LIZ().getEditRedDotShowTime() < ((C958640awd) lazy.getValue()).LIZIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
