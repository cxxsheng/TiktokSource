package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0AdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public interface InterfaceC271260AdN {
    void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder);

    void LIZ(C271280AdP c271280AdP, List<PlaylistLabel> list);

    void LIZIZ(boolean z, Throwable th, C270860Acj c270860Acj, long j);

    Map<String, C270860Acj> LIZJ(C271280AdP c271280AdP);

    String LIZLLL();

    String LJ();

    void LJFF(boolean z, Throwable th, C271280AdP c271280AdP, long j);

    C0BZ7 LJI();

    int LJII();

    void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void Q3(C270860Acj c270860Acj);

    void Vc(MusicPanel musicPanel);

    String ej();

    void g4(C271280AdP c271280AdP);

    C270900Acn getRoomInfo();
}
