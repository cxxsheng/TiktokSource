package com.bytedance.android.livesdk;

import X.C659010PmK;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.BusinessDegradeStrategyConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BusinessDegradeStrategy {
    public static final Companion Companion = new Companion();
    public static int LJI;
    public final BusinessDegradeStrategyConfig.DegradeStrategyConfig LIZ;
    public Function2<? super Integer, ? super Boolean, Unit> LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public final TransmitHandler LJ;
    public Integer LJFF;

    @JvmStatic
    public static final BusinessDegradeStrategy getDegradeStrategy(String str) {
        return Companion.getDegradeStrategy(str);
    }

    public static final void setCurLevel(int i) {
        Companion.setCurLevel(i);
    }

    public final BusinessDegradeStrategyConfig.DegradeStrategyConfig getConfig() {
        return this.LIZ;
    }

    public final boolean getInDegraded() {
        return this.LIZJ;
    }

    public final String getKey() {
        return this.LIZ.LIZ();
    }

    public final void reset() {
        this.LIZJ = false;
        this.LIZLLL = 0;
    }

    public final boolean checkDegrade() {
        boolean z;
        if (LJI >= this.LIZ.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        if (!z) {
            this.LIZLLL = 0;
        }
        return z;
    }

    public static final class Companion {
        public final void setCurLevel(int i) {
            BusinessDegradeStrategy.LJI = i;
        }

        @JvmStatic
        public final boolean checkDegrade(String type) {
            Object next;
            int iLIZIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            List<BusinessDegradeStrategyConfig.DegradeStrategyConfig> listLIZIZ = C659010PmK.LIZ.getValue().LIZIZ();
            if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((BusinessDegradeStrategyConfig.DegradeStrategyConfig) next).LIZ(), type)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BusinessDegradeStrategyConfig.DegradeStrategyConfig degradeStrategyConfig = (BusinessDegradeStrategyConfig.DegradeStrategyConfig) next;
            if (degradeStrategyConfig != null) {
                iLIZIZ = degradeStrategyConfig.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            if (iLIZIZ > BusinessDegradeStrategy.LJI) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final boolean getDegradeStatus(String type) {
            Object next;
            int iLIZIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            List<BusinessDegradeStrategyConfig.DegradeStrategyConfig> listLIZIZ = C659010PmK.LIZ.getValue().LIZIZ();
            if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((BusinessDegradeStrategyConfig.DegradeStrategyConfig) next).LIZ(), type)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BusinessDegradeStrategyConfig.DegradeStrategyConfig degradeStrategyConfig = (BusinessDegradeStrategyConfig.DegradeStrategyConfig) next;
            if (degradeStrategyConfig != null) {
                iLIZIZ = degradeStrategyConfig.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            if (iLIZIZ > BusinessDegradeStrategy.LJI) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final BusinessDegradeStrategy getDegradeStrategy(String type) {
            List<BusinessDegradeStrategyConfig.DegradeStrategyConfig> listLIZIZ;
            Object next;
            Intrinsics.checkNotNullParameter(type, "type");
            C659010PmK c659010PmK = C659010PmK.LIZ;
            if (c659010PmK.getValue().LIZ() == 0 || (listLIZIZ = c659010PmK.getValue().LIZIZ()) == null) {
                return null;
            }
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((BusinessDegradeStrategyConfig.DegradeStrategyConfig) next).LIZ(), type)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BusinessDegradeStrategyConfig.DegradeStrategyConfig degradeStrategyConfig = (BusinessDegradeStrategyConfig.DegradeStrategyConfig) next;
            if (degradeStrategyConfig == null) {
                return null;
            }
            return new BusinessDegradeStrategy(degradeStrategyConfig);
        }
    }

    public final void addDegradeCb(Function2<? super Integer, ? super Boolean, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZIZ = cb;
    }

    public final void setScene(int i) {
        this.LJFF = Integer.valueOf(i);
    }

    public BusinessDegradeStrategy(BusinessDegradeStrategyConfig.DegradeStrategyConfig config) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        if (LJI >= config.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BusinessDegradeStrategy_<init>_uiHandler");
        this.LJ = transmitHandler;
    }

    public final void onNotifyLevel(final int i) {
        List<Integer> scenes;
        List<Integer> scenes2;
        int iIntValue;
        Integer num = this.LJFF;
        if (num != null && num.intValue() > 0 && (scenes = this.LIZ.getScenes()) != null && scenes.size() > 0 && (scenes2 = this.LIZ.getScenes()) != null) {
            Integer num2 = this.LJFF;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            if (!scenes2.contains(Integer.valueOf(iIntValue))) {
                this.LIZJ = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("不包含该场景降级:");
                sb.append(this.LJFF);
                ALogger.w("BusinessDegradeStrategy", StringBuilderCache.release(sb));
                return;
            }
        }
        if (i >= this.LIZ.LIZIZ()) {
            int i2 = this.LIZLLL + 1;
            this.LIZLLL = i2;
            if (!this.LIZJ && i2 >= this.LIZ.LIZJ()) {
                this.LIZJ = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDegrade: ");
                sb2.append(this.LIZ.LIZ());
                ALogger.w("BusinessDegradeStrategy", StringBuilderCache.release(sb2));
                this.LJ.post(new Runnable() { // from class: X.0PmJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<? super Integer, ? super Boolean, Unit> function2 = this.a.LIZIZ;
                        if (function2 != null) {
                            function2.invoke(Integer.valueOf(i), Boolean.valueOf(this.a.getInDegraded()));
                        }
                    }
                });
                return;
            }
            return;
        }
        this.LIZLLL = 0;
        LJI = i;
    }
}
