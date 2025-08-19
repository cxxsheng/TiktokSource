package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataState;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0DtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357680DtT extends C357510DtC {
    public final Map<String, Object> LIZJ;
    public final IYaTaInstance LIZLLL;
    public final C0E6Y LJ;
    public final YataState LJFF;

    public final void LIZJ(Object obj, String str) {
        this.LIZJ.put(str, obj);
    }

    public C357680DtT(IYaTaInstance iYaTaInstance, C0E6Y c0e6y, YataState yataState, Strategy strategy) {
        super(c0e6y, strategy);
        this.LIZLLL = iYaTaInstance;
        this.LJ = c0e6y;
        this.LJFF = yataState;
        this.LIZJ = new LinkedHashMap();
    }
}
