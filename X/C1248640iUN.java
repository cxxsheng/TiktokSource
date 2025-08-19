package X;

import android.content.AttributionSource;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.binder.impl.BinderEvent;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248640iUN implements InterfaceC1248570iUG {
    public final Map<String, Boolean> LIZ = new HashMap();

    public static Uri LIZIZ(Parcel parcel) {
        int i = Build.VERSION.SDK_INT;
        if (i == 31) {
            AttributionSource.CREATOR.createFromParcel(parcel);
            return (Uri) Uri.CREATOR.createFromParcel(parcel);
        }
        if (i == 30) {
            parcel.readString();
            parcel.readString();
            return (Uri) Uri.CREATOR.createFromParcel(parcel);
        }
        if (i < 30) {
            parcel.readString();
            return (Uri) Uri.CREATOR.createFromParcel(parcel);
        }
        return null;
    }

    public final void LJ(Parcel parcel) {
        String authority;
        Uri uriLIZIZ = LIZIZ(parcel);
        if (uriLIZIZ != null && (authority = uriLIZIZ.getAuthority()) != null && authority.length() != 0 && !((HashMap) this.LIZ).containsKey(authority)) {
            C1248540iUD c1248540iUD = C1248500iU9.LIZ;
            if (c1248540iUD.LJI.contains(authority)) {
                return;
            }
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            String threadName = threadCurrentThread.getName();
            if (authority != null) {
                int iHashCode = authority.hashCode();
                if (iHashCode != -845193793) {
                    if (iHashCode != -456066902) {
                        if (iHashCode == 103772132 && authority.equals("media")) {
                            return;
                        }
                    } else if (authority.equals("com.android.calendar")) {
                        return;
                    }
                } else if (authority.equals("com.android.contacts")) {
                    return;
                }
            }
            if (c1248540iUD.LIZ) {
                Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
                LJIIIZ("delete", authority, threadName, new Throwable("ContentProvider.delete"));
            }
        }
    }

    public final void LJFF(Parcel parcel) {
        String authority;
        Uri uriLIZIZ = LIZIZ(parcel);
        if (uriLIZIZ == null || (authority = uriLIZIZ.getAuthority()) == null || authority.length() == 0 || C1248500iU9.LIZ.LJI.contains(authority)) {
            return;
        }
        Boolean bool = (Boolean) ((HashMap) this.LIZ).get(authority);
        if (bool != null && !bool.booleanValue()) {
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String threadName = threadCurrentThread.getName();
        if (authority != null) {
            int iHashCode = authority.hashCode();
            if (iHashCode != -845193793) {
                if (iHashCode != -456066902) {
                    if (iHashCode == 103772132 && authority.equals("media")) {
                        return;
                    }
                } else if (authority.equals("com.android.calendar")) {
                    return;
                }
            } else if (authority.equals("com.android.contacts")) {
                return;
            }
        }
        ContentValues contentValues = (ContentValues) ContentValues.CREATOR.createFromParcel(parcel);
        Field field = C636202Tl.LIZ;
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        String strLIZ = C636202Tl.LIZ(contentValues, true ^ heliosEnvImpl.LJI());
        Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
        LJIIIIZZ("insert", authority, strLIZ, threadName, "Sharing", new Throwable("ContentProvider.insert"));
    }

    public final void LJII(Parcel parcel) {
        String authority;
        Uri uriLIZIZ = LIZIZ(parcel);
        if (uriLIZIZ == null || (authority = uriLIZIZ.getAuthority()) == null || authority.length() == 0 || C1248500iU9.LIZ.LJI.contains(authority)) {
            return;
        }
        Boolean bool = (Boolean) ((HashMap) this.LIZ).get(authority);
        if (bool != null && !bool.booleanValue()) {
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String threadName = threadCurrentThread.getName();
        if (authority != null) {
            int iHashCode = authority.hashCode();
            if (iHashCode != -845193793) {
                if (iHashCode != -456066902) {
                    if (iHashCode == 103772132 && authority.equals("media")) {
                        return;
                    }
                } else if (authority.equals("com.android.calendar")) {
                    return;
                }
            } else if (authority.equals("com.android.contacts")) {
                return;
            }
        }
        ContentValues contentValues = (ContentValues) ContentValues.CREATOR.createFromParcel(parcel);
        Field field = C636202Tl.LIZ;
        String strLIZ = C636202Tl.LIZ(contentValues, true ^ HeliosEnvImpl.get().LJI());
        Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
        LJIIIIZZ("update", authority, strLIZ, threadName, "Sharing", new Throwable("ContentProvider.update"));
    }

    public final void LIZLLL(Parcel parcel) {
        String string;
        Iterable<Map.Entry> iterableValueSet;
        Uri uriLIZIZ = LIZIZ(parcel);
        if (uriLIZIZ != null) {
            String authority = uriLIZIZ.getAuthority();
            if (authority == null || authority.length() == 0 || C1248500iU9.LIZ.LJI.contains(authority)) {
                return;
            }
            Boolean bool = (Boolean) ((HashMap) this.LIZ).get(authority);
            if (bool != null && !bool.booleanValue()) {
                return;
            }
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            String threadName = threadCurrentThread.getName();
            if (authority != null) {
                int iHashCode = authority.hashCode();
                if (iHashCode != -845193793) {
                    if (iHashCode != -456066902) {
                        if (iHashCode == 103772132 && authority.equals("media")) {
                            return;
                        }
                    } else if (authority.equals("com.android.calendar")) {
                        return;
                    }
                } else if (authority.equals("com.android.contacts")) {
                    return;
                }
            }
            ContentValues[] contentValuesArr = (ContentValues[]) parcel.createTypedArray(ContentValues.CREATOR);
            Field field = C636202Tl.LIZ;
            boolean z = !HeliosEnvImpl.get().LJI();
            if (contentValuesArr != null && contentValuesArr.length != 0) {
                StringBuilder sb = new StringBuilder("[");
                for (ContentValues contentValues : contentValuesArr) {
                    Field field2 = C636202Tl.LIZ;
                    try {
                        iterableValueSet = contentValues.valueSet();
                        if (iterableValueSet == null) {
                            iterableValueSet = C636202Tl.LIZJ;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.hel2.com.ut.ContentValuesParser", "getValues", "java/lang/Exception", ProfileManager.VERSION);
                        iterableValueSet = C636202Tl.LIZJ;
                    }
                    sb.append("{");
                    for (Map.Entry entry : iterableValueSet) {
                        sb.append((String) entry.getKey());
                        sb.append("=");
                        if (z) {
                            sb.append("*");
                        } else {
                            sb.append(entry.getValue());
                        }
                        sb.append(", ");
                    }
                    sb.append("}");
                }
                sb.append("]");
                string = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            } else {
                string = "[]";
            }
            Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
            LJIIIIZZ("bulkInsert", authority, string, threadName, "Sharing", new Throwable("ContentProvider.bulkInsert"));
        }
    }

    public final boolean LJI(Method method, Parcel parcel, Parcel parcel2) {
        String authority;
        Uri uriLIZIZ = LIZIZ(parcel);
        if (uriLIZIZ == null || (authority = uriLIZIZ.getAuthority()) == null || authority.length() == 0 || ((HashMap) this.LIZ).containsKey(authority) || C1248500iU9.LIZ.LJI.contains(authority)) {
            return false;
        }
        if (C1248860iUj.LIZIZ.containsKey(authority)) {
            HashMap map = new HashMap();
            map.put("parameters", authority);
            return C1247180iS1.LIZ("android.content.IContentProvider", method, parcel2, map);
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String threadName = threadCurrentThread.getName();
        Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
        LJIIIZ("query", authority, threadName, new Throwable("ContentProvider.query"));
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0161, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(java.lang.reflect.Method r18, android.os.Parcel r19, android.os.Parcel r20) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1248640iUN.LIZJ(java.lang.reflect.Method, android.os.Parcel, android.os.Parcel):boolean");
    }

    public static void LJIIIZ(String str, String str2, String str3, Throwable th) {
        if (C1248500iU9.LIZ.LIZ) {
            LJIIIIZZ(str, str2, "", str3, "LinkStart", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    @Override // X.InterfaceC1248570iUG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r11, java.lang.reflect.Method r12, android.os.Parcel r13, android.os.Parcel r14) {
        /*
            r10 = this;
            java.lang.String r1 = "android.content.IContentProvider"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r1)
            r6 = 0
            if (r0 == 0) goto Lce
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = "ApmEvent.createForPerf(name, innerCost)"
            java.lang.String r5 = "CpInterceptor_IContentProvider_"
            r13.setDataPosition(r6)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            r13.enforceInterface(r1)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            java.lang.String r1 = r12.getName()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r1 == 0) goto L6f
            int r0 = r1.hashCode()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            switch(r0) {
                case -1335458389: goto L25;
                case -1183792455: goto L31;
                case -1183618453: goto L3d;
                case -838846263: goto L49;
                case 62085228: goto L55;
                case 107944136: goto L62;
                default: goto L24;
            }     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
        L24:
            goto L6f
        L25:
            java.lang.String r0 = "delete"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r0 == 0) goto L6f
            r10.LJ(r13)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            goto L6f
        L31:
            java.lang.String r0 = "insert"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r0 == 0) goto L6f
            r10.LJFF(r13)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            goto L6f
        L3d:
            java.lang.String r0 = "bulkInsert"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r0 == 0) goto L6f
            r10.LIZLLL(r13)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            goto L6f
        L49:
            java.lang.String r0 = "update"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r0 == 0) goto L6f
            r10.LJII(r13)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            goto L6f
        L55:
            java.lang.String r0 = "applyBatch"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r0 == 0) goto L6f
            boolean r3 = r10.LIZJ(r12, r13, r14)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            goto L70
        L62:
            java.lang.String r0 = "query"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            if (r0 == 0) goto L6f
            boolean r3 = r10.LJI(r12, r13, r14)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> Lb2
            goto L70
        L6f:
            r3 = 0
        L70:
            r13.setDataPosition(r6)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r8
            java.lang.String r2 = r12.getName()
            java.lang.String r2 = O.O.C(r5, r2)
            X.0iSt r0 = X.C1247720iSt.LIZJ(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r4)
            X.C1247580iSf.LIZIZ(r0)
            return r3
        L8b:
            r7 = move-exception
            java.lang.String r3 = "c.b.hel2.bin.im.ContentProviderInterceptor"
            java.lang.String r2 = "needInterceptInner"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb2
            r13.setDataPosition(r6)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r8
            java.lang.String r0 = r12.getName()
            java.lang.String r0 = O.O.C(r5, r0)
            X.0iSt r0 = X.C1247720iSt.LIZJ(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r4)
            X.C1247580iSf.LIZIZ(r0)
            return r6
        Lb2:
            r3 = move-exception
            r13.setDataPosition(r6)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r8
            java.lang.String r0 = r12.getName()
            java.lang.String r0 = O.O.C(r5, r0)
            X.0iSt r0 = X.C1247720iSt.LIZJ(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r4)
            X.C1247580iSf.LIZIZ(r0)
            throw r3
        Lce:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1248640iUN.LIZ(java.lang.String, java.lang.reflect.Method, android.os.Parcel, android.os.Parcel):boolean");
    }

    public static void LJIIIIZZ(String str, String str2, String str3, String str4, String str5, Throwable th) {
        BinderEvent binderEvent = new BinderEvent(null);
        binderEvent.c = str;
        binderEvent.b = str5;
        C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
        Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
        String str6 = c1247950iTG.LIZLLL;
        Intrinsics.checkExpressionValueIsNotNull(str6, "LifecycleMonitor.get().topActivityName");
        binderEvent.d = str6;
        String strLIZJ = c1247950iTG.LIZJ();
        Intrinsics.checkExpressionValueIsNotNull(strLIZJ, "LifecycleMonitor.get().activityStackString");
        binderEvent.e = strLIZJ;
        String message = th.getMessage();
        if (message == null) {
            Intrinsics.throwNpe();
        }
        binderEvent.h = C025Z.LIZIZ(message, th);
        HeliosEnvImpl.get().LJIILLIIL();
        String str7 = "";
        if ("".length() == 0) {
            str7 = "null";
        }
        binderEvent.i = str7;
        binderEvent.f = str4;
        binderEvent.j = str2;
        binderEvent.k = str3;
        int iHashCode = str5.hashCode();
        if (iHashCode != -576091972) {
            if (iHashCode == 368586856 && str5.equals("LinkStart")) {
                binderEvent.l.add(str5);
                C1248540iUD c1248540iUD = C1248500iU9.LIZ;
                binderEvent.n = c1248540iUD.LIZ;
                binderEvent.o = c1248540iUD.LIZIZ;
                binderEvent.p = c1248540iUD.LIZJ;
            }
        } else if (str5.equals("Sharing")) {
            binderEvent.l.add(str5);
            binderEvent.l.add("LinkStart");
            C1248540iUD c1248540iUD2 = C1248500iU9.LIZ;
            binderEvent.n = c1248540iUD2.LIZ;
            binderEvent.o = c1248540iUD2.LIZIZ;
            binderEvent.p = c1248540iUD2.LIZJ;
        }
        binderEvent.f7558m = "provider";
        C1247580iSf.LIZIZ(binderEvent);
    }
}
