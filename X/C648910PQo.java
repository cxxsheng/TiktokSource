package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648910PQo {
    public final MutableLiveData<Boolean> LIZ = new MutableLiveData<>();
    public final MutableLiveData<Boolean> LIZIZ = new MutableLiveData<>();
    public Boolean LIZJ;
    public boolean LIZLLL;
    public Boolean LJ;
    public boolean LJFF;
    public final AtomicBoolean LJI;
    public float LJII;
    public final MutableLiveData<Boolean> LJIIIIZZ;

    public C648910PQo(KSongTuningCore kSongTuningCore) {
        float fLIZ;
        int iLIZLLL;
        float fLIZ2;
        int iLIZLLL2;
        Boolean boolLIZ = C0C07.LJIIJJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolLIZ.booleanValue();
        this.LJI = new AtomicBoolean(false);
        if (kSongTuningCore.isInRealTimeChorus()) {
            PluginProperty<Float> pluginProperty = C0C07.LJJLIIIJ;
            Float fLIZ3 = pluginProperty.LIZ();
            if (!Intrinsics.areEqual(fLIZ3 != null ? Float.valueOf(fLIZ3.floatValue()) : null, -1.0f)) {
                fLIZ = pluginProperty.LIZ().floatValue();
                iLIZLLL = KtvSettingHelper.LIZJ().getMaxEarVolume();
                fLIZ2 = iLIZLLL;
            } else {
                fLIZ2 = KtvSettingHelper.LIZJ().LIZJ();
                iLIZLLL2 = KtvSettingHelper.LIZJ().getMaxEarVolume();
                fLIZ = iLIZLLL2;
            }
        } else {
            if (kSongTuningCore.LJJIFFI()) {
                PluginProperty<Float> pluginProperty2 = C0C07.LJJLIIIJILLIZJL;
                Float fLIZ4 = pluginProperty2.LIZ();
                if (!Intrinsics.areEqual(fLIZ4 != null ? Float.valueOf(fLIZ4.floatValue()) : null, -1.0f)) {
                    fLIZ = pluginProperty2.LIZ().floatValue();
                    iLIZLLL = KtvSettingHelper.LIZLLL().LIZLLL();
                } else {
                    fLIZ2 = KtvSettingHelper.LIZLLL().LIZ();
                    iLIZLLL2 = KtvSettingHelper.LIZLLL().LIZLLL();
                    fLIZ = iLIZLLL2;
                }
            } else {
                PluginProperty<Float> pluginProperty3 = C0C07.LJJLIIIIJ;
                Float fLIZ5 = pluginProperty3.LIZ();
                if (!Intrinsics.areEqual(fLIZ5 != null ? Float.valueOf(fLIZ5.floatValue()) : null, -1.0f)) {
                    fLIZ = pluginProperty3.LIZ().floatValue();
                    iLIZLLL = C668970Q5s.LJJIJL().LIZLLL();
                } else {
                    fLIZ = C668970Q5s.LJJIJL().LIZ();
                    iLIZLLL = C668970Q5s.LJJIJL().LIZLLL();
                }
            }
            fLIZ2 = iLIZLLL;
        }
        this.LJII = fLIZ * fLIZ2;
        this.LJIIIIZZ = new MutableLiveData<>(Boolean.FALSE);
    }
}
