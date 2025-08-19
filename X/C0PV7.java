package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PV7, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0PV7 extends C0PVD {
    public final KtvContext LIZ;
    public final BaseCoreViewModel LIZIZ;
    public final C0PV5 LIZJ;
    public final Function2<Integer, Long, Unit> LIZLLL;
    public C0PV8 LJ;
    public final boolean LJFF;
    public final boolean LJI;

    @Override // X.C0PVD
    public final void LIZJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
    }

    @Override // X.C0PVD
    public final void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
    }

    public MusicPanel LJIIJ(C0PV8 seiModel) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        return C269900AbB.LIZLLL(seiModel);
    }

    public final void LJIILIIL(C0PV8 c0pv8) {
        C0PUY c0puy;
        if (c0pv8.LJJI() > 0.0f) {
            InterfaceC1616790s4A<C0PUY> interfaceC1616790s4ABl1 = this.LIZ.bl1();
            if (c0pv8.LJJIIJ() == 1) {
                c0puy = C0PUY.LIZJ;
            } else {
                c0puy = new C0PUY((long) (c0pv8.LJII() * 1000.0f), (long) ((c0pv8.LJII() - (c0pv8.LJJI() - c0pv8.LJJIII())) * 1000.0f));
            }
            interfaceC1616790s4ABl1.LIZ(c0puy);
        }
    }

    public final void LJIILJJIL(AbstractC650090PVc abstractC650090PVc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent :");
        sb.append(abstractC650090PVc);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PV7.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        this.LIZIZ.aQ(abstractC650090PVc, "KtvRoomListenerController");
    }

    public static long LJIIIZ(C0PV8 c0pv8) {
        long jY5;
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        C311420C2n.c.getClass();
        C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            jY5 = value.Y5();
        } else {
            jY5 = 0;
        }
        long jLJJI = (long) ((c0pv8.LJJI() + c0pv8.LJIIL()) * 1000);
        if (C648770PQa.LJI() && C648770PQa.LJIIIIZZ() && jY5 > 1000) {
            return jY5;
        }
        return jLJJI;
    }

    public final void LJIILL(C0PV8 c0pv8) {
        if (this.LIZJ.isAnchor() || this.LIZJ.getLinkEntity().isAudienceLinkEngineOn()) {
            MusicPanel musicPanelLIZ = this.LIZJ.getMusicEntity().LIZ();
            if (musicPanelLIZ == null) {
                return;
            }
            if (!KtvUtilsKt.LJIJJ(c0pv8.LJIIIZ(), musicPanelLIZ.getMusic(), c0pv8.LJJII())) {
                return;
            }
        }
        LJIILJJIL(new C651240PZn(LJIIJ(c0pv8), c0pv8, LJIIIZ(c0pv8)));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    @Override // X.C0PVD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C0PV8 r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PV7.LJFF(X.0PV8):void");
    }

    public final void LJIIJJI(C0PV8 c0pv8) {
        List<C0AEK> listLJIIJJI;
        String strLJIILL;
        List<C0AEK> listLJIIJJI2;
        String strLJIILL2;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        List<MusicPanel> listLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleNormalLyricsSei :");
        sb.append(c0pv8.LIZLLL());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PV7.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        int iLIZLLL = c0pv8.LIZLLL();
        C0PVZ curState2 = null;
        boolean z = false;
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1) {
                if (iLIZLLL != 3) {
                    if (iLIZLLL != 4) {
                        if (iLIZLLL != 5) {
                            if (iLIZLLL == 6) {
                                if ((this.LIZIZ.getCurState() instanceof C0PWE) && (listLIZJ = C269950AbG.LIZJ(this.LIZ)) != null && (!listLIZJ.isEmpty())) {
                                    return;
                                }
                                if (this.LJI) {
                                    BaseCoreViewModel baseCoreViewModel = this.LIZIZ;
                                    if (baseCoreViewModel == null || (curState = baseCoreViewModel.getCurState()) == null || (musicPanelLIZIZ = curState.LIZIZ()) == null || (music = musicPanelLIZIZ.getMusic()) == null || c0pv8.LJIIIZ() != music.LJIILIIL()) {
                                        return;
                                    }
                                    LJIILJJIL(C0PVL.LIZJ);
                                    return;
                                }
                                LJIILJJIL(C0PVL.LIZJ);
                                return;
                            }
                            return;
                        }
                        LJIILJJIL(new C0PVJ(c0pv8));
                        return;
                    }
                    if (((Boolean) KtvSettingHelper.LLIILII.getValue()).booleanValue() && this.LJ == null && c0pv8.LJJIL() && (this.LIZIZ.getCurState() instanceof C0PWE)) {
                        LJIILJJIL(new C651240PZn(LJIIJ(c0pv8), c0pv8, LJIIIZ(c0pv8)));
                    }
                    LJIILJJIL(new C0PVI(LJIIJ(c0pv8), LJIIIZ(c0pv8)));
                    return;
                }
                LJIILJJIL(new C651240PZn(LJIIJ(c0pv8), c0pv8, LJIIIZ(c0pv8)));
                return;
            }
            if (!KtvSettingHelper.LJIJ() || c0pv8.LJJIIJ() != 2 || !this.LIZJ.getRoomEntity().LIZJ()) {
                return;
            }
            BaseCoreViewModel baseCoreViewModel2 = this.LIZIZ;
            if (baseCoreViewModel2 != null) {
                curState2 = baseCoreViewModel2.getCurState();
            }
            if (curState2 instanceof C0PWB) {
                return;
            }
            LJIILL(c0pv8);
            return;
        }
        C0PV9.LIZ.getClass();
        if (C0PV9.LIZ() || (!KtvSettingHelper.LJIJ() ? this.LIZ.il1().getValue().intValue() == 8 || (!((Boolean) KtvSettingHelper.LJJJJL.getValue()).booleanValue() ? !((listLJIIJJI = c0pv8.LJIIJJI()) == null || listLJIIJJI.isEmpty()) : !((strLJIILL = c0pv8.LJIILL()) == null || strLJIILL.length() == 0)) : this.LIZJ.getRoomEntity().LIZJ() || (!((Boolean) KtvSettingHelper.LJJJJL.getValue()).booleanValue() ? !((listLJIIJJI2 = c0pv8.LJIIJJI()) == null || listLJIIJJI2.isEmpty()) : !((strLJIILL2 = c0pv8.LJIILL()) == null || strLJIILL2.length() == 0)))) {
            z = true;
        }
        if (c0pv8.LJIJJLI() == 1 && !this.LIZJ.isAnchor() && this.LJFF && !(this.LIZIZ.getCurState() instanceof C0PWB)) {
            LJIILJJIL(new C0PVI(LJIIJ(c0pv8), (long) ((c0pv8.LJJI() + c0pv8.LJIIL()) * 1000)));
            return;
        }
        if (!z) {
            return;
        }
        BaseCoreViewModel baseCoreViewModel3 = this.LIZIZ;
        if (baseCoreViewModel3 != null) {
            curState2 = baseCoreViewModel3.getCurState();
        }
        if (curState2 instanceof C0PWB) {
            return;
        }
        LJIILL(c0pv8);
    }

    public final void LJIIL(C0PV8 c0pv8) throws JSONException {
        String strLJII;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        C269910AbC c269910AbCLJIL = c0pv8.LJIL();
        if (c269910AbCLJIL == null || (strLJII = c269910AbCLJIL.LJII()) == null) {
            strLJII = "";
        }
        if (!C0PVD.LJ(strLJII)) {
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJII)) {
                if ((this.LIZIZ.getCurState() instanceof C0PWE) && (musicPanelLIZIZ = this.LIZIZ.getCurState().LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null && KtvUtilsKt.LJIJJ(c0pv8.LJIIIZ(), music, strLJII)) {
                    return;
                }
                LJIILJJIL(new C650190PVm(LJIIJ(c0pv8)));
                return;
            }
            LJIILJJIL(C0PVL.LIZJ);
            return;
        }
        MusicPanel musicPanelLIZIZ2 = this.LIZIZ.getCurState().LIZIZ();
        KtvMusic music2 = null;
        if (musicPanelLIZIZ2 != null) {
            music2 = musicPanelLIZIZ2.getMusic();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSinger，curStateMusic:");
        sb.append(music2);
        sb.append(',');
        sb.append(this.LIZJ.getLinkEntity().isAudienceLinkEngineOn());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PV7.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        Boolean boolValueOf = Boolean.valueOf(this.LIZJ.getLinkEntity().isAudienceLinkEngineOn());
        if (!boolValueOf.booleanValue()) {
            return;
        }
        boolValueOf.booleanValue();
        MusicPanel musicPanelLIZ = this.LIZJ.getMusicEntity().LIZ();
        if (musicPanelLIZ == null) {
            return;
        }
        boolean zLIZLLL = C0PVD.LIZLLL(musicPanelLIZ.getMusic());
        if (musicPanelLIZ.getMusic().LJIILIIL() != c0pv8.LJIIIZ() || !zLIZLLL) {
            return;
        }
        boolean zCurrentUserIsSinger = this.LIZJ.currentUserIsSinger();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("切换身份：");
        sb3.append(zCurrentUserIsSinger);
        String strRelease2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(Boolean.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb4));
        Long lValueOf = Long.valueOf(musicPanelLIZ.getMusic().LJIILIIL());
        String strLJIJJ = musicPanelLIZ.getMusic().LJIJJ();
        JSONObject jSONObject = new JSONObject();
        if (lValueOf != null) {
            lValueOf.longValue();
            jSONObject.put("songId", lValueOf.longValue());
        }
        if (strLJIJJ != null && strLJIJJ.length() != 0) {
            jSONObject.put("musicName", strLJIJJ);
        }
        jSONObject.put("isSinger", zCurrentUserIsSinger);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "guestBeSinger", 0, null, jSONObject, 88);
        if (zCurrentUserIsSinger) {
            return;
        }
        this.LIZLLL.invoke(1, Long.valueOf(musicPanelLIZ.getMusic().LJIILIIL()));
        C0PRG.LJJJJJ(C0PRG.LIZIZ, musicPanelLIZ, "singer_comfirm");
        this.LIZ.Ml1(true);
    }

    @Override // X.C0PVD
    public final void LJI(C0PV8 seiModel, JSONObject sourceSei) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        Intrinsics.checkNotNullParameter(sourceSei, "sourceSei");
        LJIIJJI(seiModel);
        LJIILIIL(seiModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0PV7(KtvContext ktvContext, BaseCoreViewModel coreViewModel, C0PV5 dataEntity, Function2<? super Integer, ? super Long, Unit> singerUpdateAction) {
        MusicPanel musicPanelLIZ;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(coreViewModel, "coreViewModel");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(singerUpdateAction, "singerUpdateAction");
        this.LIZ = ktvContext;
        this.LIZIZ = coreViewModel;
        this.LIZJ = dataEntity;
        this.LIZLLL = singerUpdateAction;
        ReadOnlyProperty readOnlyProperty = C668970Q5s.e;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.LJFF = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[237])).booleanValue();
        this.LJI = ((Boolean) C668970Q5s.x.getValue(null, kPropertyArr[256])).booleanValue();
        if (dataEntity.getRoomEntity().isAnchor() && (musicPanelLIZ = dataEntity.getMusicEntity().LIZ()) != null && (!C0PVD.LIZLLL(musicPanelLIZ.getMusic()))) {
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL()) {
                coreViewModel.aQ(new C650190PVm(musicPanelLIZ), "KtvRoomListenerController");
            }
        }
    }
}
