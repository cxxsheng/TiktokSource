package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme;

import X.AbstractC662910Psc;
import X.C05F3;
import X.C07SC;
import X.C0C2Z;
import X.C0CI6;
import X.C0CJJ;
import X.C21248617yr;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C664550PvG;
import X.C664680PvT;
import X.C665230PwM;
import X.InterfaceC311380C2j;
import X.InterfaceC664060PuT;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView;
import com.bytedance.android.livesdk.chatroom.model.interact.IScore;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionWinType;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent;
import com.bytedance.android.livesdkapi.message.Text;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS591S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class MultiLinkThemedCompetitionBusinessLayer extends AbstractC662910Psc<C664550PvG> {
    public final C664680PvT d;
    public final int e;
    public final MicSeatScene f;
    public C664550PvG g;
    public LinkMicQuickInteractView h;
    public ThemedCompetitionQuickInteractView i;

    @Override // X.InterfaceC663840Pu7
    public final void onDetach() {
    }

    public final ILinkPlayerInfoBridge LJIIIIZZ() {
        C0CI6 c0ci6;
        C664550PvG c664550PvG = this.g;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null) {
            return c0ci6.LIZ;
        }
        return null;
    }

    public final ThemedCompetitionQuickInteractView LJIIJJI() {
        ThemedCompetitionQuickInteractView themedCompetitionQuickInteractView = this.i;
        if (themedCompetitionQuickInteractView != null) {
            return themedCompetitionQuickInteractView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themedCompetitionScore");
        return null;
    }

    @Override // X.AbstractC662910Psc, X.InterfaceC663840Pu7
    public final void LIZ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        View viewLJIIJJI = this.d.LJIIJJI(R.id._0_7_res_0x7f0ab177);
        Intrinsics.checkNotNull(viewLJIIJJI, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView");
        LinkMicQuickInteractView linkMicQuickInteractView = (LinkMicQuickInteractView) viewLJIIJJI;
        Intrinsics.checkNotNullParameter(linkMicQuickInteractView, "<set-?>");
        this.h = linkMicQuickInteractView;
        View viewLJIIJJI2 = this.d.LJIIJJI(R.id._1fg_res_0x7f0ab29c);
        Intrinsics.checkNotNull(viewLJIIJJI2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView");
        ThemedCompetitionQuickInteractView themedCompetitionQuickInteractView = (ThemedCompetitionQuickInteractView) viewLJIIJJI2;
        Intrinsics.checkNotNullParameter(themedCompetitionQuickInteractView, "<set-?>");
        this.i = themedCompetitionQuickInteractView;
        C665230PwM c665230PwMLJJIIJ = this.d.LJJIIJ();
        if (c665230PwMLJJIIJ != null) {
            c665230PwMLJJIIJ.LJIIIZ = LJIIJJI();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIJJI(), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 209)));
    }

    public final void LJIILIIL(int i) {
        boolean z;
        ConstraintLayout constraintLayout;
        LJIIJJI().setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.f == MicSeatScene.AUDIO_LINK_C_POSITION_V2) {
            ConstraintSet constraintSet = new ConstraintSet();
            View viewLJIIJJI = this.d.LJIIJJI(R.id._0_d_res_0x7f0ab181);
            if ((viewLJIIJJI instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewLJIIJJI) != null) {
                constraintSet.clone(constraintLayout);
                if (z) {
                    constraintSet.connect(R.id._0_e_res_0x7f0ab182, 7, R.id._1fg_res_0x7f0ab29c, 6);
                } else {
                    constraintSet.connect(R.id._0_e_res_0x7f0ab182, 7, R.id._0_7_res_0x7f0ab177, 6);
                }
                constraintSet.applyTo(constraintLayout);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fe  */
    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIIL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r12, X.C664550PvG r13) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme.MultiLinkThemedCompetitionBusinessLayer.LIZIZ(int, X.0PvG):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkThemedCompetitionBusinessLayer(C664680PvT basicLayer, MicSeatScene scene, InterfaceC664060PuT interfaceC664060PuT) {
        super(interfaceC664060PuT);
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.d = basicLayer;
        this.e = 12;
        this.f = scene;
        ThemedCompetitionWinType.NOT_WIN.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC663840Pu7
    public final void LJIIIZ(Object obj, int i, Bundle payload) {
        ILinkmicThemedCompetitionScoreChangeContent iLinkmicThemedCompetitionScoreChangeContent;
        QuickInteractTask task;
        C664550PvG itemData = (C664550PvG) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.g = itemData;
        for (String str : payload.keySet()) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1998665887:
                        str.equals("payload_key_video_status_update");
                        break;
                    case -1902415957:
                        if (str.equals("payload_key_interact_task_update")) {
                            Object obj2 = itemData.LJIIJ.LIZLLL.get("EXT_KEY_QUICK_INTERACT_TASK");
                            if (!(obj2 instanceof QuickInteractTask) || (task = (QuickInteractTask) obj2) == null || 4 != task.LJI) {
                                break;
                            } else {
                                itemData.LJIIJ.LIZLLL.remove("EXT_KEY_QUICK_INTERACT_TASK");
                                Intrinsics.checkNotNullParameter(task, "task");
                                Text text = task.LJIIIZ;
                                if (text != null) {
                                    C07SC.LIZ(text, new ALambdaS591S0200000_15(task, this, 2));
                                    break;
                                } else {
                                    LJIIJJI().LIZ(task);
                                    break;
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case 268668786:
                        if (str.equals("payload_key_is_open_send_gift_update")) {
                            LIZIZ(i, itemData);
                            break;
                        } else {
                            break;
                        }
                    case 781516935:
                        if (str.equals("payload_key_competition_score_update")) {
                            Object obj3 = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_THEME_COMPETITION_CHANGE_CONTENT");
                            if (!(obj3 instanceof ILinkmicThemedCompetitionScoreChangeContent) || (iLinkmicThemedCompetitionScoreChangeContent = (ILinkmicThemedCompetitionScoreChangeContent) obj3) == null) {
                                break;
                            } else {
                                IScore changeUserScore = iLinkmicThemedCompetitionScoreChangeContent.getChangeUserScore();
                                if (changeUserScore.getScore() == 0) {
                                    ThemedCompetitionQuickInteractView themedCompetitionQuickInteractViewLJIIJJI = LJIIJJI();
                                    themedCompetitionQuickInteractViewLJIIJJI.j = "0";
                                    themedCompetitionQuickInteractViewLJIIJJI.i.LJI();
                                }
                                C0C2Z c0c2z = InterfaceC311380C2j.LJJJJJL;
                                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJIIIIZZ = LJIIIIZZ();
                                c0c2z.getClass();
                                if (C0C2Z.LIZJ(iLinkPlayerInfoBridgeLJIIIIZZ)) {
                                    ILinkMicQuickInteract quickInteract = iLinkmicThemedCompetitionScoreChangeContent.getQuickInteract();
                                    if (quickInteract == null) {
                                        quickInteract = (ILinkMicQuickInteract) C21248617yr.LIZLLL(ILinkMicQuickInteract.class);
                                    }
                                    InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                                    if (interfaceC311380C2jLIZ != null) {
                                        interfaceC311380C2jLIZ.zd(C0CJJ.LIZ(changeUserScore.getScoreFuzz(), quickInteract), true);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    ThemedCompetitionQuickInteractView themedCompetitionQuickInteractViewLJIIJJI2 = LJIIJJI();
                                    String scoreFuzz = changeUserScore.getScoreFuzz();
                                    themedCompetitionQuickInteractViewLJIIJJI2.getClass();
                                    if (scoreFuzz != null && scoreFuzz.length() != 0 && !TextUtils.equals(themedCompetitionQuickInteractViewLJIIJJI2.j, scoreFuzz)) {
                                        C307130Bu8.e.getClass();
                                        themedCompetitionQuickInteractViewLJIIJJI2.LIZIZ(C307120Bu7.LIZIZ(scoreFuzz));
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case 2014427442:
                        if (str.equals("payload_key_competition_open_status_update")) {
                            LIZIZ(i, itemData);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }
}
