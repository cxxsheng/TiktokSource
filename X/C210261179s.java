package X;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.179s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210261179s extends AbstractC21246917ya {
    public static final C2417509So LJ;
    public static final C210261179s LJFF = new C210261179s();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C171W.class, InterfaceC20927616oB.class, InterfaceC20986216xd.class, C172G.class, AnonymousClass1723.class, InterfaceC210052171r.class, InterfaceC210028170t.class, C172Z.class, C172R.class, InterfaceC20930216ob.class, InterfaceC20933716pA.class, InterfaceC210065172e.class, C172V.class, InterfaceC210066172f.class, InterfaceC210046171l.class, InterfaceC20935016pN.class, C172X.class, InterfaceC210071172k.class, InterfaceC20910616lR.class, InterfaceC210263179u.class, InterfaceC20880116gW.class, InterfaceC20903016kD.class, InterfaceC210262179t.class, InterfaceC210084172x.class, C17H1.class, C17H5.class, C17H6.class, C17H4.class, InterfaceC20998216zZ.class, InterfaceC20998016zX.class, InterfaceC20998116zY.class, InterfaceC210083172w.class, InterfaceC20885816hR.class, C173V.class, InterfaceC20983816xF.class, AnonymousClass1778.class, AnonymousClass1793.class, InterfaceC210179176o.class, InterfaceC20955816sj.class, InterfaceC210085172y.class, InterfaceC210068172h.class, InterfaceC20964316u6.class, InterfaceC20879416gP.class, C17CQ.class, InterfaceC210264179v.class, InterfaceC210265179w.class, InterfaceC20911016lV.class, C171P.class, InterfaceC20886716ha.class, InterfaceC20880416gZ.class, InterfaceC20879116gM.class, InterfaceC20879216gN.class, InterfaceC20972716vS.class, InterfaceC20885216hL.class, InterfaceC20879316gO.class, InterfaceC20885416hN.class, InterfaceC210072172l.class, InterfaceC210266179x.class, InterfaceC210267179y.class, InterfaceC20886416hX.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.BattleChorusParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.BattleLaunchParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.BattlePanelActionParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.GetAnchorLinkInfoParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.GetAnchorPkInfoParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.HandleBattleBgImageParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.HandlePkLynxViewParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.HandlePkNativeViewParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.ModifyAnchorTopOffsetParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.MonitorPKEventParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.NotifyPKEventParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.ObserveRevenueInteractDataParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.OpenAnchorLinkPanelParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.RevenueGetRevenueInteractDataParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.SendDataToTargetLynxParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.SendMultiAnchorEventParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.SetTeamTaskRunningParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.StartAutoMatchParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.TrackPKEventParamModel", "__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.UsePKTaskCardParamModel", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.AnchorLinkEnterRoomOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.AnchorLinkOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.InteractVoteConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.InvitePreloadStrategy", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting.ResidentConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting.ForeConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting.SceneConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPushAdjustSetting", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPushDegradeSetting", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPushDegradeSetting.PushConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkingPanelUpdateStrategy", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LiveGiftAsyncSortConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LivePkInviteConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.LiveRandomPkTitleConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.PkPanelFollowUpdateStrategy", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.PkPanelSizeStrategy", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.PkPanelUpdateStrategy", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.RevLinkPanelPreloadAiConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.config.PkTipStrategy", "__serializable_object__.com.bytedance.android.live.revlink.impl.jsb.InvitePkMethod.Params", "__serializable_object__.com.bytedance.android.live.revlink.impl.jsb.EmptyModel", "__serializable_object__.com.bytedance.android.live.revlink.impl.monitor.RevLinkSceneStallConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager.IMultiBgMonitorConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.config.PKAtmosphereAnimationUrl", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.config.PKSimpleAtmosphereAnimationUrl", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.config.PkPropCardConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.dynamic.MultiDynamicConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevAudienceSeiCheckConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevLinkRoomLoadOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevLinkSeiBackupOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevLinkSeiUnloadConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevlinkAudioAbnormalCheckOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.opt.model.PkMeasureOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.opt.model.RevLinkJankOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.opt.model.RevLinkLayoutOptConfig", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.panel.LinkAutoMatchParam", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.pk.BreakThroughAnimSize", "__serializable_object__.com.bytedance.android.live.revlink.impl.settings.pk.PkAnimalMoveDistance", "__serializable_object__.com.bytedance.android.live.revlink.impl.utils.SeiCheckConfig"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09So] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09So
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C210261179s.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        C171W.LJIJ.getClass();
        InterfaceC20927616oB.LJIJI.getClass();
        InterfaceC20986216xd.LJIJJ.getClass();
        C172G.LJIJJLI.getClass();
        AnonymousClass1723.LJIL.getClass();
        InterfaceC210052171r.LJJ.getClass();
        InterfaceC210028170t.LJJI.getClass();
        C172Z.LJJIFFI.getClass();
        C172R.LJJII.getClass();
        InterfaceC20930216ob.LJJIII.getClass();
        InterfaceC20933716pA.LJJIIJ.getClass();
        InterfaceC210065172e.LJJIIJZLJL.getClass();
        C172V.LJJIIZ.getClass();
        InterfaceC210066172f.LJJIIZI.getClass();
        InterfaceC210046171l.LJJIJ.getClass();
        InterfaceC20935016pN.LJJIJIIJI.getClass();
        C172X.LJJIJIIJIL.getClass();
        InterfaceC210071172k.LJJIJIL.getClass();
        InterfaceC20910616lR.LJJIJL.getClass();
        InterfaceC210263179u.LJJIJLIJ.getClass();
        InterfaceC20880116gW.LJLL.getClass();
        InterfaceC20903016kD.LJLLI.getClass();
        InterfaceC210262179t.LJLLILLLL.getClass();
        InterfaceC210084172x.LJLLJ.getClass();
        C17H1.LJLZ.getClass();
        C17H5.LJLLLL.getClass();
        C17H6.LJLLL.getClass();
        C17H4.LJLLLLLL.getClass();
        InterfaceC20998216zZ.LJZ.getClass();
        InterfaceC20998016zX.LJZL.getClass();
        InterfaceC20998116zY.LJZI.getClass();
        InterfaceC210083172w.LL.getClass();
        InterfaceC20885816hR.LLD.getClass();
        C173V.LLF.getClass();
        InterfaceC20983816xF.LLFF.getClass();
        AnonymousClass1778.LLFFF.getClass();
        AnonymousClass1793.LLFII.getClass();
        InterfaceC210179176o.LLFZ.getClass();
        InterfaceC20955816sj.LLIFFJFJJ.getClass();
        InterfaceC210085172y.LLI.getClass();
        InterfaceC210068172h.LLII.getClass();
        InterfaceC20964316u6.k2.getClass();
        InterfaceC20879416gP.LLIIII.getClass();
        C17CQ.LLIIIILZ.getClass();
        InterfaceC210264179v.LLIIIJ.getClass();
        InterfaceC210265179w.LLIIIL.getClass();
        InterfaceC20911016lV.LLIIIZ.getClass();
        C171P.LLIIJI.getClass();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        InterfaceC20880416gZ.LLIIL.getClass();
        InterfaceC20879116gM.LLIILII.getClass();
        InterfaceC20879216gN.LLIILZL.getClass();
        InterfaceC20972716vS.LLIIZ.getClass();
        InterfaceC20885216hL.LLIL.getClass();
        InterfaceC20879316gO.LLILII.getClass();
        InterfaceC20885416hN.LLILIL.getClass();
        InterfaceC210072172l.LLILL.getClass();
        InterfaceC210266179x.LLILLIZIL.getClass();
        InterfaceC210267179y.LLILLJJLI.getClass();
        InterfaceC20886416hX.LLILLL.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C171W.class, C21076917Tg.LIZJ), TuplesKt.to(InterfaceC20927616oB.class, C17TZ.LIZLLL), TuplesKt.to(InterfaceC20986216xd.class, C21076317Ta.LIZLLL), TuplesKt.to(C172G.class, C17TT.LIZJ), TuplesKt.to(AnonymousClass1723.class, C17TU.LIZJ), TuplesKt.to(InterfaceC210052171r.class, C17TO.LJFF), TuplesKt.to(InterfaceC210028170t.class, C17TF.LIZLLL), TuplesKt.to(C172Z.class, C17TD.LJ), TuplesKt.to(C172R.class, C21077017Th.LIZJ), TuplesKt.to(InterfaceC20930216ob.class, C21076617Td.LIZLLL), TuplesKt.to(InterfaceC20933716pA.class, C21076517Tc.LIZLLL), TuplesKt.to(InterfaceC210065172e.class, C17TG.LIZLLL), TuplesKt.to(C172V.class, C21077117Ti.LIZJ), TuplesKt.to(InterfaceC210066172f.class, C17TV.LIZJ), TuplesKt.to(InterfaceC210046171l.class, C17TH.LJ), TuplesKt.to(InterfaceC20935016pN.class, C21076417Tb.LIZLLL), TuplesKt.to(C172X.class, C17TW.LIZLLL), TuplesKt.to(InterfaceC210071172k.class, C17TR.LJII), TuplesKt.to(InterfaceC20910616lR.class, C21076717Te.LIZLLL), TuplesKt.to(InterfaceC210263179u.class, C17TX.LIZLLL), TuplesKt.to(InterfaceC20880116gW.class, C21078217Tt.LJ), TuplesKt.to(InterfaceC20903016kD.class, C17WH.LJIILL), TuplesKt.to(InterfaceC210262179t.class, C17TJ.LJI), TuplesKt.to(InterfaceC210084172x.class, C21078317Tu.LJI), TuplesKt.to(C17H1.class, C17T9.LJIJI), TuplesKt.to(C17H5.class, C17TS.LJI), TuplesKt.to(C17H6.class, C17TK.LJ), TuplesKt.to(C17H4.class, C17TL.LJII), TuplesKt.to(InterfaceC20998216zZ.class, C21078117Ts.LJ), TuplesKt.to(InterfaceC20998016zX.class, C17TA.LJIIJ), TuplesKt.to(InterfaceC20998116zY.class, C21077417Tl.LJ), TuplesKt.to(InterfaceC210083172w.class, C17U4.LJIIIIZZ), TuplesKt.to(InterfaceC20885816hR.class, C17TE.LJFF), TuplesKt.to(C173V.class, C21077517Tm.LJIIIIZZ), TuplesKt.to(InterfaceC20983816xF.class, C17U7.LJIIJJI), TuplesKt.to(AnonymousClass1778.class, C17U3.LJII), TuplesKt.to(AnonymousClass1793.class, C17TP.LIZLLL), TuplesKt.to(InterfaceC210179176o.class, C17UK.LJIJ), TuplesKt.to(InterfaceC20955816sj.class, C17TM.LJ), TuplesKt.to(InterfaceC210085172y.class, C17T8.LJI), TuplesKt.to(InterfaceC210068172h.class, C17TB.LJII), TuplesKt.to(InterfaceC20964316u6.class, C21078717Ty.LIZIZ), TuplesKt.to(InterfaceC20879416gP.class, C17TQ.LJ), TuplesKt.to(C17CQ.class, C17TC.LJ), TuplesKt.to(InterfaceC210264179v.class, C21245117yI.LJIIJJI), TuplesKt.to(InterfaceC210265179w.class, C2387681ISd.LJIIZILJ), TuplesKt.to(InterfaceC20911016lV.class, C17UL.LJIIL), TuplesKt.to(C171P.class, C17T7.LJIIIIZZ), TuplesKt.to(InterfaceC20886716ha.class, C17U5.LJIIJ), TuplesKt.to(InterfaceC20880416gZ.class, C21078417Tv.LJ), TuplesKt.to(InterfaceC20879116gM.class, C17UN.LJIIL), TuplesKt.to(InterfaceC20879216gN.class, C17TN.LJI), TuplesKt.to(InterfaceC20972716vS.class, C17UO.LJIILIIL), TuplesKt.to(InterfaceC20885216hL.class, C21077617Tn.LJII), TuplesKt.to(InterfaceC20879316gO.class, C21078517Tw.LJI), TuplesKt.to(InterfaceC20885416hN.class, C21077717To.LJIIIIZZ), TuplesKt.to(InterfaceC210072172l.class, C17TY.LJII), TuplesKt.to(InterfaceC210266179x.class, C21077817Tp.LIZLLL), TuplesKt.to(InterfaceC210267179y.class, C17T6.LJFF), TuplesKt.to(InterfaceC20886416hX.class, C21077917Tq.LIZLLL));
    }
}
