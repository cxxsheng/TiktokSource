package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ER, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ER {
    public static final ArrayList<C07EW> LIZ;

    static {
        C07EW c07ew = new C07EW() { // from class: X.07EO
            /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
            @Override // X.C07EW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(com.bytedance.android.livesdk.reddot.RedDotDelegate r5, boolean r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "redDotDelegate"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.bytedance.android.livesdk.reddot.RedDot r0 = r5.LIZJ()
                    int r2 = r0.c
                    r0 = 1
                    java.lang.String r1 = "getValue(...)"
                    r3 = 0
                    if (r2 == 0) goto L46
                    if (r2 == r0) goto L34
                    r0 = 2
                    if (r2 == r0) goto L34
                    r0 = 3
                    if (r2 == r0) goto L1a
                L19:
                    r3 = 1
                L1a:
                    r2 = r3 ^ 1
                    if (r2 != 0) goto L33
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r5)
                    java.lang.String r0 = "-local"
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "RedDotStrategy"
                    com.bytedance.android.live.core.log.ALogger.i(r0, r1)
                L33:
                    return r2
                L34:
                    com.bytedance.android.livesdk.sharedpref.PluginProperty r0 = r5.LIZLLL()
                    java.lang.Object r0 = r0.LIZ()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r3 = r0.booleanValue()
                    goto L1a
                L46:
                    X.07ET r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer>() { // from class: X.07ET
                        static {
                            /*
                                X.07ET r0 = new X.07ET
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.07ET) X.07ET.LIZ X.07ET
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C07ET.<clinit>():void");
                        }

                        {
                            /*
                                r3 = this;
                                r0 = 3
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                java.lang.String r1 = "黄点规范，展示n次数后消失，0代表仅展示不会消失"
                                java.lang.String r0 = "live_red_dot_show_count"
                                r3.<init>(r0, r2, r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C07ET.<init>():void");
                        }
                    }
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    if (r2 == 0) goto L68
                    int r0 = r2.intValue()
                    if (r0 != 0) goto L68
                    com.bytedance.android.livesdk.sharedpref.PluginProperty r0 = r5.LIZLLL()
                    java.lang.Object r0 = r0.LIZ()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r3 = r0.booleanValue()
                    goto L1a
                L68:
                    com.bytedance.android.livesdk.sharedpref.PluginProperty r0 = r5.LIZLLL()
                    java.lang.Object r0 = r0.LIZ()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L19
                    com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = r5.e
                    if (r0 == 0) goto L8f
                    java.lang.Object r0 = r0.LIZ()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L8f
                    int r1 = r0.intValue()
                L88:
                    int r0 = r2.intValue()
                    if (r1 < r0) goto L1a
                    goto L19
                L8f:
                    r1 = 0
                    goto L88
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C07EO.LIZ(com.bytedance.android.livesdk.reddot.RedDotDelegate, boolean):boolean");
            }
        };
        C07EW c07ew2 = new C07EW() { // from class: X.07EQ
            @Override // X.C07EW
            public final boolean LIZ(RedDotDelegate redDotDelegate, boolean z) {
                TreeSet<RedDotDelegate> treeSet;
                Intrinsics.checkNotNullParameter(redDotDelegate, "redDotDelegate");
                if (!z && (treeSet = redDotDelegate.b) != null) {
                    Iterator<RedDotDelegate> it = treeSet.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        RedDotDelegate next = it.next();
                        if (Intrinsics.areEqual(next, redDotDelegate) || Intrinsics.areEqual(next.LIZJ(), redDotDelegate.LIZJ())) {
                            break;
                        }
                        if (next.LIZIZ(true) || next.f) {
                            i++;
                            if (i >= 3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(redDotDelegate);
                                sb.append("-PanelLimit");
                                ALogger.i("RedDotStrategy", StringBuilderCache.release(sb));
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
        };
        C07EW c07ew3 = new C07EW() { // from class: X.07ES
            /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
            @Override // X.C07EW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(com.bytedance.android.livesdk.reddot.RedDotDelegate r8, boolean r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "redDotDelegate"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.bytedance.android.livesdk.reddot.RedDot r0 = r8.LIZJ()
                    int r1 = r0.e
                    r0 = -1
                    r6 = 1
                    if (r1 != r0) goto L10
                    return r6
                L10:
                    com.bytedance.android.livesdk.reddot.RedDot r0 = r8.LIZJ()
                    int r1 = r0.c
                    r0 = 3
                    if (r0 != r1) goto L1a
                    return r6
                L1a:
                    int r5 = X.C468020IGv.LIZ
                    boolean r0 = X.C07N3.LIZ
                    android.content.Context r1 = X.C1621630sBy.LJI()
                    java.lang.String r0 = "getContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    boolean r0 = X.C07N3.LIZJ
                    if (r0 == 0) goto L74
                    boolean r0 = X.C07N3.LIZ
                    if (r0 != 0) goto L40
                    long r3 = X.C07N3.LIZJ(r1)
                    long r1 = X.C07N3.LIZLLL(r1)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L72
                    r0 = 1
                L3c:
                    X.C07N3.LIZIZ = r0
                    X.C07N3.LIZ = r6
                L40:
                    boolean r0 = X.C07N3.LIZIZ
                    if (r0 == 0) goto L81
                L44:
                    X.07EV r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer>() { // from class: X.07EV
                        static {
                            /*
                                X.07EV r0 = new X.07EV
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.07EV) X.07EV.LIZ X.07EV
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C07EV.<clinit>():void");
                        }

                        {
                            /*
                                r3 = this;
                                r0 = 1
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                java.lang.String r1 = "新安装app黄点规范版本限制"
                                java.lang.String r0 = "live_red_dot_show_version_duration_for_install"
                                r3.<init>(r0, r2, r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C07EV.<init>():void");
                        }
                    }
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Integer r2 = (java.lang.Integer) r2
                L4c:
                    int r1 = r5 / 10
                    com.bytedance.android.livesdk.reddot.RedDot r0 = r8.LIZJ()
                    int r0 = r0.e
                    int r1 = r1 - r0
                    int r0 = r2.intValue()
                    if (r1 < r0) goto L71
                    r6 = 0
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r8)
                    java.lang.String r0 = "-version"
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "RedDotStrategy"
                    com.bytedance.android.live.core.log.ALogger.i(r0, r1)
                L71:
                    return r6
                L72:
                    r0 = 0
                    goto L3c
                L74:
                    long r3 = X.C07N3.LIZJ(r1)
                    long r1 = X.C07N3.LIZLLL(r1)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L81
                    goto L44
                L81:
                    X.07EU r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer>() { // from class: X.07EU
                        static {
                            /*
                                X.07EU r0 = new X.07EU
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.07EU) X.07EU.LIZ X.07EU
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C07EU.<clinit>():void");
                        }

                        {
                            /*
                                r3 = this;
                                r0 = 3
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                java.lang.String r1 = "升级app黄点规范版本限制"
                                java.lang.String r0 = "live_red_dot_show_version_duration"
                                r3.<init>(r0, r2, r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C07EU.<init>():void");
                        }
                    }
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    goto L4c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C07ES.LIZ(com.bytedance.android.livesdk.reddot.RedDotDelegate, boolean):boolean");
            }
        };
        C07EW c07ew4 = new C07EW() { // from class: X.07EP
            @Override // X.C07EW
            public final boolean LIZ(RedDotDelegate redDotDelegate, boolean z) {
                Intrinsics.checkNotNullParameter(redDotDelegate, "redDotDelegate");
                if (3 != redDotDelegate.LIZJ().c) {
                    return true;
                }
                if (CollectionUtils.isEmpty(redDotDelegate.c)) {
                    if (3 != redDotDelegate.LIZJ().c) {
                        return true;
                    }
                    return false;
                }
                TreeSet<RedDotDelegate> treeSet = redDotDelegate.c;
                if (treeSet != null) {
                    Iterator<RedDotDelegate> it = treeSet.iterator();
                    while (it.hasNext()) {
                        RedDotDelegate next = it.next();
                        if (next.LIZIZ(false)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(next);
                            sb.append(" - child red show!");
                            ALogger.i("RedDotStrategy", StringBuilderCache.release(sb));
                            return true;
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(redDotDelegate);
                sb2.append(" - no child dot");
                ALogger.i("RedDotStrategy", StringBuilderCache.release(sb2));
                return false;
            }
        };
        ArrayList<C07EW> arrayList = new ArrayList<>();
        arrayList.add(c07ew3);
        arrayList.add(c07ew);
        arrayList.add(c07ew2);
        arrayList.add(c07ew4);
        LIZ = arrayList;
    }
}
