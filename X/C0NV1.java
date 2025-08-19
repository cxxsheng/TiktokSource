package X;

import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NV1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV1 {
    public static C0NV4 LIZ(Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        C0NV2 dto = (C0NV2) GsonProtectorUtils.fromJson(new Gson(), module.getData(), C0NV2.class);
        Intrinsics.checkNotNull(dto);
        Intrinsics.checkNotNullParameter(dto, "dto");
        C0NV4 c0nv4 = new C0NV4();
        c0nv4.a = dto.LIZIZ();
        c0nv4.b = dto.LIZ();
        c0nv4.c = dto.LJII();
        c0nv4.d = dto.LJFF();
        c0nv4.e = dto.LJI();
        c0nv4.f = dto.LIZLLL();
        c0nv4.g = dto.LIZJ();
        c0nv4.h = dto.LJ();
        module.getName();
        c0nv4.i = module.getModuleExtra();
        return c0nv4;
    }
}
