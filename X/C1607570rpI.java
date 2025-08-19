package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0rpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607570rpI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(DataCenter dataCenter) {
        List<VSMsgBoardDress> listLIZ;
        C1607840rpj c1607840rpjLJIIIIZZ = LJIIIIZZ(dataCenter);
        List<VSMsgBoardDress> listLIZJ = null;
        if (c1607840rpjLJIIIIZZ != null) {
            listLIZ = c1607840rpjLJIIIIZZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (CollectionUtils.isEmpty(listLIZ)) {
            C1607840rpj c1607840rpjLJIIIIZZ2 = LJIIIIZZ(dataCenter);
            if (c1607840rpjLJIIIIZZ2 != null) {
                listLIZJ = c1607840rpjLJIIIIZZ2.LIZJ();
            }
            if (CollectionUtils.isEmpty(listLIZJ)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[PHI: r1
      0x0030: PHI (r1v8 X.0rpf) = (r1v3 X.0rpf), (r1v10 X.0rpf) binds: [B:17:0x002e, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(com.bytedance.ies.sdk.widgets.DataCenter r3) {
        /*
            X.06n6 r0 = X.C1756906nc.LIZJ()
            r2 = 0
            if (r0 == 0) goto L52
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r0 = r0.LJFF(r3)
            if (r0 == 0) goto L52
            X.06ep r1 = r0.sl1()
        L11:
            boolean r0 = r1 instanceof X.InterfaceC1702406ep
            if (r0 == 0) goto L1f
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r1.getValue()
            X.0rpf r1 = (X.InterfaceC1607800rpf) r1
            if (r1 != 0) goto L30
        L1f:
            r0 = 0
            X.07JV r0 = X.AnonymousClass0701.LJIJI(r3, r0)
            if (r0 == 0) goto L50
            X.0rpf r1 = r0.LJJI()
        L2a:
            boolean r0 = r1 instanceof X.InterfaceC1607800rpf
            if (r0 == 0) goto L4d
            if (r1 == 0) goto L4e
        L30:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r1.getRoom()
            if (r0 == 0) goto L4e
            java.lang.String r0 = r0.getIdStr()
        L3a:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L54
            if (r1 == 0) goto L4c
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r1.getRoom()
            if (r0 == 0) goto L4c
            java.lang.String r2 = r0.getIdStr()
        L4c:
            return r2
        L4d:
            r1 = r2
        L4e:
            r0 = r2
            goto L3a
        L50:
            r1 = r2
            goto L2a
        L52:
            r1 = r2
            goto L11
        L54:
            if (r1 == 0) goto L5e
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r1.getEpisode()
            if (r0 == 0) goto L5e
            java.lang.String r2 = r0.idStr
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607570rpI.LJFF(com.bytedance.ies.sdk.widgets.DataCenter):java.lang.String");
    }

    public static C1607840rpj LJIIIIZZ(DataCenter dataCenter) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        InterfaceC1607800rpf interfaceC1607800rpfLJJI;
        String strSe0;
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(dataCenter)) != null) {
            interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if (!(interfaceC1702406epSl1 instanceof InterfaceC1702406ep) || interfaceC1702406epSl1 == null || (interfaceC1607800rpfLJJI = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) == null) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI != null) {
                interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
            } else {
                interfaceC1607800rpfLJJI = null;
            }
            if (!(interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf)) {
                interfaceC1607800rpfLJJI = null;
            }
        }
        try {
            Gson gson = GsonHelper.get();
            if (interfaceC1607800rpfLJJI == null || (strSe0 = interfaceC1607800rpfLJJI.Se0()) == null) {
                strSe0 = "";
            }
            return (C1607840rpj) gson.fromJson(strSe0, C1607840rpj.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.uti.vsm", "gpai1skid", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static VSMsgBoardDress LJ(DataCenter dataCenter, String dressId) {
        List<VSMsgBoardDress> listLIZ;
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        C1607840rpj c1607840rpjLJIIIIZZ = LJIIIIZZ(dataCenter);
        Object obj = null;
        if (c1607840rpjLJIIIIZZ == null || (listLIZ = c1607840rpjLJIIIIZZ.LIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(String.valueOf(((VSMsgBoardDress) next).dressId), dressId)) {
                obj = next;
                break;
            }
        }
        return (VSMsgBoardDress) obj;
    }

    public static VSMsgBoardDress LJIIIZ(DataCenter dataCenter, String dressId) {
        List<VSMsgBoardDress> listLIZJ;
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        C1607840rpj c1607840rpjLJIIIIZZ = LJIIIIZZ(dataCenter);
        Object obj = null;
        if (c1607840rpjLJIIIIZZ == null || (listLIZJ = c1607840rpjLJIIIIZZ.LIZJ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(String.valueOf(((VSMsgBoardDress) next).dressId), dressId)) {
                obj = next;
                break;
            }
        }
        return (VSMsgBoardDress) obj;
    }

    public static int LJIIJ(int i, String str) {
        if (str != null && str.length() != 0) {
            try {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(str);
                    str = StringBuilderCache.release(sb);
                }
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.uti.vsm", "tcolint3", "java/lang/Exception", ProfileManager.VERSION);
                return i;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.ies.sdk.widgets.DataCenter r6, java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            X.0rpj r5 = LJIIIIZZ(r6)
            r4 = 0
            if (r5 == 0) goto L6d
            java.util.List r0 = r5.LIZ()
            if (r0 == 0) goto L44
            java.util.Iterator r3 = r0.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress r0 = (com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress) r0
            long r0 = r0.dressId
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L19
        L32:
            com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress r2 = (com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress) r2
            if (r2 == 0) goto L44
            r4 = r2
        L37:
            long r0 = r4.entityId
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L3d:
            boolean r0 = LIZJ(r6, r0)
            return r0
        L42:
            r2 = r4
            goto L32
        L44:
            java.util.List r0 = r5.LIZJ()
            if (r0 == 0) goto L6d
            java.util.Iterator r3 = r0.iterator()
        L4e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress r0 = (com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress) r0
            long r0 = r0.dressId
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L4e
            r4 = r2
        L68:
            com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress r4 = (com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress) r4
            if (r4 == 0) goto L6d
            goto L37
        L6d:
            java.lang.String r0 = ""
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607570rpI.LIZ(com.bytedance.ies.sdk.widgets.DataCenter, java.lang.String):boolean");
    }

    public static boolean LIZIZ(VSMsgBoardDress vSMsgBoardDress, DataCenter dataCenter) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        InterfaceC1607800rpf interfaceC1607800rpf;
        ReplayDataContext replayDataContextLJFF;
        if (vSMsgBoardDress != null && vSMsgBoardDress.entityId > 0 && !vSMsgBoardDress.isFree()) {
            InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
            InterfaceC1607800rpf interfaceC1607800rpfLJJI = null;
            if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(dataCenter)) != null) {
                interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
            } else {
                interfaceC1702406epSl1 = null;
            }
            if ((interfaceC1702406epSl1 instanceof InterfaceC1702406ep) && interfaceC1702406epSl1 != null && (interfaceC1607800rpf = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) != null) {
                interfaceC1607800rpfLJJI = interfaceC1607800rpf;
            } else {
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
                if (c07jvLJIJI != null) {
                    interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
                }
                if (!(interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf) || interfaceC1607800rpfLJJI == null) {
                    return false;
                }
            }
            Set<String> setMh1 = interfaceC1607800rpfLJJI.mh1();
            if (setMh1 == null || !CollectionsKt___CollectionsKt.contains(setMh1, Long.valueOf(vSMsgBoardDress.entityId).toString())) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZJ(DataCenter dataCenter, String str) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        InterfaceC1607800rpf interfaceC1607800rpf;
        ReplayDataContext replayDataContextLJFF;
        if (!TextUtils.isEmpty(str)) {
            InterfaceC1607800rpf interfaceC1607800rpfLJJI = null;
            if (!StringsKt__StringsJVMKt.equals$default(str, "0", false, 2, null) && !StringsKt__StringsJVMKt.equals$default(str, GeckoXAdapter.INVALID_BUCKET_ID, false, 2, null)) {
                InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
                if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(null)) != null) {
                    interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
                } else {
                    interfaceC1702406epSl1 = null;
                }
                if ((interfaceC1702406epSl1 instanceof InterfaceC1702406ep) && interfaceC1702406epSl1 != null && (interfaceC1607800rpf = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) != null) {
                    interfaceC1607800rpfLJJI = interfaceC1607800rpf;
                } else {
                    C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
                    if (c07jvLJIJI != null) {
                        interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
                    }
                    if (!(interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf) || interfaceC1607800rpfLJJI == null) {
                        return false;
                    }
                }
                Set<String> setMh1 = interfaceC1607800rpfLJJI.mh1();
                if (setMh1 == null || !CollectionsKt___CollectionsKt.contains(setMh1, str)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String LJI(DataCenter dataCenter, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return "";
        }
        HashMap<String, String> mapLIZ = AnonymousClass0731.LJJI.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1696306dq.LIZ().getCurrentUserId());
        sb.append('_');
        sb.append(LJFF(dataCenter));
        String str = mapLIZ.get(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str) || !LIZ(dataCenter, str) || str == null) {
            return "";
        }
        return str;
    }

    public static String LJII(DataCenter dataCenter, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return "";
        }
        HashMap<String, String> mapLIZ = AnonymousClass0731.LJJ.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1696306dq.LIZ().getCurrentUserId());
        sb.append('_');
        sb.append(LJFF(dataCenter));
        String str = mapLIZ.get(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str) || !LIZ(dataCenter, str) || str == null) {
            return "";
        }
        return str;
    }
}
