package Y;

import X.C0PS7;
import X.C0PS8;
import X.C0PVZ;
import X.C649480PSt;
import X.C651920Pat;
import X.InterfaceC1162704Zy;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC655010Pfs;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.KtvRoomFeedbackGuideDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvMvControlAreaWidget;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.ranges.LongRange;

/* loaded from: classes8.dex */
public class ACListenerS46S0110000_15 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS46S0110000_15(boolean z, Object obj, int i) {
        this.$t = i;
        this.z1 = z;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS46S0110000_15 aCListenerS46S0110000_15, DialogInterface dialogInterface, int i) {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        InterfaceC649360PSh value;
        C0PVZ curState2;
        MusicPanel musicPanelLIZIZ2;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        KtvCoreController value2;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        InterfaceC649820PUb value3;
        dialogInterface.dismiss();
        Long lValueOf = null;
        if (aCListenerS46S0110000_15.z1) {
            KtvContext ktvContext = ((KtvMvControlAreaWidget) aCListenerS46S0110000_15.l0).b;
            if (ktvContext != null && (interfaceC1162704ZyVl1 = ktvContext.vl1()) != null && (value3 = interfaceC1162704ZyVl1.getValue()) != null) {
                value3.eh();
            }
            KtvMvControlAreaWidget ktvMvControlAreaWidget = (KtvMvControlAreaWidget) aCListenerS46S0110000_15.l0;
            KtvContext ktvContext2 = ktvMvControlAreaWidget.b;
            if (ktvContext2 != null && (interfaceC1162704ZyNl1 = ktvContext2.nl1()) != null && (value2 = interfaceC1162704ZyNl1.getValue()) != null) {
                lValueOf = Long.valueOf(value2.LIZIZ());
            }
            LongRange longRange = new LongRange(0L, 30000L);
            if (lValueOf != null && longRange.contains(lValueOf.longValue()) && (value = ktvMvControlAreaWidget.b.ol1().getValue()) != null && (curState2 = value.getCurState()) != null && (musicPanelLIZIZ2 = curState2.LIZIZ()) != null) {
                C651920Pat c651920Pat = KtvRoomFeedbackGuideDialog.Companion;
                String strLJIJJ = musicPanelLIZIZ2.getMusic().LJIJJ();
                String str = "";
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                String strLJIIJ = musicPanelLIZIZ2.getMusic().LJIIJ();
                if (strLJIIJ != null) {
                    str = strLJIIJ;
                }
                C0PS7 c0ps7 = new C0PS7(strLJIJJ, str);
                KtvMusicFeedbackDialog.FeedbackType feedbackType = KtvMusicFeedbackDialog.FeedbackType.KSONG_SONG_INFO;
                c651920Pat.getClass();
                KtvRoomFeedbackGuideDialog ktvRoomFeedbackGuideDialogLIZ = C651920Pat.LIZ(c0ps7, feedbackType);
                Activity activity = C0PS8.LIZ.get();
                if (activity == null) {
                    activity = ktvMvControlAreaWidget.context;
                }
                BaseKtvDialogFragment.showWithBackFragment$default(ktvRoomFeedbackGuideDialogLIZ, activity, null, false, 4, null);
                return;
            }
            return;
        }
        InterfaceC649360PSh value4 = ((KtvMvControlAreaWidget) aCListenerS46S0110000_15.l0).b.ol1().getValue();
        if (value4 == null || (curState = value4.getCurState()) == null || (musicPanelLIZIZ = curState.LIZIZ()) == null) {
            return;
        }
        KtvModeOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ == null) {
            return;
        }
        interfaceC655010PfsLIZ.yY0(musicPanelLIZIZ, true, null);
    }

    public static final void onClick$1(ACListenerS46S0110000_15 aCListenerS46S0110000_15, DialogInterface dialogInterface, int i) {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        InterfaceC649360PSh value;
        C0PVZ curState2;
        MusicPanel musicPanelLIZIZ2;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        KtvCoreController value2;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        InterfaceC649820PUb value3;
        dialogInterface.dismiss();
        Long lValueOf = null;
        if (aCListenerS46S0110000_15.z1) {
            KtvContext ktvContext = ((C649480PSt) aCListenerS46S0110000_15.l0).getKtvContext();
            if (ktvContext != null && (interfaceC1162704ZyVl1 = ktvContext.vl1()) != null && (value3 = interfaceC1162704ZyVl1.getValue()) != null) {
                value3.eh();
            }
            C649480PSt c649480PSt = (C649480PSt) aCListenerS46S0110000_15.l0;
            KtvContext ktvContext2 = c649480PSt.a;
            if (ktvContext2 != null && (interfaceC1162704ZyNl1 = ktvContext2.nl1()) != null && (value2 = interfaceC1162704ZyNl1.getValue()) != null) {
                lValueOf = Long.valueOf(value2.LIZIZ());
            }
            ActivityUtil.LIZ.getClass();
            Context contextLIZLLL = ActivityUtil.LIZLLL();
            if (contextLIZLLL == null) {
                contextLIZLLL = c649480PSt.getContext();
            }
            LongRange longRange = new LongRange(0L, 30000L);
            if (lValueOf != null && longRange.contains(lValueOf.longValue()) && (value = c649480PSt.a.ol1().getValue()) != null && (curState2 = value.getCurState()) != null && (musicPanelLIZIZ2 = curState2.LIZIZ()) != null) {
                C651920Pat c651920Pat = KtvRoomFeedbackGuideDialog.Companion;
                String strLJIJJ = musicPanelLIZIZ2.getMusic().LJIJJ();
                String str = "";
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                String strLJIIJ = musicPanelLIZIZ2.getMusic().LJIIJ();
                if (strLJIIJ != null) {
                    str = strLJIIJ;
                }
                C0PS7 c0ps7 = new C0PS7(strLJIJJ, str);
                KtvMusicFeedbackDialog.FeedbackType feedbackType = KtvMusicFeedbackDialog.FeedbackType.KSONG_SONG_INFO;
                c651920Pat.getClass();
                BaseKtvDialogFragment.showWithBackFragment$default(C651920Pat.LIZ(c0ps7, feedbackType), contextLIZLLL, null, false, 4, null);
                return;
            }
            return;
        }
        InterfaceC649360PSh value4 = ((C649480PSt) aCListenerS46S0110000_15.l0).getKtvContext().ol1().getValue();
        if (value4 == null || (curState = value4.getCurState()) == null || (musicPanelLIZIZ = curState.LIZIZ()) == null) {
            return;
        }
        KtvModeOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ == null) {
            return;
        }
        interfaceC655010PfsLIZ.yY0(musicPanelLIZIZ, true, null);
    }
}
