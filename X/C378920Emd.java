package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.bizinfo.BizInfoImUserConverter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.LocalizeImBizInfoEntity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Emd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378920Emd implements InterfaceC378950Emg<LocalizeImBizInfoEntity> {
    public static final C378920Emd LIZ = new C378920Emd();

    @Override // X.InterfaceC378950Emg
    public final String LIZLLL() {
        return "im_biz_info";
    }

    @Override // X.InterfaceC378950Emg
    public final InterfaceC381160EqF<LocalizeImBizInfoEntity> LIZIZ() {
        return new InterfaceC381160EqF<LocalizeImBizInfoEntity>() { // from class: X.0EqA
            @Override // X.InterfaceC381160EqF
            public final String getDataType() {
                return "im_biz_info";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
            @Override // X.InterfaceC381160EqF
            public final C381150EqE<LocalizeImBizInfoEntity> LIZ(C381170EqG param) {
                ?? EmptyMap;
                Intrinsics.checkNotNullParameter(param, "param");
                C376310EiQ c376310EiQ = new C376310EiQ(param.LIZ);
                LocalizeImBizInfoEntity.Companion.getClass();
                InterfaceC378160ElP interfaceC378160ElPLIZ = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class));
                C377860Ekv c377860Ekv = new C377860Ekv("pack");
                C381080Eq7 c381080Eq7 = param.LIZIZ;
                c377860Ekv.LIZJ = c381080Eq7.LIZJ;
                c377860Ekv.LIZLLL = c381080Eq7.LIZIZ;
                C378090ElI c378090ElI = (C378090ElI) interfaceC378160ElPLIZ.LJI(c376310EiQ, c377860Ekv).commit();
                if (c378090ElI.LIZIZ()) {
                    List list = (List) c378090ElI.LIZ;
                    if (list != null) {
                        EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                        for (Object obj : list) {
                            String uid = ((LocalizeImBizInfoEntity) obj).getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            EmptyMap.put(uid, obj);
                        }
                    } else {
                        EmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    return C381140EqD.LIZIZ(EmptyMap);
                }
                return C381140EqD.LIZ(c378090ElI.LIZ());
            }
        };
    }

    @Override // X.InterfaceC378950Emg
    public final InterfaceC378480Elv<LocalizeImBizInfoEntity> LIZJ() {
        return new InterfaceC378480Elv<LocalizeImBizInfoEntity>() { // from class: X.0Ema
            public static final String LIZIZ = "im_biz_info";

            @Override // X.InterfaceC378830EmU
            public final String getDataType() {
                return LIZIZ;
            }

            @Override // X.InterfaceC378480Elv
            public final void LIZ(IMUser to) {
                Intrinsics.checkNotNullParameter(to, "to");
            }

            @Override // X.InterfaceC378830EmU
            public final Object LIZIZ(Object from, IMUser iMUser) {
                IMUser to = iMUser;
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                if (!(from instanceof LocalizeImBizInfoEntity)) {
                    Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not LocalizeUserEntity"));
                    Result.m1866constructorimpl(objCreateFailure);
                    return objCreateFailure;
                }
                Lazy lazy = BizInfoImUserConverter.LIZ;
                LocalizeImBizInfoEntity from2 = (LocalizeImBizInfoEntity) from;
                Intrinsics.checkNotNullParameter(from2, "from");
                InterfaceC378880EmZ interfaceC378880EmZ = (InterfaceC378880EmZ) BizInfoImUserConverter.LIZ.getValue();
                if (interfaceC378880EmZ != null) {
                    interfaceC378880EmZ.LIZIZ(to, from2);
                }
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                return unit;
            }
        };
    }

    @Override // X.InterfaceC378950Emg
    public final C380490EpA LJ() {
        return new C380490EpA(false, true);
    }

    @Override // X.InterfaceC378950Emg
    public final JsonObject LIZ(IMUser from) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(from, "from");
        LocalizeImBizInfoEntity localizeImBizInfoEntity = new LocalizeImBizInfoEntity();
        BizInfoImUserConverter.LIZ(from, localizeImBizInfoEntity);
        Object obj = null;
        try {
            JsonElement jsonElement = GsonUtil.toJsonElement(localizeImBizInfoEntity);
            if (jsonElement instanceof JsonObject) {
                objCreateFailure = (JsonObject) jsonElement;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.bizinfo.IMBizInfoIMUserDataSource", "disassembleForReportDiff", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }
}
