package X;

import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.05C6, reason: invalid class name */
/* loaded from: classes23.dex */
public interface C05C6 {
    Pair<DmtStatusView, TextView> getStatusViewForFooter(ViewGroup viewGroup, int i);

    void onArtistClick(List<NetArtistLink> list);

    void onClickOnlyBeSeenSong();

    void onMusicClick(String str, Integer num);

    void onPlayAllClick();
}
