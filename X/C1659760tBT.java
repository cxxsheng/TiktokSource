package X;

import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchPIPButtonExp;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659760tBT extends ViewModel {
    public static final List<Integer> g;
    public boolean b;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final MutableLiveData<C1655700t4v> f = new MutableLiveData<>();

    public final boolean Zk1() {
        Boolean value = this.a.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    static {
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0, 4, 100, 107, 51, 52, 53, 55, 61, 66, 67, 119, 117, 109, 110);
        listMutableListOf.add(68);
        if (C2319041FjH.LIZIZ.LJIIJ()) {
            listMutableListOf.add(122);
        }
        if (PinchPIPButtonExp.LIZ()) {
            listMutableListOf.add(128);
        }
        g = listMutableListOf;
    }

    public final void Ig1(C1655700t4v c1655700t4v) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.f.setValue(c1655700t4v);
        } else {
            this.f.postValue(c1655700t4v);
        }
    }

    public final void yZ(String str) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.e.setValue(str);
        } else {
            this.e.postValue(str);
        }
    }

    public final void Yk1(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            yZ("");
            if (BgPlayOptConfig.LIZ()) {
                this.a.postValue(bool);
            } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                this.a.setValue(bool);
            } else {
                this.a.postValue(bool);
            }
        }
    }

    public final boolean al1(String str) {
        if (!Zk1()) {
            return false;
        }
        if (!Intrinsics.areEqual(str, "click_video_play") && !Intrinsics.areEqual(str, "video_play_pause")) {
            return false;
        }
        return TextUtils.isEmpty(this.e.getValue());
    }
}
