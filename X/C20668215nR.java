package X;

import com.ss.android.ugc.aweme.setting.model.ShareMode;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20668215nR {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1094210eTI LIZ(int i, IntentChannel channel, Function1 qrCodeChannel, Function1 commandChannel) {
        List<ShareMode> listLJ;
        Object next;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(qrCodeChannel, "qrCodeChannel");
        Intrinsics.checkNotNullParameter(commandChannel, "commandChannel");
        C20670715nq c20670715nqLIZJ = ShareHelper.LIZJ(channel.key(), ShareHelper.LIZLLL());
        if (c20670715nqLIZJ != null && (listLJ = c20670715nqLIZJ.LJ()) != null) {
            Iterator<T> it = listLJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ShareMode) next).LIZJ() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ShareMode shareMode = (ShareMode) next;
            if (shareMode != null && (numValueOf = Integer.valueOf(shareMode.LIZ())) != null) {
                if (numValueOf.intValue() == 5) {
                    return (InterfaceC1094210eTI) commandChannel.invoke(channel);
                }
                if (numValueOf.intValue() == 7) {
                    return (InterfaceC1094210eTI) qrCodeChannel.invoke(channel);
                }
            }
        }
        return (InterfaceC1094210eTI) qrCodeChannel.invoke(channel);
    }
}
