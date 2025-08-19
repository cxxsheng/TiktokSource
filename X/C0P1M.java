package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.config.InteractMode;
import com.bytedance.live.livelink.kmp.api.base.config.StreamType;
import com.bytedance.live.livelink.kmp.api.base.rtc.Env;
import com.bytedance.live.livelink.kmp.api.base.video.ViewType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.live.MixedStreamPushMode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0P1M, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P1M {
    public static final /* synthetic */ int LJJJJZI = 0;
    public C0P32 LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LJ;
    public boolean LJII;
    public boolean LJIIJJI;
    public boolean LJJIIJ;
    public String LJJIL;
    public boolean LJJJIL;
    public boolean LJJJJIZL;
    public final boolean LIZLLL = true;
    public final String LJFF = "";
    public final String LJI = "";
    public final int LJIIIIZZ = 18;
    public final String LJIIIZ = "";
    public final MixedStreamPushMode LJIIJ = MixedStreamPushMode.ON_STREAM;
    public final int LJIIL = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public final int LJIILIIL = 10;
    public String LJIILJJIL = "{}";
    public final String LJIILL = "";
    public final String LJIILLIIL = "";
    public final String LJIIZILJ = "";
    public final String LJIJ = "";
    public final String LJIJI = "";
    public final String LJIJJ = "";
    public final StreamType LJIJJLI = StreamType.VIDEO;
    public final Character LJIL = Character.GUEST;
    public final ViewType LJJ = ViewType.SURFACE_VIEW;
    public C0P1X LJJI = C0P1X.LJI;
    public InteractMode LJJIFFI = InteractMode.NORMAL;
    public final boolean LJJII = true;
    public final boolean LJJIII = true;
    public boolean LJJIIJZLJL = true;
    public boolean LJJIIZ = true;
    public final List<Integer> LJJIIZI = new ArrayList();
    public final boolean LJJIJ = true;
    public final boolean LJJIJIIJI = true;
    public final int LJJIJIIJIL = 1000;
    public int LJJIJIL = 5;
    public final C0P1K LJJIJL = new C0P1K();
    public MixStreamType LJJIJLIJ = MixStreamType.NONE;
    public final boolean LJJIZ = true;
    public final boolean LJJJ = true;
    public final Env LJJJI = Env.ENV_PRODUCT;
    public final boolean LJJJJ = true;
    public String LJJJJI = "";
    public final boolean LJJJJJ = true;
    public final boolean LJJJJJL = true;
    public final boolean LJJJJL = true;
    public final boolean LJJJJLI = true;
    public final boolean LJJJJLL = true;
    public final String LJJJJZ = "";

    public final Character LIZIZ() {
        Character character;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "character");
        if (!(objLIZ instanceof Character) || (character = (Character) objLIZ) == null) {
            return this.LJIL;
        }
        return character;
    }

    public final boolean LIZJ() {
        Boolean bool;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "chorusOnlySendPts");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            return bool.booleanValue();
        }
        return this.LJJJJIZL;
    }

    public final boolean LIZLLL() {
        Boolean bool;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "enableStackTraceLog");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final InteractMode LJ() {
        InteractMode interactMode;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "interactMode");
        if (!(objLIZ instanceof InteractMode) || (interactMode = (InteractMode) objLIZ) == null) {
            return this.LJJIFFI;
        }
        return interactMode;
    }

    public final String LJFF() {
        String str;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "mixStreamRtmpUrl");
        if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
            return this.LJ;
        }
        return str;
    }

    public final MixStreamType LJI() {
        MixStreamType mixStreamType;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "mixStreamType");
        if (!(objLIZ instanceof MixStreamType) || (mixStreamType = (MixStreamType) objLIZ) == null) {
            return this.LJJIJLIJ;
        }
        return mixStreamType;
    }

    public final boolean LJII() {
        Boolean bool;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "optServerMixSwitch");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            return bool.booleanValue();
        }
        return this.LJIIJJI;
    }

    public final String LJIIIIZZ() {
        String str;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "rtcAbTestConfig");
        if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
            return this.LJI;
        }
        return str;
    }

    public final int LJIIIZ() {
        Integer num;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "rtcDeliverType");
        if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
            return num.intValue();
        }
        return 0;
    }

    public final String LJIIJ() {
        String str;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "rtcExtInfo");
        if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
            return this.LJIILJJIL;
        }
        return str;
    }

    public final boolean LJIIJJI() {
        Boolean bool;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "singleViewMode");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            return bool.booleanValue();
        }
        return this.LJJJIL;
    }

    public final C0P34 LJIIL() {
        C0P34 c0p34;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "mixerCallBack");
        if (!(objLIZ instanceof C0P34) || (c0p34 = (C0P34) objLIZ) == null) {
            return null;
        }
        return c0p34;
    }

    public final MixedStreamPushMode LJIILIIL() {
        MixedStreamPushMode mixedStreamPushMode;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "targetPushStreamMode");
        if (!(objLIZ instanceof MixedStreamPushMode) || (mixedStreamPushMode = (MixedStreamPushMode) objLIZ) == null) {
            return this.LJIIJ;
        }
        return mixedStreamPushMode;
    }

    public final boolean LJIILJJIL() {
        Boolean bool;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "updateTalkSeiAB");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final C0P1X LJIILL() {
        C0P1X c0p1x;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "videoQuality");
        if (!(objLIZ instanceof C0P1X) || (c0p1x = (C0P1X) objLIZ) == null) {
            return this.LJJI;
        }
        return c0p1x;
    }

    public final boolean LJIILLIIL() {
        if (LJI() != MixStreamType.CLIENT_MIX && LJI() != MixStreamType.RTC_CLIENT_MIX) {
            return false;
        }
        return true;
    }

    public final int LJIJI() {
        Integer num;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "rtcSyncQueueLengthMs");
        if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
            return num.intValue();
        }
        return this.LJIIL;
    }

    public final int LIZ() throws NumberFormatException {
        String strSubstring;
        Object objLIZ = C0P1F.LIZ(this, this.LIZ, "backgroundColor");
        if (!(objLIZ instanceof String) || (strSubstring = (String) objLIZ) == null) {
            strSubstring = this.LJFF;
        }
        int i = 0;
        if (!StringsKt__StringsKt.isBlank(strSubstring)) {
            if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "#", false, 2, null)) {
                strSubstring = strSubstring.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            try {
                CharsKt.checkRadix(16);
                i = Integer.parseInt(strSubstring, 16);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.api.ba.con1.Config", "getBackgroundColorValue", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public final void LJIIZILJ(C0P3T character) {
        Intrinsics.checkNotNullParameter(character, "character");
        C0P1F.LIZIZ(this, this.LIZ, "chorusCharacter", character);
    }

    public final void LJIJ(MixStreamType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJJIJLIJ = type;
        C0P1F.LIZIZ(this, this.LIZ, "mixStreamType", type);
    }
}
