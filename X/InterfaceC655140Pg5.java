package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0Pg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC655140Pg5 {
    Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(List<? extends Object> list);

    String getSecondLevelTabName();

    boolean isFragmentReady();

    void onSecondLevelTabSelectStateChange(boolean z, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType, C270860Acj c270860Acj);

    void resetData();

    void setDataAndNotify(C270860Acj c270860Acj, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> function3);

    void setFragmentReadyAction(Function0<Unit> function0);
}
