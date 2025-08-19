package X;

import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAnchorWindowManager;
import com.bytedance.android.livesdk.interactivity.medialink.widget.mixer.MediaLinkSeiCreator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17IU, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17IU implements InterfaceC641520OzD {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC21052117Js LIZ;
    public final InterfaceC21048517Ii LIZIZ;
    public InterfaceC20972916vU LJI;
    public boolean LJII;
    public final HashMap<String, Boolean> LIZJ = new HashMap<>();
    public String LJFF = "";
    public final MediaLinkSeiCreator LIZLLL = new MediaLinkSeiCreator();
    public String LJ = String.valueOf(C21047817Ib.LIZIZ());

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0257 A[Catch: JSONException -> 0x034f, TryCatch #0 {JSONException -> 0x034f, blocks: (B:86:0x01f6, B:89:0x021c, B:91:0x0224, B:93:0x022a, B:96:0x0235, B:98:0x023b, B:100:0x024f, B:104:0x0257, B:106:0x0266, B:107:0x027a, B:109:0x0280, B:111:0x028a, B:113:0x02a4, B:117:0x02dd, B:121:0x02e9, B:122:0x02f0, B:125:0x030c, B:127:0x0312, B:129:0x0333, B:128:0x0329, B:105:0x025d), top: B:134:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025d A[Catch: JSONException -> 0x034f, TryCatch #0 {JSONException -> 0x034f, blocks: (B:86:0x01f6, B:89:0x021c, B:91:0x0224, B:93:0x022a, B:96:0x0235, B:98:0x023b, B:100:0x024f, B:104:0x0257, B:106:0x0266, B:107:0x027a, B:109:0x0280, B:111:0x028a, B:113:0x02a4, B:117:0x02dd, B:121:0x02e9, B:122:0x02f0, B:125:0x030c, B:127:0x0312, B:129:0x0333, B:128:0x0329, B:105:0x025d), top: B:134:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0280 A[Catch: JSONException -> 0x034f, TryCatch #0 {JSONException -> 0x034f, blocks: (B:86:0x01f6, B:89:0x021c, B:91:0x0224, B:93:0x022a, B:96:0x0235, B:98:0x023b, B:100:0x024f, B:104:0x0257, B:106:0x0266, B:107:0x027a, B:109:0x0280, B:111:0x028a, B:113:0x02a4, B:117:0x02dd, B:121:0x02e9, B:122:0x02f0, B:125:0x030c, B:127:0x0312, B:129:0x0333, B:128:0x0329, B:105:0x025d), top: B:134:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0329 A[Catch: JSONException -> 0x034f, TryCatch #0 {JSONException -> 0x034f, blocks: (B:86:0x01f6, B:89:0x021c, B:91:0x0224, B:93:0x022a, B:96:0x0235, B:98:0x023b, B:100:0x024f, B:104:0x0257, B:106:0x0266, B:107:0x027a, B:109:0x0280, B:111:0x028a, B:113:0x02a4, B:117:0x02dd, B:121:0x02e9, B:122:0x02f0, B:125:0x030c, B:127:0x0312, B:129:0x0333, B:128:0x0329, B:105:0x025d), top: B:134:0x01f6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(java.util.List<? extends X.C641740OzZ> r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17IU.LIZJ(java.util.List):java.lang.String");
    }

    @Override // X.InterfaceC641520OzD
    public final String LIZIZ(int i, int i2, List<? extends C641740OzZ> regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        try {
            String strLIZJ = LIZJ(regions);
            this.LJFF = strLIZJ;
            return strLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.med2.w.mix5.med41", "mixstr1", "java/lang/Throwable", ProfileManager.VERSION);
            return this.LJFF;
        }
    }

    public C17IU(MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager, InterfaceC21048517Ii interfaceC21048517Ii, C17JI c17ji) {
        this.LIZ = mediaMultiLinkAnchorWindowManager;
        this.LIZIZ = interfaceC21048517Ii;
    }
}
