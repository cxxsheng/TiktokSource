package X;

import android.graphics.Path;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366261HdF implements InterfaceC2366351HdO, InterfaceC2366281HdH {
    public final Path LIZ = new Path();
    public final LottieDrawable LIZIZ;
    public final C2366751He2 LIZJ;
    public boolean LIZLLL;
    public C2366271HdG LJ;

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LIZLLL = false;
        this.LIZIZ.invalidateSelf();
    }

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        if (this.LIZLLL) {
            return this.LIZ;
        }
        this.LIZ.reset();
        this.LIZ.set(LJ());
        this.LIZ.setFillType(Path.FillType.EVEN_ODD);
        C2367381Hf3.LIZIZ(this.LIZ, this.LJ);
        this.LIZLLL = true;
        return this.LIZ;
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                InterfaceC2366391HdS interfaceC2366391HdS = (InterfaceC2366391HdS) arrayList.get(i);
                if (interfaceC2366391HdS instanceof C2366271HdG) {
                    C2366271HdG c2366271HdG = (C2366271HdG) interfaceC2366391HdS;
                    if (c2366271HdG.LIZIZ == ShapeTrimPath.Type.Simultaneously) {
                        this.LJ = c2366271HdG;
                        c2366271HdG.LIZ(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public C2366261HdF(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2366121Hd1 c2366121Hd1) {
        c2366121Hd1.getClass();
        this.LIZIZ = lottieDrawable;
        AbstractC2367101Heb<C2219731BnU, Path> abstractC2367101HebLIZ = c2366121Hd1.LIZJ.LIZ();
        this.LIZJ = (C2366751He2) abstractC2367101HebLIZ;
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        abstractC2367101HebLIZ.LIZ(this);
    }
}
