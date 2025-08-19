package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.playerkit.model.MediaError;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0XkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861690XkS<T> implements Observer {
    public static final C861690XkS<T> a = new C861690XkS<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String string;
        C861550XkE c861550XkE = (C861550XkE) obj;
        MediaError mediaError = c861550XkE.LIZIZ;
        String str = "";
        if (mediaError == null || (string = mediaError.toString()) == null) {
            string = "";
        }
        String str2 = c861550XkE.LIZ;
        if (str2 != null) {
            str = str2;
        }
        C431801fN.LIZJ(str, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FAILED, MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_failed_msg", string)));
    }
}
