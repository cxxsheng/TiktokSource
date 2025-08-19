package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS114S1000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807340Vez {
    public static final Map<String, C0VWT> LIZ = new LinkedHashMap();

    public static C0VWT LIZ(final String taskId, String type) {
        C0VWT c0vwt;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, C0VWT> map = LIZ;
        if (!map.containsKey(taskId)) {
            if (Intrinsics.areEqual(type, "red_dot_type")) {
                final AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(271);
                c0vwt = new C0VWT(taskId, aFLambdaS317S0000000_19) { // from class: X.0Vew
                    public final String LIZ;
                    public final Function0<C807300Vev> LIZIZ;

                    @Override // X.C0VWT
                    public final void LIZ(String type2) {
                        Intrinsics.checkNotNullParameter(type2, "type");
                    }

                    @Override // X.C0VWT
                    public final void LIZJ(String type2) {
                        Intrinsics.checkNotNullParameter(type2, "type");
                    }

                    @Override // X.C0VWT
                    public final void LIZLLL(C0VWO param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.C0VWT
                    public final void onShow() {
                    }

                    @Override // X.C0VWT
                    public final C0VWM shouldShow() {
                        String uid;
                        Keva kevaLJFF;
                        C0VWM c0vwm = new C0VWM(null, 15);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("账号凭据红点(taskID：");
                        sb.append(this.LIZ);
                        sb.append("):未展示原因");
                        c0vwm.LIZ(StringBuilderCache.release(sb));
                        C807300Vev c807300VevInvoke = this.LIZIZ.invoke();
                        if (c807300VevInvoke == null) {
                            c0vwm.LIZ = false;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c0vwm.LIZIZ);
                            sb2.append("无红点配置,");
                            c0vwm.LIZ(StringBuilderCache.release(sb2));
                            return c0vwm;
                        }
                        long jLIZJ = C807320Vex.LIZJ(this.LIZ);
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        long seconds = timeUnit.toSeconds(System.currentTimeMillis() - jLIZJ);
                        if (C807320Vex.LJ(this.LIZ) >= c807300VevInvoke.LIZ && (jLIZJ < 0 || seconds > c807300VevInvoke.LIZJ)) {
                            c0vwm.LIZ = false;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(c0vwm.LIZIZ);
                            sb3.append("超过最大展示次数 ");
                            sb3.append(c807300VevInvoke.LIZ);
                            sb3.append(',');
                            c0vwm.LIZ(StringBuilderCache.release(sb3));
                            return c0vwm;
                        }
                        if (jLIZJ > 0) {
                            long j = c807300VevInvoke.LIZJ;
                            if (seconds > c807300VevInvoke.LIZIZ + j) {
                                c0vwm.LIZ = true;
                                LIZIZ("clear_flag");
                                return c0vwm;
                            }
                            if (seconds > j) {
                                c0vwm.LIZ = false;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(c0vwm.LIZIZ);
                                sb4.append("当前展示时间超过自动退场时间 ");
                                sb4.append(c807300VevInvoke.LIZJ);
                                c0vwm.LIZ(StringBuilderCache.release(sb4));
                                return c0vwm;
                            }
                        }
                        String taskId2 = this.LIZ;
                        Intrinsics.checkNotNullParameter(taskId2, "taskId");
                        User userLIZJ = C10W6.LIZJ();
                        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
                            uid = "";
                        }
                        long j2 = -1;
                        if (C807320Vex.LJII(uid) && (kevaLJFF = C807320Vex.LJFF()) != null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("key_red_dot_exit_time_");
                            sb5.append(uid);
                            sb5.append('_');
                            sb5.append(taskId2);
                            j2 = kevaLJFF.getLong(StringBuilderCache.release(sb5), -1L);
                        }
                        long seconds2 = timeUnit.toSeconds(System.currentTimeMillis() - j2);
                        if (j2 > 0 && seconds2 <= c807300VevInvoke.LIZIZ) {
                            c0vwm.LIZ = false;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(c0vwm.LIZIZ);
                            sb6.append("最近展示过红点：预期展示间隔 ");
                            sb6.append(c807300VevInvoke.LIZIZ);
                            sb6.append(" 当前间隔 ");
                            sb6.append(seconds2);
                            c0vwm.LIZ(StringBuilderCache.release(sb6));
                            LIZIZ("clear_flag");
                            return c0vwm;
                        }
                        c0vwm.LIZ = true;
                        return c0vwm;
                    }

                    @Override // X.C0VWT
                    public final void LIZIZ(String type2) {
                        Intrinsics.checkNotNullParameter(type2, "type");
                        if (Intrinsics.areEqual(type2, "clear_flag")) {
                            C807360Vf1.LJFF(C807360Vf1.LIZ.LIZ);
                            C807360Vf1.LJI();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(taskId, "taskId");
                        Intrinsics.checkNotNullParameter(aFLambdaS317S0000000_19, "strategyProvider");
                        this.LIZ = taskId;
                        this.LIZIZ = aFLambdaS317S0000000_19;
                    }
                };
            } else {
                final ALambdaS114S1000000_19 aLambdaS114S1000000_19 = new ALambdaS114S1000000_19(taskId, 5);
                c0vwt = new C0VWT(taskId, aLambdaS114S1000000_19) { // from class: X.0Veu
                    public final String LIZ;
                    public final Function0<C807300Vev> LIZIZ;

                    @Override // X.C0VWT
                    public final void LIZ(String type2) {
                        Intrinsics.checkNotNullParameter(type2, "type");
                    }

                    @Override // X.C0VWT
                    public final void LIZJ(String type2) {
                        Intrinsics.checkNotNullParameter(type2, "type");
                    }

                    @Override // X.C0VWT
                    public final void LIZLLL(C0VWO param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.C0VWT
                    public final void onShow() {
                        String uid;
                        Keva kevaLJFF;
                        C807320Vex.LJIIIZ(Integer.valueOf(C807320Vex.LJI(this.LIZ) + 1), this.LIZ);
                        User userLIZJ = C10W6.LIZJ();
                        if (userLIZJ != null) {
                            uid = userLIZJ.getUid();
                        } else {
                            uid = null;
                        }
                        if (C807320Vex.LJII(uid) && (kevaLJFF = C807320Vex.LJFF()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key_shown_time_mills");
                            sb.append(uid);
                            kevaLJFF.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
                        }
                    }

                    @Override // X.C0VWT
                    public final C0VWM shouldShow() {
                        String uid;
                        C0VWM c0vwm = new C0VWM(null, 15);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("账号凭据弹窗(taskID：");
                        sb.append(this.LIZ);
                        sb.append("):未展示原因");
                        c0vwm.LIZ(StringBuilderCache.release(sb));
                        C807300Vev c807300VevInvoke = this.LIZIZ.invoke();
                        if (c807300VevInvoke == null) {
                            c0vwm.LIZ = false;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c0vwm.LIZIZ);
                            sb2.append("无弹窗配置,");
                            c0vwm.LIZ(StringBuilderCache.release(sb2));
                            return c0vwm;
                        }
                        if (C807320Vex.LJI(this.LIZ) >= c807300VevInvoke.LIZ) {
                            c0vwm.LIZ = false;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(c0vwm.LIZIZ);
                            sb3.append("超过最大展示次数 ");
                            sb3.append(c807300VevInvoke.LIZ);
                            sb3.append(',');
                            c0vwm.LIZ(StringBuilderCache.release(sb3));
                            c0vwm.LIZLLL = 1;
                            return c0vwm;
                        }
                        User userLIZJ = C10W6.LIZJ();
                        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
                            uid = "";
                        }
                        Keva kevaLJFF = C807320Vex.LJFF();
                        long j = -1;
                        if (kevaLJFF != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("key_shown_time_mills");
                            sb4.append(uid);
                            j = kevaLJFF.getLong(StringBuilderCache.release(sb4), -1L);
                        }
                        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - j);
                        if (j > 0 && seconds <= c807300VevInvoke.LIZIZ) {
                            c0vwm.LIZ = false;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(c0vwm.LIZIZ);
                            sb5.append("最近展示过弹窗：预期展示间隔 ");
                            sb5.append(c807300VevInvoke.LIZIZ);
                            sb5.append(" 当前间隔 ");
                            sb5.append(seconds);
                            c0vwm.LIZ(StringBuilderCache.release(sb5));
                            return c0vwm;
                        }
                        c0vwm.LIZ = true;
                        return c0vwm;
                    }

                    @Override // X.C0VWT
                    public final void LIZIZ(String type2) {
                        Intrinsics.checkNotNullParameter(type2, "type");
                        C807320Vex.LJIIIZ(null, this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(taskId, "taskId");
                        Intrinsics.checkNotNullParameter(aLambdaS114S1000000_19, "strategyProvider");
                        this.LIZ = taskId;
                        this.LIZIZ = aLambdaS114S1000000_19;
                    }
                };
            }
            map.put(taskId, c0vwt);
        }
        return (C0VWT) ((LinkedHashMap) map).get(taskId);
    }
}
