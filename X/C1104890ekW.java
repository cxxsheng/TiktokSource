package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104890ekW {
    public static final HashMap<String, ArrayList<IEventTask>> LIZ = new HashMap<>();
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();

    static {
        ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).add(new InterfaceC21684919n2() { // from class: X.0ek9
            @Override // X.InterfaceC21684919n2
            public final boolean LIZIZ(C1104700ekD p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return true;
            }

            @Override // X.InterfaceC21684919n2
            public final boolean LIZ(C1104700ekD p0, String p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                String name = p0.LIZ;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                C1104890ekW.LJIIIZ(name, p0.LIZJ);
                return true;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJI(com.ss.android.ugc.aweme.task.core.api.IEventTask r3) {
        /*
            X.0ekZ r0 = r3.getMModel()
            r3 = 0
            if (r0 == 0) goto L4a
            X.0ekU r2 = r0.LJII()
            if (r2 == 0) goto L4b
            java.lang.String r1 = r2.LIZIZ()
        L11:
            java.lang.String r0 = "log"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
            if (r2 == 0) goto L4d
            X.07mQ r0 = r2.LIZ()
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L4d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r0.iterator()
        L30:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r1.next()
            X.0CZ6 r0 = (X.C0CZ6) r0
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto L46
        L44:
            java.lang.String r0 = ""
        L46:
            r3.add(r0)
            goto L30
        L4a:
            r2 = r3
        L4b:
            r1 = r3
            goto L11
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1104890ekW.LJI(com.ss.android.ugc.aweme.task.core.api.IEventTask):java.util.List");
    }

    public static List LJII(String str) {
        ArrayList arrayList = new ArrayList();
        for (ArrayList<IEventTask> arrayList2 : LIZ.values()) {
            Intrinsics.checkNotNullExpressionValue(arrayList2, "next(...)");
            Iterator<IEventTask> it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                IEventTask next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                IEventTask iEventTask = next;
                List listLJI = LJI(iEventTask);
                if (listLJI != null && ((ArrayList) listLJI).contains(str)) {
                    arrayList.add(iEventTask);
                }
            }
        }
        return arrayList;
    }

    public static boolean LJIIIIZZ(IEventTask iEventTask) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        long jLIZJ;
        boolean z;
        C1104860ekT c1104860ekTLIZ;
        C1104860ekT c1104860ekTLIZ2;
        Long lLIZIZ;
        C1104920ekZ mModel = iEventTask.getMModel();
        if (mModel != null && (c1104860ekTLIZ2 = mModel.LIZ()) != null && (lLIZIZ = c1104860ekTLIZ2.LIZIZ()) != null) {
            jCurrentTimeMillis = lLIZIZ.longValue();
        } else {
            ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
            if (iSpecActUtilLIZIZ != null) {
                jCurrentTimeMillis = iSpecActUtilLIZIZ.getServerTime();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
        }
        ISpecActUtil iSpecActUtilLIZIZ2 = SpecActUtilImpl.LIZIZ();
        if (iSpecActUtilLIZIZ2 != null) {
            jCurrentTimeMillis2 = iSpecActUtilLIZIZ2.getServerTime();
        } else {
            jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
        }
        C1104920ekZ mModel2 = iEventTask.getMModel();
        if (mModel2 != null && (c1104860ekTLIZ = mModel2.LIZ()) != null) {
            jLIZJ = c1104860ekTLIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        if (jCurrentTimeMillis2 <= jCurrentTimeMillis + jLIZJ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is time valid ");
        sb.append(z);
        ALog.i("UGTaskEventManager", StringBuilderCache.release(sb));
        return z;
    }

    public static void LIZIZ(IEventTask iEventTask) {
        List listLJI;
        for (ArrayList<IEventTask> arrayList : LIZ.values()) {
            Intrinsics.checkNotNullExpressionValue(arrayList, "next(...)");
            Iterator<IEventTask> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                IEventTask next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                IEventTask iEventTask2 = next;
                if (Intrinsics.areEqual(iEventTask2, iEventTask) && (listLJI = LJI(iEventTask2)) != null) {
                    LIZIZ.removeAll(listLJI);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success remove event ");
                    sb.append(listLJI);
                    ALog.i("UGTaskEventManager", StringBuilderCache.release(sb));
                }
            }
        }
        String str = "";
        for (Map.Entry<String, ArrayList<IEventTask>> entry : LIZ.entrySet()) {
            String key = entry.getKey();
            Iterator<IEventTask> it2 = entry.getValue().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                IEventTask next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                if (Intrinsics.areEqual(next2, iEventTask)) {
                    ALog.i("UGTaskEventManager", "find task, remove it");
                    it2.remove();
                    str = key;
                    break;
                }
            }
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                break;
            }
        }
        HashMap<String, ArrayList<IEventTask>> map = LIZ;
        ArrayList<IEventTask> arrayList2 = map.get(str);
        if (arrayList2 != null && arrayList2.size() == 0) {
            map.remove(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" is empty, remove it");
            ALog.i("UGTaskEventManager", StringBuilderCache.release(sb2));
        }
    }

    public static void LJIIJ(IEventTask iEventTask, int i) {
        synchronized (iEventTask) {
            iEventTask.setMState(i);
        }
    }

    public static void LIZLLL(C1104920ekZ eventInfo, String source) {
        Iterator<IEventTask> it;
        String strLJIIIIZZ;
        C1104920ekZ mModel;
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        String strLJIIIIZZ2 = eventInfo.LJIIIIZZ();
        HashMap<String, ArrayList<IEventTask>> map = LIZ;
        synchronized (map) {
            if (strLJIIIIZZ2 != null) {
                if (strLJIIIIZZ2.length() != 0) {
                    ArrayList<IEventTask> arrayList = map.get(source);
                    if (arrayList != null && (it = arrayList.iterator()) != null) {
                        while (it.hasNext()) {
                            IEventTask next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            IEventTask iEventTask = next;
                            if (iEventTask != null && (mModel = iEventTask.getMModel()) != null) {
                                strLJIIIIZZ = mModel.LJIIIIZZ();
                            } else {
                                strLJIIIIZZ = null;
                            }
                            if (Intrinsics.areEqual(strLJIIIIZZ, strLJIIIIZZ2)) {
                                List listLJI = LJI(iEventTask);
                                if (listLJI != null) {
                                    LIZIZ.removeAll(listLJI);
                                }
                                LJIIJ(iEventTask, 0);
                                it.remove();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public static IEventTask LJ(String str, String str2) {
        boolean z;
        String strLJIIIIZZ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        HashMap<String, ArrayList<IEventTask>> map = LIZ;
        synchronized (map) {
            ArrayList<IEventTask> arrayList = map.get(str);
            if (arrayList != null) {
                Iterator<IEventTask> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    IEventTask next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    IEventTask iEventTask = next;
                    C1104920ekZ mModel = iEventTask.getMModel();
                    if (mModel != null) {
                        strLJIIIIZZ = mModel.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    if (Intrinsics.areEqual(strLJIIIIZZ, str2)) {
                        return iEventTask;
                    }
                }
            }
            return null;
        }
    }

    public static void LJIIIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            Iterator<String> it = LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), eventName)) {
                    new StringBuilder();
                    ALog.i("UGTaskEventManager", O.C("event name match ", eventName));
                    List listLJII = LJII(eventName);
                    if (!((ArrayList) listLJII).isEmpty()) {
                        Iterator it2 = ((ArrayList) listLJII).iterator();
                        while (it2.hasNext()) {
                            LIZ((IEventTask) it2.next(), eventName, map);
                        }
                    } else {
                        new StringBuilder();
                        ALog.w("UGTaskEventManager", O.C("error when find a task with event name ", eventName));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.co.ato2.eve15", "oesen", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJFF(IEventTask iEventTask, Map map) {
        String strLJIIIIZZ;
        InterfaceC1104900ekX mEventDelegate;
        InterfaceC1104900ekX mEventDelegate2;
        synchronized (iEventTask) {
            StringBuilder sb = StringBuilderCache.get();
            C1104920ekZ mModel = iEventTask.getMModel();
            if (mModel != null) {
                strLJIIIIZZ = mModel.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            sb.append(strLJIIIIZZ);
            sb.append(" finish");
            ALog.i("UGTaskEventManager", StringBuilderCache.release(sb));
            if (iEventTask.getMState() != 2) {
                ALog.i("UGTaskEventManager", "state error");
                return;
            }
            if (iEventTask.getMEventDelegate() == null || ((mEventDelegate2 = iEventTask.getMEventDelegate()) != null && mEventDelegate2.LIZJ(iEventTask))) {
                if (!LJIIIIZZ(iEventTask)) {
                    ALog.i("UGTaskEventManager", "task no valid inner");
                    return;
                }
                LJIIJ(iEventTask, 3);
                if (iEventTask.getMEventDelegate() == null || (mEventDelegate = iEventTask.getMEventDelegate()) == null || !mEventDelegate.LIZLLL(iEventTask)) {
                    C1104330ejc.LIZ(iEventTask, map);
                }
                LIZIZ(iEventTask);
                InterfaceC1104900ekX mEventDelegate3 = iEventTask.getMEventDelegate();
                if (mEventDelegate3 != null) {
                    mEventDelegate3.LIZ();
                }
                return;
            }
            ALog.i("UGTaskEventManager", "task no valid");
        }
    }

    public static IEventTask LIZJ(final C1104920ekZ model, String source, final InterfaceC1104900ekX interfaceC1104900ekX) {
        ArrayList<IEventTask> arrayList;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap<String, ArrayList<IEventTask>> map = LIZ;
        synchronized (map) {
            IEventTask iEventTaskLJ = LJ(source, model.LJIIIIZZ());
            if (iEventTaskLJ != null) {
                iEventTaskLJ.setMModel(model);
                iEventTaskLJ.setMEventDelegate(interfaceC1104900ekX);
                return iEventTaskLJ;
            }
            IEventTask iEventTask = new IEventTask(model, interfaceC1104900ekX) { // from class: X.0ekY
                public int LIZ;
                public C1104920ekZ LIZIZ;
                public InterfaceC1104900ekX LIZJ;

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final InterfaceC1104900ekX getMEventDelegate() {
                    return this.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final C1104920ekZ getMModel() {
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final int getMState() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final void pause() {
                    List listLJI = C1104890ekW.LJI(this);
                    if (listLJI != null) {
                        C1104890ekW.LIZIZ.removeAll(listLJI);
                    }
                    C1104890ekW.LJIIJ(this, 0);
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final void start() {
                    List listLJI = C1104890ekW.LJI(this);
                    if (listLJI != null) {
                        C1104890ekW.LIZIZ.addAll(listLJI);
                    }
                    C1104890ekW.LJIIJ(this, 2);
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final void stop() {
                    List listLJI = C1104890ekW.LJI(this);
                    if (listLJI != null) {
                        C1104890ekW.LIZIZ.removeAll(listLJI);
                    }
                    C1104890ekW.LJIIJ(this, 0);
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final void setMEventDelegate(InterfaceC1104900ekX interfaceC1104900ekX2) {
                    this.LIZJ = interfaceC1104900ekX2;
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final void setMModel(C1104920ekZ c1104920ekZ) {
                    this.LIZIZ = c1104920ekZ;
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IEventTask
                public final void setMState(int i) {
                    this.LIZ = i;
                }

                {
                    this.LIZIZ = model;
                    this.LIZJ = interfaceC1104900ekX;
                }
            };
            if (map.containsKey(source)) {
                arrayList = map.get(source);
                if (arrayList != null) {
                }
                return iEventTask;
            }
            arrayList = new ArrayList<>();
            map.put(source, arrayList);
            arrayList.add(iEventTask);
            return iEventTask;
        }
    }

    public static void LIZ(IEventTask iEventTask, String str, Map map) {
        C1104870ekU c1104870ekULJII;
        C2004307mQ c2004307mQLIZ;
        List<C0CZ6> listLIZ;
        String strLIZIZ;
        Set<String> setKeySet;
        Object obj;
        InterfaceC1104900ekX mEventDelegate;
        if (iEventTask.getMEventDelegate() != null && (mEventDelegate = iEventTask.getMEventDelegate()) != null && mEventDelegate.LJ()) {
            InterfaceC1104900ekX mEventDelegate2 = iEventTask.getMEventDelegate();
            if (mEventDelegate2 != null && mEventDelegate2.LIZIZ(iEventTask, str, map)) {
                LJFF(iEventTask, map);
                return;
            } else {
                ALog.i("UGTaskEventManager", "delegate not match event");
                return;
            }
        }
        C1104920ekZ mModel = iEventTask.getMModel();
        if (mModel == null || (c1104870ekULJII = mModel.LJII()) == null || (c2004307mQLIZ = c1104870ekULJII.LIZ()) == null || (listLIZ = c2004307mQLIZ.LIZ()) == null) {
            return;
        }
        for (C0CZ6 c0cz6 : listLIZ) {
            if (c0cz6 != null) {
                strLIZIZ = c0cz6.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ, str)) {
                int iLIZ = c0cz6.LIZ();
                if (iLIZ != 0) {
                    if (iLIZ == 1) {
                        LJFF(iEventTask, map);
                    }
                } else {
                    Map<String, Object> mapLIZJ = c0cz6.LIZJ();
                    if (mapLIZJ != null && (setKeySet = mapLIZJ.keySet()) != null) {
                        boolean z = true;
                        for (String str2 : setKeySet) {
                            if (map != null) {
                                obj = map.get(str2);
                            } else {
                                obj = null;
                            }
                            if (!Intrinsics.areEqual(obj, mapLIZJ.get(str2))) {
                                z = false;
                            }
                        }
                        if (z) {
                        }
                    }
                    LJFF(iEventTask, map);
                }
            }
        }
    }
}
