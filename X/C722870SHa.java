package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentEmojiSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.handler.real.BaseNLEHandler;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722870SHa extends BaseNLEHandler implements InterfaceC723660SKb {
    public final long g;

    public final void LJJLIIIJJI() {
        this.f.seek(this.f.LJ() / 1000);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C722870SHa(C0SHZ editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.g = TimeUnit.SECONDS.toMicros(3L);
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJFF(CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        NLETrackSlot nLETrackSlotLJJLIIIIJ;
        if (LJJIIJZLJL().LJJJJLL().getEnable()) {
            NLETrack nLETrackLJJLI = LJJLI();
            if (nLETrackLJJLI == null || (nLETrackSlotLJJLIIIIJ = LJJLIIIIJ()) == null || !C721520SBv.LJIJI(nLETrackLJJLI) || NLESegmentSticker.LIZ(nLETrackSlotLJJLIIIIJ.LJJLIIIJILLIZJL()) == null) {
                return null;
            }
            LJJL(commitLevel, null);
            return nLETrackSlotLJJLIIIIJ;
        }
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null || !C721520SBv.LJIJI(nLETrackLJJLIIIJ) || NLESegmentSticker.LIZ(nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL()) == null) {
            return null;
        }
        LJJL(commitLevel, null);
        return nLETrackSlotLJJLIIIJILLIZJL;
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJIIJ(CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        NLETrackSlot nLETrackSlotLJJLIIIIJ;
        if (LJJIIJZLJL().LJJJJLL().getEnable()) {
            NLETrack nLETrackLJJLI = LJJLI();
            if (nLETrackLJJLI == null || (nLETrackSlotLJJLIIIIJ = LJJLIIIIJ()) == null || !C721520SBv.LJIJI(nLETrackLJJLI) || NLESegmentTextSticker.LJIIIZ(nLETrackSlotLJJLIIIIJ.LJJLIIIJILLIZJL()) == null) {
                return null;
            }
            LJJL(commitLevel, null);
            return nLETrackSlotLJJLIIIIJ;
        }
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null || !C721520SBv.LJIJI(nLETrackLJJLIIIJ) || NLESegmentTextSticker.LJIIIZ(nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL()) == null) {
            return null;
        }
        LJJL(commitLevel, null);
        return nLETrackSlotLJJLIIIJILLIZJL;
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJIIZ(CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        if (LJJIIJZLJL().LJJJJLL().getEnable()) {
            NLETrack nLETrackLJJLI = LJJLI();
            if (nLETrackLJJLI == null || LJJLIIIIJ() == null || !C721520SBv.LJIJI(nLETrackLJJLI)) {
                return false;
            }
            LJJIIJZLJL().LJJJJLL().LJJJJI(nLETrackLJJLI);
            LJJL(commitLevel, null);
            return true;
        }
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null || !C721520SBv.LJIJI(nLETrackLJJLIIIJ)) {
            return false;
        }
        nLETrackLJJLIIIJ.LJL(nLETrackSlotLJJLIIIJILLIZJL);
        LJJL(commitLevel, null);
        LJJLIIIJJI();
        return true;
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LIZIZ(Float f, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        float fLJIIIZ;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null && (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null && C721520SBv.LJIJI(nLETrackLJJLIIIJ)) {
            if (f != null) {
                fLJIIIZ = f.floatValue();
            } else {
                fLJIIIZ = nLETrackSlotLJJLIIIJILLIZJL.LJIIIZ();
            }
            nLETrackSlotLJJLIIIJILLIZJL.LJJIJIL(fLJIIIZ);
            LJJL(commitLevel, null);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJIJJLI(Float f, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        NLETrackSlot nLETrackSlotLJJLIIIIJ;
        if (LJJIIJZLJL().LJJJJLL().getEnable()) {
            NLETrack nLETrackLJJLI = LJJLI();
            if (nLETrackLJJLI == null || (nLETrackSlotLJJLIIIIJ = LJJLIIIIJ()) == null || !C721520SBv.LJIJI(nLETrackLJJLI) || f == null) {
                return false;
            }
            nLETrackSlotLJJLIIIIJ.LJJIJL(nLETrackSlotLJJLIIIIJ.LJIIJ() * f.floatValue());
            LJJL(commitLevel, null);
            return true;
        }
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null || !C721520SBv.LJIJI(nLETrackLJJLIIIJ) || f == null) {
            return false;
        }
        nLETrackSlotLJJLIIIJILLIZJL.LJJIJL(nLETrackSlotLJJLIIIJILLIZJL.LJIIJ() * f.floatValue());
        LJJL(commitLevel, null);
        return true;
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJJJJI(CommitLevel commitLevel, String utf8Code) {
        Intrinsics.checkNotNullParameter(utf8Code, "utf8Code");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIIJ(LJJIIJZLJL().LJJJJZI() + 1);
        nLETrackSlot.LJJIJLIJ(TimeUnit.MILLISECONDS.toMicros(this.a.getPlayer().LJ()));
        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + this.g);
        nLETrackSlot.LJLIIL(new NLESegmentEmojiSticker());
        NLEModel nLEModelLJJIIJZLJL = LJJIIJZLJL();
        NLETrack nLETrack = new NLETrack();
        C721520SBv.LJIJJLI(nLETrack, "sticker");
        nLETrack.LJJIIJ(C721520SBv.LJ(LJJIIJZLJL(), "sticker"));
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.LJJJJ(nLETrackSlot);
        nLEModelLJJIIJZLJL.LJJJI(nLETrack);
        LJJL(commitLevel, null);
        LJJLIIIJJI();
        return nLETrackSlot;
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJJJI(C722890SHc resourceParam, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(resourceParam, "resourceParam");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIIJ(LJJIIJZLJL().LJJJJZI() + 1);
        String iconPath = resourceParam.LIZ;
        Intrinsics.checkNotNullParameter(iconPath, "iconPath");
        nLETrackSlot.setExtra("previewIconPath", iconPath);
        nLETrackSlot.LJJIJLIJ(TimeUnit.MILLISECONDS.toMicros(this.a.getPlayer().LJ()));
        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + this.g);
        NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(resourceParam.LIZIZ);
        nLEResourceNode.LJIJ(NLEResType.INFO_STICKER);
        String str = resourceParam.LIZJ;
        if (str != null) {
            nLEResourceNode.LJIILL(str);
        }
        nLESegmentInfoSticker.LJIILIIL(nLEResourceNode);
        nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
        NLEModel nLEModelLJJIIJZLJL = LJJIIJZLJL();
        NLETrack nLETrack = new NLETrack();
        C721520SBv.LJIJJLI(nLETrack, "sticker");
        nLETrack.LJJIIJ(C721520SBv.LJ(LJJIIJZLJL(), "sticker"));
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.LJJJJ(nLETrackSlot);
        nLEModelLJJIIJZLJL.LJJJI(nLETrack);
        LJJL(commitLevel, null);
        LJJLIIIJJI();
        return nLETrackSlot;
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJJJJZI(C722880SHb param, CommitLevel commitLevel) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(param, "param");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIIJ(LJJIIJZLJL().LJJJJZI() + 1);
        Float f = param.LIZLLL;
        float fFloatValue2 = 0.5f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.5f;
        }
        nLETrackSlot.LJJIL(C714040Rst.LIZ(fFloatValue));
        Float f2 = param.LJ;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        }
        nLETrackSlot.LJJIZ(C714040Rst.LIZIZ(fFloatValue2));
        nLETrackSlot.LJJIJLIJ(TimeUnit.MILLISECONDS.toMicros(this.a.getPlayer().LJ()));
        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + this.g);
        NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(param.LIZ);
        nLEResourceNode.LJIJ(NLEResType.IMAGE);
        nLEResourceNode.LJIJI((long) param.LIZIZ);
        nLEResourceNode.LJIILIIL((long) param.LIZJ);
        nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
        nLETrackSlot.LJLIIL(nLESegmentImageSticker);
        nLETrackSlot.LJJIJL(0.4f);
        NLEModel nLEModelLJJIIJZLJL = LJJIIJZLJL();
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJJIIJ(C721520SBv.LJ(LJJIIJZLJL(), "sticker"));
        C721520SBv.LJIJJLI(nLETrack, "sticker");
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.LJJJJ(nLETrackSlot);
        nLEModelLJJIIJZLJL.LJJJI(nLETrack);
        LJJL(commitLevel, null);
        LJJLIIIJJI();
        return nLETrackSlot;
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJ(Long l, Long l2, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        long jLJIIJJI;
        long jLIZIZ;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null && (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null && C721520SBv.LJIJI(nLETrackLJJLIIIJ)) {
            if (l != null) {
                jLJIIJJI = l.longValue();
            } else {
                jLJIIJJI = nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI();
            }
            if (l2 != null) {
                jLIZIZ = l2.longValue();
            } else {
                jLIZIZ = nLETrackSlotLJJLIIIJILLIZJL.LIZIZ();
            }
            nLETrackSlotLJJLIIIJILLIZJL.LJJIJLIJ(jLJIIJJI);
            nLETrackSlotLJJLIIIJILLIZJL.LJJIII(jLIZIZ);
            LJJL(commitLevel, null);
            LJJLIIIJJI();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJJIL(Boolean bool, boolean z, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null && (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null && C721520SBv.LJIJI(nLETrackLJJLIIIJ)) {
            nLETrackSlotLJJLIIIJILLIZJL.LJJIIZI(!nLETrackSlotLJJLIIIJILLIZJL.LJFF());
            LJJL(commitLevel, null);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJIL(Float f, Float f2, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        float fLJIIIZ;
        float fLJIIJ;
        NLETrackSlot nLETrackSlotLJJLIIIIJ;
        float fLJIIIZ2;
        float fLJIIJ2;
        if (LJJIIJZLJL().LJJJJLL().getEnable()) {
            NLETrack nLETrackLJJLI = LJJLI();
            if (nLETrackLJJLI == null || (nLETrackSlotLJJLIIIIJ = LJJLIIIIJ()) == null || !C721520SBv.LJIJI(nLETrackLJJLI)) {
                return false;
            }
            if (f2 != null) {
                fLJIIIZ2 = f2.floatValue();
            } else {
                fLJIIIZ2 = nLETrackSlotLJJLIIIIJ.LJIIIZ();
            }
            if (f != null) {
                fLJIIJ2 = f.floatValue();
            } else {
                fLJIIJ2 = nLETrackSlotLJJLIIIIJ.LJIIJ();
            }
            nLETrackSlotLJJLIIIIJ.LJJIJIL(fLJIIIZ2);
            nLETrackSlotLJJLIIIIJ.LJJIJL(nLETrackSlotLJJLIIIIJ.LJIIJ() * fLJIIJ2);
            LJJL(commitLevel, null);
            return true;
        }
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null || !C721520SBv.LJIJI(nLETrackLJJLIIIJ)) {
            return false;
        }
        if (f2 != null) {
            fLJIIIZ = f2.floatValue();
        } else {
            fLJIIIZ = nLETrackSlotLJJLIIIJILLIZJL.LJIIIZ();
        }
        if (f != null) {
            fLJIIJ = f.floatValue();
        } else {
            fLJIIJ = nLETrackSlotLJJLIIIJILLIZJL.LJIIJ();
        }
        nLETrackSlotLJJLIIIJILLIZJL.LJJIJIL(fLJIIIZ);
        nLETrackSlotLJJLIIIJILLIZJL.LJJIJL(nLETrackSlotLJJLIIIJILLIZJL.LJIIJ() * fLJIIJ);
        LJJL(commitLevel, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC723660SKb
    public final C0SLF LJJIJIIJIL(C722900SHd info, String str, CommitLevel commitLevel) {
        long micros;
        long jLJIIJJI;
        Intrinsics.checkNotNullParameter(info, "info");
        boolean enable = LJJIIJZLJL().LJJJJLL().getEnable();
        NLETrack nLETrack = null;
        Object[] objArr = 0;
        try {
            String str2 = info.LIZ;
            if ((str2 == null || str2.length() == 0) && str != null && str.length() > 0) {
                info.LIZ = str;
            }
            String strLIZIZ = GsonUtil.LIZIZ(info);
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            nLETrackSlot.LJJIIJ(LJJIIJZLJL().LJJJJZI() + 1);
            if (enable) {
                micros = 0;
            } else {
                micros = TimeUnit.MILLISECONDS.toMicros(this.a.getPlayer().LJ());
            }
            nLETrackSlot.LJJIJLIJ(micros);
            if (enable) {
                jLJIIJJI = this.a.getMainTrack().LJJLIIIJILLIZJL();
            } else {
                jLJIIJJI = nLETrackSlot.LJIIJJI() + this.g;
            }
            nLETrackSlot.LJJIII(jLJIIJJI);
            NLESegmentTextSticker nLESegmentTextSticker = new NLESegmentTextSticker();
            nLESegmentTextSticker.LJIIL(null);
            nLESegmentTextSticker.LJIILJJIL(new NLEStyText(strLIZIZ));
            nLETrackSlot.LJLIIL(nLESegmentTextSticker);
            NLETrack nLETrack2 = new NLETrack();
            C721520SBv.LJIJJLI(nLETrack2, "sticker");
            nLETrack2.LJJIIJ(C721520SBv.LJ(LJJIIJZLJL(), "sticker"));
            nLETrack2.LJLIIL(NLETrackType.STICKER);
            nLETrack2.LJJJJ(nLETrackSlot);
            if (enable) {
                LJJIIJZLJL().LJJJJLL().LJJJI(nLETrack2);
                LJJL(commitLevel, null);
            } else {
                LJJIIJZLJL().LJJJI(nLETrack2);
                LJJL(CommitLevel.COMMIT, null);
                LJJLIIIJJI();
            }
            this.f.seek(this.f.LJ() / 1000);
            return new C0SLF(nLETrack2, nLETrackSlot, this.a.getSelectedTrackSlot());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ha.rea9.sti34", "app1testi", "java/lang/Exception", ProfileManager.VERSION);
            return new C0SLF(nLETrack, objArr == true ? 1 : 0, this.a.getSelectedTrackSlot());
        }
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJIJIL(Float f, Float f2, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        float fLIZJ;
        float fLIZLLL;
        NLETrackSlot nLETrackSlotLJJLIIIIJ;
        float fLIZJ2;
        float fLIZLLL2;
        if (LJJIIJZLJL().LJJJJLL().getEnable()) {
            NLETrack nLETrackLJJLI = LJJLI();
            if (nLETrackLJJLI == null || (nLETrackSlotLJJLIIIIJ = LJJLIIIIJ()) == null || !C721520SBv.LJIJI(nLETrackLJJLI)) {
                return false;
            }
            if (f != null) {
                fLIZJ2 = f.floatValue();
            } else {
                fLIZJ2 = C714040Rst.LIZJ(nLETrackSlotLJJLIIIIJ.LJIIL());
            }
            if (f2 != null) {
                fLIZLLL2 = f2.floatValue();
            } else {
                fLIZLLL2 = C714040Rst.LIZLLL(nLETrackSlotLJJLIIIIJ.LJIILIIL());
            }
            nLETrackSlotLJJLIIIIJ.LJJIL(C714040Rst.LIZ(fLIZJ2));
            nLETrackSlotLJJLIIIIJ.LJJIZ(C714040Rst.LIZIZ(fLIZLLL2));
            LJJL(commitLevel, null);
            return true;
        }
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null || !C721520SBv.LJIJI(nLETrackLJJLIIIJ)) {
            return false;
        }
        if (f != null) {
            fLIZJ = f.floatValue();
        } else {
            fLIZJ = C714040Rst.LIZJ(nLETrackSlotLJJLIIIJILLIZJL.LJIIL());
        }
        if (f2 != null) {
            fLIZLLL = f2.floatValue();
        } else {
            fLIZLLL = C714040Rst.LIZLLL(nLETrackSlotLJJLIIIJILLIZJL.LJIILIIL());
        }
        nLETrackSlotLJJLIIIJILLIZJL.LJJIL(C714040Rst.LIZ(fLIZJ));
        nLETrackSlotLJJLIIIJILLIZJL.LJJIZ(C714040Rst.LIZIZ(fLIZLLL));
        LJJL(commitLevel, null);
        return true;
    }
}
