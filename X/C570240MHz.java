package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0MHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570240MHz implements DI {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final InjectionAware a;
    public final Map<Long, List<C0MI0>> b;
    public final Map<Long, List<C0MI0>> c;
    public final Long d;
    public final ReadOnlyProperty e;

    public static String LIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "end" : "join" : "start";
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C570240MHz.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public C570240MHz(InjectionAware injectionAware) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        if (uid != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
        } else {
            longOrNull = null;
        }
        this.d = longOrNull;
        this.e = injectionAware.LJI(this, ListLogicApi.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0255 A[PHI: r3
      0x0255: PHI (r3v1 java.util.ArrayList) = (r3v0 java.util.ArrayList), (r3v11 java.util.ArrayList), (r3v11 java.util.ArrayList) binds: [B:47:0x016c, B:49:0x0172, B:51:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r21) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C570240MHz.LIZJ(com.bytedance.im.core.model.Message):void");
    }

    public static void LIZIZ(C0MI0 c0mi0, boolean z) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        String str;
        Long l = c0mi0.LJFF;
        long jLongValue4 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = c0mi0.LJ;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j = jLongValue - jLongValue2;
        Long l3 = c0mi0.LJFF;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = 0;
        }
        Long l4 = c0mi0.LIZJ;
        if (l4 != null) {
            jLongValue4 = l4.longValue();
        }
        long j2 = jLongValue3 - jLongValue4;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action", LIZ(c0mi0.LIZ));
        c1849320y7D.LJI(c0mi0.LIZJ, "req_time");
        c1849320y7D.LJI(c0mi0.LIZLLL, "req_receive_time");
        c1849320y7D.LJI(c0mi0.LJ, "msg_upd_time");
        c1849320y7D.LJI(c0mi0.LJFF, "msg_upd_receive_time");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7D.LJJIFFI("is_timeout", str);
        c1849320y7D.LJIJJLI(j, "msg_upd_duration");
        c1849320y7D.LJIJJLI(j2, "total_duration");
        C1866710yZG.LJFF("im_mix_photo_push_dur", c1849320y7D.builder());
    }

    public final void LIZLLL(int i, ShootTogetherResponse response) {
        Long lLIZ;
        List<C0MI0> arrayList;
        Long l;
        Long lLIZIZ;
        Long l2;
        Long lLIZIZ2;
        Long lLIZ2;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LJJLIIIJLJLI() == null) {
            return;
        }
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        boolean z = false;
        while (true) {
            lLIZ = null;
            Map map = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            List list = (List) entry.getValue();
            long jLongValue = ((Number) entry.getKey()).longValue();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C0MI0 c0mi0 = (C0MI0) it2.next();
                Long l3 = c0mi0.LJFF;
                if (l3 != null && PlatformAbility.LIZIZ.getGold().getServerTime() - l3.longValue() <= 30000) {
                    Long lLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                    if (lLJJLIIIJLJLI != null && lLJJLIIIJLJLI.longValue() == jLongValue && i == c0mi0.LIZ && c0mi0.LIZIZ >= 1) {
                        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("client map match success msgId: ");
                        sb.append(response.LJJLIIIJLJLI());
                        sb.append(" action: ");
                        sb.append(LIZ(i));
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), map);
                        int i2 = c0mi0.LIZ;
                        int i3 = c0mi0.LIZIZ;
                        C0MHA c0mhaLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
                        if (c0mhaLJJLIIIJLLLLLLLZ != null) {
                            l2 = c0mhaLJJLIIIJLLLLLLLZ.LIZJ;
                        } else {
                            l2 = null;
                        }
                        C0MHA c0mhaLJJLIIIJLLLLLLLZ2 = response.LJJLIIIJLLLLLLLZ();
                        if (c0mhaLJJLIIIJLLLLLLLZ2 != null) {
                            lLIZIZ2 = c0mhaLJJLIIIJLLLLLLLZ2.LIZIZ();
                        } else {
                            lLIZIZ2 = null;
                        }
                        C0MHA c0mhaLJJLIIIJLLLLLLLZ3 = response.LJJLIIIJLLLLLLLZ();
                        if (c0mhaLJJLIIIJLLLLLLLZ3 != null) {
                            lLIZ2 = c0mhaLJJLIIIJLLLLLLLZ3.LIZ();
                        } else {
                            lLIZ2 = null;
                        }
                        LIZIZ(new C0MI0(i2, i3, l2, lLIZIZ2, lLIZ2, c0mi0.LJFF), false);
                        it2.remove();
                        z = true;
                    } else {
                        Long lLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
                        if (lLJJLIIIJLJLI2 != null && lLJJLIIIJLJLI2.longValue() == jLongValue) {
                            it2.remove();
                        }
                    }
                } else {
                    IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("client map time out msgId: ");
                    sb2.append(response.LJJLIIIJLJLI());
                    sb2.append(" action: ");
                    sb2.append(LIZ(i));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), map);
                    it2.remove();
                }
                map = null;
            }
            if (list.isEmpty()) {
                it.remove();
            }
        }
        if (!z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("server map record msgId: ");
            sb3.append(response.LJJLIIIJLJLI());
            sb3.append(" action: ");
            sb3.append(LIZ(i));
            IMLog.LIZIZ("ShootTogetherTimeCostMobManager", StringBuilderCache.release(sb3));
            if (this.b.containsKey(response.LJJLIIIJLJLI())) {
                arrayList = (List) ((LinkedHashMap) this.b).get(response.LJJLIIIJLJLI());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
            } else {
                arrayList = new ArrayList<>();
            }
            C0MHA c0mhaLJJLIIIJLLLLLLLZ4 = response.LJJLIIIJLLLLLLLZ();
            if (c0mhaLJJLIIIJLLLLLLLZ4 != null) {
                l = c0mhaLJJLIIIJLLLLLLLZ4.LIZJ;
            } else {
                l = null;
            }
            C0MHA c0mhaLJJLIIIJLLLLLLLZ5 = response.LJJLIIIJLLLLLLLZ();
            if (c0mhaLJJLIIIJLLLLLLLZ5 != null) {
                lLIZIZ = c0mhaLJJLIIIJLLLLLLLZ5.LIZIZ();
            } else {
                lLIZIZ = null;
            }
            C0MHA c0mhaLJJLIIIJLLLLLLLZ6 = response.LJJLIIIJLLLLLLLZ();
            if (c0mhaLJJLIIIJLLLLLLLZ6 != null) {
                lLIZ = c0mhaLJJLIIIJLLLLLLLZ6.LIZ();
            }
            arrayList.add(new C0MI0(i, 1, l, lLIZIZ, lLIZ, null, 32));
            Map<Long, List<C0MI0>> map2 = this.b;
            Long lLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
            Intrinsics.checkNotNull(lLJJLIIIJLJLI3);
            map2.put(lLJJLIIIJLJLI3, arrayList);
        }
    }
}
