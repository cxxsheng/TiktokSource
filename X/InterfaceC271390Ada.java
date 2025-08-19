package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Ada, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public interface InterfaceC271390Ada {
    void Br(LifecycleOwner lifecycleOwner, Observer<Pair<C271280AdP, List<C270860Acj>>> observer);

    void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder);

    Pair<Integer, UpdateTabType> GX();

    void JL(C270860Acj c270860Acj);

    void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx);

    C271280AdP Oq(int i);

    void QV0(C270860Acj c270860Acj);

    C270860Acj Tj(int i);

    void Vb1(int i, UpdateTabType updateTabType);

    void Vt(long j, int i, String str, int i2, long j2, long j3, boolean z, String str2, Function1<? super Boolean, Unit> function1);

    List<C270860Acj> Zi1(int i);

    void clearData();

    void gv(LifecycleOwner lifecycleOwner, Observer<Pair<Integer, UpdateTabType>> observer);

    void hp(LifecycleOwner lifecycleOwner, Observer<List<C270860Acj>> observer);

    void jt0(C270860Acj c270860Acj);

    int ls0();

    C270860Acj ra0(int i, String str);

    void sj0(LifecycleOwner lifecycleOwner, Observer<C270860Acj> observer);

    void uy0(long j, boolean z, int i, int i2, C270860Acj c270860Acj, long j2, long j3, String str, Function1<? super Boolean, Unit> function1);

    void yW(C271280AdP c271280AdP);
}
