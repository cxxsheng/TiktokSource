package X;

import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0t8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1657860t8P {
    void A61(String str, boolean z);

    void AD0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    StoryGroupStruct AU0(Aweme aweme);

    C1656760t6d AW0();

    void C01(C1656760t6d c1656760t6d);

    void CK0(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void D80(int i, String str);

    void Dv0(C1655110t3y c1655110t3y);

    void E31(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void Er0(LifecycleOwner lifecycleOwner, Observer<Triple<String, Integer, Float>> observer);

    int FS(Aweme aweme);

    void Fr0();

    void Gt0(boolean z);

    void LE0(Aweme aweme, String str, Aweme aweme2, String str2);

    void LJLLILLLL();

    List<Aweme> MG(Aweme aweme);

    void MW(C813902zu c813902zu);

    void OZ(String str, String str2);

    void P21(C1348690l5k c1348690l5k);

    boolean Pc0(int i, Aweme aweme);

    void Pt(LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer);

    int QY(String str);

    void Qm0(Fragment fragment, Observer observer);

    void Rm0(float f, int i, String str);

    void Sn(Aweme aweme, String str, Function2 function2, boolean z);

    void UJ0(boolean z);

    @Deprecated(message = "Feature removed")
    void VZ0();

    int Vq(Aweme aweme);

    List<String> Wb0(Aweme aweme);

    C1655780t53 X50(int i, Aweme aweme);

    int X80(int i, int i2, Aweme aweme);

    void XV0(int i, Aweme aweme);

    void Xp(float f, int i);

    Aweme Y01(String str);

    Aweme YO0(Function1 function1);

    int Yb1();

    String Zh1(String str, String str2);

    C1658560t9X aC(Aweme aweme);

    void e41(Observer<Integer> observer);

    void fs(Fragment fragment, Observer observer);

    int gm0(Aweme aweme);

    Observable hf1(int i, Aweme aweme);

    Aweme hk(int i, Aweme aweme);

    void kS0(FollowStatus followStatus, boolean z);

    void l81(LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer);

    void nl0(Fragment fragment, Observer observer);

    int o90(Aweme aweme);

    void onPlayTimeEvent(String str, long j);

    void px(Aweme aweme, boolean z, Integer num);

    Pair<Integer, Float> rU();

    void rj(String str, boolean z);

    void s81();

    void sH0(Aweme aweme);

    Aweme sw(Aweme aweme);

    Boolean tY();

    boolean wL();

    void wV0(Aweme aweme, String str);

    void xt(int i);

    int xw();

    void y71(String str);

    void yF(int i, String str);
}
