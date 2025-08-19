package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Emf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378940Emf implements InterfaceC378950Emg<LocalizeUserEntity> {
    public static final C378940Emf LIZ = new C378940Emf();

    @Override // X.InterfaceC378950Emg
    public final String LIZLLL() {
        return "user";
    }

    @Override // X.InterfaceC378950Emg
    public final InterfaceC381160EqF<LocalizeUserEntity> LIZIZ() {
        return new InterfaceC381160EqF<LocalizeUserEntity>() { // from class: X.0Eq9
            @Override // X.InterfaceC381160EqF
            public final String getDataType() {
                return "user_detail";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r3v7, types: [java.util.HashMap, java.util.LinkedHashMap] */
            @Override // X.InterfaceC381160EqF
            public final C381150EqE<LocalizeUserEntity> LIZ(C381170EqG param) {
                C378090ElI c378090ElILIZIZ;
                ?? EmptyMap;
                ?? EmptyMap2;
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.LIZJ) {
                    c378090ElILIZIZ = LIZIZ(new C377770Ekm(new C378280Elb("sec_uid", param.LIZ), null), param.LIZIZ);
                } else {
                    c378090ElILIZIZ = LIZIZ(new C376310EiQ(param.LIZ), param.LIZIZ);
                }
                if (!c378090ElILIZIZ.LIZIZ()) {
                    return C381140EqD.LIZ(c378090ElILIZIZ.LIZ());
                }
                if (param.LIZJ && param.LIZLLL) {
                    List list = (List) c378090ElILIZIZ.LIZ;
                    if (list != null) {
                        EmptyMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                        for (Object obj : list) {
                            String secUidValue = ((LocalizeUserEntity) obj).getSecUidValue();
                            if (secUidValue == null) {
                                secUidValue = "";
                            }
                            EmptyMap2.put(secUidValue, obj);
                        }
                    } else {
                        EmptyMap2 = MapsKt__MapsKt.emptyMap();
                    }
                    List<String> list2 = param.LIZ;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Object obj2 = EmptyMap2.get(it.next());
                        if (obj2 != null) {
                            arrayList.add(obj2);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        LocalizeUserEntity localizeUserEntity = (LocalizeUserEntity) it2.next();
                        String uidValue = localizeUserEntity.getUidValue();
                        if (uidValue == null) {
                            uidValue = "";
                        }
                        linkedHashMap.put(uidValue, localizeUserEntity);
                    }
                    return C381140EqD.LIZIZ(linkedHashMap);
                }
                List list3 = (List) c378090ElILIZIZ.LIZ;
                if (list3 != null) {
                    EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
                    for (Object obj3 : list3) {
                        String uidValue2 = ((LocalizeUserEntity) obj3).getUidValue();
                        if (uidValue2 == null) {
                            uidValue2 = "";
                        }
                        EmptyMap.put(uidValue2, obj3);
                    }
                } else {
                    EmptyMap = MapsKt__MapsKt.emptyMap();
                }
                return C381140EqD.LIZIZ(EmptyMap);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static C378090ElI LIZIZ(AbstractC377830Eks abstractC377830Eks, C381080Eq7 packEndConfig) {
                LocalizeUserEntity.Companion.getClass();
                InterfaceC378160ElP interfaceC378160ElPLIZ = C378230ElW.LIZ();
                Intrinsics.checkNotNullParameter(packEndConfig, "packEndConfig");
                C377860Ekv c377860Ekv = new C377860Ekv("pack");
                c377860Ekv.LIZJ = packEndConfig.LIZJ;
                c377860Ekv.LIZLLL = packEndConfig.LIZIZ;
                return (C378090ElI) interfaceC378160ElPLIZ.LJI(abstractC377830Eks, c377860Ekv).commit();
            }
        };
    }

    @Override // X.InterfaceC378950Emg
    public final InterfaceC378480Elv<LocalizeUserEntity> LIZJ() {
        return C381590Eqw.LIZ;
    }

    @Override // X.InterfaceC378950Emg
    public final C380490EpA LJ() {
        return new C380490EpA(false, true);
    }

    @Override // X.InterfaceC378950Emg
    public final JsonObject LIZ(IMUser from) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(from, "from");
        LocalizeUserEntity localizeUserEntity = new LocalizeUserEntity();
        C381590Eqw.LIZJ(from, localizeUserEntity);
        Object obj = null;
        try {
            JsonElement jsonElement = GsonUtil.toJsonElement(localizeUserEntity);
            if (jsonElement instanceof JsonObject) {
                objCreateFailure = (JsonObject) jsonElement;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.us.UserDetailIMUserDataElementSource", "disassembleForReportDiff", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }
}
