package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;

/* renamed from: X.0rKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1588420rKP {
    public boolean LIZ;
    public long LIZIZ;
    public PSMessageAction LIZJ = PSMessageAction.UNKNOW;
    public InterfaceC1590650rO0 LIZLLL;
    public Long LJ;
    public String LJFF;
    public Long LJI;

    public abstract InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> LIZIZ();

    public abstract IPublicAreaCommon LIZJ();

    public long LIZLLL() {
        return 0L;
    }

    public boolean LJ() {
        return false;
    }

    public abstract PublicScreenConfig$MessageModelType LJFF();

    public abstract IBaseUser LJI();

    public boolean LJII() {
        return false;
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public boolean LJIIIZ() {
        return false;
    }

    public DisplayTimeRecorder LJIIJ() {
        return null;
    }

    public PSMessageAction LIZ() {
        return this.LIZJ;
    }
}
