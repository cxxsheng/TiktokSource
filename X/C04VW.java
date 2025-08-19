package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04VW, reason: invalid class name */
/* loaded from: classes23.dex */
public abstract class C04VW extends AbstractC1589960rMt {
    public boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final long LIZIZ() {
        int i;
        if (this.LIZJ) {
            i = this.LIZLLL;
        } else {
            i = this.LJ;
        }
        return i;
    }

    public C04VW() {
        Integer value = new SettingKey<Integer>() { // from class: X.04VU
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZLLL = value.intValue();
        Integer value2 = new SettingKey<Integer>() { // from class: X.04VX
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        value2.intValue();
        Integer value3 = new SettingKey<Integer>() { // from class: X.04VV
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        this.LJ = value3.intValue();
        Integer value4 = new SettingKey<Integer>() { // from class: X.04VY
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        value4.intValue();
    }
}
