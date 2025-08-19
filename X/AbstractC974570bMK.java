package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.preload.PreloadMediator;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import java.util.ArrayList;

/* renamed from: X.0bMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC974570bMK {
    public PreloadTriggerType LIZ;
    public final PreloadMediator LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public abstract void LIZIZ();

    public boolean LIZ() {
        return this.LIZLLL;
    }

    public AbstractC974570bMK() {
        PreloadMediator value = PreloadMediator.LIZJ.getValue();
        this.LIZIZ = value;
        this.LIZLLL = true;
        value.getClass();
        ((ArrayList) value.LIZ).add(this);
    }
}
