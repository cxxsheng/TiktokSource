package X;

import com.bytedance.android.live.browser.jsbridge.base.HandlePkNativeViewResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C172Y extends C17NC<C172Z, HandlePkNativeViewResultModel> {
    public final InterfaceC20901816k1 a;
    public final C172M b;
    public final InterfaceC210062172b c;
    public final C21247817yj d;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.d;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        List<String> listLIZ;
        InterfaceC20901816k1 interfaceC20901816k1;
        C172Z param = (C172Z) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(param.getType());
        sb.append(", data: ");
        sb.append(param.getData());
        C21223317um.LIZJ(4, "xuzr", StringBuilderCache.release(sb), null);
        if (C20956516sq.LIZ.LIZ()) {
            finishWithSuccess();
            return;
        }
        C172M c172mP0 = this.b;
        if (c172mP0 == null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.a;
            if (interfaceC20901816k12 != null) {
                c172mP0 = interfaceC20901816k12.p0();
            } else {
                c172mP0 = null;
            }
        }
        if (param.getType() == 1) {
            List<String> listLIZ2 = C210061172a.LIZ(param);
            if (listLIZ2 != null) {
                for (String str : listLIZ2) {
                    if (c172mP0 != null) {
                        c172mP0.G6(str);
                    }
                }
            }
        } else if (param.getType() == 2 && (listLIZ = C210061172a.LIZ(param)) != null) {
            for (String str2 : listLIZ) {
                if (c172mP0 != null) {
                    c172mP0.H6(str2);
                }
            }
        }
        InterfaceC210062172b interfaceC210062172bC0 = this.c;
        if (interfaceC210062172bC0 != null || ((interfaceC20901816k1 = this.a) != null && (interfaceC210062172bC0 = interfaceC20901816k1.c0()) != null)) {
            interfaceC210062172bC0.LIZ(param.getPlay_widget_type(), C210061172a.LIZ(param));
        }
        HandlePkNativeViewResultModel handlePkNativeViewResultModel = new HandlePkNativeViewResultModel();
        handlePkNativeViewResultModel.LIZ(HandlePkNativeViewResultModel.Code.Success);
        finishWithResult(handlePkNativeViewResultModel);
    }

    public C172Y(InterfaceC20901816k1 interfaceC20901816k1, C172M c172m, C20974316vi c20974316vi, int i) {
        c172m = (i & 2) != 0 ? null : c172m;
        c20974316vi = (i & 4) != 0 ? null : c20974316vi;
        this.a = interfaceC20901816k1;
        this.b = c172m;
        this.c = c20974316vi;
        C172Z.LJJIFFI.getClass();
        this.d = C17TD.LJ;
    }
}
