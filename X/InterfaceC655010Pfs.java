package X;

import Y.AConsumerS102S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Pfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC655010Pfs {
    void A8();

    void AR(MusicPanel musicPanel);

    void BG(LifecycleOwner lifecycleOwner, AObjectS153S0100000_15 aObjectS153S0100000_15);

    void BY(String str);

    C270770Aca FC();

    void Gc0(KtvMusic ktvMusic);

    void HJ(String str);

    Integer Hp();

    void Jw();

    void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void LJJIZ(MusicPanel musicPanel);

    void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void Mi();

    void Oa0(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder, C652340PbZ c652340PbZ);

    void Pe();

    void Px0(boolean z);

    void Q3(C270860Acj c270860Acj);

    Map<String, LabelBannerUrl> Qb0();

    void Qz(Throwable th, int i, RTChorusOperateType rTChorusOperateType, MusicPanel musicPanel, String str, String str2);

    void RR(LifecycleOwner lifecycleOwner, AConsumerS102S0100000_15 aConsumerS102S0100000_15);

    void Rg0(C270860Acj c270860Acj);

    void TT0(String str, C270860Acj c270860Acj);

    void U4();

    void V5(LifecycleOwner lifecycleOwner, AObjectS153S0100000_15 aObjectS153S0100000_15);

    void Vc(MusicPanel musicPanel);

    boolean X00();

    void Xj0();

    void Xq0(LifecycleOwner lifecycleOwner, Observer<MusicPanel> observer);

    boolean ds0(String str);

    void eh();

    String ej();

    void eu(int[] iArr);

    void fL0(Function1 function1, boolean z);

    MutableLiveData<C271010Acy> fe1();

    void g4(C271280AdP c271280AdP);

    int getWantSingSongThreshold();

    boolean hD0();

    String hP0();

    void hl0(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder);

    void if0(boolean z);

    C0PS0 ij1();

    void initData();

    void j20(boolean z);

    void jT(Context context, MusicPanel musicPanel);

    void kU(Function1 function1, boolean z);

    boolean kn();

    void kr();

    void kv(KtvSongWaitingUser ktvSongWaitingUser, C270860Acj c270860Acj);

    void lg1(Function1 function1, boolean z);

    void mU0(List<MusicPanel> list, C270860Acj c270860Acj);

    void moveOrderedSongToOtherRoom(long j);

    ModeType n41();

    void n5(boolean z);

    void onDialogDismiss();

    boolean pd();

    void q20(Function1 function1, boolean z);

    void qq0(LifecycleOwner lifecycleOwner, AObjectS145S0100000_5 aObjectS145S0100000_5);

    boolean vg1(C270860Acj c270860Acj);

    void wD0(LifecycleOwner lifecycleOwner, Observer<MusicPanel> observer);

    void yY(C270770Aca c270770Aca);

    void yY0(MusicPanel musicPanel, boolean z, Boolean bool);

    void zX0(KtvSongWaitingUser ktvSongWaitingUser, C270860Acj c270860Acj);
}
