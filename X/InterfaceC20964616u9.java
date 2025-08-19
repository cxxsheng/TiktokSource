package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16u9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20964616u9 {
    void A8(String str);

    long E4();

    boolean I6();

    void K2();

    void M6(IRecommendAutoMatchInfo iRecommendAutoMatchInfo);

    long Qd();

    void S2();

    boolean Wa();

    boolean be();

    ArrayList<InterfaceC20983116x8> getListeners();

    Map<String, String> getLogMap();

    boolean isMatching();

    void l5(int i, ILinkerMessage iLinkerMessage);

    void ld(int i, String str);

    void sg(InterfaceC20983916xG interfaceC20983916xG, int i, boolean z, int i2, String str, Function1<? super C20954716sY, Unit> function1);

    InterfaceC20984416xL y5();
}
