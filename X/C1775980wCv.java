package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.ABSettingDelegate;
import com.bytedance.ilasdk.jni.ValueType;
import com.bytedance.ilasdk.jni.ValueWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775980wCv extends ABSettingDelegate {
    public final InterfaceC1775990wCw LIZ;

    public C1775980wCv(InterfaceC1775990wCw depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = depend;
    }

    @Override // com.bytedance.ilasdk.jni.ABSettingDelegate
    public final void GetSetting(ValueWrapper valueWrapper) {
        if (valueWrapper != null) {
            try {
                ValueType type_ = valueWrapper.getType_();
                if (type_ != null) {
                    int i = C1756670vhm.LIZ[type_.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                InterfaceC1775990wCw interfaceC1775990wCw = this.LIZ;
                                String key_name_ = valueWrapper.getKey_name_();
                                Intrinsics.checkNotNull(key_name_);
                                String str_value_ = valueWrapper.getStr_value_();
                                Intrinsics.checkNotNullExpressionValue(str_value_, "it.str_value_");
                                valueWrapper.setStr_value_(interfaceC1775990wCw.LIZJ(key_name_, str_value_));
                                return;
                            }
                            return;
                        }
                        InterfaceC1775990wCw interfaceC1775990wCw2 = this.LIZ;
                        String key_name_2 = valueWrapper.getKey_name_();
                        Intrinsics.checkNotNull(key_name_2);
                        valueWrapper.setInt_value_(interfaceC1775990wCw2.LIZ(key_name_2, valueWrapper.getInt_value_()));
                        return;
                    }
                    InterfaceC1775990wCw interfaceC1775990wCw3 = this.LIZ;
                    String key_name_3 = valueWrapper.getKey_name_();
                    Intrinsics.checkNotNullExpressionValue(key_name_3, "it.key_name_");
                    valueWrapper.setFloat_value_(interfaceC1775990wCw3.LIZLLL(key_name_3, valueWrapper.getFloat_value_()));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ila.in.ABSettingImpl", "GetSetting", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
