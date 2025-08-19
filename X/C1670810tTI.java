package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.data.PadAutoPlayKeva;

/* renamed from: X.0tTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670810tTI {
    public static boolean LIZIZ() {
        if (C1BTL.LIZIZ.LJIIIZ()) {
            return PadAutoPlayKeva.LIZ("pad_auto_play_enable_key", true);
        }
        return PadAutoPlayKeva.LIZ("pad_auto_play_enable_key", false);
    }

    public static AutoNextViewModel LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (AutoNextViewModel) ViewModelProviders.of((FragmentActivity) context).get(AutoNextViewModel.class);
        }
        return null;
    }
}
