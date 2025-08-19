package X;

import Y.AObjectS145S0100000_5;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.soloktv.karaokestation.model.AddSongSourceType;
import com.bytedance.android.live.soloktv.model.RecommendItem;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Acm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public interface InterfaceC270890Acm {
    void Dk(String str, C270860Acj c270860Acj);

    void L00(LifecycleOwner lifecycleOwner, AObjectS145S0100000_5 aObjectS145S0100000_5);

    void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void LJJIZ(MusicPanel musicPanel);

    void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void TQ(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder, AddSongSourceType addSongSourceType);

    String Wz();

    void YI();

    void anchorGetSongInfo(long j);

    void ch0(Function1<? super List<RecommendItem>, Unit> function1);

    String ev();

    int getSungSongCount();

    void gf1();

    void nz();

    void syncPersonalKaraokeTabList();
}
