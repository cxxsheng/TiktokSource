package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.UCNotesInfo;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381490Eqm implements InterfaceC379210En6<ColorRingModel, ColorRingIdlModel, C381460Eqj> {
    public static final C381490Eqm LIZ = new C381490Eqm();

    @Override // X.InterfaceC379210En6
    public final Class<ColorRingIdlModel> LIZIZ() {
        return ColorRingIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C381460Eqj> LIZJ() {
        return C381460Eqj.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ ColorRingModel LIZ(ColorRingIdlModel colorRingIdlModel) {
        return LJIIIIZZ(colorRingIdlModel);
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C381460Eqj) abstractC380560EpH);
    }

    public static ColorRingModel LJIIIIZZ(ColorRingIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ColorRingModel colorRingModel = new ColorRingModel();
        colorRingModel.copyFrom(from);
        return colorRingModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        ColorRingIdlModel from = (ColorRingIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C381460Eqj c381460Eqj = new C381460Eqj();
        LJI(from, c381460Eqj);
        return c381460Eqj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        ColorRingIdlModel from = (ColorRingIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C381460Eqj c381460Eqj = new C381460Eqj();
        LJI(from, c381460Eqj);
        return c381460Eqj;
    }

    public static ColorRingIdlModel LJII(C381460Eqj from) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(from, "from");
        ColorRingIdlModel colorRingIdlModel = new ColorRingIdlModel();
        colorRingIdlModel.setUid(from.LIZLLL);
        C381500Eqn c381500Eqn = C381500Eqn.LIZ;
        String str = from.LJ;
        final Class<C1760190vnS> cls = C1760190vnS.class;
        c381500Eqn.getClass();
        try {
            objCreateFailure = (List) GsonProvider.CC.get().getGson().fromJson(str, new ParameterizedType(cls) { // from class: X.0Eqo
                public final Class<?> a;

                @Override // java.lang.reflect.ParameterizedType
                public final Type getOwnerType() {
                    return null;
                }

                @Override // java.lang.reflect.ParameterizedType
                public final Type getRawType() {
                    return List.class;
                }

                @Override // java.lang.reflect.ParameterizedType
                public final Type[] getActualTypeArguments() {
                    return new Type[]{this.a};
                }

                {
                    Intrinsics.checkNotNullParameter(cls, "clazz");
                    this.a = cls;
                }
            });
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.rel8", "fjtli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<C1760190vnS> listEmptyList = (List) objCreateFailure;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        colorRingIdlModel.setItems(listEmptyList);
        C381500Eqn c381500Eqn2 = C381500Eqn.LIZ;
        String str2 = from.LJFF;
        c381500Eqn2.getClass();
        colorRingIdlModel.setNotes((UCNotesInfo) C381500Eqn.LIZ(str2, UCNotesInfo.class));
        return colorRingIdlModel;
    }

    public static void LJI(ColorRingIdlModel from, C381460Eqj to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        C381500Eqn c381500Eqn = C381500Eqn.LIZ;
        List<C1760190vnS> items = from.getItems();
        c381500Eqn.getClass();
        String strLIZIZ = C381500Eqn.LIZIZ(items);
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        to.LJ = strLIZIZ;
        to.LJFF = C381500Eqn.LIZIZ(from.getNotes());
    }
}
